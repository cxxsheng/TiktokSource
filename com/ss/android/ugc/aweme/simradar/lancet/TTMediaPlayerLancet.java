package com.ss.android.ugc.aweme.simradar.lancet;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public final class TTMediaPlayerLancet {
    public final void pause() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTMediaPlayerLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTMediaPlayer", "pause", StringBuilderCache.release(sb));
    }

    public final void start() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTMediaPlayerLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTMediaPlayer", "start", StringBuilderCache.release(sb));
    }

    public final void stop() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTMediaPlayerLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTMediaPlayer", "stop", StringBuilderCache.release(sb));
    }
}
