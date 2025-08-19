package com.bytedance.pangle.util.b;

import com.GlobalProxyLancet;
import com.bytedance.pangle.util.b.b.d;
import com.bytedance.pangle.util.g;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

/* loaded from: classes3.dex */
public final class a {
    public final d a;
    public final com.bytedance.pangle.util.b.a.b b = new com.bytedance.pangle.util.b.a.b();

    public a(d dVar) {
        this.a = dVar;
    }

    public static void a(File file) throws ZipException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new ZipException("Could not delete temporary file");
        }
    }

    public static void a(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, String str) throws IOException {
        g.a(randomAccessFile, randomAccessFile2, j, j + j2, str);
    }
}
