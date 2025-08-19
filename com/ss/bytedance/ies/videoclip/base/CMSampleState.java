package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class CMSampleState {
    public boolean isNewFrame;
    public String msg;
    public long stateCode;
    public Throwable throwable;
    public final CMTime time;

    public String getMsg() {
        return this.msg;
    }

    public long getStateCode() {
        return this.stateCode;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public CMTime getTime() {
        return this.time;
    }

    public boolean isNewFrame() {
        return this.isNewFrame;
    }

    public CMSampleState() {
        this(CMTime.CMTimeInvalid);
    }

    public boolean isInvalid() {
        if (this.time == CMTime.CMTimeInvalid) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CMSampleState{time=");
        sb.append(this.time);
        sb.append(", isNewFrame=");
        sb.append(this.isNewFrame);
        sb.append(", stateCode=");
        sb.append(this.stateCode);
        sb.append(", throwable=");
        sb.append(this.throwable);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setNewFrame(boolean z) {
        this.isNewFrame = z;
    }

    public static CMSampleState fromError(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state:");
        sb.append(j);
        return fromError(j, StringBuilderCache.release(sb));
    }

    public boolean stateMatchingTo(long... jArr) {
        for (long j : jArr) {
            if (this.stateCode == j) {
                return true;
            }
        }
        return false;
    }

    public CMSampleState(CMTime cMTime) {
        this.isNewFrame = true;
        this.time = cMTime;
        long j = cMTime.value;
        if (j < 0) {
            this.stateCode = j;
        }
    }

    public static CMSampleState fromError(long j, String str) {
        return fromError(j, str, new RuntimeException(str));
    }

    public static CMSampleState fromError(long j, String str, Throwable th) {
        return new CMSampleState(j, str, th);
    }

    public CMSampleState(long j, String str, Throwable th) {
        this.isNewFrame = true;
        this.time = new CMTime(j);
        this.stateCode = j;
        this.msg = str;
        this.throwable = th;
    }
}
