package com.bytedance.locallife.live.tracker;

import X.C1015800cQp;
import X.C1511300pK1;
import X.C2340481Gcl;
import X.C2341301Ge5;
import X.C2343111Gh0;
import X.C2343141Gh3;
import X.C2343161Gh5;
import X.InterfaceC2341191Gdu;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeCardTracker {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public LiveLocalLifeCardTracker(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public static void LIZ(String imTrackerExtra, Map map) {
        Intrinsics.checkNotNullParameter(imTrackerExtra, "imTrackerExtra");
        Intrinsics.checkNotNullParameter(map, "map");
        if (imTrackerExtra.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(imTrackerExtra);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "imTrackerParams.keys()");
            while (itKeys.hasNext()) {
                String imKey = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(imKey, "imKey");
                String strOptString = jSONObject.optString(imKey);
                if (strOptString == null) {
                    strOptString = "";
                }
                map.put(imKey, strOptString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.tra8.liv573", "aimpar", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    public final void LJII(FragmentActivity fragmentActivity, C2343141Gh3 c2343141Gh3) throws JSONException {
        String string;
        String string2;
        Pair[] pairArr = new Pair[2];
        String str = "";
        if (c2343141Gh3 == null || (string = Integer.valueOf(c2343141Gh3.LJJIIJZLJL()).toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("product_type", string);
        if (c2343141Gh3 != null && (string2 = Integer.valueOf(c2343141Gh3.LJJIIJ()).toString()) != null) {
            str = string2;
        }
        pairArr[1] = TuplesKt.to("product_bizline", str);
        LIZJ(this, "live_life_card_exclusive_show", fragmentActivity, c2343141Gh3, null, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, 96);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r5, com.bytedance.locallife.live.model.CardAtmosphere r6) {
        /*
            r4 = this;
            java.lang.String r0 = r4.LIZ
            com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo r2 = X.C2340481Gcl.LIZLLL(r0)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r1 = "room_id"
            java.lang.String r0 = r2.getRoomId()
            r3.put(r1, r0)
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r2.getAnchorId()
            r3.put(r1, r0)
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = r2.getEnterFromMerge()
            r3.put(r1, r0)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = r2.getEnterMethod()
            r3.put(r1, r0)
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            java.lang.String r0 = r2.getClickMethod()
            boolean r0 = r1.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L44
            java.lang.String r1 = "click_method"
            java.lang.String r0 = r2.getClickMethod()
            r3.put(r1, r0)
        L44:
            java.lang.String r1 = "action_type"
            java.lang.String r0 = r2.getActionType()
            r3.put(r1, r0)
            java.lang.String r1 = "video_id"
            java.lang.String r0 = r2.getVideoId()
            r3.put(r1, r0)
            java.lang.String r1 = "request_id"
            java.lang.String r0 = r2.getRequestId()
            r3.put(r1, r0)
            java.lang.String r1 = "is_other_channel"
            java.lang.String r0 = r2.isOtherChannel()
            r3.put(r1, r0)
            java.lang.String r1 = "log_extra"
            java.lang.String r0 = r2.getLogExtra()
            r3.put(r1, r0)
            java.lang.String r1 = "cid"
            java.lang.String r0 = r2.getCid()
            r3.put(r1, r0)
            java.lang.String r1 = "show_position"
            java.lang.String r0 = "live_card"
            r3.put(r1, r0)
            java.lang.Integer r2 = r6.getAtmosphereType()
            if (r2 == 0) goto Lad
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L99
            java.lang.String r1 = "stock"
        L90:
            java.lang.String r0 = "promotion_info"
            r3.put(r0, r1)
            X.C1015280cPz.LIZJ(r5, r3)
            return
        L99:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto La3
            java.lang.String r1 = "hot_sale"
            goto L90
        La3:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto Lad
            java.lang.String r1 = "sale_rank"
            goto L90
        Lad:
            java.lang.String r1 = ""
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker.LIZIZ(java.lang.String, com.bytedance.locallife.live.model.CardAtmosphere):void");
    }

    public final void LJFF(FragmentActivity fragmentActivity, C2343141Gh3 c2343141Gh3, boolean z) throws JSONException {
        String string;
        String str;
        String string2;
        Pair[] pairArr = new Pair[2];
        String str2 = "";
        if (c2343141Gh3 == null || (string = Integer.valueOf(c2343141Gh3.LJJIIJZLJL()).toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("product_type", string);
        if (c2343141Gh3 != null && (string2 = Integer.valueOf(c2343141Gh3.LJJIIJ()).toString()) != null) {
            str2 = string2;
        }
        pairArr[1] = TuplesKt.to("product_bizline", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!z) {
            str = "seckill";
        } else {
            str = "seckill_time_not_over";
        }
        mapMutableMapOf.put("seckill_status", str);
        LIZJ(this, "live_life_seckill_card_show", fragmentActivity, c2343141Gh3, null, mapMutableMapOf, null, null, 96);
    }

    public final void LJI(FragmentActivity fragmentActivity, C2343141Gh3 c2343141Gh3, String eventName) throws JSONException {
        String string;
        String string2;
        Long lLJJ;
        String string3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Pair[] pairArr = new Pair[4];
        String str = "";
        if (c2343141Gh3 == null || (string = Integer.valueOf(c2343141Gh3.LJJIIJZLJL()).toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("product_type", string);
        if (c2343141Gh3 == null || (string2 = Integer.valueOf(c2343141Gh3.LJJIIJ()).toString()) == null) {
            string2 = "";
        }
        pairArr[1] = TuplesKt.to("product_bizline", string2);
        pairArr[2] = TuplesKt.to("entrance_type", "live_life_card_button");
        if (c2343141Gh3 != null && (lLJJ = c2343141Gh3.LJJ()) != null && (string3 = lLJJ.toString()) != null) {
            str = string3;
        }
        pairArr[3] = TuplesKt.to("life_account_id", str);
        LIZJ(this, eventName, fragmentActivity, c2343141Gh3, null, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, 96);
    }

    public final void LJ(FragmentActivity fragmentActivity, C2343141Gh3 c2343141Gh3, boolean z, Map<String, String> map, boolean z2) throws JSONException {
        String str;
        String string;
        String str2;
        String string2;
        Pair[] pairArr = new Pair[3];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_seckill_status", str);
        String str3 = "";
        if (c2343141Gh3 == null || (string = Integer.valueOf(c2343141Gh3.LJJIIJZLJL()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        if (c2343141Gh3 != null && (string2 = Integer.valueOf(c2343141Gh3.LJJIIJ()).toString()) != null) {
            str3 = string2;
        }
        pairArr[2] = TuplesKt.to("product_bizline", str3);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (z) {
            if (!z2) {
                str2 = "seckill";
            } else {
                str2 = "seckill_time_not_over";
            }
            mapMutableMapOf.put("seckill_status", str2);
        }
        String str4 = this.LIZ;
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String?>");
        C2343111Gh0.LJ(str4, TypeIntrinsics.asMutableMap(mapMutableMapOf));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        LIZJ(this, "live_life_card_click_close_icon", fragmentActivity, c2343141Gh3, null, mapMutableMapOf, null, null, 64);
    }

    public final void LJIIIIZZ(IRoomState iRoomState, FragmentActivity fragmentActivity, C2343141Gh3 c2343141Gh3, Map<String, String> map, View view, C2341301Ge5 c2341301Ge5) throws JSONException {
        String str;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
        LiveLifeSaaSUtil.LJI().LIZIZ("othershow", null, iRoomState);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            str = "preview_live_life_card_show";
        } else {
            str = "live_life_card_show";
        }
        Pair[] pairArr = new Pair[2];
        String str2 = "";
        if (c2343141Gh3 == null || (string = Integer.valueOf(c2343141Gh3.LJJIIJZLJL()).toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("product_type", string);
        if (c2343141Gh3 != null && (string2 = Integer.valueOf(c2343141Gh3.LJJIIJ()).toString()) != null) {
            str2 = string2;
        }
        pairArr[1] = TuplesKt.to("product_bizline", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C1015800cQp c1015800cQp = new C1015800cQp("c2627.d0", null);
        c1015800cQp.LIZLLL = view;
        c1015800cQp.LIZJ.withView(view);
        c1015800cQp.LIZJ.setAddBtmChain(true);
        LIZJ(this, str, fragmentActivity, c2343141Gh3, null, mapMutableMapOf, c1015800cQp, c2341301Ge5, 8);
        C2343161Gh5.LIZIZ(this.LIZ, "mp_show", c2343141Gh3, null, c2341301Ge5);
    }

    public final void LIZLLL(String fromPosition, FragmentActivity fragmentActivity, C2343141Gh3 c2343141Gh3, IRoomState iRoomState, boolean z, Map<String, String> map, boolean z2, View view, C2341301Ge5 c2341301Ge5) throws JSONException {
        String str;
        String str2;
        String string;
        String str3;
        String string2;
        String strLJIILLIIL;
        Intrinsics.checkNotNullParameter(fromPosition, "fromPosition");
        Intrinsics.checkNotNullParameter(view, "view");
        C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
        InterfaceC2341191Gdu interfaceC2341191GduLJI = LiveLifeSaaSUtil.LJI();
        JSONObject jSONObject = new JSONObject();
        if (c2343141Gh3 != null && (strLJIILLIIL = c2343141Gh3.LJIILLIIL()) != null) {
            jSONObject.put("groupon_id", strLJIILLIIL);
        }
        interfaceC2341191GduLJI.LIZIZ("live_life_card_click", jSONObject, iRoomState);
        if (Intrinsics.areEqual(fromPosition, "card")) {
            str = "c2627.d4434";
        } else {
            str = "c2627.d6587";
        }
        C1511300pK1.LIZ(this.LIZ);
        Pair[] pairArr = new Pair[3];
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[0] = TuplesKt.to("is_seckill_status", str2);
        String str4 = "";
        if (c2343141Gh3 == null || (string = Integer.valueOf(c2343141Gh3.LJJIIJZLJL()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        if (c2343141Gh3 != null && (string2 = Integer.valueOf(c2343141Gh3.LJJIIJ()).toString()) != null) {
            str4 = string2;
        }
        pairArr[2] = TuplesKt.to("product_bizline", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (z) {
            if (!z2) {
                str3 = "seckill";
            } else {
                str3 = "seckill_time_not_over";
            }
            mapMutableMapOf.put("seckill_status", str3);
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C1015800cQp c1015800cQp = new C1015800cQp(str, Boolean.TRUE);
        c1015800cQp.LIZLLL = view;
        c1015800cQp.LIZJ.withView(view);
        c1015800cQp.LIZJ.setAddBtmChain(true);
        LIZJ(this, "live_life_card_click", fragmentActivity, c2343141Gh3, fromPosition, mapMutableMapOf, c1015800cQp, null, 64);
        C2343161Gh5.LIZIZ(this.LIZ, "mp_click", c2343141Gh3, fromPosition, c2341301Ge5);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0501  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker r19, java.lang.String r20, androidx.fragment.app.FragmentActivity r21, X.C2343141Gh3 r22, java.lang.String r23, java.util.Map r24, X.C1015800cQp r25, X.C2341301Ge5 r26, int r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker.LIZJ(com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker, java.lang.String, androidx.fragment.app.FragmentActivity, X.1Gh3, java.lang.String, java.util.Map, X.0cQp, X.1Ge5, int):void");
    }
}
