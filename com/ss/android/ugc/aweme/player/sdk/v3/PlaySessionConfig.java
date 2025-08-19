package com.ss.android.ugc.aweme.player.sdk.v3;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class PlaySessionConfig {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LJI;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public int LJIILL;
    public int LIZLLL = 5;
    public int LJ = 3;
    public int LJFF = 1;
    public boolean LJII = true;
    public int LJIILJJIL = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaySessionConfig{singleThreadMode=");
        sb.append(this.LIZ);
        sb.append(", enableSessionPool=");
        sb.append(this.LIZIZ);
        sb.append(", enableSameCodecSessionReuse=");
        sb.append(this.LIZJ);
        sb.append(", enableSingleReuseFor264=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableMtkByteVC1Reuse=");
        sb.append(this.LJIIL);
        sb.append(", maxPoolSize=");
        sb.append(this.LIZLLL);
        sb.append(", corePoolSize=");
        sb.append(this.LJ);
        sb.append(", sessionPoolSize=");
        sb.append(this.LJFF);
        sb.append(", enablePrerenderSessionReuse=");
        sb.append(this.LJI);
        sb.append(", enablePrerenderSessionReuse4Dash=");
        sb.append(this.LJII);
        sb.append(", enableReuseForAudioOnly=");
        sb.append(this.LJIIIZ);
        sb.append(", enableSessionReuseRefactor=");
        sb.append(this.LJIIJ);
        sb.append(", disableReuseFor264=");
        sb.append(false);
        sb.append(", maxMismatchCnt=");
        sb.append(0);
        sb.append(", enableSessionPoolAdjustMethod=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
