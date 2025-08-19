package com.ss.android.ugc.aweme.feed.recommend.panel;

import X.C08CD;
import X.C411410Fxw;
import X.InterfaceC1092890eRA;
import Y.AConsumerS111S0100000_24;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.recommend.api.RecommendToFriendsApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class RecommendToFriendsHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(long j) {
        if (j == 0) {
            return C08CD.LIZ().getBoolean("key_is_first_recommend_video", true);
        }
        if (j != 1) {
            return true;
        }
        return C08CD.LIZ().getBoolean("key_is_first_recommend_live", true);
    }

    public static void LJII(long j) {
        if (j == 0) {
            C08CD.LIZ().storeBoolean("key_is_first_recommend_video", false);
        } else {
            if (j != 1) {
                return;
            }
            C08CD.LIZ().storeBoolean("key_is_first_recommend_live", false);
        }
    }

    public static boolean LIZLLL(long j, long j2) {
        if (j2 == 0) {
            return C08CD.LIZIZ(j, "key_recommend_to_friends_video_id");
        }
        if (j2 == 1) {
            return C08CD.LIZIZ(j, "key_recommend_to_friends_room_id");
        }
        return false;
    }

    public static Disposable LIZIZ(long j, long j2, InterfaceC1092890eRA interfaceC1092890eRA) {
        long j3;
        RecommendToFriendsApi.LIZ.getClass();
        RecommendToFriendsApi recommendToFriendsApiLIZ = C411410Fxw.LIZ();
        if (LIZLLL(j, j2)) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        return recommendToFriendsApiLIZ.getRecommendStatus(j2, 0L, j, j3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1092890eRA, 479), 40), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1092890eRA, 480), 40));
    }

    public static Disposable LIZ(long j, long j2, boolean z, InterfaceC1092890eRA interfaceC1092890eRA) {
        long j3;
        RecommendToFriendsApi.LIZ.getClass();
        RecommendToFriendsApi recommendToFriendsApiLIZ = C411410Fxw.LIZ();
        if (z) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        return recommendToFriendsApiLIZ.cancelRecommend(j2, 0L, j, j3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1092890eRA, 477), 40), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1092890eRA, 478), 40));
    }

    public static Disposable LJI(long j, long j2, boolean z, InterfaceC1092890eRA interfaceC1092890eRA) {
        long j3;
        RecommendToFriendsApi.LIZ.getClass();
        RecommendToFriendsApi recommendToFriendsApiLIZ = C411410Fxw.LIZ();
        if (z) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        return recommendToFriendsApiLIZ.recommend(j2, 0L, j, j3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1092890eRA, 481), 40), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1092890eRA, 482), 40));
    }

    public static void LJ(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        eventMapBuilderNewBuilder.appendParam("room_id", str3);
        eventMapBuilderNewBuilder.appendParam("request_id", str4);
        eventMapBuilderNewBuilder.appendParam("is_fans", str5);
        eventMapBuilderNewBuilder.appendParam("share_platform", "long_press");
        eventMapBuilderNewBuilder.appendParam("action_type", str6);
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_follower_share", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "logRecommend", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_live", ProfileManager.VERSION);
        linkedHashMap.put("enter_method", "live_outer_long_press");
        linkedHashMap.put("action_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_video_toast", linkedHashMap, "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "logRecommend", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LJFF(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        eventMapBuilderNewBuilder.appendParam("room_id", str3);
        eventMapBuilderNewBuilder.appendParam("request_id", str4);
        eventMapBuilderNewBuilder.appendParam("is_fans", str5);
        eventMapBuilderNewBuilder.appendParam("status", str6);
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_follower_share_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "logRecommendShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_live", ProfileManager.VERSION);
        linkedHashMap.put("enter_method", "live_outer_long_press");
        linkedHashMap.put("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_video_toast", linkedHashMap, "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper", "logRecommendShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
