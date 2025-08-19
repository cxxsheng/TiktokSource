package com.ss.android.ugc.playerkit.model;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public class PlayerEvent {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public boolean LJI;
    public boolean LJII;
    public Bundle LJIIIIZZ;
    public int LJIIJ;
    public Map<String, Object> LJIILIIL;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public int LJIIIZ = -1;
    public int LJIIJJI = -1;
    public final HashMap<String, Object> LJIIL = new HashMap<>();
    public int LJIILJJIL = -1;
    public boolean LJIILL = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerEvent{id='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", codecType=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", onRenderTime=");
        sb.append(this.LIZLLL);
        sb.append(", elapsedRealtime=");
        sb.append(this.LJ);
        sb.append(", currentTimeMillis=");
        sb.append(this.LJFF);
        sb.append(", enablePlayerSdkEventTracking=");
        sb.append(this.LJI);
        sb.append(", isMute=");
        sb.append(this.LJII);
        sb.append(", gaussianPrams=");
        sb.append(this.LJIIIIZZ);
        sb.append(", urlProtocolType=");
        sb.append(this.LJIIIZ);
        sb.append(", requestType=");
        sb.append(this.LJIIJ);
        sb.append(", prerenderType=");
        sb.append(this.LJIIJJI);
        sb.append(", extraInfo=");
        sb.append(this.LJIIL);
        sb.append(", firstFrameInfo=");
        sb.append(this.LJIILIIL);
        sb.append(", modelType=");
        sb.append(this.LJIILJJIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(Map<String, String> map) {
        if (map == null) {
            return;
        }
        this.LJIIL.putAll(map);
    }

    public PlayerEvent(String str) {
        this.LIZ = str;
    }

    public final void LIZ(String str, String str2) {
        this.LJIIL.put(str, str2);
    }

    public PlayerEvent(int i, long j, String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LJI = z;
    }
}
