package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C03UU;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes18.dex */
public interface IBottomBarProvider {
    public static final C03UU v0 = C03UU.LIZ;

    HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams);

    boolean LIZIZ(VideoItemParams videoItemParams);

    HashMap<String, String> LIZJ(VideoItemParams videoItemParams);

    void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);

    void LJFF(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);

    BottomBarContent LJI(BottomBarInfo bottomBarInfo);

    HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i);

    boolean LJIIIIZZ();

    boolean LJIIJ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams);

    void LJIIJJI(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);

    BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo);

    boolean LJIILIIL(VideoItemParams videoItemParams);

    List<String> LJIILJJIL();

    String LJIILL(VideoItemParams videoItemParams, String str);

    HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams);

    void LJIJ(View view, VideoItemParams videoItemParams);

    boolean LJIJI();

    String LJIJJLI();

    int LJIL(int i, VideoItemParams videoItemParams);

    void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);

    void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction);

    void LJJIFFI(View view, VideoItemParams videoItemParams);

    boolean onBarClick(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);

    void onBarShow(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);
}
