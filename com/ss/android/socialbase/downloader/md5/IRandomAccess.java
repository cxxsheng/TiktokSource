package com.ss.android.socialbase.downloader.md5;

/* loaded from: classes35.dex */
public interface IRandomAccess {
    void close();

    long length();

    int read(byte[] bArr, int i, int i2);

    void seek(long j, long j2);
}
