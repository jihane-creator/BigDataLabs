package edu.supmti.hadoop; 

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {

    public static void main(String[] args) throws IOException {

        if (args.length != 3) {
            System.out.println("Usage: hadoop jar HadoopFileStatus.jar <hdfs_path> <old_name> <new_name>");
            System.exit(1);
        }

        String hdfsPath = args[0];
        String oldName = args[1];
        String newName = args[2];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path oldFile = new Path(hdfsPath + "/" + oldName);

        if (!fs.exists(oldFile)) {
            System.out.println("File does not exist: " + oldFile);
            System.exit(1);
        }

        FileStatus infos = fs.getFileStatus(oldFile);

        System.out.println("File Name: " + infos.getPath().getName());
        System.out.println("File Size: " + infos.getLen() + " bytes");
        System.out.println("File Owner: " + infos.getOwner());
        System.out.println("File Permission: " + infos.getPermission());
        System.out.println("File Replication: " + infos.getReplication());
        System.out.println("File Block Size: " + infos.getBlockSize());

        BlockLocation[] blocks = fs.getFileBlockLocations(infos, 0, infos.getLen());
        for (BlockLocation block : blocks) {
            System.out.println("Block offset: " + block.getOffset());
            System.out.println("Block length: " + block.getLength());
        }

        Path newFile = new Path(hdfsPath + "/" + newName);

        if (fs.rename(oldFile, newFile)) {
            System.out.println("File renamed to: " + newFile.getName());
        } else {
            System.out.println("Rename failed.");
        }

        fs.close();
    }
}
