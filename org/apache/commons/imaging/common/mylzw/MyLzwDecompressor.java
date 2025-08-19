package org.apache.commons.imaging.common.mylzw;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* loaded from: classes41.dex */
public final class MyLzwDecompressor {
    public final ByteOrder byteOrder;
    public final int clearCode;
    public int codeSize;
    public int codes;
    public final int eoiCode;
    public final int initialCodeSize;
    public final byte[][] table;
    public boolean tiffLZWMode;
    public int written;

    public interface Listener {
        void init(int i, int i2);
    }

    private void clearTable() {
        int i = this.initialCodeSize;
        this.codes = (1 << i) + 2;
        this.codeSize = i;
        incrementCodeSize();
    }

    private void incrementCodeSize() {
        int i = this.codeSize;
        if (i != 12) {
            this.codeSize = i + 1;
        }
    }

    private void checkCodeSize() {
        int i = 1 << this.codeSize;
        if (this.tiffLZWMode) {
            i--;
        }
        if (this.codes == i) {
            incrementCodeSize();
        }
    }

    private void initializeTable() {
        int i = this.initialCodeSize;
        this.codeSize = i;
        int i2 = 1 << (i + 2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.table[i3] = new byte[]{(byte) i3};
        }
    }

    private byte firstChar(byte[] bArr) {
        return bArr[0];
    }

    private int getNextCode(MyBitInputStream myBitInputStream) {
        return myBitInputStream.readBits(this.codeSize);
    }

    private boolean isInTable(int i) {
        if (i < this.codes) {
            return true;
        }
        return false;
    }

    private void addStringToTable(byte[] bArr) throws IOException {
        int i = this.codes;
        if (i < (1 << this.codeSize)) {
            this.table[i] = bArr;
            this.codes = i + 1;
            checkCodeSize();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AddStringToTable: codes: ");
            sb.append(this.codes);
            sb.append(" code_size: ");
            sb.append(this.codeSize);
            throw new IOException(StringBuilderCache.release(sb));
        }
    }

    private byte[] stringFromCode(int i) throws IOException {
        if (i < this.codes && i >= 0) {
            return this.table[i];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bad Code: ");
        sb.append(i);
        sb.append(" codes: ");
        sb.append(this.codes);
        sb.append(" code_size: ");
        sb.append(this.codeSize);
        sb.append(", table: ");
        sb.append(this.table.length);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public MyLzwDecompressor(int i, ByteOrder byteOrder) {
        this(i, byteOrder, null);
    }

    private byte[] appendBytes(byte[] bArr, byte b) {
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[length - 1] = b;
        return bArr2;
    }

    private void writeToResult(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
        this.written += bArr.length;
    }

    public byte[] decompress(InputStream inputStream, int i) throws IOException {
        MyBitInputStream myBitInputStream = new MyBitInputStream(inputStream, this.byteOrder);
        if (this.tiffLZWMode) {
            myBitInputStream.setTiffLZWMode();
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        clearTable();
        int nextCode = -1;
        do {
            int nextCode2 = getNextCode(myBitInputStream);
            if (nextCode2 == this.eoiCode) {
                break;
            }
            if (nextCode2 == this.clearCode) {
                clearTable();
                if (this.written >= i || (nextCode = getNextCode(myBitInputStream)) == this.eoiCode) {
                    break;
                }
                writeToResult(byteArrayOutputStream, stringFromCode(nextCode));
            } else {
                if (isInTable(nextCode2)) {
                    writeToResult(byteArrayOutputStream, stringFromCode(nextCode2));
                    addStringToTable(appendBytes(stringFromCode(nextCode), firstChar(stringFromCode(nextCode2))));
                } else {
                    byte[] bArrAppendBytes = appendBytes(stringFromCode(nextCode), firstChar(stringFromCode(nextCode)));
                    writeToResult(byteArrayOutputStream, bArrAppendBytes);
                    addStringToTable(bArrAppendBytes);
                }
                nextCode = nextCode2;
            }
        } while (this.written < i);
        return byteArrayOutputStream.toByteArray();
    }

    public MyLzwDecompressor(int i, ByteOrder byteOrder, Listener listener) {
        this.codes = -1;
        this.byteOrder = byteOrder;
        this.initialCodeSize = i;
        this.table = new byte[4096][];
        int i2 = 1 << i;
        this.clearCode = i2;
        int i3 = i2 + 1;
        this.eoiCode = i3;
        if (listener != null) {
            listener.init(i2, i3);
        }
        initializeTable();
    }
}
