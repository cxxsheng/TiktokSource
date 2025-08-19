package com.tt.miniapp.audio.module;

import com.tt.miniapp.audio.module.StreamMediaDataSource;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes30.dex */
public final class StreamMediaDataSource$bufferQueue$2$1 extends LinkedBlockingDeque<StreamMediaDataSource.BufferToRead> {
    public final /* synthetic */ StreamMediaDataSource this$0;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingDeque, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.Deque
    public StreamMediaDataSource.BufferToRead poll() {
        int size;
        StreamMediaDataSource streamMediaDataSource = this.this$0;
        int i = streamMediaDataSource.totalBufferLength;
        StreamMediaDataSource.BufferToRead bufferToRead = streamMediaDataSource.currentBuffer;
        if (bufferToRead != null) {
            size = bufferToRead.getSize();
        } else {
            size = 0;
        }
        streamMediaDataSource.totalBufferLength = i - size;
        return (StreamMediaDataSource.BufferToRead) super.poll();
    }

    public StreamMediaDataSource$bufferQueue$2$1(StreamMediaDataSource streamMediaDataSource) {
        this.this$0 = streamMediaDataSource;
    }

    public /* bridge */ boolean contains(StreamMediaDataSource.BufferToRead bufferToRead) {
        return super.contains((Object) bufferToRead);
    }

    public /* bridge */ boolean remove(StreamMediaDataSource.BufferToRead bufferToRead) {
        return super.remove((Object) bufferToRead);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof StreamMediaDataSource.BufferToRead)) {
            return false;
        }
        return contains((StreamMediaDataSource.BufferToRead) obj);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof StreamMediaDataSource.BufferToRead)) {
            return false;
        }
        return remove((StreamMediaDataSource.BufferToRead) obj);
    }
}
