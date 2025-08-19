package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.AbstractC1056360dUF;
import X.AbstractC1080160e6d;
import X.C1056370dUG;
import X.C1056380dUH;
import X.C1056390dUI;
import X.C1080180e6f;
import X.C1080190e6g;
import X.C1080200e6h;
import X.C1080210e6i;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FQBarAvoidAnchorExp;
import com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FQNovelBottomBarProvider implements IBottomBarProvider {
    public static volatile FQNovelBottomBarProvider a;

    public static FQNovelBottomBarProvider LJIIZILJ() {
        if (a == null) {
            synchronized (FQNovelBottomBarProvider.class) {
                if (a == null) {
                    a = new FQNovelBottomBarProvider();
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
        return "fan_qie_novel";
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
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    public static AppCompatActivity LJ(Context context) {
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return LJ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static BottomBarInfo LJIJJ(VideoItemParams videoItemParams) {
        List<BottomBarInfo> list;
        Aweme aweme = videoItemParams.getAweme();
        Object obj = null;
        if (aweme == null || (list = aweme.commonBarInfo) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((BottomBarInfo) next).id, "fan_qie_novel")) {
                obj = next;
                break;
            }
        }
        return (BottomBarInfo) obj;
    }

    public static String LJJIIJ(AbstractC1080160e6d abstractC1080160e6d) {
        if (Intrinsics.areEqual(abstractC1080160e6d, C1080180e6f.LIZ)) {
            return "landing_page";
        }
        if (Intrinsics.areEqual(abstractC1080160e6d, C1080190e6g.LIZ)) {
            return "lead_popup";
        }
        if (Intrinsics.areEqual(abstractC1080160e6d, C1080200e6h.LIZ)) {
            return "novel_app";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        BottomBarInfo bottomBarInfoLJIJJ = LJIJJ(videoItemParams);
        if (bottomBarInfoLJIJJ != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("location", LJJIIJ(LJJII(FQNovelBottomBarHelper.LIZIZ(bottomBarInfoLJIJJ))));
            return map;
        }
        return null;
    }

    public static AbstractC1080160e6d LJJII(DirectlyDiversionInfo directlyDiversionInfo) {
        Boolean boolIsNovelUser;
        if (directlyDiversionInfo == null) {
            return C1080180e6f.LIZ;
        }
        if (Intrinsics.areEqual(directlyDiversionInfo.getCanPopup(), Boolean.TRUE) && (boolIsNovelUser = directlyDiversionInfo.isNovelUser()) != null && (!boolIsNovelUser.booleanValue()) && FQNovelBottomBarHelper.LIZLLL()) {
            AbstractC1056360dUF abstractC1056360dUFLIZJ = FQNovelBottomBarHelper.LIZJ();
            if (Intrinsics.areEqual(abstractC1056360dUFLIZJ, C1056390dUI.LIZ)) {
                return C1080190e6g.LIZ;
            }
            if (Intrinsics.areEqual(abstractC1056360dUFLIZJ, C1056370dUG.LIZ)) {
                return C1080200e6h.LIZ;
            }
            if (Intrinsics.areEqual(abstractC1056360dUFLIZJ, C1056380dUH.LIZ)) {
                return C1080180e6f.LIZ;
            }
            throw new NoWhenBranchMatchedException();
        }
        return C1080180e6f.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        DirectlyDiversionInfo directlyDiversionInfoLIZIZ;
        if (bottomBarInfo != null && (directlyDiversionInfoLIZIZ = FQNovelBottomBarHelper.LIZIZ(bottomBarInfo)) != null) {
            if (directlyDiversionInfoLIZIZ.isNovelUser() != null && (!r0.booleanValue()) && Intrinsics.areEqual(directlyDiversionInfoLIZIZ.getCanPopup(), Boolean.TRUE) && FQNovelBottomBarHelper.LIZLLL() && !Intrinsics.areEqual(FQNovelBottomBarHelper.LIZJ(), C1056380dUH.LIZ)) {
                BottomBarContent bottomBarContent = new BottomBarContent();
                bottomBarContent.text = directlyDiversionInfoLIZIZ.getRightContent();
                return bottomBarContent;
            }
            return C1080210e6i.LJ(bottomBarInfo);
        }
        return C1080210e6i.LJ(bottomBarInfo);
    }

    public final HashMap<String, String> LJIIIZ(VideoItemParams videoItemParams) {
        String str;
        Boolean boolIsNovelUser;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        BottomBarInfo bottomBarInfoLJIJJ = LJIJJ(videoItemParams);
        if (bottomBarInfoLJIJJ != null) {
            DirectlyDiversionInfo directlyDiversionInfoLIZIZ = FQNovelBottomBarHelper.LIZIZ(bottomBarInfoLJIJJ);
            boolean z = false;
            if (directlyDiversionInfoLIZIZ != null && (boolIsNovelUser = directlyDiversionInfoLIZIZ.isNovelUser()) != null && (!boolIsNovelUser.booleanValue()) && Intrinsics.areEqual(directlyDiversionInfoLIZIZ.getCanPopup(), Boolean.TRUE) && FQNovelBottomBarHelper.LIZLLL() && !Intrinsics.areEqual(FQNovelBottomBarHelper.LIZJ(), C1056380dUH.LIZ)) {
                z = true;
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("enter_to", LJJIIJ(LJJII(FQNovelBottomBarHelper.LIZIZ(bottomBarInfoLJIJJ))));
            if (z) {
                str = "radical_daoliu";
            } else {
                str = "general_daoliu";
            }
            map.put("daoliang_route_type", str);
            return map;
        }
        return null;
    }

    public final HashMap<String, String> LJJIII(VideoItemParams videoItemParams) {
        String str;
        Boolean boolIsNovelUser;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        BottomBarInfo bottomBarInfoLJIJJ = LJIJJ(videoItemParams);
        if (bottomBarInfoLJIJJ != null) {
            DirectlyDiversionInfo directlyDiversionInfoLIZIZ = FQNovelBottomBarHelper.LIZIZ(bottomBarInfoLJIJJ);
            boolean z = false;
            if (directlyDiversionInfoLIZIZ != null && (boolIsNovelUser = directlyDiversionInfoLIZIZ.isNovelUser()) != null && (!boolIsNovelUser.booleanValue()) && Intrinsics.areEqual(directlyDiversionInfoLIZIZ.getCanPopup(), Boolean.TRUE) && FQNovelBottomBarHelper.LIZLLL() && !Intrinsics.areEqual(FQNovelBottomBarHelper.LIZJ(), C1056380dUH.LIZ)) {
                z = true;
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("enter_to", LJJIIJ(LJJII(FQNovelBottomBarHelper.LIZIZ(bottomBarInfoLJIJJ))));
            if (z) {
                str = "radical_daoliu";
            } else {
                str = "general_daoliu";
            }
            map.put("daoliang_route_type", str);
            return map;
        }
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
        return LJJIII(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIIIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        String eventType;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual(eventType, "trending_page")) {
            if (((Boolean) FQBarAvoidAnchorExp.LIZ.getValue()).booleanValue() && videoItemParams.getAweme() != null && videoItemParams.getAweme().getAnchorInfo() != null) {
                AnchorInfo anchorInfo = videoItemParams.getAweme().getAnchorInfo();
                Intrinsics.checkNotNull(anchorInfo);
                Integer type = anchorInfo.getType();
                if (type == null || type.intValue() != 13043) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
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
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Boolean boolIsNovelUser;
        DirectlyDiversionPopupInfo popupInfo;
        String headerUrl;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJII(videoItemParams, bar, barInfo);
        DirectlyDiversionInfo directlyDiversionInfoLIZIZ = FQNovelBottomBarHelper.LIZIZ(barInfo);
        if (directlyDiversionInfoLIZIZ != null && (boolIsNovelUser = directlyDiversionInfoLIZIZ.isNovelUser()) != null && (!boolIsNovelUser.booleanValue()) && Intrinsics.areEqual(directlyDiversionInfoLIZIZ.getCanPopup(), Boolean.TRUE) && FQNovelBottomBarHelper.LIZLLL() && !Intrinsics.areEqual(FQNovelBottomBarHelper.LIZJ(), C1056380dUH.LIZ) && (popupInfo = directlyDiversionInfoLIZIZ.getPopupInfo()) != null && (headerUrl = popupInfo.getHeaderUrl()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(headerUrl);
            lightenImageRequestBuilderLoad.callerId("novel_bottom_bar_dialog_header");
            lightenImageRequestBuilderLoad.loadBitmap();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) throws Resources.NotFoundException {
        String aid;
        String authorUid;
        String str;
        String appScheme;
        String str2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("biz_type", "novel");
        Aweme aweme = videoItemParams.getAweme();
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = videoItemParams.getAweme();
        String zlink = null;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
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
        eventMapBuilderNewBuilder.appendParam("is_novel", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_related_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FQNovelBottomBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FQNovelBottomBarProvider", "mobClick", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/BottomBarInfo;)V", "0");
        DirectlyDiversionInfo directlyDiversionInfoLIZIZ = FQNovelBottomBarHelper.LIZIZ(barInfo);
        AbstractC1080160e6d abstractC1080160e6dLJJII = LJJII(directlyDiversionInfoLIZIZ);
        if (!Intrinsics.areEqual(abstractC1080160e6dLJJII, C1080180e6f.LIZ)) {
            if (Intrinsics.areEqual(abstractC1080160e6dLJJII, C1080190e6g.LIZ)) {
                FQNovelBottomBarHelper.LJII(LJ(bar.getContext()), videoItemParams, barInfo);
                return true;
            }
            if (Intrinsics.areEqual(abstractC1080160e6dLJJII, C1080200e6h.LIZ)) {
                if (directlyDiversionInfoLIZIZ != null) {
                    zlink = directlyDiversionInfoLIZIZ.getZlink();
                }
                FQNovelBottomBarHelper.LJFF(zlink);
                AppCompatActivity appCompatActivityLJ = LJ(bar.getContext());
                if (directlyDiversionInfoLIZIZ != null && (appScheme = directlyDiversionInfoLIZIZ.getAppScheme()) != null) {
                    OpenAppUtils.tryOpenByUrl(appCompatActivityLJ, appScheme);
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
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
        eventMapBuilderNewBuilder.appendParam("biz_type", "novel");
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
        eventMapBuilderNewBuilder.appendParam("is_novel", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_related_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FQNovelBottomBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FQNovelBottomBarProvider", "mobShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/BottomBarInfo;)V", "0");
    }
}
