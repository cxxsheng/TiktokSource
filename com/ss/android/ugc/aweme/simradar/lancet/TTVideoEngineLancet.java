package com.ss.android.ugc.aweme.simradar.lancet;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public final class TTVideoEngineLancet {
    public final void pause() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTVideoEngineLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTVideoEngine", "pause", StringBuilderCache.release(sb));
    }

    public final void play() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTVideoEngineLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTVideoEngine", "play", StringBuilderCache.release(sb));
    }

    public final void stop() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTVideoEngineLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTVideoEngine", "stop", StringBuilderCache.release(sb));
    }
}
