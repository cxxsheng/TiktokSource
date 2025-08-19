package com.bytedance.classroom.hostapi.dependency.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes14.dex */
public final class FirstFrameEvent {
    public int codeType;
    public IEPVideoResolution initResolution;
    public long preloadSize;

    public final FirstFrameEvent copy(IEPVideoResolution iEPVideoResolution, int i, long j) {
        return new FirstFrameEvent(iEPVideoResolution, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirstFrameEvent)) {
            return false;
        }
        FirstFrameEvent firstFrameEvent = (FirstFrameEvent) obj;
        return this.initResolution == firstFrameEvent.initResolution && this.codeType == firstFrameEvent.codeType && this.preloadSize == firstFrameEvent.preloadSize;
    }

    public int hashCode() {
        IEPVideoResolution iEPVideoResolution = this.initResolution;
        int iHashCode = (((iEPVideoResolution == null ? 0 : iEPVideoResolution.hashCode()) * 31) + this.codeType) * 31;
        long j = this.preloadSize;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstFrameEvent(initResolution=");
        sb.append(this.initResolution);
        sb.append(", codeType=");
        sb.append(this.codeType);
        sb.append(", preloadSize=");
        sb.append(this.preloadSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCodeType() {
        return this.codeType;
    }

    public final IEPVideoResolution getInitResolution() {
        return this.initResolution;
    }

    public final long getPreloadSize() {
        return this.preloadSize;
    }

    public FirstFrameEvent() {
        this(null, 0, -1L);
    }

    public final void setCodeType(int i) {
        this.codeType = i;
    }

    public final void setInitResolution(IEPVideoResolution iEPVideoResolution) {
        this.initResolution = iEPVideoResolution;
    }

    public final void setPreloadSize(long j) {
        this.preloadSize = j;
    }

    public FirstFrameEvent(IEPVideoResolution iEPVideoResolution, int i, long j) {
        this.initResolution = iEPVideoResolution;
        this.codeType = i;
        this.preloadSize = j;
    }
}
