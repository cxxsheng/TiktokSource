package com.ss.android.ugc.aweme.simradar.lancet;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public final class VideoLiveManagerLancet {
    public final void play() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoLiveManagerLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("VideoLiveManager", "play", StringBuilderCache.release(sb));
    }

    public final void stop() {
        Origin.callVoid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoLiveManagerLancet");
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("VideoLiveManager", "stop", StringBuilderCache.release(sb));
    }
}
