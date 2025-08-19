package com.ss.android.ugc.aweme.longervideo.service;

import X.C09EG;
import X.C20150213m5;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.entrance.LandscapeEntranceModule;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.HashMap;

/* loaded from: classes28.dex */
public interface ILongerVideoLandscapeService {
    LandscapeEntranceModule LIZ();

    boolean LIZIZ(Aweme aweme);

    boolean LIZJ(Aweme aweme, ISimPlayer iSimPlayer);

    LandscapeDefaultDataSource LIZLLL();

    void LJ();

    C20150213m5 LJFF();

    HashMap<String, String> LJI();

    Class<? extends FragmentActivity> LJII();

    String LJIIIIZZ(boolean z);

    void LJIIIZ(C09EG c09eg);

    boolean LJIIJ(Aweme aweme);

    void LJIIJJI(PushSettings pushSettings);

    void LJIIL();

    int LJIILIIL();

    boolean LJIILJJIL();

    QModel createLandscapeFeedItem(Aweme aweme);
}
