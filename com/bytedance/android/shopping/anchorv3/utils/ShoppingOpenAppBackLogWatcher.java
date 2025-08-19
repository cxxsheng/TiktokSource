package com.bytedance.android.shopping.anchorv3.utils;

import X.C0DCU;
import X.C0DYO;
import X.C0DYP;
import X.C335400Cyd;
import X.C335740CzB;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ShoppingOpenAppBackLogWatcher implements AppLifecycleObserver {
    public static long LIZIZ;
    public static long LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static String LJI;
    public static final ShoppingOpenAppBackLogWatcher LIZ = new ShoppingOpenAppBackLogWatcher();
    public static final Map<String, C0DYP> LJFF = new LinkedHashMap();

    @Override // com.bytedance.android.shopping.api.AppLifecycleObserver
    public final boolean isAppInBackground() {
        return LIZLLL;
    }

    public static final String LIZ() {
        if (LJI == null) {
            LJI = ECSPService.INSTANCE.getString("KEY_OPEN_BACK_LOG_PARAMS", "{}");
        }
        return LJI;
    }

    @Override // com.bytedance.android.shopping.api.AppLifecycleObserver
    public final void setAppInBackground(boolean z) {
        LIZLLL = z;
    }

    public static final void LIZJ(String str) {
        LJI = str;
        ECSPService eCSPService = ECSPService.INSTANCE;
        String json = GsonProtectorUtils.toJson(new Gson(), str);
        if (json == null) {
            json = "{}";
        }
        eCSPService.putString("KEY_OPEN_BACK_LOG_PARAMS", json);
    }

    @Override // com.bytedance.android.shopping.api.AppLifecycleObserver
    public final void onAppEnterBackGround(long j) {
        LIZLLL = true;
        LJ = true;
        LIZJ = j;
        AddressSDK.LIZIZ.LJIIIIZZ = false;
        Iterator it = ((LinkedHashMap) LJFF).values().iterator();
        while (it.hasNext()) {
            ((C0DYP) it.next()).onAppEnterBackGround();
        }
    }

    @Override // com.bytedance.android.shopping.api.AppLifecycleObserver
    public final void onAppEnterForeground(long j) {
        LIZLLL = false;
        LIZIZ = j;
        if (LIZ() != null && !Intrinsics.areEqual(LIZ(), "{}")) {
            Single.just(LIZ()).subscribeOn(Schedulers.computation()).map(new AFunctionS441S0100000_7((AnonymousClass1) new Function1<String, OpenAppBackLogParams>() { // from class: com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher.onAppEnterForeground.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ OpenAppBackLogParams invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return (OpenAppBackLogParams) GsonProtectorUtils.fromJson(new Gson(), it, OpenAppBackLogParams.class);
                }
            }, 5)).subscribe(new AConsumerS95S0100000_7(new Function1<OpenAppBackLogParams, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher.onAppEnterForeground.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(OpenAppBackLogParams openAppBackLogParams) throws JSONException {
                    ShoppingOpenAppBackLogWatcher.LIZIZ(openAppBackLogParams);
                    return Unit.INSTANCE;
                }
            }, 18), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher.onAppEnterForeground.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    EnsureManager.ensureNotReachHere(th);
                    return Unit.INSTANCE;
                }
            }, 18));
            LIZJ(null);
            AddressSDK.LIZIZ.LJIIIIZZ = true;
            Iterator it = ((LinkedHashMap) LJFF).values().iterator();
            while (it.hasNext()) {
                ((C0DYP) it.next()).onAppEnterForeground();
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(final OpenAppBackLogParams openAppBackLogParams) throws JSONException {
        long jLongValue;
        Long longOrNull;
        if (openAppBackLogParams != null && !StringUtilsKt.equal(openAppBackLogParams.getCreativeId(), "0")) {
            final long startTime = LIZIZ - openAppBackLogParams.getStartTime();
            if (startTime > TimeUnit.HOURS.toMillis(24L)) {
                return;
            }
            C335400Cyd c335400Cyd = C335400Cyd.LIZ;
            final long j = LIZIZ;
            c335400Cyd.getClass();
            C335740CzB.LIZ.getClass();
            if (!C335740CzB.LIZ()) {
                C0DYO c0dyo = new C0DYO();
                c0dyo.a = Long.valueOf(j);
                c0dyo.b = Long.valueOf(startTime);
                c0dyo.c = openAppBackLogParams.getSourcePage();
                c0dyo.d = openAppBackLogParams.getAuthorId();
                c0dyo.e = openAppBackLogParams.getGroupId();
                c0dyo.f = openAppBackLogParams.getCommodityId();
                c0dyo.g = openAppBackLogParams.getProductId();
                c0dyo.h = openAppBackLogParams.getCommodityType();
                c0dyo.post(null, null);
            } else {
                Single.fromCallable(new Callable() { // from class: X.0DYN
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C0DYO c0dyo2 = new C0DYO();
                        c0dyo2.a = Long.valueOf(j);
                        c0dyo2.b = Long.valueOf(startTime);
                        c0dyo2.c = openAppBackLogParams.getSourcePage();
                        c0dyo2.d = openAppBackLogParams.getAuthorId();
                        c0dyo2.e = openAppBackLogParams.getGroupId();
                        c0dyo2.f = openAppBackLogParams.getCommodityId();
                        c0dyo2.g = openAppBackLogParams.getProductId();
                        c0dyo2.h = openAppBackLogParams.getCommodityType();
                        c0dyo2.buildLogParams();
                        InterfaceC330220CqH.LIZ.getClass();
                        c0dyo2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                        return c0dyo2;
                    }
                }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
            }
            C0DCU c0dcu = C0DCU.LIZ;
            String creativeId = openAppBackLogParams.getCreativeId();
            String str = "";
            if (creativeId == null) {
                creativeId = "";
            }
            String groupIdExtra = openAppBackLogParams.getGroupIdExtra();
            if (groupIdExtra != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(groupIdExtra)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String logExtra = openAppBackLogParams.getLogExtra();
            if (logExtra != null) {
                str = logExtra;
            }
            String adExtraData = openAppBackLogParams.getAdExtraData();
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("local_time_ms", Long.valueOf(LIZIZ)), TuplesKt.to("duration", Long.valueOf(startTime)));
            c0dcu.getClass();
            JSONObject jSONObjectLIZIZ = C0DCU.LIZIZ(null, str, C0DCU.LIZ(adExtraData, mapMapOf), null);
            jSONObjectLIZIZ.put("refer", "button");
            C0DCU.LJ(jLongValue, "open_appback", creativeId, jSONObjectLIZIZ);
        }
    }
}
