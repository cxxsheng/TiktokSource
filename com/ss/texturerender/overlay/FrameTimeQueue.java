package com.ss.texturerender.overlay;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.LinkedList;

/* loaded from: classes47.dex */
public class FrameTimeQueue {
    public LinkedList<FrameTime> mTimeQueue = new LinkedList<>();

    public void clear() {
        this.mTimeQueue.clear();
    }

    public int getSize() {
        return this.mTimeQueue.size();
    }

    public FrameTime getLast() {
        return this.mTimeQueue.getLast();
    }

    public String toString() {
        String strRelease = "";
        for (int i = 0; i < this.mTimeQueue.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("pts[");
            sb.append(i);
            sb.append("]:");
            sb.append(this.mTimeQueue.get(i).pts);
            sb.append(";");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public void add(FrameTime frameTime) {
        this.mTimeQueue.offer(frameTime);
    }

    public FrameTime poll(long j) {
        FrameTime frameTimePoll = null;
        while (!this.mTimeQueue.isEmpty()) {
            long j2 = this.mTimeQueue.element().updateClockTime;
            if (j <= j2) {
                if (frameTimePoll == null) {
                    return this.mTimeQueue.poll();
                }
                long j3 = frameTimePoll.updateClockTime;
                if (j > j3) {
                    if (j - j3 < j2 - j) {
                        return frameTimePoll;
                    }
                    return this.mTimeQueue.poll();
                }
            }
            frameTimePoll = this.mTimeQueue.poll();
            if (this.mTimeQueue.isEmpty()) {
                return frameTimePoll;
            }
        }
        return null;
    }

    public static class FrameTime implements Serializable {
        public long pts;
        public long updateClockTime;

        public FrameTime(long j, long j2) {
            this.pts = j;
            this.updateClockTime = j2;
        }
    }
}
