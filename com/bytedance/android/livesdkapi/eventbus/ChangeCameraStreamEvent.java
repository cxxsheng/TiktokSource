package com.bytedance.android.livesdkapi.eventbus;

import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;

/* loaded from: classes34.dex */
public final class ChangeCameraStreamEvent {
    public long LIZ;
    public long LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public IBaseStreamUrl LJI;

    public final String getCameraLoadingText() {
        return this.LIZJ;
    }

    public final int getCameraScene() {
        return this.LIZLLL;
    }

    public final int getCameraType() {
        return this.LJ;
    }

    public final long getStreamId() {
        return this.LIZIZ;
    }

    public final void setCameraId(long j) {
        this.LIZ = j;
    }

    public final void setCameraLoadingText(String str) {
        this.LIZJ = str;
    }

    public final void setCameraScene(int i) {
        this.LIZLLL = i;
    }

    public final void setCameraType(int i) {
        this.LJ = i;
    }

    public final void setStreamId(long j) {
        this.LIZIZ = j;
    }

    public final void setStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        this.LJI = iBaseStreamUrl;
    }
}
