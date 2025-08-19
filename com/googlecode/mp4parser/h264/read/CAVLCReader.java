package com.googlecode.mp4parser.h264.read;

import com.bytedance.common.profilesdk.ProfileManager;
import com.googlecode.mp4parser.h264.BTree;
import com.googlecode.mp4parser.h264.Debug;
import java.io.InputStream;

/* loaded from: classes41.dex */
public class CAVLCReader extends BitstreamReader {
    public boolean readAE() {
        throw new UnsupportedOperationException("Stan");
    }

    public int readAEI() {
        throw new UnsupportedOperationException("Stan");
    }

    public void readTrailingBits() {
        read1Bit();
        readRemainingByte();
    }

    private int readUE() {
        int i = 0;
        while (read1Bit() == 0) {
            i++;
        }
        if (i <= 0) {
            return 0;
        }
        return (int) (((1 << i) - 1) + readNBit(i));
    }

    public CAVLCReader(InputStream inputStream) {
        super(inputStream);
    }

    public int readME(String str) {
        return readUE(str);
    }

    public byte[] read(int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) readByte();
        }
        return bArr;
    }

    public int readTE(int i) {
        if (i > 1) {
            return readUE();
        }
        return (~read1Bit()) & 1;
    }

    public int readUE(String str) {
        int ue = readUE();
        trace(str, String.valueOf(ue));
        return ue;
    }

    public boolean readBool(String str) {
        boolean z;
        String str2;
        if (read1Bit() == 0) {
            z = false;
            str2 = "0";
        } else {
            z = true;
            str2 = ProfileManager.VERSION;
        }
        trace(str, str2);
        return z;
    }

    public int readSE(String str) {
        int ue = readUE();
        int i = ((ue >> 1) + (ue & 1)) * ((r2 << 1) - 1);
        trace(str, String.valueOf(i));
        return i;
    }

    public int readZeroBitCount(String str) {
        int i = 0;
        while (read1Bit() == 0) {
            i++;
        }
        trace(str, String.valueOf(i));
        return i;
    }

    public int readU(int i, String str) {
        return (int) readNBit(i, str);
    }

    public long readNBit(int i, String str) {
        long nBit = readNBit(i);
        trace(str, String.valueOf(nBit));
        return nBit;
    }

    public Object readCE(BTree bTree, String str) {
        Object value;
        do {
            bTree = bTree.down(read1Bit());
            if (bTree != null) {
                value = bTree.getValue();
            } else {
                throw new RuntimeException("Illegal code");
            }
        } while (value == null);
        trace(str, value.toString());
        return value;
    }

    private void trace(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(BitstreamReader.bitsRead - this.debugBits.length());
        int length = 8 - strValueOf.length();
        sb.append("@".concat(strValueOf));
        for (int i = 0; i < length; i++) {
            sb.append(' ');
        }
        sb.append(str);
        int length2 = (100 - sb.length()) - this.debugBits.length();
        for (int i2 = 0; i2 < length2; i2++) {
            sb.append(' ');
        }
        sb.append(this.debugBits);
        sb.append(" (" + str2 + ")");
        this.debugBits.clear();
        Debug.println(sb.toString());
    }
}
