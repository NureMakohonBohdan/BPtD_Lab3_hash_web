package ua.nure.hashweb;

public class SimpleHasher {

    public static int hash8(byte[] data) {
        int h = 0;

        for (byte b : data) {
            int x = b & 0xFF;

            h ^= x;
            h = ((h << 3) | (h >>> 5)) & 0xFF;
            h = (h * 29) & 0xFF;
        }

        return h;
    }

    public static int hash4(byte[] data) {
        return hash8(data) & 0x0F;
    }

    public static int hash2(byte[] data) {
        return hash8(data) & 0x03;
    }
}
