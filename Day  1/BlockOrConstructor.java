import java.io.*;
import java.util.*;

public class BlockOrConstructor{
    public BlockOrConstructor()
    {
        System.out.println("This is a constructor");
    }
    {
        System.out.println("This is a block");
    }
    public static void main(String[] args) {
        BlockOrConstructor obj = new BlockOrConstructor();
    }
}