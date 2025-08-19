package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1080210e6i;
import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.AutoCarBottomBarMiniAppPreloadExp;
import com.ss.android.ugc.aweme.feed.experiment.AutoCarBottomBarReplaceExp;
import com.ss.android.ugc.aweme.feed.experiment.VerticalContentCarExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedBottomAutoCarProvider implements IBottomBarProvider {
    public static volatile FeedBottomAutoCarProvider a;

    public static FeedBottomAutoCarProvider LJIIIZ() {
        if (a == null) {
            synchronized (FeedBottomAutoCarProvider.class) {
                if (a == null) {
                    a = new FeedBottomAutoCarProvider();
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
        return "d_car";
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
        String eventType;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (((Number) AutoCarBottomBarReplaceExp.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        VerticalContentCarExperiment.LIZ.getClass();
        if (((Number) VerticalContentCarExperiment.LIZIZ.getValue()).intValue() == 0) {
            return false;
        }
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "trending_page")) {
            return false;
        }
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
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String aid;
        String authorUid;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("biz_type", "dcar");
        Aweme aweme = videoItemParams.getAweme();
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        HashMap<String, String> map = barInfo.tracerInfo;
        if (map != null && (str2 = map.get("related_group_id")) != null) {
            str3 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("related_group_id", str3);
        BottomBarContent bottomBarContent = barInfo.mainContent;
        if (bottomBarContent != null) {
            str = bottomBarContent.text;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("related_bar_title", str);
        eventMapBuilderNewBuilder.appendParam("related_bar_name", barInfo.title);
        eventMapBuilderNewBuilder.appendParam("is_novel", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_related_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomAutoCarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomAutoCarProvider", "mobClick", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/BottomBarInfo;)V", "0");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String aid;
        String authorUid;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIIZ(videoItemParams, bar, barInfo);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("biz_type", "dcar");
        Aweme aweme = videoItemParams.getAweme();
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        HashMap<String, String> map = barInfo.tracerInfo;
        if (map != null && (str2 = map.get("related_group_id")) != null) {
            str3 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("related_group_id", str3);
        BottomBarContent bottomBarContent = barInfo.mainContent;
        if (bottomBarContent != null) {
            str = bottomBarContent.text;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("related_bar_title", str);
        eventMapBuilderNewBuilder.appendParam("related_bar_name", barInfo.title);
        eventMapBuilderNewBuilder.appendParam("is_novel", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_related_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomAutoCarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomAutoCarProvider", "mobShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/BottomBarInfo;)V", "0");
        if (((Boolean) AutoCarBottomBarMiniAppPreloadExp.LIZ.getValue()).booleanValue() && StringUtilsKt.isNonNullOrEmpty(barInfo.schema)) {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(barInfo.schema);
        }
    }
}
