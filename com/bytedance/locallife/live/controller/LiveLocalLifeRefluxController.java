package com.bytedance.locallife.live.controller;

import X.AbstractC2340251GcO;
import X.C02MG;
import X.C1015280cPz;
import X.C1511300pK1;
import X.C20719315vg;
import X.C2339951Gbu;
import X.C2340001Gbz;
import X.C2340201GcJ;
import X.C2340211GcK;
import X.C2340411Gce;
import X.C2340451Gci;
import X.C2340481Gcl;
import X.C2342301Gfh;
import X.C2343681Ghv;
import X.C968980bDJ;
import Y.AConsumerS138S0100000_51;
import Y.AConsumerS287S0200000_42;
import Y.AConsumerS294S0200000_51;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.api.Api;
import com.bytedance.locallife.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.bytedance.locallife.live.lifemodel.PlayInfo;
import com.bytedance.locallife.live.model.CollectScene;
import com.bytedance.locallife.live.model.CollectSource;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeRefluxController extends AbstractC2340251GcO {
    public final CompositeDisposable i;
    public final Lazy j;

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        this.i.clear();
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        String extraParams;
        String anchorId;
        String strOptString;
        String strOptString2;
        Disposable disposableLJIILJJIL;
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(this.h);
        String lifeRefluxInfo = liveLocalLifeRoomInfoLIZLLL.getLifeRefluxInfo();
        boolean z = false;
        if (lifeRefluxInfo != null && lifeRefluxInfo.length() != 0 && (extraParams = liveLocalLifeRoomInfoLIZLLL.getExtraParams()) != null && extraParams.length() != 0) {
            try {
                C20719315vg c20719315vg = (C20719315vg) LiveLifeSaaSUtil.LIZJ().fromJson(lifeRefluxInfo, C20719315vg.class);
                Room roomLIZJ = C2340481Gcl.LIZJ(this.h);
                String uid = HostServiceUtilsKt.LJI().getUid();
                String strOptString3 = null;
                if (roomLIZJ != null) {
                    anchorId = roomLIZJ.getAnchorId();
                } else {
                    anchorId = null;
                }
                if (Intrinsics.areEqual(anchorId, String.valueOf(c20719315vg.LIZ())) && Intrinsics.compare(c20719315vg.LJFF(), 0L) != 0 && !Intrinsics.areEqual(uid, String.valueOf(c20719315vg.LJFF()))) {
                    String strOptString4 = new JSONObject(extraParams).optString("life_extra_info");
                    if (strOptString4 != null && strOptString4.length() != 0) {
                        JSONObject jSONObject = new JSONObject(strOptString4);
                        strOptString = jSONObject.optString("live_play_id", c20719315vg.LIZIZ());
                        strOptString2 = jSONObject.optString("live_share_coupon_id", c20719315vg.LJ());
                        String strOptString5 = jSONObject.optString("life_share_ext");
                        if (strOptString5 != null && strOptString5.length() != 0) {
                            JSONObject jSONObject2 = new JSONObject(strOptString5);
                            strOptString3 = jSONObject2.optString("life_share_id");
                            jSONObject2.optString("play");
                        }
                    } else {
                        strOptString = null;
                        strOptString2 = null;
                    }
                    C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                    if (c2343681GhvLJFF == null || c2343681GhvLJFF.LJJJJI() == 1) {
                        z = true;
                    }
                    if (!z) {
                        disposableLJIILJJIL = LJIILJJIL(c20719315vg, roomLIZJ, strOptString3);
                    } else {
                        disposableLJIILJJIL = LJIILL(c20719315vg, strOptString3, strOptString, strOptString2);
                    }
                    this.i.add(disposableLJIILJJIL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.con2.liv316", "oenropre8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static List LJIILLIIL(C2339951Gbu c2339951Gbu) {
        String string;
        String string2;
        Long lLIZIZ;
        List<C968980bDJ> listLJ = c2339951Gbu.LJ();
        if (listLJ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            for (C968980bDJ c968980bDJ : listLJ) {
                HashMap map = new HashMap();
                String strLIZ = c968980bDJ.LIZ();
                String str = "";
                if (strLIZ == null) {
                    strLIZ = "";
                }
                map.put("life_share_id", strLIZ);
                map.put("share_type", "live");
                C968980bDJ c968980bDJLIZ = c2339951Gbu.LIZ();
                if (c968980bDJLIZ == null || (lLIZIZ = c968980bDJLIZ.LIZIZ()) == null || (string = lLIZIZ.toString()) == null) {
                    string = "";
                }
                map.put("from_user_id", string);
                Long lLIZIZ2 = c968980bDJ.LIZIZ();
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
        this.j = LazyKt__LazyJVMKt.lazy((LiveLocalLifeRefluxController$api$2) new Function0<LiveGoodsShelvesApi>() { // from class: com.bytedance.locallife.live.controller.LiveLocalLifeRefluxController$api$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LiveGoodsShelvesApi invoke() {
                LiveGoodsShelvesApi.LIZ.getClass();
                return C2340211GcK.LIZ();
            }
        });
    }

    public final void LJIJ(String str, Map<String, String> map) {
        C2340411Gce.LIZ("share_coupon_share_get_error", MapsKt__MapsKt.mapOf(TuplesKt.to("message", str), TuplesKt.to("request_params", GsonProtectorUtils.toJson(LiveLifeSaaSUtil.LIZJ(), map))), false);
    }

    public final Disposable LJIILJJIL(C20719315vg c20719315vg, Room room, String str) {
        int iIntValue;
        HashMap map = new HashMap();
        map.put("anchor_id", room.getAnchorId());
        String strLIZJ = c20719315vg.LIZJ();
        String str2 = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        map.put("play_share_id", strLIZJ);
        if (str != null) {
            str2 = str;
        }
        map.put("life_share_id", str2);
        Api api = C2340201GcJ.LIZ;
        Integer numLIZLLL = c20719315vg.LIZLLL();
        if (numLIZLLL != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 1;
        }
        Disposable disposableSubscribe = C2340201GcJ.LIZJ(iIntValue, room.getAnchorId(), c20719315vg.LIZJ(), str).subscribe(new AConsumerS294S0200000_51(this, map, 2), new AConsumerS287S0200000_42(map, this, 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "private fun collectCoupo…tParams)\n        })\n    }");
        return disposableSubscribe;
    }

    public static Map LJIIZILJ(LiveLocalLifeRoomInfo liveLocalLifeRoomInfo, C2339951Gbu c2339951Gbu, Integer num) {
        String enterFromMerge;
        String enterMethod;
        String roomId;
        String anchorId;
        String string;
        String string2;
        String playId;
        String string3;
        String string4;
        Long lifeAccountId;
        Long lLIZIZ;
        Long lLIZ;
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
        C2340001Gbz c2340001GbzLIZIZ = c2339951Gbu.LIZIZ();
        if (c2340001GbzLIZIZ == null || (lLIZ = c2340001GbzLIZIZ.LIZ()) == null || (string = lLIZ.toString()) == null) {
            string = "";
        }
        map.put("coupon_id", string);
        C2340001Gbz c2340001GbzLIZIZ2 = c2339951Gbu.LIZIZ();
        if (c2340001GbzLIZIZ2 == null || (lLIZIZ = c2340001GbzLIZIZ2.LIZIZ()) == null || (string2 = lLIZIZ.toString()) == null) {
            string2 = "";
        }
        map.put("coupon_type", string2);
        map.put("share_coupon_type", "2");
        PlayInfo playInfoLIZJ = c2339951Gbu.LIZJ();
        if (playInfoLIZJ == null || (playId = playInfoLIZJ.getPlayId()) == null) {
            playId = "";
        }
        map.put("play_id", playId);
        String strLIZLLL = c2339951Gbu.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        map.put("play_share_id", strLIZLLL);
        PlayInfo playInfoLIZJ2 = c2339951Gbu.LIZJ();
        if (playInfoLIZJ2 == null || (lifeAccountId = playInfoLIZJ2.getLifeAccountId()) == null || (string3 = lifeAccountId.toString()) == null) {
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
        String strLJJII;
        Object obj = null;
        Map<String, Object> mapLIZLLL = null;
        if (num != null && num.intValue() == 1) {
            HashMap map3 = new HashMap();
            map3.put("collect_res", str);
            String strLIZ = C2340451Gci.LIZ(map3);
            Map<String, Object> mapLIZLLL2 = C02MG.LIZLLL(map, "collect_pop_window");
            if (mapLIZLLL2 != null) {
                mapLIZLLL = C02MG.LIZLLL(mapLIZLLL2, "window_control");
            }
            String strLJFF = C02MG.LJFF(mapLIZLLL, "schema");
            C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
            if (c2343681GhvLJFF == null || (strLJJII = c2343681GhvLJFF.LJJII()) == null) {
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
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            Context contextLJIIIZ = LJIIIZ();
            c2340481Gcl.getClass();
            C2340481Gcl.LJII(contextLJIIIZ, strRelease);
            return;
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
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
        C1015280cPz.LIZJ("share_coupon_collect_fail_show", map4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Disposable LJIILL(final C20719315vg c20719315vg, final String str, String str2, String str3) {
        final LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(this.h);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
        linkedHashMap.put("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
        linkedHashMap.put("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
        String saleChannel = liveLocalLifeRoomInfoLIZLLL.getSaleChannel();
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
        linkedHashMap3.put("room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
        Object objLJ = c20719315vg.LJ();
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
        String strLIZJ = c20719315vg.LIZJ();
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
        String json = GsonProtectorUtils.toJson(LiveLifeSaaSUtil.LIZJ(), CollectionsKt__CollectionsKt.arrayListOf(linkedHashMap7));
        Intrinsics.checkNotNullExpressionValue(json, "getGson().toJson(arrayListOf(couponInfo))");
        int value = CollectScene.PopWindow.getValue();
        int value2 = CollectSource.ShortTouchSmallCard.getValue();
        String json2 = GsonProtectorUtils.toJson(LiveLifeSaaSUtil.LIZJ(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json2, "getGson().toJson(enterRoomParamsMap)");
        Disposable disposableSubscribe = liveGoodsShelvesApi.getCouponInfoV2(json, value, value2, json2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51(this, 30), new Consumer() { // from class: X.15CV
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj3) {
                String message = ((Throwable) obj3).getMessage();
                if (message == null) {
                    message = "领券接口错误";
                }
                HashMap map = new HashMap();
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = liveLocalLifeRoomInfoLIZLLL;
                C20719315vg c20719315vg2 = c20719315vg;
                String str5 = str;
                map.put("anchor_id", liveLocalLifeRoomInfo.getAnchorId());
                String strLIZJ2 = c20719315vg2.LIZJ();
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                map.put("play_share_id", strLIZJ2);
                if (str5 == null) {
                    str5 = "";
                }
                map.put("life_share_id", str5);
                this.a.LJIJ(message, map);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "private fun collectCoupo…ams)\n            })\n    }");
        return disposableSubscribe;
    }
}
