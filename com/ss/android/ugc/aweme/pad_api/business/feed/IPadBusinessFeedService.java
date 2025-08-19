package com.ss.android.ugc.aweme.pad_api.business.feed;

import X.C1665370tKW;
import Y.AObjectS828S0100000_40;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* loaded from: classes44.dex */
public interface IPadBusinessFeedService {
    void LIZ();

    void LIZIZ(Fragment fragment);

    Object LIZJ();

    QUIModule LIZLLL(View view);

    boolean LJ();

    QUIModule LJFF();

    boolean LJI(Context context, View view, Aweme aweme, Video video, int i, int i2, C1665370tKW c1665370tKW, OcrLocation ocrLocation, int i3, int i4, String str, AObjectS828S0100000_40 aObjectS828S0100000_40);

    boolean LJII();

    Pair<Integer, Integer> LJIIIIZZ();

    void LJIIIZ(int i);

    int LJIIJ();

    void LJIIJJI(View view, Configuration configuration);

    Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> LJIIL(int i);

    boolean LJIILIIL();

    boolean LJIILJJIL();

    boolean LJIILL();

    QUIModule LJIILLIIL(View view, View view2, View view3);
}
