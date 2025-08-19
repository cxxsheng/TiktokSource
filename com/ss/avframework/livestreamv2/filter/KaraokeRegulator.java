package com.ss.avframework.livestreamv2.filter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class KaraokeRegulator {
    public long mCaptureDelayMs;
    public List<Frame> mFrames = new ArrayList();
    public long mPlayerDelayMs;

    public class Frame {
        public ByteBuffer buffer;
        public long elapseMs;
        public long timeMs;

        public ByteBuffer extract() {
            this.buffer.position(0);
            ByteBuffer byteBuffer = this.buffer;
            this.buffer = null;
            return byteBuffer;
        }

        public boolean elapseProfileDone() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.timeMs;
            KaraokeRegulator karaokeRegulator = KaraokeRegulator.this;
            if (jCurrentTimeMillis >= (karaokeRegulator.mPlayerDelayMs + karaokeRegulator.mCaptureDelayMs) - 10) {
                return true;
            }
            return false;
        }

        public Frame(ByteBuffer byteBuffer) {
            this.buffer = ByteBuffer.allocateDirect(byteBuffer.capacity());
            byteBuffer.position(0);
            this.buffer.put(byteBuffer);
            this.timeMs = System.currentTimeMillis();
            this.elapseMs = KaraokeRegulator.this.mPlayerDelayMs + KaraokeRegulator.this.mCaptureDelayMs;
        }
    }

    public int size() {
        int size;
        synchronized (this.mFrames) {
            size = this.mFrames.size();
        }
        return size;
    }

    public KaraokeRegulator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create regulator ");
        sb.append(this);
        AVLog.ioi("KaraokeRegulator", StringBuilderCache.release(sb));
    }

    public ByteBuffer popBackgroundMusicFrame() {
        synchronized (this.mFrames) {
            if (this.mFrames.size() > 0 && this.mFrames.get(0).elapseProfileDone()) {
                return this.mFrames.remove(0).extract();
            }
            return null;
        }
    }

    public void updateCaptureDelayMs(long j) {
        this.mCaptureDelayMs = j;
    }

    public void updatePlayerDelayMs(long j) {
        this.mPlayerDelayMs = j;
    }

    public void pushBackgroundMusicFrame(ByteBuffer byteBuffer) {
        synchronized (this.mFrames) {
            if (this.mFrames.size() > 100) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Regulator exception with drop ");
                sb.append(this.mFrames.size());
                sb.append(" frames and capture delay ");
                sb.append(this.mCaptureDelayMs);
                sb.append(" ms player delay ");
                sb.append(this.mPlayerDelayMs);
                AVLog.ioe("KaraokeRegulator", StringBuilderCache.release(sb));
                this.mFrames.clear();
            }
            if (byteBuffer == null) {
                return;
            }
            this.mFrames.add(new Frame(byteBuffer));
        }
    }
}
