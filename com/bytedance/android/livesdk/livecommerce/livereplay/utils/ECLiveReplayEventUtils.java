package com.bytedance.android.livesdk.livecommerce.livereplay.utils;

import X.C0OEQ;
import X.C0OG1;
import X.C0OH4;
import X.C0OH5;
import X.C0OHA;
import X.C2400341Ir7;
import X.C620830OGo;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import dagger.internal.Preconditions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS0S4400000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLiveReplayEventUtils {
    public final ECEventHistoryMap LIZ;
    public C0OG1 LIZIZ;

    public ECLiveReplayEventUtils(ECEventHistoryMap eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        this.LIZ = eventMap;
        C2400341Ir7.LIZ().LIZ().LIZ.LJI.getClass();
        C0OH4 c0oh4 = C0OH5.LIZJ;
        Preconditions.checkNotNullFromProvides(c0oh4);
        this.LIZIZ = c0oh4;
    }

    public static void LIZ(Object obj, String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            map.put(key, obj.toString());
        }
    }

    public final void LJFF(String name, String str, String str2, Map params) {
        C0OHA c0ohaLIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        C0OG1 c0og1 = this.LIZIZ;
        if (c0og1 != null && (c0ohaLIZ = c0og1.LIZ(name)) != null) {
            c0ohaLIZ.LJ(params);
            c0ohaLIZ.LJIIIIZZ(str, str2);
        }
    }

    public final void LIZIZ(ILiveRoomInfo roomInfo, String liveReplayId, JSONObject ecomLiveParams, Map<String, String> map, String str) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(liveReplayId, "liveReplayId");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LIZ("TEMAI", "EVENT_ORIGIN_FEATURE", linkedHashMap);
        if (map != null) {
            str2 = map.get("enter_from_merge");
        } else {
            str2 = null;
        }
        LIZ(str2, "enter_from_merge", linkedHashMap);
        if (map != null) {
            str3 = map.get("enter_method");
        } else {
            str3 = null;
        }
        LIZ(str3, "enter_method", linkedHashMap);
        if (map != null) {
            str4 = map.get("action_type");
        } else {
            str4 = null;
        }
        LIZ(str4, "action_type", linkedHashMap);
        LIZ(roomInfo.broadcastId(), "anchor_id", linkedHashMap);
        LIZ(roomInfo.roomId(), "room_id", linkedHashMap);
        LIZ(liveReplayId, "episode_id", linkedHashMap);
        LIZ(str, "replay_page_name", linkedHashMap);
        LJFF("livesdk_ec_live_replay_fold", null, null, linkedHashMap);
    }

    public final void LJ(ILiveRoomInfo roomInfo, String liveReplayId, JSONObject ecomLiveParams, Map<String, String> map, String str) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(liveReplayId, "liveReplayId");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LIZ("TEMAI", "EVENT_ORIGIN_FEATURE", linkedHashMap);
        if (map != null) {
            str2 = map.get("enter_from_merge");
        } else {
            str2 = null;
        }
        LIZ(str2, "enter_from_merge", linkedHashMap);
        if (map != null) {
            str3 = map.get("enter_method");
        } else {
            str3 = null;
        }
        LIZ(str3, "enter_method", linkedHashMap);
        if (map != null) {
            str4 = map.get("action_type");
        } else {
            str4 = null;
        }
        LIZ(str4, "action_type", linkedHashMap);
        LIZ(roomInfo.broadcastId(), "anchor_id", linkedHashMap);
        LIZ(roomInfo.roomId(), "room_id", linkedHashMap);
        LIZ(liveReplayId, "episode_id", linkedHashMap);
        LIZ(str, "replay_page_name", linkedHashMap);
        LJFF("livesdk_ec_live_replay_unfold", null, null, linkedHashMap);
    }

    public final void LIZLLL(ILiveRoomInfo roomInfo, C620830OGo model, String liveReplayId, JSONObject ecomLiveParams, Map<String, String> map, String str, String str2, String str3) {
        String promotionId;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(liveReplayId, "liveReplayId");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        ECEventHistoryMap eCEventHistoryMap = this.LIZ;
        ECUIPromotion eCUIPromotion = model.a;
        if (eCUIPromotion == null || (promotionId = eCUIPromotion.getPromotionId()) == null) {
            promotionId = "";
        }
        eCEventHistoryMap.doActionIfNotContains("livesdk_ec_live_replay_small_card_show", promotionId, new ALambdaS0S4400000_14((Map) map, (Map<String, String>) this, (ECLiveReplayEventUtils) roomInfo, (ILiveRoomInfo) model, (C620830OGo) liveReplayId, str, str2, str3, (String) 0));
    }

    public final void LIZJ(ILiveRoomInfo roomInfo, C620830OGo model, String liveReplayId, JSONObject ecomLiveParams, Map<String, String> map, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String productId;
        Integer numValueOf;
        String promotionId;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(liveReplayId, "liveReplayId");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LIZ("TEMAI", "EVENT_ORIGIN_FEATURE", linkedHashMap);
        String fragmentId = null;
        if (map != null) {
            str4 = map.get("enter_from_merge");
        } else {
            str4 = null;
        }
        LIZ(str4, "enter_from_merge", linkedHashMap);
        if (map != null) {
            str5 = map.get("enter_method");
        } else {
            str5 = null;
        }
        LIZ(str5, "enter_method", linkedHashMap);
        if (map != null) {
            str6 = map.get("action_type");
        } else {
            str6 = null;
        }
        LIZ(str6, "action_type", linkedHashMap);
        LIZ(roomInfo.broadcastId(), "anchor_id", linkedHashMap);
        LIZ(roomInfo.roomId(), "room_id", linkedHashMap);
        ECUIPromotion eCUIPromotion = model.a;
        if (eCUIPromotion != null) {
            productId = eCUIPromotion.getProductId();
        } else {
            productId = null;
        }
        LIZ(productId, "product_id", linkedHashMap);
        LIZ(liveReplayId, "episode_id", linkedHashMap);
        ECUIPromotion eCUIPromotion2 = model.a;
        if (eCUIPromotion2 != null) {
            numValueOf = Integer.valueOf(eCUIPromotion2.getIronIndex());
        } else {
            numValueOf = null;
        }
        LIZ(numValueOf, "list_num", linkedHashMap);
        LIZ(Integer.valueOf(model.f ? 1 : 0), "is_from_explain", linkedHashMap);
        LIZ(str, "replay_page_name", linkedHashMap);
        if (C0OEQ.LIZIZ(str)) {
            ECUIPromotion eCUIPromotion3 = model.a;
            if (eCUIPromotion3 != null) {
                promotionId = eCUIPromotion3.getPromotionId();
            } else {
                promotionId = null;
            }
            LIZ(promotionId, "promotion_id", linkedHashMap);
            ExplainPlaybackVideoInfo explainPlaybackVideoInfo = model.h;
            if (explainPlaybackVideoInfo != null) {
                fragmentId = explainPlaybackVideoInfo.getFragmentId();
            }
            LIZ(fragmentId, "fragment_id", linkedHashMap);
        }
        LJFF("livesdk_ec_live_replay_small_card_click", str2, str3, linkedHashMap);
    }
}
