package com.facebook.soloader;

import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* loaded from: classes41.dex */
public interface ElfByteChannel extends ByteChannel {
    long position();

    ElfByteChannel position(long j);

    @Override // java.nio.channels.ReadableByteChannel
    int read(ByteBuffer byteBuffer);

    int read(ByteBuffer byteBuffer, long j);

    long size();

    ElfByteChannel truncate(long j);

    @Override // java.nio.channels.WritableByteChannel
    int write(ByteBuffer byteBuffer);
}
