package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1080210e6i;
import X.C19270310Kk;
import X.InterfaceC821610W4u;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedBottomNationalSelectionBarProvider implements IBottomBarProvider {
    public static volatile FeedBottomNationalSelectionBarProvider a;

    public static FeedBottomNationalSelectionBarProvider LJIIIZ() {
        if (a == null) {
            synchronized (FeedBottomNationalSelectionBarProvider.class) {
                if (a == null) {
                    a = new FeedBottomNationalSelectionBarProvider();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return "national_selection";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return C1080210e6i.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    public final HashMap<String, String> LJIIZILJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJIIZILJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        InterfaceC821610W4u interfaceC821610W4uLJIILL = C19270310Kk.LIZIZ.LJIILL();
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (interfaceC821610W4uLJIILL.LIZJ(videoItemParams.getAweme(), "national_selection_bar_close", eventType)) {
            return false;
        }
        C1080210e6i.LIZ(videoItemParams, barInfo);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJ(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJII(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIIZ(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIIIZZ(videoItemParams, view, bottomBarInfo);
        return false;
    }
}
