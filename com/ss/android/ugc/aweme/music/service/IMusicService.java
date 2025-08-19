package com.ss.android.ugc.aweme.music.service;

import X.C1AQJ;
import X.C1DQ2;
import X.C2199721AwJ;
import X.InterfaceC2199501Avx;
import android.app.Dialog;
import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicList;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;

/* loaded from: classes44.dex */
public interface IMusicService {
    boolean LIZ(MusicModel musicModel, Context context, boolean z);

    boolean LIZIZ(MusicModel musicModel, Context context, boolean z, boolean z2);

    void LIZLLL();

    Music LJ(String str);

    void LJFF();

    int LJI();

    C1DQ2 LJIIIIZZ(String str);

    MusicList LJIIJ(int i, String str);

    void LJIIJJI();

    void LJIIL();

    InterfaceC2199501Avx LJIILIIL(C2199721AwJ c2199721AwJ);

    void LJIILJJIL();

    boolean LJIILL();

    boolean LJIILLIIL();

    void LJIIZILJ();

    void LJIJ(TextView textView, Music music);

    void LJIJI(String str, int i, boolean z, Dialog dialog, C1AQJ c1aqj);

    boolean LJIJJ();

    void LJIJJLI();

    boolean LJIL();

    void initService();
}
