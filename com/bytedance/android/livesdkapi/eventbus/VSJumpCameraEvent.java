package com.bytedance.android.livesdkapi.eventbus;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes34.dex */
public final class VSJumpCameraEvent {
    public static final /* synthetic */ int LJII = 0;
    public long LIZ;
    public IBaseStreamUrl LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public String LJFF;
    public Bundle LJI;

    public final String getBackSource() {
        return this.LJFF;
    }

    public final long getCameraId() {
        return this.LIZ;
    }

    public final Bundle getExtra() {
        return this.LJI;
    }

    public final boolean getShouldPushBackStack() {
        return this.LJ;
    }

    public final IBaseStreamUrl getStreamUrl() {
        return this.LIZIZ;
    }

    public final int getStyle() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSJumpCameraEvent(cameraId=");
        sb.append(this.LIZ);
        sb.append(", streamUrl=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", matchId=");
        sb.append(this.LIZLLL);
        sb.append(", shouldPushBackStack=");
        sb.append(this.LJ);
        sb.append(", backSource=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBackSource(String str) {
        this.LJFF = str;
    }

    public final void setCameraId(long j) {
        this.LIZ = j;
    }

    public final void setExtra(Bundle bundle) {
        this.LJI = bundle;
    }

    public final void setMatchId(long j) {
        this.LIZLLL = j;
    }

    public final void setShouldPushBackStack(boolean z) {
        this.LJ = z;
    }

    public final void setStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        this.LIZIZ = iBaseStreamUrl;
    }

    public final void setStyle(int i) {
        this.LIZJ = i;
    }
}
