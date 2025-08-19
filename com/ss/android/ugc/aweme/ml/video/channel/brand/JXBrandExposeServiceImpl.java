package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.C1007470cDO;
import X.C1025120cfr;
import X.C2253641D2p;
import X.C2266471Dgg;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.JXBrandExposeFeatureExp;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public final class JXBrandExposeServiceImpl implements JXBrandExposeService {
    public static volatile JXBrandExposeServiceImpl LIZ;

    public static JXBrandExposeServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (JXBrandExposeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new JXBrandExposeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService
    public final boolean isEnable() {
        Lazy lazy = JXBrandExposeFeatureExp.LIZ;
        return ((Boolean) JXBrandExposeFeatureExp.LIZ.getValue()).booleanValue();
    }

    public static JXBrandExposeService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(JXBrandExposeService.class, false);
        if (serviceFromMap != null) {
            return (JXBrandExposeService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService
    public final FeedBrandExposeVM LIZJ(C1025120cfr feedItemFragment) {
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        if (feedItemFragment.getActivity() != null) {
            return (FeedBrandExposeVM) ViewModelProviders.of(feedItemFragment).get(Reflection.getOrCreateKotlinClass(FeedBrandExposeVM.class));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService
    public final void LIZ(Aweme aweme, View view, String enterFrom, C1025120cfr feedItemFragment, Fragment fragment) {
        int iLJJJLZIJ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (isEnable() && aweme != null && view != null && (iLJJJLZIJ = C2253641D2p.LIZIZ.LJJJLZIJ(aweme)) > 0) {
            LabelCandidate feedLabelCandidate = aweme.getFeedLabelCandidate();
            if (iLJJJLZIJ == 1) {
                str2 = "douyin_select";
            } else {
                String str3 = null;
                if (feedLabelCandidate != null) {
                    str = feedLabelCandidate.businessId;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual("daily_recommend", str)) {
                    str2 = "daily_select";
                } else {
                    if (feedLabelCandidate != null) {
                        str3 = feedLabelCandidate.businessId;
                    }
                    if (!Intrinsics.areEqual("weekly_recommend", str3)) {
                        return;
                    } else {
                        str2 = "weekly_select";
                    }
                }
            }
            if (str2 != null) {
                C2266471Dgg c2266471Dgg = new C2266471Dgg(enterFrom, str2, "friend_recommend", aweme, feedItemFragment, fragment);
                FeedBrandExposeVM feedBrandExposeVMLIZJ = LIZJ(feedItemFragment);
                if (feedBrandExposeVMLIZJ != null) {
                    feedBrandExposeVMLIZJ.cl1(view, c2266471Dgg);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService
    public final void LIZLLL(String brandType, String showType, String sceneType, String enterFrom, String str, C1007470cDO c1007470cDO) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(brandType, "brandType");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("brand_type", brandType), TuplesKt.to("show_type", showType), TuplesKt.to("scene_type", sceneType), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("item_id", str));
        if (c1007470cDO != null && (map = c1007470cDO.LIZ) != null) {
            mapHashMapOf.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyin_select_brand_show", mapHashMapOf, "com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl", "com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl", "onBrandExpose", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/commercialize/event/EventMapBuilder;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService
    public final void LIZIZ(long j, String brandType, String showType, String sceneType, String enterFrom, String str, C1007470cDO c1007470cDO) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(brandType, "brandType");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("brand_type", brandType), TuplesKt.to("show_type", showType), TuplesKt.to("scene_type", sceneType), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("duration", String.valueOf(j)), TuplesKt.to("item_id", str));
        if (c1007470cDO != null && (map = c1007470cDO.LIZ) != null) {
            mapHashMapOf.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyin_select_brand_show_time", mapHashMapOf, "com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl", "com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl", "mobBrandExposeTime", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/commercialize/event/EventMapBuilder;)V", "0");
    }
}
