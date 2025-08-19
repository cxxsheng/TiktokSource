package com.ss.android.ugc.aweme.feed.bottombar.provider;

import O.O;
import X.AbstractC21567419Lx;
import X.C0WQ8;
import X.C1080210e6i;
import X.C16DV;
import X.C19M4;
import X.C19MP;
import X.C951703h2;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.PopupData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import com.ss.ugc.aweme.ReadingBarStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomArticleBarProvider implements IBottomBarProvider, C19MP {
    public static volatile FeedBottomArticleBarProvider c;
    public String a;
    public final C0WQ8 b = new AbstractC21567419Lx() { // from class: X.0WQ8
        @Override // X.C19M8
        public final String LIZIZ() {
            return "related_bar_last_selection";
        }

        @Override // X.C19M8
        public final String LIZJ() {
            return "related_bar_ask_dialog_show_times";
        }

        @Override // X.C19M8
        public final String LIZLLL() {
            return "related_bar_open_app";
        }

        @Override // X.C19M8
        public final String getBarType() {
            return "related_reading";
        }

        @Override // X.C19M8
        public final C826850WOy LIZ(BottomBarInfo barInfo) {
            String title;
            String subtitle;
            String btnText;
            String barImageUrl;
            PopupData popupData;
            PopupData popupData2;
            PopupData popupData3;
            PopupData popupData4;
            Intrinsics.checkNotNullParameter(barInfo, "barInfo");
            C19M4 c19m4LIZJ = ReadingBarDataHelperKt.LIZJ(barInfo);
            if (c19m4LIZJ == null || (popupData4 = c19m4LIZJ.getPopupData()) == null || (title = popupData4.getTitle()) == null) {
                title = "一键获得更多优质内容";
            }
            C19M4 c19m4LIZJ2 = ReadingBarDataHelperKt.LIZJ(barInfo);
            if (c19m4LIZJ2 == null || (popupData3 = c19m4LIZJ2.getPopupData()) == null || (subtitle = popupData3.getSubtitle()) == null) {
                subtitle = "全网优质内容等你来看";
            }
            C19M4 c19m4LIZJ3 = ReadingBarDataHelperKt.LIZJ(barInfo);
            if (c19m4LIZJ3 == null || (popupData2 = c19m4LIZJ3.getPopupData()) == null || (btnText = popupData2.getBtnText()) == null) {
                btnText = "前往今日头条";
            }
            C19M4 c19m4LIZJ4 = ReadingBarDataHelperKt.LIZJ(barInfo);
            if (c19m4LIZJ4 == null || (popupData = c19m4LIZJ4.getPopupData()) == null || (barImageUrl = popupData.getBarImageUrl()) == null) {
                barImageUrl = "https://lf3-static.bytednsdoc.com/obj/eden-cn/tggeh7nuptlognuhog/ask_dialog_header_img.png";
            }
            return new C826850WOy(title, subtitle, btnText, barImageUrl);
        }
    };

    public static FeedBottomArticleBarProvider LJJIII() {
        if (c == null) {
            synchronized (FeedBottomArticleBarProvider.class) {
                if (c == null) {
                    c = new FeedBottomArticleBarProvider();
                }
            }
        }
        return c;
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
        return "related_toutiao";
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
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        Aweme aweme = videoItemParams.getAweme();
        map.put("enter_from", videoItemParams.getEventType());
        if (aweme != null) {
            FeedBottomArticleBarHelper.LIZ.getClass();
            map.put("log_data", FeedBottomArticleBarHelper.LJII(aweme));
            map.put("enter_micro_pattern_result", FeedBottomArticleBarHelper.LJI(aweme));
            map.put("daoliang_route_type", FeedBottomArticleBarHelper.LJI(aweme));
        }
        return map;
    }

    public final HashMap<String, String> LJJII(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        Aweme aweme = videoItemParams.getAweme();
        map.put("enter_from", videoItemParams.getEventType());
        if (aweme != null) {
            FeedBottomArticleBarHelper.LIZ.getClass();
            map.put("log_data", FeedBottomArticleBarHelper.LJII(aweme));
            map.put("daoliang_route_type", FeedBottomArticleBarHelper.LJI(aweme));
        }
        return map;
    }

    public final HashMap<String, String> LJJIIJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        Aweme aweme = videoItemParams.getAweme();
        map.put("enter_from", videoItemParams.getEventType());
        if (aweme != null) {
            FeedBottomArticleBarHelper.LIZ.getClass();
            map.put("log_data", FeedBottomArticleBarHelper.LJII(aweme));
            map.put("daoliang_route_type", FeedBottomArticleBarHelper.LJI(aweme));
        }
        return map;
    }

    @Override // X.C19MP
    public final void LJIIZILJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedBottomArticleBarHelper.LIZ.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        FeedBottomArticleBarHelper.LIZ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("item_site", FeedBottomArticleBarHelper.LIZLLL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_related_article_jump_off_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "reportDialogShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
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
        return LJJIIJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJII(videoItemParams);
    }

    @Override // X.C19MP
    public final void LJIIIZ(int i, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedBottomArticleBarHelper.LIZ.getClass();
        if (i != 1) {
            if (i != 2) {
                str = null;
            } else {
                str = FeedBottomArticleBarHelper.LIZLLL;
            }
        } else {
            str = FeedBottomArticleBarHelper.LIZJ;
        }
        FeedBottomArticleBarHelper.LJIJJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        String str;
        Activity activityP;
        FeedComponentHideCtrl feedComponentHideCtrl;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String eventType = videoItemParams.getEventType();
        if (Intrinsics.areEqual("homepage_hot", eventType) && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideToutiao) {
            return false;
        }
        Intrinsics.checkNotNull(aweme);
        Intrinsics.checkNotNull(applicationContext);
        Intrinsics.checkNotNull(eventType);
        if (!C16DV.LIZLLL(applicationContext, aweme, false, eventType)) {
            return false;
        }
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        String queryParameter = null;
        if (readingBarStruct != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String strC = O.C("http://", Uri.parse(str).getQueryParameter("start_page"));
                if (strC != null) {
                    queryParameter = Uri.parse(strC).getQueryParameter("groupID");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.fee333", "paartgid", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.a = queryParameter;
        }
        String str2 = this.a;
        if (str2 != null && (activityP = videoItemParams.mFeedContext.getActivityP()) != null && (activityP instanceof FragmentActivity)) {
            C951703h2 c951703h2 = (C951703h2) ViewModelProviders.of((FragmentActivity) activityP).get(C951703h2.class);
            Map<Aweme, String> value = c951703h2.a.getValue();
            if (value == null) {
                value = new LinkedHashMap<>();
            }
            value.put(aweme, str2);
            c951703h2.a.postValue(value);
        }
        FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
        if (FeedBottomArticleBarHelper.LIZJ(aweme) && (FeedBottomArticleBarHelper.LJIILIIL() || !FeedBottomArticleBarHelper.LJJIIJZLJL(aweme))) {
            BottomBarContent bottomBarContent = new BottomBarContent();
            bottomBarContent.text = "去头条阅读";
            barInfo.subContent = bottomBarContent;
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

    @Override // X.C19MP
    public final void LJ(Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedBottomArticleBarHelper.LIZ.getClass();
        FeedBottomArticleBarHelper.LJIL(aweme, z, z2);
    }

    @Override // X.C19MP
    public final void LJIJJ(Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedBottomArticleBarHelper.LIZ.getClass();
        FeedBottomArticleBarHelper.LJJIFFI(aweme, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C19M4 c19m4LIZJ = ReadingBarDataHelperKt.LIZJ(barInfo);
        if (c19m4LIZJ != null && c19m4LIZJ.getUseCommonBarInfo()) {
            onBarShow(videoItemParams, bar, barInfo);
            return;
        }
        FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
        Aweme aweme = videoItemParams.getAweme();
        feedBottomArticleBarHelper.getClass();
        if (aweme == null) {
            return;
        }
        FeedBottomArticleBarHelper.LJIJJLI(aweme, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0165  */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onBarClick(com.ss.android.ugc.aweme.feed.model.VideoItemParams r8, final android.view.View r9, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r10) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomArticleBarProvider.onBarClick(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):boolean");
    }
}
