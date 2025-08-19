package com.lynx.tasm.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class StringUtils {
    public static String streamToString(InputStream inputStream) throws IOException {
        byte[] bArrStreamToBytes = streamToBytes(inputStream);
        if (bArrStreamToBytes == null) {
            return null;
        }
        return new String(bArrStreamToBytes);
    }

    public static byte[] streamToBytes(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, 2048);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (IOException unused) {
                return null;
            }
        }
    }
}
