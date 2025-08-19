package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1080210e6i;
import X.C19270310Kk;
import X.InterfaceC821610W4u;
import android.app.Activity;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FeedBottomCoverDiagnoseBarProvider implements IBottomBarProvider {
    public static volatile FeedBottomCoverDiagnoseBarProvider a;

    public static FeedBottomCoverDiagnoseBarProvider LJIIIZ() {
        if (a == null) {
            synchronized (FeedBottomCoverDiagnoseBarProvider.class) {
                if (a == null) {
                    a = new FeedBottomCoverDiagnoseBarProvider();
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
    public final boolean LJIIIIZZ() {
        return C1080210e6i.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return BottomBarName.COVER_DIAGNOSE_BAD.getNameValue();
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

    public final HashMap<String, String> LJIJJ(VideoItemParams videoItemParams) {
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
        LJIJJ(videoItemParams);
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
        if (interfaceC821610W4uLJIILL.LIZJ(videoItemParams.getAweme(), "cover_evaluate_bar_close", eventType)) {
            return false;
        }
        IDiagnoseService iDiagnoseService = (IDiagnoseService) ServiceManagerExt.getOrNull(IDiagnoseService.class);
        if (iDiagnoseService != null) {
            List<String> itemIds = iDiagnoseService.getItemIds();
            String aid = videoItemParams.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
            if (itemIds.contains(aid)) {
                return false;
            }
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
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        LJIIZILJ(barInfo, videoItemParams, "cover_detect_bar_show");
    }

    public static void LJIIZILJ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, String str) {
        long jLongValue;
        int iIntValue;
        String str2;
        String str3;
        UrlModel cover;
        Integer width;
        UrlModel cover2;
        Integer height;
        Long longOrNull;
        String aid = videoItemParams.getAweme().getAid();
        if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Video video = videoItemParams.getAweme().getVideo();
        int iIntValue2 = 0;
        if (video != null && (cover2 = video.getCover()) != null && (height = cover2.getHeight()) != null) {
            iIntValue = height.intValue();
        } else {
            iIntValue = 0;
        }
        Video video2 = videoItemParams.getAweme().getVideo();
        if (video2 != null && (cover = video2.getCover()) != null && (width = cover.getWidth()) != null) {
            iIntValue2 = width.intValue();
        }
        if (iIntValue2 <= iIntValue) {
            str2 = "portrait";
        } else {
            str2 = "landscape";
        }
        try {
            if (JSONObjectProtectorUtils.getInt(new JSONObject(bottomBarInfo.extra), "evaluate_type") == 1) {
                str3 = "low";
            } else {
                str3 = "average";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.fee262", "m", "java/lang/Exception", ProfileManager.VERSION);
            str3 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_id", jLongValue);
        eventMapBuilderNewBuilder.appendParam("cover_shape", str2);
        eventMapBuilderNewBuilder.appendParam("detect_result", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomCoverDiagnoseBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomCoverDiagnoseBarProvider", "mob", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/android/ugc/aweme/feed/model/BottomBarInfo;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        long jLongValue;
        String str;
        List<VideoTagStruct> list;
        VideoTagStruct videoTagStruct;
        VideoTagStruct videoTagStruct2;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        LJIIZILJ(barInfo, videoItemParams, "cover_detect_bar_click");
        IDiagnoseService iDiagnoseService = (IDiagnoseService) ServiceManagerExt.getOrNull(IDiagnoseService.class);
        if (iDiagnoseService != null) {
            Activity activityP = videoItemParams.mFeedContext.getActivityP();
            if (activityP != null) {
                String aid = videoItemParams.getAweme().getAid();
                long j = 0;
                if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                List<VideoTagStruct> list2 = videoItemParams.getAweme().videoTag;
                if (list2 != null && (videoTagStruct2 = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                    j = videoTagStruct2.tagId;
                }
                Aweme aweme = videoItemParams.getAweme();
                if (aweme == null || (list = aweme.videoTag) == null || (videoTagStruct = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (str = videoTagStruct.tagName) == null) {
                    str = "";
                }
                Aweme aweme2 = videoItemParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                iDiagnoseService.showDiagnosePanel(activityP, aweme2, jLongValue, true, "personal_homepage", j, str, new ALambdaS549S0200000_24(activityP, bar, 61));
                return true;
            }
            return true;
        }
        C1080210e6i.LJIIIIZZ(videoItemParams, bar, barInfo);
        return false;
    }
}
