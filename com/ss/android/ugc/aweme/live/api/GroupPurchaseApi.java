package com.ss.android.ugc.aweme.live.api;

import X.C02AM;
import X.C2340461Gcj;
import X.C2341291Ge4;
import X.C780300UcT;
import X.C857530Xdk;
import X.C965460b7d;
import Y.AConsumerS138S0100000_51;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.live.goodsshelves.api.GetServerTimeInterceptor;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveLocalLifeALogInterceptor;
import com.ss.android.ugc.aweme.live.model.AutoCollectCouponResponse;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GroupPurchaseApi {
    public static final Api LIZ = (Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").addInterceptors(CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new GetServerTimeInterceptor(), new LiveLocalLifeALogInterceptor()})).build().create(Api.class);

    public static Single LIZJ(int i, String str, String str2, String str3) {
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.LIVE_SHARE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Single<C02AM> singleObserveOn = LIZ.getShareCouponInfo(2, i, str, str2, str3, mapLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    public static void LIZIZ(String uniqueKey, String str, long j, String str2, String str3, String str4, String str5, Function1 onSuccess, Function1 onFail) {
        String anchorId;
        String str6;
        Observable<String> observableObserveOn;
        MutableLiveData<C2341291Ge4> mutableLiveDataEl1;
        C2341291Ge4 value;
        C965460b7d c965460b7dLJ;
        C780300UcT c780300UcTLIZIZ;
        String strLIZ;
        Map<Integer, Map<String, String>> map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(uniqueKey);
        if (roomLIZLLL == null || (anchorId = roomLIZLLL.getAnchorId()) == null) {
            anchorId = "";
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(uniqueKey);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (map = liveLocalLifeViewModelLIZ.z) != null && (map2 = map.get(1)) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (C2340461Gcj.LIZJ(entry.getValue())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ2.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c965460b7dLJ = value.LJ()) != null && (c780300UcTLIZIZ = c965460b7dLJ.LIZIZ()) != null && (strLIZ = c780300UcTLIZIZ.LIZ()) != null) {
            linkedHashMap.put("traffic_level", strLIZ);
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.LIVE_EXPLAIN_CARD);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(uniqueKey);
        int intValue = 0;
        if (liveLocalLifeViewModelLIZ3 != null && liveLocalLifeViewModelLIZ3.l) {
            str6 = "/data/life/live/preview/pack_life_component/";
        } else {
            str6 = "/data/life/live/pack_life_component/";
        }
        Api api = LIZ;
        String enterFromMerge = liveLocalLifeRoomInfoLJFF.getEnterFromMerge();
        String enterMethod = liveLocalLifeRoomInfoLJFF.getEnterMethod();
        String actionType = liveLocalLifeRoomInfoLJFF.getActionType();
        String saleChannel = liveLocalLifeRoomInfoLJFF.getSaleChannel();
        try {
            intValue = ABManager.getInstance().getIntValue(true, "guess_like_schema_type", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeGuessLikeSchemaExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Observable<String> observableSubscribeOn = api.getLifeComponentInfo(str6, str, j, str2, str3, str4, str5, anchorId, enterFromMerge, enterMethod, actionType, saleChannel, Integer.valueOf(intValue), linkedHashMap, mapLIZ).subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS888S0100000_4(onSuccess, 308), 35), new AConsumerS138S0100000_51((Function1) new ALambdaS886S0100000_2(onFail, (Function1<? super Bitmap, Unit>) 277), 35), new Action() { // from class: X.1GcI
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    public static Single LIZ(String uniqueKey, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i) {
        String idStr;
        String str11 = str10;
        String str12 = str9;
        String str13 = str8;
        String str14 = str7;
        String str15 = str6;
        String str16 = str5;
        String str17 = str4;
        String str18 = str3;
        String str19 = str2;
        String ownerUserIdString = null;
        if ((i & 4) != 0) {
            str19 = null;
        }
        if ((i & 8) != 0) {
            str18 = null;
        }
        if ((i & 16) != 0) {
            str17 = null;
        }
        if ((i & 32) != 0) {
            str16 = null;
        }
        if ((i & 64) != 0) {
            str15 = null;
        }
        if ((i & 128) != 0) {
            str14 = null;
        }
        if ((i & 256) != 0) {
            str13 = null;
        }
        if ((i & 512) != 0) {
            str12 = null;
        }
        if ((i & 1024) != 0) {
            str11 = null;
        }
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(uniqueKey);
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.LIVE_AUTO_DRAW);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Api api = LIZ;
        if (roomLIZLLL != null) {
            idStr = roomLIZLLL.getIdStr();
            ownerUserIdString = roomLIZLLL.getOwnerUserIdString();
        } else {
            idStr = null;
        }
        Single<AutoCollectCouponResponse> singleObserveOn = api.autoCollectCoupon(idStr, str, ownerUserIdString, str19, str18, str17, str16, str15, str14, str13, str12, str11, mapLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }
}
