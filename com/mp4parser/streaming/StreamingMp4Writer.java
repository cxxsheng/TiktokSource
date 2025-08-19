package com.mp4parser.streaming;

import java.io.Closeable;

/* loaded from: classes41.dex */
public interface StreamingMp4Writer extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void write();
}
