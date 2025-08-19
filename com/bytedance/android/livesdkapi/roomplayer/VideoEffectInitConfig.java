package com.bytedance.android.livesdkapi.roomplayer;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VideoEffectInitConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final PlayerEffectLogLevel LJII;
    public final VideoEffectMessageListener LJIIIIZZ;
    public final VideoEffectCallback LJIIIZ;
    public final VideoEffectResourceFinder LJIIJ;
    public boolean LJIIJJI;

    public VideoEffectInitConfig(VideoEffectInitConfigBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIIIZZ;
        this.LJIIIZ = builder.LJIIIZ;
        this.LJIIJ = builder.LJIIJ;
        this.LJIIJJI = true;
    }
}
