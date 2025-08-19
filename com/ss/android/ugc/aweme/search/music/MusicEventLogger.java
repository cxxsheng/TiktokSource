package com.ss.android.ugc.aweme.search.music;

import X.C1216070hdq;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MusicEventLogger {
    public final Music LIZ;
    public final Map<String, Object> LIZIZ;
    public final Lazy LIZJ;
    public final C1216070hdq LIZLLL;

    public final void LIZ() {
        Map<String, Object> map = this.LIZIZ;
        if (map != null) {
            PlayMusicMobEvent playMusicMobEvent = new PlayMusicMobEvent();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                playMusicMobEvent.LJJI(entry.getKey(), entry.getValue().toString());
            }
            playMusicMobEvent.post();
        }
    }

    public final void LIZIZ() {
        Map<String, Object> map;
        long j = this.LIZLLL.LIZIZ;
        if (10 <= j && j < 86400000 && (map = this.LIZIZ) != null) {
            MusicPlayTimeMobEvent musicPlayTimeMobEvent = new MusicPlayTimeMobEvent();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                musicPlayTimeMobEvent.LJJI(entry.getKey(), entry.getValue().toString());
            }
            long j2 = this.LIZLLL.LIZIZ;
            int duration = this.LIZ.getDuration() * 1000;
            musicPlayTimeMobEvent.LJJI("stay_time", String.valueOf(j2));
            musicPlayTimeMobEvent.LJJI("duration", String.valueOf(duration));
            musicPlayTimeMobEvent.LJJI("time", String.valueOf(duration));
            musicPlayTimeMobEvent.post();
            C1216070hdq c1216070hdq = this.LIZLLL;
            c1216070hdq.LIZ = 0L;
            c1216070hdq.LIZIZ = 0L;
        }
    }

    public MusicEventLogger(Music mMusic, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(mMusic, "mMusic");
        this.LIZ = mMusic;
        this.LIZIZ = map;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 294));
        this.LIZLLL = new C1216070hdq();
    }
}
