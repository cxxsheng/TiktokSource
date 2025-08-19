package com.ss.android.ugc.aweme.simreporterdt.report;

import X.C13Z5;
import X.C13ZX;
import X.C20074313Zq;
import X.C20074413Zr;
import X.C20075513a2;
import X.C20082213b7;
import X.C20082313b8;
import X.C20099813dx;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;

/* loaded from: classes36.dex */
public interface IPlayerEventReporter {
    void LIZ();

    void LIZIZ(UpdateCallback updateCallback);

    void LIZJ();

    void LIZLLL();

    void LJ(C20082313b8 c20082313b8, VideoInfo videoInfo);

    void LJFF();

    void LJI(C20074413Zr c20074413Zr, VideoInfo videoInfo);

    void LJII();

    void LJIIIIZZ(C13Z5 c13z5, VideoInfo videoInfo);

    void LJIIIZ(int i, VideoInfo videoInfo, C20099813dx c20099813dx);

    void LJIIJ(String str, VideoInfo videoInfo, C13ZX c13zx);

    void LJIIJJI();

    void LJIIL(C20082213b7 c20082213b7, VideoInfo videoInfo);

    void LJIILIIL();

    void LJIILJJIL(C20075513a2 c20075513a2);

    void LJIILL(VideoInfo videoInfo, C20074313Zq c20074313Zq, long j, String str, boolean z);

    void init();

    void release();
}
