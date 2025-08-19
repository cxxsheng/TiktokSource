package com.ss.android.ugc.aweme.musiclist;

import X.C1AQW;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS65S0100000_28;
import Y.ACListenerS82S0100000_46;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;

/* loaded from: classes42.dex */
public interface IMusicBottomPanelViewController {
    void LIZ(ACListenerS53S0100000_16 aCListenerS53S0100000_16);

    void LIZIZ(ACListenerS65S0100000_28 aCListenerS65S0100000_28);

    void LIZJ();

    void LIZLLL(long j, long j2);

    void LJ(C1AQW c1aqw);

    void LJFF(MusicModel musicModel, boolean z, boolean z2);

    void LJI(ACListenerS82S0100000_46 aCListenerS82S0100000_46);

    void attach(ViewGroup viewGroup);

    void detach();

    void hide();

    void pause();

    void play();

    void prepare();

    void show();

    void stop();
}
