package com.ss.android.ugc.aweme.live.controller;

import X.AbstractC2340261GcP;
import X.C1002310c54;
import X.C1293920jfP;
import X.C20719415vh;
import X.C2339961Gbv;
import X.C2339981Gbx;
import X.C2340011Gc0;
import X.C2340401Gcd;
import X.C2340441Gch;
import X.C2343671Ghu;
import X.C513001sT;
import X.C857530Xdk;
import X.C968990bDK;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.live.api.Api;
import com.ss.android.ugc.aweme.live.api.GroupPurchaseApi;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.ss.android.ugc.aweme.live.model.CollectScene;
import com.ss.android.ugc.aweme.live.model.CollectSource;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS69S1300000_42;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveLocalLifeRefluxController extends AbstractC2340261GcP {
    public final CompositeDisposable i;
    public final Lazy j;

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        this.i.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8 A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:10:0x0022, B:12:0x003b, B:13:0x003f, B:18:0x0051, B:20:0x005d, B:22:0x006b, B:24:0x0078, B:26:0x007e, B:28:0x009f, B:30:0x00a5, B:31:0x00b5, B:33:0x00c5, B:35:0x00cb, B:36:0x00d2, B:37:0x00d8), top: B:46:0x0022 }] */
    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEnterRoomPrepared() {
        /*
            r10 = this;
            com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(r10)
            java.lang.String r0 = r10.h
            com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo r2 = com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil.LJFF(r0)
            java.lang.String r1 = r2.getLifeRefluxInfo()
            r6 = 1
            if (r1 == 0) goto Lf3
            int r0 = r1.length()
            if (r0 == 0) goto Lf3
            java.lang.String r8 = r2.getExtraParams()
            if (r8 == 0) goto Lf2
            int r0 = r8.length()
            if (r0 == 0) goto Lf2
            java.lang.Class<X.15vh> r0 = X.C20719415vh.class
            java.lang.Object r5 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> Le5
            X.15vh r5 = (X.C20719415vh) r5     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = r10.h     // Catch: java.lang.Exception -> Le5
            com.bytedance.android.livesdkapi.depend.model.live.Room r4 = com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil.LIZLLL(r0)     // Catch: java.lang.Exception -> Le5
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> Le5
            java.lang.String r9 = r0.getCurUserId()     // Catch: java.lang.Exception -> Le5
            r7 = 0
            if (r4 == 0) goto L4e
            java.lang.String r2 = r4.getAnchorId()     // Catch: java.lang.Exception -> Le5
        L3f:
            long r0 = r5.LIZ()     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Le5
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Exception -> Le5
            if (r0 != 0) goto L51
            goto L50
        L4e:
            r2 = r7
            goto L3f
        L50:
            return
        L51:
            long r2 = r5.LJFF()     // Catch: java.lang.Exception -> Le5
            r0 = 0
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r2, r0)     // Catch: java.lang.Exception -> Le5
            if (r0 == 0) goto Lf1
            long r0 = r5.LJFF()     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Le5
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)     // Catch: java.lang.Exception -> Le5
            if (r0 != 0) goto Lf1
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le5
            r1.<init>(r8)     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = "life_extra_info"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> Le5
            if (r1 == 0) goto Le0
            int r0 = r1.length()     // Catch: java.lang.Exception -> Le5
            if (r0 == 0) goto Le0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le5
            r2.<init>(r1)     // Catch: java.lang.Exception -> Le5
            java.lang.String r1 = "live_play_id"
            java.lang.String r0 = r5.LIZIZ()     // Catch: java.lang.Exception -> Le5
            java.lang.String r9 = r2.optString(r1, r0)     // Catch: java.lang.Exception -> Le5
            java.lang.String r1 = "live_share_coupon_id"
            java.lang.String r0 = r5.LJ()     // Catch: java.lang.Exception -> Le5
            java.lang.String r8 = r2.optString(r1, r0)     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = "life_share_ext"
            java.lang.String r2 = r2.optString(r0)     // Catch: java.lang.Exception -> Le5
            if (r2 == 0) goto Le2
            int r0 = r2.length()     // Catch: java.lang.Exception -> Le5
            if (r0 == 0) goto Le2
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le5
            r1.<init>(r2)     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = "life_share_id"
            java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Exception -> Le5
            java.lang.String r0 = "play"
            r1.optString(r0)     // Catch: java.lang.Exception -> Le5
        Lb5:
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Exception -> Le5
            java.lang.Class<X.1Ghu> r1 = X.C2343671Ghu.class
            java.lang.String r0 = "live_local_life_settings"
            java.lang.Object r0 = r2.getValueSafely(r0, r1, r7)     // Catch: java.lang.Exception -> Le5
            X.1Ghu r0 = (X.C2343671Ghu) r0     // Catch: java.lang.Exception -> Le5
            if (r0 == 0) goto Ld8
            int r0 = r0.LJJJJI()     // Catch: java.lang.Exception -> Le5
            if (r0 == r6) goto Ld8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> Le5
            io.reactivex.disposables.Disposable r1 = r10.LJIILJJIL(r5, r4, r3)     // Catch: java.lang.Exception -> Le5
        Ld2:
            io.reactivex.disposables.CompositeDisposable r0 = r10.i     // Catch: java.lang.Exception -> Le5
            r0.add(r1)     // Catch: java.lang.Exception -> Le5
            goto Le4
        Ld8:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> Le5
            io.reactivex.disposables.Disposable r1 = r10.LJIILL(r5, r3, r9, r8)     // Catch: java.lang.Exception -> Le5
            goto Ld2
        Le0:
            r9 = r7
            r8 = r7
        Le2:
            r3 = r7
            goto Lb5
        Le4:
            return
        Le5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.l.con2.liv316"
            java.lang.String r0 = "oenropre8"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lf1:
            return
        Lf2:
            return
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.controller.LiveLocalLifeRefluxController.onEnterRoomPrepared():void");
    }

    public static List LJIILLIIL(C2339961Gbv c2339961Gbv) {
        String string;
        String string2;
        Long lLIZIZ;
        List<C968990bDK> listLJ = c2339961Gbv.LJ();
        if (listLJ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            for (C968990bDK c968990bDK : listLJ) {
                HashMap map = new HashMap();
                String strLIZ = c968990bDK.LIZ();
                String str = "";
                if (strLIZ == null) {
                    strLIZ = "";
                }
                map.put("life_share_id", strLIZ);
                map.put("share_type", "live");
                C968990bDK c968990bDKLIZ = c2339961Gbv.LIZ();
                if (c968990bDKLIZ == null || (lLIZIZ = c968990bDKLIZ.LIZIZ()) == null || (string = lLIZIZ.toString()) == null) {
                    string = "";
                }
                map.put("from_user_id", string);
                Long lLIZIZ2 = c968990bDK.LIZIZ();
                if (lLIZIZ2 != null && (string2 = lLIZIZ2.toString()) != null) {
                    str = string2;
                }
                map.put("to_user_id", str);
                arrayList.add(map);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocalLifeRefluxController(String roomId, String uniqueKey) {
        super(roomId, uniqueKey);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.i = new CompositeDisposable();
        this.j = LazyKt__LazyJVMKt.lazy((LiveLocalLifeRefluxController$api$2) new Function0<LiveGoodsShelvesApi>() { // from class: com.ss.android.ugc.aweme.live.controller.LiveLocalLifeRefluxController$api$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LiveGoodsShelvesApi invoke() {
                LiveGoodsShelvesApi.LIZ.getClass();
                return C1293920jfP.LIZ();
            }
        });
    }

    public final void LJIJ(String str, Map<String, String> map) {
        C2340401Gcd.LIZ("share_coupon_share_get_error", MapsKt__MapsKt.mapOf(TuplesKt.to("message", str), TuplesKt.to("request_params", GsonUtil.toJson(map))), false);
    }

    public final Disposable LJIILJJIL(C20719415vh c20719415vh, Room room, String str) {
        int iIntValue;
        HashMap map = new HashMap();
        map.put("anchor_id", room.getAnchorId());
        String strLIZJ = c20719415vh.LIZJ();
        String str2 = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        map.put("play_share_id", strLIZJ);
        if (str != null) {
            str2 = str;
        }
        map.put("life_share_id", str2);
        Api api = GroupPurchaseApi.LIZ;
        Integer numLIZLLL = c20719415vh.LIZLLL();
        if (numLIZLLL != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 1;
        }
        Disposable disposableSubscribe = GroupPurchaseApi.LIZJ(iIntValue, room.getAnchorId(), c20719415vh.LIZJ(), str).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS523S0200000_51(this, (LiveLocalLifeRefluxController) map, (HashMap<String, String>) 31), 67), new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, (LiveLocalLifeRefluxController) map, (HashMap<String, String>) 62), 67));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static Map LJIIZILJ(LiveLocalLifeRoomInfo liveLocalLifeRoomInfo, C2339961Gbv c2339961Gbv, Integer num) {
        String enterFromMerge;
        String enterMethod;
        String roomId;
        String anchorId;
        String string;
        String string2;
        String strLIZIZ;
        String string3;
        String string4;
        Long lLIZ;
        Long lLIZIZ;
        Long lLIZ2;
        HashMap map = new HashMap();
        map.put("enter_from", "livebroadcasting");
        String str = "";
        if (liveLocalLifeRoomInfo == null || (enterFromMerge = liveLocalLifeRoomInfo.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map.put("previous_page", enterFromMerge);
        if (liveLocalLifeRoomInfo == null || (enterMethod = liveLocalLifeRoomInfo.getEnterMethod()) == null) {
            enterMethod = "";
        }
        map.put("previous_enter_method", enterMethod);
        if (liveLocalLifeRoomInfo == null || (roomId = liveLocalLifeRoomInfo.getRoomId()) == null) {
            roomId = "";
        }
        map.put("room_id", roomId);
        if (liveLocalLifeRoomInfo == null || (anchorId = liveLocalLifeRoomInfo.getAnchorId()) == null) {
            anchorId = "";
        }
        map.put("author_id", anchorId);
        C2340011Gc0 c2340011Gc0LIZIZ = c2339961Gbv.LIZIZ();
        if (c2340011Gc0LIZIZ == null || (lLIZ2 = c2340011Gc0LIZIZ.LIZ()) == null || (string = lLIZ2.toString()) == null) {
            string = "";
        }
        map.put("coupon_id", string);
        C2340011Gc0 c2340011Gc0LIZIZ2 = c2339961Gbv.LIZIZ();
        if (c2340011Gc0LIZIZ2 == null || (lLIZIZ = c2340011Gc0LIZIZ2.LIZIZ()) == null || (string2 = lLIZIZ.toString()) == null) {
            string2 = "";
        }
        map.put("coupon_type", string2);
        map.put("share_coupon_type", "2");
        C2339981Gbx c2339981GbxLIZJ = c2339961Gbv.LIZJ();
        if (c2339981GbxLIZJ == null || (strLIZIZ = c2339981GbxLIZJ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        map.put("play_id", strLIZIZ);
        String strLIZLLL = c2339961Gbv.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        map.put("play_share_id", strLIZLLL);
        C2339981Gbx c2339981GbxLIZJ2 = c2339961Gbv.LIZJ();
        if (c2339981GbxLIZJ2 == null || (lLIZ = c2339981GbxLIZJ2.LIZ()) == null || (string3 = lLIZ.toString()) == null) {
            string3 = "";
        }
        map.put("life_account_id", string3);
        if (num != null && (string4 = num.toString()) != null) {
            str = string4;
        }
        map.put("task_status", str);
        return map;
    }

    public final void LJIJI(Integer num, String str, Map map) throws NumberFormatException {
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1;
        String enterFromMerge;
        String enterMethod;
        String roomId;
        Map map2;
        String anchorId;
        Map<String, Object> mapLIZLLL;
        String strLJJII;
        Object obj = null;
        if (num != null && num.intValue() == 1) {
            HashMap map3 = new HashMap();
            map3.put("collect_res", str);
            String strLIZ = C2340441Gch.LIZ(map3);
            Map<String, Object> mapLIZLLL2 = C513001sT.LIZLLL(map, "collect_pop_window");
            if (mapLIZLLL2 != null) {
                mapLIZLLL = C513001sT.LIZLLL(mapLIZLLL2, "window_control");
            } else {
                mapLIZLLL = null;
            }
            String strLJFF = C513001sT.LJFF(mapLIZLLL, "schema");
            C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
            if (c2343671Ghu == null || (strLJJII = c2343671Ghu.LJJII()) == null) {
                strLJJII = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Flocal_life%2Flive%2Fshort_touch%2Fmp_live_lynx_coupon%2Fcoupon_modal%2Findex%2Ftemplate.js&type=popup&load_taro=0&height_percent=100&width_percent=100&open_animate=0&mask_click_disable=1&bdhm_bid=mp_live_lynx&mix_container_type=annie";
            }
            if (strLJFF == null || strLJFF.length() == 0) {
                strLJFF = strLJJII;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJFF);
            sb.append("&key_session_id_v2=");
            sb.append(strLIZ);
            String strRelease = StringBuilderCache.release(sb);
            LiveLocalLifeUtil liveLocalLifeUtil = LiveLocalLifeUtil.LIZ;
            Context contextLJIIIZ = LJIIIZ();
            liveLocalLifeUtil.getClass();
            LiveLocalLifeUtil.LJIIIZ(contextLJIIIZ, strRelease);
            return;
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
        } else {
            liveLocalLifeRoomInfoIl1 = null;
        }
        HashMap map4 = new HashMap();
        map4.put("enter_from", "livebroadcasting");
        String str2 = "";
        if (liveLocalLifeRoomInfoIl1 == null || (enterFromMerge = liveLocalLifeRoomInfoIl1.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map4.put("previous_page", enterFromMerge);
        if (liveLocalLifeRoomInfoIl1 == null || (enterMethod = liveLocalLifeRoomInfoIl1.getEnterMethod()) == null) {
            enterMethod = "";
        }
        map4.put("previous_enter_method", enterMethod);
        if (liveLocalLifeRoomInfoIl1 == null || (roomId = liveLocalLifeRoomInfoIl1.getRoomId()) == null) {
            roomId = "";
        }
        map4.put("room_id", roomId);
        if (liveLocalLifeRoomInfoIl1 != null && (anchorId = liveLocalLifeRoomInfoIl1.getAnchorId()) != null) {
            str2 = anchorId;
        }
        map4.put("author_id", str2);
        if (map != null) {
            obj = map.get("extra_log");
        }
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            map4.putAll(map2);
        }
        C1002310c54.LIZJ("share_coupon_collect_fail_show", map4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Disposable LJIILL(C20719415vh c20719415vh, String str, String str2, String str3) {
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(this.h);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
        linkedHashMap.put("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
        linkedHashMap.put("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
        String saleChannel = liveLocalLifeRoomInfoLJFF.getSaleChannel();
        String str4 = "";
        if (saleChannel == null) {
            saleChannel = "";
        }
        linkedHashMap.put("sale_channel", saleChannel);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("life_share_id", str);
        linkedHashMap2.put("play_id", str2);
        linkedHashMap2.put("share_coupon_id", str3);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
        Object objLJ = c20719415vh.LJ();
        if (objLJ == null && (objLJ = linkedHashMap2.get("share_coupon_id")) == null) {
            objLJ = "";
        }
        linkedHashMap3.put("coupon_id", objLJ);
        Object obj = linkedHashMap2.get("play_id");
        if (obj == null) {
            obj = "";
        }
        linkedHashMap3.put("play_id", obj);
        linkedHashMap3.put("play_type", 1);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("share_type", 2);
        String strLIZJ = c20719415vh.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        linkedHashMap4.put("play_share_id", strLIZJ);
        Object obj2 = linkedHashMap2.get("life_share_id");
        if (obj2 != 0) {
            str4 = obj2;
        }
        linkedHashMap4.put("life_share_id", str4);
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("share_play_info", linkedHashMap4);
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("collect_base_info", linkedHashMap3);
        linkedHashMap7.put("collect_control_info", linkedHashMap6);
        linkedHashMap7.put("collect_extra_info", linkedHashMap5);
        LiveGoodsShelvesApi liveGoodsShelvesApi = (LiveGoodsShelvesApi) this.j.getValue();
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), CollectionsKt__CollectionsKt.arrayListOf(linkedHashMap7));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        int value = CollectScene.PopWindow.getValue();
        int value2 = CollectSource.ShortTouchSmallCard.getValue();
        String json2 = GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        Disposable disposableSubscribe = liveGoodsShelvesApi.getCouponInfoV2(json, value, value2, json2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS935S0100000_51(this, 210), 67), new AConsumerS129S0100000_42((Function1) new ALambdaS69S1300000_42(this, liveLocalLifeRoomInfoLJFF, c20719415vh, str, 4), 67));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
