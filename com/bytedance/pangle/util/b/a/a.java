package com.bytedance.pangle.util.b.a;

import com.bytedance.pangle.util.b.b.d;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a {
    public static d a(String str) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            try {
                if (randomAccessFile.length() >= 22) {
                    d dVar = new d(str);
                    long length = randomAccessFile.length();
                    if (length >= 22) {
                        long jB = length - 22;
                        randomAccessFile.seek(jB);
                        if (dVar.c.a(randomAccessFile) != 101010256) {
                            jB = b(randomAccessFile, dVar);
                        }
                        randomAccessFile.seek(jB + 4);
                        com.bytedance.pangle.util.b.b.b bVar = new com.bytedance.pangle.util.b.b.b();
                        randomAccessFile.skipBytes(6);
                        bVar.a = dVar.c.b(randomAccessFile);
                        randomAccessFile.skipBytes(4);
                        bVar.b = dVar.c.a(randomAccessFile);
                        dVar.b = bVar;
                        if (bVar.a == 0) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused) {
                            }
                            return dVar;
                        }
                        a(randomAccessFile, dVar);
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused2) {
                        }
                        return dVar;
                    }
                    throw new IOException("Zip file size less than size of zip headers. Probably not a zip file.");
                }
                throw new IOException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static long b(RandomAccessFile randomAccessFile, d dVar) throws IOException {
        long length = randomAccessFile.length() - 22;
        long length2 = 65536;
        if (randomAccessFile.length() < 65536) {
            length2 = randomAccessFile.length();
        }
        while (length2 > 0 && length > 0) {
            length--;
            randomAccessFile.seek(length);
            if (dVar.c.a(randomAccessFile) == 101010256) {
                return length;
            }
            length2--;
        }
        throw new IOException("Zip headers not found. Probably not a zip file");
    }

    public static void a(RandomAccessFile randomAccessFile, d dVar) throws IOException {
        com.bytedance.pangle.util.b.b.a aVar = new com.bytedance.pangle.util.b.b.a();
        ArrayList arrayList = new ArrayList();
        com.bytedance.pangle.util.b.b.b bVar = dVar.b;
        long j = bVar.b;
        long j2 = bVar.a;
        randomAccessFile.seek(j);
        for (int i = 0; i < j2; i++) {
            com.bytedance.pangle.util.b.b.c cVar = new com.bytedance.pangle.util.b.b.c();
            if (dVar.c.a(randomAccessFile) == 33639248) {
                randomAccessFile.skipBytes(6);
                cVar.a = dVar.c.b(randomAccessFile);
                randomAccessFile.skipBytes(4);
                cVar.b = dVar.c.a(randomAccessFile);
                cVar.c = dVar.c.a(randomAccessFile);
                cVar.d = dVar.c.a(randomAccessFile);
                int iB = dVar.c.b(randomAccessFile);
                cVar.e = iB;
                cVar.f = dVar.c.b(randomAccessFile);
                int iB2 = dVar.c.b(randomAccessFile);
                randomAccessFile.skipBytes(8);
                cVar.i = dVar.c.a(randomAccessFile);
                if (iB > 0) {
                    byte[] bArr = new byte[iB];
                    randomAccessFile.readFully(bArr);
                    cVar.h = new String(bArr, Charset.forName("UTF-8"));
                    randomAccessFile.skipBytes(cVar.f);
                    if (iB2 > 0) {
                        randomAccessFile.skipBytes(iB2);
                    }
                    long filePointer = randomAccessFile.getFilePointer();
                    randomAccessFile.seek(cVar.i + 28);
                    cVar.g = dVar.c.b(randomAccessFile);
                    randomAccessFile.seek(filePointer);
                    arrayList.add(cVar);
                } else {
                    throw new IOException("Invalid entry name in file header");
                }
            } else {
                throw new IOException("Expected central directory entry not found (#" + (i + 1) + ")");
            }
        }
        aVar.a = arrayList;
        dVar.a = aVar;
    }
}
