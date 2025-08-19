package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import O.O;
import X.C2319031FjG;
import X.C3056010h;
import X.C962430b2k;
import bolts.Continuation;
import bolts.Task;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableNormalSplashVideoPrerender;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashFixBDFileSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBackUpSaveStrategy;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdPreventRepeatShow;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAwemeRealtimeDataSaveDelay;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashSmartStartUpAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashSmartStartUpModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.api.SplashAdApi;
import com.bytedance.ies.ugc.aweme.commercialize.splash.api.SplashAdApiHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.EnableCustomExecutorEmptySubmitAB;
import com.ss.android.ugc.aweme.experiment.EnableSplashAdKevaAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdInitParamsDependManager {
    public static C962430b2k LIZJ;
    public static final SplashAdInitParamsDependManager LIZ = new SplashAdInitParamsDependManager();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Map<String, ExecutorService> LIZLLL = new LinkedHashMap();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$splashAdSettingsJson$2) new Function0<JSONObject>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$splashAdSettingsJson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
            Object obj;
            try {
                JsonObject jsonObject = (JsonObject) SettingsManager.getInstance().getValueSafely("splash_ad_sdk_settings", JsonObject.class, C3056010h.LIZ);
                if (jsonObject == null) {
                    jsonObject = new JsonObject();
                }
                JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonObject);
                SplashAdInitParamsDependManager splashAdInitParamsDependManager = SplashAdInitParamsDependManager.LIZ;
                Intrinsics.checkNotNull(jSONObjectLIZIZ);
                SplashAdInitParamsDependManager.LIZIZ(jSONObjectLIZIZ);
                Result.m1866constructorimpl(jSONObjectLIZIZ);
                obj = jSONObjectLIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.SplashAdInitParamsDependManager$splashAdSettingsJson$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            Object obj2 = obj;
            if (thM1869exceptionOrNullimpl != null) {
                JSONObject jSONObject = new JSONObject();
                SplashAdInitParamsDependManager splashAdInitParamsDependManager2 = SplashAdInitParamsDependManager.LIZ;
                SplashAdInitParamsDependManager.LIZIZ(jSONObject);
                obj2 = jSONObject;
            }
            return (JSONObject) obj2;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(103));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$enableSplashFirstShowRetrieval$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$enableSplashFirstShowRetrieval$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            int intValue;
            boolean z = false;
            try {
                intValue = SettingsManager.getInstance().getIntValue("is_enable_splash_first_show_retrieval", 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ab.ena12", "g", "java/lang/Exception", ProfileManager.VERSION);
                intValue = 0;
            }
            if (intValue == 1) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            boolValueOf.booleanValue();
            return boolValueOf;
        }
    });
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(101));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$stockDelayTime$2) new Function0<Long>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$stockDelayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Object objCreateFailure;
            long longValue;
            try {
                try {
                    longValue = SettingsManager.getInstance().getLongValue("splash_stock_delay_millis_time", 2000L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ab.spl41", "g", "java/lang/Exception", ProfileManager.VERSION);
                    longValue = 2000;
                }
                objCreateFailure = Long.valueOf(longValue);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.SplashAdInitParamsDependManager$stockDelayTime$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 2000L;
            }
            ((Number) objCreateFailure).longValue();
            return (Long) objCreateFailure;
        }
    });
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(102));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$preloadDelay$2) new Function0<Long>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$preloadDelay$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue = 0;
            try {
                if (!C2319031FjG.LJ()) {
                    longValue = SettingsManager.getInstance().getLongValue("splash_preload_delay", 0L);
                } else {
                    longValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ab.spl50", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Long.valueOf(longValue);
        }
    });
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(59));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$supportVideoEngine$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$supportVideoEngine$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("splash_ad_support_video_engine", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.spl53", "g", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(100));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$safeCachePath$2) new Function0<String>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$safeCachePath$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Lazy lazy = EnableSplashFixBDFileSettings.LIZ;
            if (((Boolean) EnableSplashFixBDFileSettings.LIZ.getValue()).booleanValue()) {
                return new BdFile("y+6T0e/qfIqkZDbYHfFiN/8XI5L6pbEB5d+bZ2FLxi1E6LD99U2nMuPAf3+DWDgxGdw=").getAbsolutePath();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()));
            sb.append("/commercialize/splashCache");
            return StringBuilderCache.release(sb);
        }
    });
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$udpAddress$2) new Function0<List<? extends String>>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$udpAddress$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            Object objCreateFailure;
            List<? extends String> listAsList;
            Object obj = null;
            try {
                objCreateFailure = (String[]) SettingsManager.getInstance().getValueSafely("splash_switch_server_list", String[].class, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.spl48", "g", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Object[] objArr = (Object[]) obj;
            if (objArr != null && (listAsList = ArraysKt___ArraysJvmKt.asList(objArr)) != null) {
                return listAsList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    });
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy((SplashAdInitParamsDependManager$enableSetUdpSwitchAddrList$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager$enableSetUdpSwitchAddrList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean z;
            SplashAdServices.LJ().LJFF();
            SplashAdInitParamsDependManager splashAdInitParamsDependManager = SplashAdInitParamsDependManager.LIZ;
            try {
                new StringBuilder();
                objCreateFailure = Boolean.valueOf(new File(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath(), "/stopUdpFlagFile")).exists());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.spl62", "isstoudflafiexi1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (!((Boolean) objCreateFailure).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (EnableSplashAdKevaAB.LIZ() && !jSONObject.has("enable_keva") && EnableSplashAdKevaAB.LIZ() && Keva.isRepoPorted("splash_ad_sp")) {
            jSONObject.put("enable_keva", 1);
            jSONObject.put("enable_kv_double_write", 1);
        }
        jSONObject.put("key_enable_new_origin_interface", 1);
        SplashSmartStartUpModel splashSmartStartUpModel = (SplashSmartStartUpModel) SplashSmartStartUpAb.LIZIZ.getValue();
        jSONObject.put("key_disable_regular_request_config", splashSmartStartUpModel.getDisableRegularSplashRequest());
        jSONObject.put("key_smart_request_replace_one_hot_request", splashSmartStartUpModel.getReplaceOneHotRequest());
        jSONObject.put("key_aweme_realtime_data_save_delay", ((Number) SplashAwemeRealtimeDataSaveDelay.LIZ.getValue()).longValue());
        jSONObject.put("key_prevent_repeat_show", ((Boolean) SplashAdPreventRepeatShow.LIZ.getValue()).booleanValue() ? 1 : 0);
        jSONObject.put("key_video_splash_prerender", ((Boolean) EnableNormalSplashVideoPrerender.LIZIZ.getValue()).booleanValue() ? 1 : 0);
        jSONObject.put("key_download_fallback_just_when_fail", ((Number) SplashAdBackUpSaveStrategy.LIZ.getValue()).intValue());
    }

    public final void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (this) {
            if (atomicBoolean.get()) {
                return;
            }
            C962430b2k c962430b2k = new C962430b2k(type);
            ((Boolean) LJFF.getValue()).booleanValue();
            ((Boolean) LJII.getValue()).booleanValue();
            ((Number) LJIIIIZZ.getValue()).longValue();
            ((Boolean) LJIIIZ.getValue()).booleanValue();
            ((Number) LJIIJ.getValue()).longValue();
            ((Boolean) LJIIJJI.getValue()).booleanValue();
            ((Boolean) LJIIL.getValue()).booleanValue();
            ((Boolean) LJIILIIL.getValue()).booleanValue();
            Object value = LJIILJJIL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Intrinsics.checkNotNullParameter((String) value, "<set-?>");
            c962430b2k.LIZIZ = (List) LJIILL.getValue();
            ((Boolean) LJIILLIIL.getValue()).booleanValue();
            LIZJ = c962430b2k;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.SplashNetOptAB", "g", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!ABManager.getInstance().getBooleanValue(true, "splash_deprecated_net_opt", 31744, false)) {
                C962430b2k c962430b2k2 = LIZJ;
                if (c962430b2k2 != null) {
                    Object value2 = SplashAdApiHelper.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    c962430b2k2.LIZJ = (SplashAdApi) value2;
                }
            }
            Task.delay(5000L).continueWith(new Continuation() { // from class: X.0jhO
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (EnableSplashAdKevaAB.LIZ() && !Keva.isRepoPorted("splash_ad_sp")) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "splash_ad_sp", 0);
                    }
                    return Unit.INSTANCE;
                }
            });
            if (((Boolean) LJIILIIL.getValue()).booleanValue()) {
                Map<String, ExecutorService> map = LIZLLL;
                ThreadPoolType threadPoolType = ThreadPoolType.FIXED;
                ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(threadPoolType);
                builderNewBuilder.LIZIZ = "SplashScheduleDispatcher";
                builderNewBuilder.nThread(1);
                ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
                Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
                map.put("SplashScheduleDispatcher", executorServiceCreateExecutor);
                ThreadPoolOptions.Builder builderNewBuilder2 = ThreadPoolOptions.newBuilder(threadPoolType);
                builderNewBuilder2.LIZIZ = "SplashTrackDispatcher";
                builderNewBuilder2.nThread(1);
                ExecutorService executorServiceCreateExecutor2 = ThreadPoolHelper.createExecutor(builderNewBuilder2.build());
                Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor2, "createExecutor(...)");
                map.put("SplashTrackDispatcher", executorServiceCreateExecutor2);
                if (((Number) EnableCustomExecutorEmptySubmitAB.LIZ.getValue()).intValue() == 1) {
                    ExecutorService executorService = (ExecutorService) ((LinkedHashMap) map).get("SplashScheduleDispatcher");
                    if (executorService != null) {
                        executorService.submit(new Runnable() { // from class: X.18Wx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        });
                    }
                    ExecutorService executorService2 = (ExecutorService) ((LinkedHashMap) map).get("SplashTrackDispatcher");
                    if (executorService2 != null) {
                        executorService2.submit(new Runnable() { // from class: X.18Wy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        });
                    }
                }
            }
            LIZIZ.set(true);
        }
    }
}
