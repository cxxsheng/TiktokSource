package com.bytedance.android.ug.legacy.material.model;

import X.C1115450f1Y;
import X.C1115580f1l;
import X.InterfaceC1115610f1o;
import X.InterfaceC1115620f1p;
import Y.AConsumerS106S0100000_19;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes19.dex */
public final class MaterialSchemaConfigManager {
    public static C1115450f1Y LIZ;
    public static String LIZLLL;
    public static final TransmitHandler LJFF;
    public static final MaterialConfigApi LJI;
    public static final List<C1115580f1l> LIZIZ = new ArrayList();
    public static final Object LIZJ = new Object();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    public interface MaterialConfigApi {
        @POST("{material_path}")
        Observable<C1115450f1Y> getMaterialContinueResponse(@Header("x-tt-request-tag") String str, @Path("material_path") String str2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class RequestMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestMode[] $VALUES;
        public static final RequestMode ONLY_CACHE;
        public static final RequestMode ONLY_NETWORK;
        public static final RequestMode PREFER_CACHE;

        public static EnumEntries<RequestMode> getEntries() {
            return $ENTRIES;
        }

        public static RequestMode[] values() {
            return (RequestMode[]) $VALUES.clone();
        }

        static {
            RequestMode requestMode = new RequestMode("ONLY_CACHE", 0);
            ONLY_CACHE = requestMode;
            RequestMode requestMode2 = new RequestMode("ONLY_NETWORK", 1);
            ONLY_NETWORK = requestMode2;
            RequestMode requestMode3 = new RequestMode("PREFER_CACHE", 2);
            PREFER_CACHE = requestMode3;
            RequestMode[] requestModeArr = {requestMode, requestMode2, requestMode3};
            $VALUES = requestModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestModeArr);
        }

        public static RequestMode valueOf(String str) {
            return (RequestMode) Enum.valueOf(RequestMode.class, str);
        }

        public RequestMode(String str, int i) {
        }
    }

