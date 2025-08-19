package com.ss.avframework.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class AudioWriteHelper {
    public final File mFile;
    public final FileOutputStream mOutputStream;

    public void close() throws IOException {
        this.mOutputStream.close();
    }

    public AudioWriteHelper(File file) {
        this.mFile = file;
        this.mOutputStream = new FileOutputStream(file);
    }

    public void write(ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        this.mOutputStream.write(bArr);
    }
}
