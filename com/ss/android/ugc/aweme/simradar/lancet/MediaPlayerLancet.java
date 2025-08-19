package com.ss.android.ugc.aweme.simradar.lancet;

import com.ss.android.ugc.playerkit.radar.SimRadar;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public final class MediaPlayerLancet {
    public final void pause() {
        SimRadar.keyScan("MediaPlayer", "pause", Integer.toHexString(This.get().hashCode()));
        int i = Origin.LIZ;
    }

    public final void start() {
        SimRadar.keyScan("MediaPlayer", "start", Integer.toHexString(This.get().hashCode()));
        int i = Origin.LIZ;
    }

    public final void stop() {
        SimRadar.keyScan("MediaPlayer", "stop", Integer.toHexString(This.get().hashCode()));
        int i = Origin.LIZ;
    }
}