    static {
        LIZLLL = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MaterialSchemaConfigManager_<clinit>_mainHandler");
        LJFF = transmitHandler;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(MaterialConfigApi.class);
        Intrinsics.checkNotNull(objCreate);
        LJI = (MaterialConfigApi) objCreate;
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        LIZLLL = deviceidManager.tryGetDeviceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init. deviceId={");
        sb.append(LIZLLL);
        sb.append('}');
        CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(LIZLLL)) {
            deviceidManager.getDiviceIdChangedOb().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(195), 24));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(long j) {
        if (LJ.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestNetwork START, delayMills:{");
            sb.append(j);
            sb.append('}');
            CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", StringBuilderCache.release(sb));
            final AFLambdaS438S0000000_25 aFLambdaS438S0000000_25 = AFLambdaS438S0000000_25.get$arr$(2);
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager$getMaterialContinueResponse$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "/aweme/v2/material/continue/";
            }
            String str2 = (String) callScope.getCallResult().value;
            MaterialConfigApi materialConfigApi = LJI;
            Intrinsics.checkNotNull(str);
            materialConfigApi.getMaterialContinueResponse(str, str2).delay(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1115450f1Y>() { // from class: X.02Sg
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CrashlyticsWrapper.log(6, "MaterialSchemaConfigManager", "MaterialSchemaConfigManager, getMaterialContinueResponse Network failed");
                    C1115460f1Z.LIZIZ(-1, SystemClock.elapsedRealtime() - jElapsedRealtime, null, null);
                    Function2<Boolean, C1115450f1Y, Unit> function2 = aFLambdaS438S0000000_25;
                    if (function2 != null) {
                        function2.invoke(Boolean.FALSE, null);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v1 */
                /* JADX WARN: Type inference failed for: r4v2, types: [T] */
                /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.Unit] */
                /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Map] */
                /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Map] */
                /* JADX WARN: Type inference failed for: r9v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
                @Override // io.reactivex.Observer
                public final void onNext(C1115450f1Y c1115450f1Y) {
                    int size;
                    ?? EmptyMap;
                    int iIntValue;
                    Object objCreateFailure;
                    Object objCreateFailure2;
                    C1115450f1Y t2 = c1115450f1Y;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Function2<Boolean, C1115450f1Y, Unit> function2 = aFLambdaS438S0000000_25;
                    long j2 = jElapsedRealtime;
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult = callScope2.getCallResult();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
                        Map<String, String> mapLIZIZ = t2.LIZIZ();
                        if (mapLIZIZ != null) {
                            size = mapLIZIZ.size();
                        } else {
                            size = 0;
                        }
                        HashMap map = new HashMap(size);
                        Map<String, String> mapLIZIZ2 = t2.LIZIZ();
                        if (mapLIZIZ2 != null) {
                            EmptyMap = new LinkedHashMap();
                            for (Map.Entry<String, String> entry : mapLIZIZ2.entrySet()) {
                                if (Intrinsics.areEqual(entry.getKey(), "material_type")) {
                                    EmptyMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        } else {
                            EmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        map.putAll(EmptyMap);
                        Integer numLJ = t2.LJ();
                        if (numLJ != null) {
                            iIntValue = numLJ.intValue();
                        } else {
                            iIntValue = -104;
                        }
                        ?? r4 = 0;
                        if (iIntValue == 0) {
                            try {
                                objCreateFailure = new Gson().toJson(t2);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.mo.MaterialSchemaConfigManager$getMaterialContinueResponse$1", "onex", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            C1115460f1Z.LIZIZ(0, jElapsedRealtime2, (String) objCreateFailure, map);
                            CrashlyticsWrapper.log(3, "MaterialSchemaLauncher", "requestPopupConfig SUCCESS, code:{" + iIntValue + "}, cost:{" + jElapsedRealtime2 + "}, logExtra:{" + map + '}');
                        } else {
                            try {
                                objCreateFailure2 = new Gson().toJson(t2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.ug.leg.mat.mo.MaterialSchemaConfigManager$getMaterialContinueResponse$1", "onex", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = null;
                            }
                            C1115460f1Z.LIZIZ(iIntValue, jElapsedRealtime2, (String) objCreateFailure2, map);
                            CrashlyticsWrapper.log(5, "MaterialSchemaLauncher", "requestPopupConfig FAILED, code:{" + iIntValue + "}, cost:{" + jElapsedRealtime2 + "}, logExtra:{" + map + '}');
                        }
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, t2);
                            r4 = Unit.INSTANCE;
                        }
                        callResult.value = r4;
                    }
                    callScope2.getCallResult();
                }
            });
            return;
        }
        CrashlyticsWrapper.log(5, "MaterialSchemaConfigManager", "requestNetwork REJECTED, duplex.");
    }

    public static void LIZ(final InterfaceC1115620f1p interfaceC1115620f1p, final int i, final Object obj, int i2) {
        boolean z;
        if ((i2 & 4) != 0) {
            obj = null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyCallback code={");
            sb.append(i);
            sb.append("}, data={");
            sb.append(obj);
            sb.append('}');
            CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyCallback code={");
            sb2.append(i);
            sb2.append('}');
            CrashlyticsWrapper.log(5, "MaterialSchemaConfigManager", StringBuilderCache.release(sb2));
        }
        if (z) {
            LJFF.post(new Runnable(interfaceC1115620f1p, i, obj) { // from class: X.0f1n
                public CallbackRunnable _d_p;
                public final /* synthetic */ InterfaceC1115620f1p<Object> a;
                public final /* synthetic */ Object b;

                {
                    this.b = obj;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onResult(this.b);
                }
            });
        } else {
            interfaceC1115620f1p.onResult(obj);
        }
    }

    public static void LIZIZ(RequestMode mode, InterfaceC1115620f1p callback, InterfaceC1115610f1o dataFilter, long j, int i) {
        if ((i & 8) != 0) {
            j = 30000;
        }
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(dataFilter, "dataFilter");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPopupConfig, mode:{");
        sb.append(mode);
        sb.append("}, timeout:{");
        sb.append(j);
        sb.append("}, networkRequestDelay:{");
        sb.append(0L);
        sb.append('}');
        CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", StringBuilderCache.release(sb));
        RequestMode requestMode = RequestMode.ONLY_CACHE;
        if (mode == requestMode || mode == RequestMode.PREFER_CACHE) {
            C1115450f1Y c1115450f1Y = LIZ;
            boolean z = false;
            if (c1115450f1Y != null) {
                CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", "requestPopupConfig, reuse cache");
                dataFilter.LIZ(c1115450f1Y);
                LIZ(callback, 0, c1115450f1Y, 8);
                return;
            } else {
                if (mode == requestMode) {
                    z = true;
                }
                CrashlyticsWrapper.log(5, "MaterialSchemaConfigManager", "requestPopupConfig, no cache");
                if (z) {
                    LIZ(callback, -101, null, 12);
                    return;
                }
            }
        }
        final C1115580f1l c1115580f1l = new C1115580f1l(mode, callback, dataFilter, RangesKt___RangesKt.coerceAtLeast(j - (SystemClock.elapsedRealtime() - jElapsedRealtime), 100L));
        synchronized (LIZJ) {
            ((ArrayList) LIZIZ).add(c1115580f1l);
        }
        long j2 = c1115580f1l.LJ;
        if (j2 > 0) {
            TransmitHandler transmitHandler = LJFF;
            Runnable runnable = new Runnable() { // from class: X.0f1m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zRemove;
                    int i2;
                    Object obj = MaterialSchemaConfigManager.LIZJ;
                    C1115580f1l c1115580f1l2 = c1115580f1l;
                    synchronized (obj) {
                        zRemove = ((ArrayList) MaterialSchemaConfigManager.LIZIZ).remove(c1115580f1l2);
                    }
                    if (zRemove) {
                        if (TextUtils.isEmpty(MaterialSchemaConfigManager.LIZLLL)) {
                            i2 = -102;
                        } else {
                            i2 = -103;
                        }
                        MaterialSchemaConfigManager.LIZ(c1115580f1l.LIZIZ, i2, null, 12);
                        return;
                    }
                    CrashlyticsWrapper.log(5, "MaterialSchemaConfigManager", "onRequestTimeout but request not found.");
                }
            };
            c1115580f1l.LJFF = runnable;
            transmitHandler.postDelayed(runnable, j2);
        }
        if (!TextUtils.isEmpty(LIZLLL)) {
            LIZJ(0L);
        } else {
            CrashlyticsWrapper.log(5, "MaterialSchemaConfigManager", "requestPopupConfig, pend network request. waiting for did");
        }
    }
}
