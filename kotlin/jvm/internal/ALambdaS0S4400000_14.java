package kotlin.jvm.internal;

import X.C0OEQ;
import X.C620830OGo;
import android.content.Context;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.livereplay.utils.ECLiveReplayEventUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS0S4400000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4400000_14 aLambdaS0S4400000_14) {
        Object obj;
        Object obj2;
        Object obj3;
        String productId;
        Integer numValueOf;
        String promotionId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) aLambdaS0S4400000_14.l5;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ((ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7).getClass();
        ECLiveReplayEventUtils.LIZ("TEMAI", "EVENT_ORIGIN_FEATURE", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        Map map2 = (Map) aLambdaS0S4400000_14.l5;
        String fragmentId = null;
        if (map2 != null) {
            obj = map2.get("enter_from_merge");
        } else {
            obj = null;
        }
        eCLiveReplayEventUtils.getClass();
        ECLiveReplayEventUtils.LIZ(obj, "enter_from_merge", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils2 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        Map map3 = (Map) aLambdaS0S4400000_14.l5;
        if (map3 != null) {
            obj2 = map3.get("enter_method");
        } else {
            obj2 = null;
        }
        eCLiveReplayEventUtils2.getClass();
        ECLiveReplayEventUtils.LIZ(obj2, "enter_method", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils3 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        Map map4 = (Map) aLambdaS0S4400000_14.l5;
        if (map4 != null) {
            obj3 = map4.get("action_type");
        } else {
            obj3 = null;
        }
        eCLiveReplayEventUtils3.getClass();
        ECLiveReplayEventUtils.LIZ(obj3, "action_type", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils4 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        String strBroadcastId = ((ILiveRoomInfo) aLambdaS0S4400000_14.l6).broadcastId();
        eCLiveReplayEventUtils4.getClass();
        ECLiveReplayEventUtils.LIZ(strBroadcastId, "anchor_id", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils5 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        String strRoomId = ((ILiveRoomInfo) aLambdaS0S4400000_14.l6).roomId();
        eCLiveReplayEventUtils5.getClass();
        ECLiveReplayEventUtils.LIZ(strRoomId, "room_id", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils6 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        ECUIPromotion eCUIPromotion = ((C620830OGo) aLambdaS0S4400000_14.l4).a;
        if (eCUIPromotion != null) {
            productId = eCUIPromotion.getProductId();
        } else {
            productId = null;
        }
        eCLiveReplayEventUtils6.getClass();
        ECLiveReplayEventUtils.LIZ(productId, "product_id", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils7 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        String str = aLambdaS0S4400000_14.s3;
        eCLiveReplayEventUtils7.getClass();
        ECLiveReplayEventUtils.LIZ(str, "episode_id", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils8 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        ECUIPromotion eCUIPromotion2 = ((C620830OGo) aLambdaS0S4400000_14.l4).a;
        if (eCUIPromotion2 != null) {
            numValueOf = Integer.valueOf(eCUIPromotion2.getIronIndex());
        } else {
            numValueOf = null;
        }
        eCLiveReplayEventUtils8.getClass();
        ECLiveReplayEventUtils.LIZ(numValueOf, "list_num", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils9 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        Integer numValueOf2 = Integer.valueOf(((C620830OGo) aLambdaS0S4400000_14.l4).f ? 1 : 0);
        eCLiveReplayEventUtils9.getClass();
        ECLiveReplayEventUtils.LIZ(numValueOf2, "is_from_explain", linkedHashMap);
        ECLiveReplayEventUtils eCLiveReplayEventUtils10 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
        String str2 = aLambdaS0S4400000_14.s2;
        eCLiveReplayEventUtils10.getClass();
        ECLiveReplayEventUtils.LIZ(str2, "replay_page_name", linkedHashMap);
        if (C0OEQ.LIZIZ(aLambdaS0S4400000_14.s2)) {
            ECLiveReplayEventUtils eCLiveReplayEventUtils11 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
            ECUIPromotion eCUIPromotion3 = ((C620830OGo) aLambdaS0S4400000_14.l4).a;
            if (eCUIPromotion3 != null) {
                promotionId = eCUIPromotion3.getPromotionId();
            } else {
                promotionId = null;
            }
            eCLiveReplayEventUtils11.getClass();
            ECLiveReplayEventUtils.LIZ(promotionId, "promotion_id", linkedHashMap);
            ECLiveReplayEventUtils eCLiveReplayEventUtils12 = (ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7;
            ExplainPlaybackVideoInfo explainPlaybackVideoInfo = ((C620830OGo) aLambdaS0S4400000_14.l4).h;
            if (explainPlaybackVideoInfo != null) {
                fragmentId = explainPlaybackVideoInfo.getFragmentId();
            }
            eCLiveReplayEventUtils12.getClass();
            ECLiveReplayEventUtils.LIZ(fragmentId, "fragment_id", linkedHashMap);
        }
        ((ECLiveReplayEventUtils) aLambdaS0S4400000_14.l7).LJFF("livesdk_ec_live_replay_small_card_show", aLambdaS0S4400000_14.s0, aLambdaS0S4400000_14.s1, linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S4400000_14 r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S4400000_14.invoke$1(kotlin.jvm.internal.ALambdaS0S4400000_14):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S4400000_14(String str, String str2, String str3, List<String> list, String str4, Map<String, String> map, String str5, List<Integer> list2, Context context) {
        super(0);
        this.$t = context;
        this.s1 = str;
        this.s2 = str2;
        this.l4 = str3;
        this.s3 = list;
        this.l7 = str4;
        this.s0 = map;
        this.l6 = str5;
        this.l5 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S4400000_14(Map map, Map<String, String> map2, ECLiveReplayEventUtils eCLiveReplayEventUtils, ILiveRoomInfo iLiveRoomInfo, C620830OGo c620830OGo, String str, String str2, String str3, String str4) {
        super(0);
        this.$t = str4;
        this.l5 = map;
        this.l7 = map2;
        this.l6 = eCLiveReplayEventUtils;
        this.l4 = iLiveRoomInfo;
        this.s3 = c620830OGo;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }
}
