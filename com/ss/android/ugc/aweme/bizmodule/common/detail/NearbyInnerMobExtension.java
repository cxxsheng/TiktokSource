package com.ss.android.ugc.aweme.bizmodule.common.detail;

import X.C03B7;
import X.C979750bUg;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedParam;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerMobExtension;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerMobExtension extends DetailFeedMobExtension<NearbyInnerFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0byI
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", this.a.getFeedParam().getEnterFrom());
                linkedHashMap.put("duration", String.valueOf(j));
                Integer source = ((NearbyInnerFeedParam) this.a.getFeedParam()).getSource();
                int value = NearbyInnerPageUtils.NearbyInnerRequestSource.NEARBY.getValue();
                if (source != null && source.intValue() == value) {
                    linkedHashMap.put("feed_type", "inner_feed");
                }
                Aweme awemeAl1 = C2002107m4.al1(this.a.getActivity());
                NearbyInnerMobExtension nearbyInnerMobExtension = this.a;
                String enterFrom = nearbyInnerMobExtension.getFeedParam().getEnterFrom();
                Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
                linkedHashMap.putAll(nearbyInnerMobExtension.getCommonParams(enterFrom, awemeAl1));
                C1002310c54.LIZJ("stay_time", linkedHashMap);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final void mobInnerVideoParams(C03B7 c03b7, Aweme aweme) {
        String enterFrom = getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        for (Map.Entry<String, String> entry : getCommonParams(enterFrom, aweme).entrySet()) {
            c03b7.LIZJ(entry.getValue(), entry.getKey(), false, "default");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> getCommonParams(String str, Aweme aweme) {
        String str2;
        Map<String, String> mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(aweme, MobUtil.LJ(aweme), null, null, true);
        mapLIZIZ.put("show_order", String.valueOf(getFeedContext().feedDataContext().getCurrentPosition() + 1));
        mapLIZIZ.put("nearby_inner_index", String.valueOf(getFeedContext().feedDataContext().getCurrentPosition()));
        boolean zLJI = NearbyInnerCacheManager.a.LJI(aweme);
        String str3 = ProfileManager.VERSION;
        if (!zLJI) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        mapLIZIZ.put("nearby_inner_cache_type", str2);
        mapLIZIZ.put("nearby_inner_source", String.valueOf(((NearbyInnerFeedParam) getFeedParam()).getSource()));
        if (C979750bUg.LJII(str)) {
            if (!Intrinsics.areEqual(aweme, NearbyInnerPageUtils.LIZ)) {
                str3 = "0";
            }
            mapLIZIZ.put("first_inner_item", str3);
        } else {
            if (aweme != null) {
                if (aweme.isSourcFromNearbyInner) {
                    mapLIZIZ.put("life_ec_inner_feed_type", ProfileManager.VERSION);
                } else {
                    mapLIZIZ.put("life_ec_inner_feed_type", "0");
                }
                if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(aweme.grouponOutRecommendInfo)) {
                    mapLIZIZ.put("initial_recommend_info", aweme.grouponOutRecommendInfo);
                }
            }
            mapLIZIZ.remove("life_homepage_fresh_type");
            mapLIZIZ.remove("life_fresh_action_type");
        }
        if (MobUtil.LJ(aweme) == NearbyPageType.TAB_NEARBY) {
            mapLIZIZ.put("is_dual_auto", "0");
        }
        return mapLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        mobInnerVideoParams(trackParams, aweme);
    }
}
