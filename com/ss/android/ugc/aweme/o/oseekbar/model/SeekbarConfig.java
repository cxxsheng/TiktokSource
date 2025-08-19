package com.ss.android.ugc.aweme.o.oseekbar.model;

import X.C1681960tlH;
import X.C1682550tmE;
import X.C1682590tmI;

/* loaded from: classes28.dex */
public final class SeekbarConfig {
    public BackgroundConfig LIZ = new BackgroundConfig();
    public ProgressConfig LIZIZ = new ProgressConfig();
    public C1682590tmI LIZJ = new C1682590tmI();
    public ThumbConfig LIZLLL = new ThumbConfig();
    public C1681960tlH LJ = new C1681960tlH();
    public int LJFF = C1682550tmE.LIZ;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    public final BackgroundConfig getBackgroundConfig() {
        return this.LIZ;
    }

    public final ProgressConfig getProgressConfig() {
        return this.LIZIZ;
    }

    public final ThumbConfig getThumbConfig() {
        return this.LIZLLL;
    }

    public SeekbarConfig() {
        int i = C1682550tmE.LJ;
        this.LJI = i;
        this.LJII = i;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i;
    }

    public final SeekbarConfig LIZ() {
        SeekbarConfig seekbarConfig = new SeekbarConfig();
        BackgroundConfig backgroundConfig = this.LIZ;
        backgroundConfig.getClass();
        BackgroundConfig backgroundConfig2 = new BackgroundConfig();
        backgroundConfig2.LIZ = backgroundConfig.LIZ;
        backgroundConfig2.LIZIZ = backgroundConfig.LIZIZ;
        backgroundConfig2.LIZJ = backgroundConfig.LIZJ;
        backgroundConfig2.LIZLLL = backgroundConfig.LIZLLL;
        seekbarConfig.LIZ = backgroundConfig2;
        ProgressConfig progressConfig = this.LIZIZ;
        progressConfig.getClass();
        ProgressConfig progressConfig2 = new ProgressConfig();
        progressConfig2.LIZ = progressConfig.LIZ;
        progressConfig2.LIZIZ = progressConfig.LIZIZ;
        progressConfig2.LIZJ = progressConfig.LIZJ;
        seekbarConfig.LIZIZ = progressConfig2;
        C1682590tmI c1682590tmI = this.LIZJ;
        c1682590tmI.getClass();
        C1682590tmI c1682590tmI2 = new C1682590tmI();
        c1682590tmI2.LIZ = c1682590tmI.LIZ;
        c1682590tmI2.LIZIZ = c1682590tmI.LIZIZ;
        c1682590tmI2.LIZJ = c1682590tmI.LIZJ;
        seekbarConfig.LIZJ = c1682590tmI2;
        ThumbConfig thumbConfig = this.LIZLLL;
        thumbConfig.getClass();
        ThumbConfig thumbConfig2 = new ThumbConfig();
        thumbConfig2.LIZ = thumbConfig.LIZ;
        thumbConfig2.LIZIZ = thumbConfig.LIZIZ;
        thumbConfig2.LIZJ = thumbConfig.LIZJ;
        thumbConfig2.LIZLLL = thumbConfig.LIZLLL;
        thumbConfig2.LJ = thumbConfig.LJ;
        thumbConfig2.LJFF = thumbConfig.LJFF;
        seekbarConfig.LIZLLL = thumbConfig2;
        C1681960tlH c1681960tlH = this.LJ;
        c1681960tlH.getClass();
        C1681960tlH c1681960tlH2 = new C1681960tlH();
        c1681960tlH2.LIZ = c1681960tlH.LIZ;
        c1681960tlH2.LIZIZ = c1681960tlH.LIZIZ;
        c1681960tlH2.LIZJ = c1681960tlH.LIZJ;
        seekbarConfig.LJ = c1681960tlH2;
        seekbarConfig.LJFF = this.LJFF;
        seekbarConfig.LJI = this.LJI;
        seekbarConfig.LJII = this.LJII;
        seekbarConfig.LJIIIIZZ = this.LJIIIIZZ;
        seekbarConfig.LJIIIZ = this.LJIIIZ;
        return seekbarConfig;
    }
}
