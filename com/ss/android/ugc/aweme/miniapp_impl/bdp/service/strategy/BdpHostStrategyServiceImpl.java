package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy;

import X.AnonymousClass1373;
import X.C19929212rX;
import X.C19940212tJ;
import X.C912470ZkA;
import X.InterfaceC1013140cMX;
import X.InterfaceC1279060jHR;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.IArtSorterService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYModelInfo;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYRequestConfig;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.WatsonDeviceStatus;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS162S0400000_44;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpHostStrategyServiceImpl implements BdpAppStrategyService {
    public static final BdpHostInfo b;
    public static final String c;
    public static final IPitayaCore d;
    public static volatile boolean e;
    public IArtSorterService.ArtSorterConfig a;

    /* loaded from: classes35.dex */
    public static final class a {
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[BdpAppStrategyService.modelType.values().length];
            try {
                iArr[BdpAppStrategyService.modelType.FEED_MP_CTR_PROB.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.str.BdpHostStrategyServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public static final class c implements BiConsumer {
        public final /* synthetic */ Function2 LIZ;

        public c(Function2 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.LIZ = function;
        }

        @Override // java.util.function.BiConsumer
        public final /* synthetic */ void accept(Object obj, Object obj2) {
            this.LIZ.invoke(obj, obj2);
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final int getActiveUser() {
        PortraitCenterService.LJIIJ.getClass();
        return C19929212rX.LIZ.getPortraitAsInt("mp_activeness_except_xtg", -1);
    }

    static {
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        b = hostInfo;
        String AID = hostInfo.getAppId();
        c = AID;
        Intrinsics.checkNotNullExpressionValue(AID, "AID");
        d = PitayaCoreFactory.getCore(AID);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final int getActiveUserForColdBoot() {
        MLDataCenterService.Companion.getClass();
        ConcurrentHashMap<String, String> concurrentHashMapFetchStrategyPortraitsForColdBoot = C19940212tJ.LIZ.fetchStrategyPortraitsForColdBoot("experience.mini_app_anchor_preload_android");
        int i = -1;
        if (concurrentHashMapFetchStrategyPortraitsForColdBoot != null) {
            try {
                String str = concurrentHashMapFetchStrategyPortraitsForColdBoot.get("mp_activeness_except_xtg");
                if (str != null) {
                    i = Integer.parseInt(str);
                    return i;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.se.str.bdp47", "gact2usfocol3boo1", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("BdpHostStrategyServiceImpl", th);
            }
        }
        return i;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final boolean isPitayaReady() {
        boolean zIsReady = d.isReady();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is pitaya sdk ready: ");
        sb.append(zIsReady);
        BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
        return zIsReady;
    }

    public final void init() {
        if (e) {
            return;
        }
        final Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        if (!ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            return;
        }
        synchronized (this) {
            if (e) {
                return;
            }
            HostSetupWatcher hostSetupWatcher = HostSetupWatcher.INSTANCE;
            if (hostSetupWatcher.isHostSetup()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initPitaya under host setup for ");
                sb.append(c);
                BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
                LIZIZ(application);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initPitaya without host setup for ");
                sb2.append(c);
                BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
                hostSetupWatcher.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$init$1$1
                    @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                    public void onHostSetup(boolean z) {
                        if (z) {
                            BdpHostStrategyServiceImpl bdpHostStrategyServiceImpl = this.this$0;
                            Application application2 = application;
                            bdpHostStrategyServiceImpl.getClass();
                            BdpHostStrategyServiceImpl.LIZIZ(application2);
                        }
                    }
                });
            }
            e = true;
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final JSONObject getCurrentPythiaScore() throws JSONException {
        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ == null) {
            return new JSONObject();
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("pythia_main", interfaceC1279060jHRLIZ.LIZIZ()), TuplesKt.to("pythia_power", interfaceC1279060jHRLIZ.LIZLLL()), TuplesKt.to("pythia_memory", interfaceC1279060jHRLIZ.getMemory()), TuplesKt.to("pythia_compute", interfaceC1279060jHRLIZ.LIZJ()), TuplesKt.to("pythia_network", interfaceC1279060jHRLIZ.LIZ()));
        JSONObject jSONObject = new JSONObject();
        for (String str : mapMapOf.keySet()) {
            InterfaceC1013140cMX interfaceC1013140cMX = (InterfaceC1013140cMX) mapMapOf.get(str);
            JSONObject jSONObject2 = new JSONObject();
            if (interfaceC1013140cMX != null) {
                try {
                    jSONObject2.put("recent_value", Float.valueOf(interfaceC1013140cMX.LIZIZ())).put("stable_value", Float.valueOf(interfaceC1013140cMX.LIZ())).put("instant_value", Float.valueOf(interfaceC1013140cMX.LIZJ()));
                    jSONObject.put(str, jSONObject2);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.str.py", "gdevsta", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getDeviceStatus() ");
                    sb.append(e2);
                    BdpLogger.e("PythiaDeviceStatus", StringBuilderCache.release(sb));
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("device status is ");
        sb2.append(jSONObject);
        BdpLogger.i("PythiaDeviceStatus", StringBuilderCache.release(sb2));
        return jSONObject;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final JSONObject getCurrentWatson() {
        Lazy lazy = WatsonDeviceStatus.LIZ;
        if (System.currentTimeMillis() >= WatsonDeviceStatus.LIZJ && WatsonDeviceStatus.LIZ() != null) {
            WatsonDeviceStatus.LIZ().LJIIJJI();
            WatsonDeviceStatus.LIZLLL.LJFF = WatsonDeviceStatus.LIZ().LJI();
            WatsonDeviceStatus.LIZJ = System.currentTimeMillis() + WatsonDeviceStatus.LIZIZ;
        }
        if (WatsonDeviceStatus.LIZ() != null) {
            WatsonDeviceStatus.a aVar = WatsonDeviceStatus.LIZLLL;
            aVar.LIZLLL = WatsonDeviceStatus.LIZ().LIZ();
            aVar.LIZJ = WatsonDeviceStatus.LIZ().getBatteryLevel();
            aVar.LJ = WatsonDeviceStatus.LIZ().LIZJ();
            aVar.LIZIZ = WatsonDeviceStatus.LIZ().LIZIZ();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                WatsonDeviceStatus.a aVar2 = WatsonDeviceStatus.LIZLLL;
                jSONObject.put("is_charing", aVar2.LIZLLL).put("cpu_hardware_name", aVar2.LIZ).put("battery_level", aVar2.LIZJ).put("system_cpu_usage", aVar2.LJFF).put("is_power_save_mode", aVar2.LJ).put("battery_temperature", Float.valueOf(aVar2.LIZIZ));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("device status is ");
                sb.append(jSONObject);
                BdpLogger.i("WatsonDeviceStatus", StringBuilderCache.release(sb));
                return jSONObject;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.str.wat13", "gdevsta", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getDeviceStatus() ");
                sb2.append(e2);
                BdpLogger.e("WatsonDeviceStatus", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("device status is ");
                sb3.append(jSONObject);
                BdpLogger.i("WatsonDeviceStatus", StringBuilderCache.release(sb3));
                return jSONObject;
            }
        } catch (Throwable th) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("device status is ");
            sb4.append(jSONObject);
            BdpLogger.i("WatsonDeviceStatus", StringBuilderCache.release(sb4));
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final JSONObject getCurrentLoadAvg() throws Throwable {
        JSONObject jSONObject;
        BufferedReader bufferedReader;
        float fFloatValue;
        float fFloatValue2;
        a.C0318a c0318a = com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZJ;
        a.C0318a c0318a2 = com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZ;
        if (jCurrentTimeMillis >= j) {
            BufferedReader bufferedReader2 = null;
            bufferedReader2 = null;
            BufferedReader bufferedReader3 = null;
            try {
                try {
                    Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "uptime");
                    Intrinsics.checkNotNullExpressionValue(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec, "exec(...)");
                    bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()));
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                }
            } catch (IOException e2) {
                e = e2;
            }
            try {
                String line = bufferedReader.readLine();
                if (line != null && StringsKt__StringsKt.contains$default((CharSequence) line, (CharSequence) "load average: ", false, 2, (Object) null)) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.substringAfter$default(line, "load average: ", (String) null, 2, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() != 3) {
                        c0318a2.LJ = false;
                        bufferedReader.close();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("device status ");
                        sb.append(c0318a2);
                        BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb));
                        bufferedReader2 = listSplit$default;
                    } else {
                        com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZJ = System.currentTimeMillis() + com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZIZ;
                        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
                        float fFloatValue3 = 0.0f;
                        if (floatOrNull != null) {
                            fFloatValue = floatOrNull.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        c0318a2.LIZ = fFloatValue;
                        Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
                        if (floatOrNull2 != null) {
                            fFloatValue2 = floatOrNull2.floatValue();
                        } else {
                            fFloatValue2 = 0.0f;
                        }
                        c0318a2.LIZIZ = fFloatValue2;
                        Float floatOrNull3 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(2)).toString());
                        if (floatOrNull3 != null) {
                            fFloatValue3 = floatOrNull3.floatValue();
                        }
                        c0318a2.LIZJ = fFloatValue3;
                        c0318a2.LJ = true;
                        bufferedReader.close();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("device status ");
                        sb2.append(c0318a2);
                        BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb2));
                        bufferedReader2 = listSplit$default;
                    }
                } else {
                    c0318a2.LJ = false;
                    bufferedReader.close();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("device status ");
                    sb3.append(c0318a2);
                    BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb3));
                }
            } catch (IOException e3) {
                e = e3;
                bufferedReader3 = bufferedReader;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.str.loa8", "loa7avg", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("LoadAvg() ");
                sb4.append(e);
                BdpLogger.e("LoadAvgDeviceStatus", StringBuilderCache.release(sb4));
                if (bufferedReader3 != null) {
                    bufferedReader3.close();
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("device status ");
                sb5.append(c0318a2);
                BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb5));
                bufferedReader2 = bufferedReader3;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_valid", c0318a2.LJ).put("one_minute_score", Float.valueOf(c0318a2.LIZ)).put("cpu_processor_nums", c0318a2.LIZLLL).put("five_minutes_score", Float.valueOf(c0318a2.LIZIZ)).put("fifteen_minutes_score", Float.valueOf(c0318a2.LIZJ));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("device status ");
                    sb6.append(jSONObject);
                    BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb6));
                    return jSONObject;
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.min.bd.se.str.loa8", "gdevsta", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("getDeviceStatus() ");
                    sb7.append(e4);
                    BdpLogger.e("LoadAvgDeviceStatus", StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("device status ");
                    sb8.append(jSONObject);
                    BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb8));
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("device status ");
                sb9.append(c0318a2);
                BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb9));
                throw th;
            }
        }
        jSONObject = new JSONObject();
        try {
            jSONObject.put("is_valid", c0318a2.LJ).put("one_minute_score", Float.valueOf(c0318a2.LIZ)).put("cpu_processor_nums", c0318a2.LIZLLL).put("five_minutes_score", Float.valueOf(c0318a2.LIZIZ)).put("fifteen_minutes_score", Float.valueOf(c0318a2.LIZJ));
            StringBuilder sb62 = StringBuilderCache.get();
            sb62.append("device status ");
            sb62.append(jSONObject);
            BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb62));
            return jSONObject;
        } catch (Throwable th3) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("device status ");
            sb10.append(jSONObject);
            BdpLogger.i("LoadAvgDeviceStatus", StringBuilderCache.release(sb10));
            throw th3;
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void downloadStrategyPackage(String strategyName) {
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        init();
        d.downloadPackage(strategyName, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl.downloadStrategyPackage.1
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Download success! result: ");
                    sb.append(pTYPackageInfo);
                    BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download fail! error: ");
                sb2.append(pTYError);
                BdpLogger.e("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void setLoadAvgValidTime(long j) {
        long j2;
        a.C0318a c0318a = com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZ;
        if (j > 0) {
            j2 = j * 1000;
        } else {
            j2 = 30000;
        }
        com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.a.LIZIZ = j2;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void updateStrategyPackage(String strategyName) {
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        init();
        d.requestUpdate(strategyName, new PTYRequestConfig(false, null), new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl.updateStrategyPackage.1
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Update success! result: ");
                    sb.append(pTYPackageInfo);
                    BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Update fail! error: ");
                sb2.append(pTYError);
                BdpLogger.e("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void setWatsonValidTime(long j) {
        long j2;
        Lazy lazy = WatsonDeviceStatus.LIZ;
        if (j > 0) {
            j2 = 1000 * j;
        } else {
            j2 = 30000;
        }
        WatsonDeviceStatus.LIZIZ = j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUpValidTime is ");
        sb.append(j);
        sb.append(" seconds. Device status is ");
        sb.append(WatsonDeviceStatus.LIZLLL);
        BdpLogger.i("WatsonDeviceStatus", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(Context context) {
        IPitayaCore iPitayaCore = d;
        String AID = c;
        Intrinsics.checkNotNullExpressionValue(AID, "AID");
        BdpHostInfo bdpHostInfo = b;
        String versionCode = bdpHostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "getVersionCode(...)");
        String channel = bdpHostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        iPitayaCore.setup(context, new PTYSetupInfo(AID, versionCode, channel, new PTYDIDCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$setUpPitaya$1
            @Override // com.bytedance.pitaya.api.PTYDIDCallback
            public String getDid() {
                String deviceId = BdpHostStrategyServiceImpl.b.getDeviceId("");
                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                return deviceId;
            }
        }, new PTYUIDCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$setUpPitaya$2
            @Override // com.bytedance.pitaya.api.PTYUIDCallback
            public String getUid() {
                return "null";
            }
        }, null, null, 2, true, null, 2, null, false, false, null), new PTYSetupCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$setUpPitaya$3
            @Override // com.bytedance.pitaya.api.PTYSetupCallback
            public void onResult(boolean z, PTYError pTYError) {
                BdpHostInfo bdpHostInfo2 = BdpHostStrategyServiceImpl.b;
                BdpHostStrategyServiceImpl.e = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setup success: ");
                sb.append(z);
                sb.append(", error: ");
                sb.append(pTYError);
                BdpLogger.w("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void setStrategyConfig(JSONObject jSONObject, boolean z) {
        setStrategyConfig(jSONObject, z, null);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final double getModelScore(BdpAppStrategyService.modelType modelType, String awemeId) {
        boolean z;
        ExtraInfoModel extraInfoModel;
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (awemeId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        double feed_miniprograme_ctr_prob = -1.0d;
        if (z) {
            return -1.0d;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(awemeId);
        if (awemeById != null && (extraInfoModel = awemeById.getExtraInfoModel()) != null && b.LIZ[modelType.ordinal()] == 1) {
            feed_miniprograme_ctr_prob = extraInfoModel.getFeed_miniprograme_ctr_prob();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getModelScore ");
        sb.append(feed_miniprograme_ctr_prob);
        sb.append(" for ");
        sb.append(awemeId);
        BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
        return feed_miniprograme_ctr_prob;
    }

    public static final class d implements BDImageXUploaderListener {
        public String LIZ;
        public boolean LIZIZ;
        public final /* synthetic */ ConcurrentLinkedQueue<String> LIZLLL;
        public final /* synthetic */ BdpHostImageXUploadListener LJ;
        public final /* synthetic */ Map<String, Object> LJFF;

        @Override // com.ss.bduploader.BDImageXUploaderListener
        public final int imageXUploadCheckNetState(int i, int i2) {
            return 0;
        }

        @Override // com.ss.bduploader.BDImageXUploaderListener
        public final void onLog(int i, int i2, String str) {
            String str2 = str;
            BdpHostStrategyServiceImpl bdpHostStrategyServiceImpl = BdpHostStrategyServiceImpl.this;
            long j = i2;
            if (str2 == null) {
                str2 = "";
            }
            bdpHostStrategyServiceImpl.LIZ(i, j, null, str2);
        }

        @Override // com.ss.bduploader.BDImageXUploaderListener
        public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
            Long lValueOf;
            String str;
            Long lValueOf2;
            if (i != 0) {
                String str2 = null;
                if (i != 6) {
                    if (i == 7) {
                        BdpHostStrategyServiceImpl.this.LIZ(i, j, bDImageXInfo, "imageX 单图上传失败");
                        ConcurrentLinkedQueue<String> concurrentLinkedQueue = this.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("失败");
                        if (bDImageXInfo != null) {
                            lValueOf2 = Long.valueOf(bDImageXInfo.mErrorCode);
                        } else {
                            lValueOf2 = null;
                        }
                        sb.append(lValueOf2);
                        sb.append('-');
                        if (bDImageXInfo != null) {
                            str2 = bDImageXInfo.mErrorMsg;
                        }
                        sb.append(str2);
                        concurrentLinkedQueue.add(StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                BdpHostStrategyServiceImpl.this.LIZ(i, j, bDImageXInfo, "imageX 单图上传完成");
                if (bDImageXInfo != null && (str = bDImageXInfo.mImageTosKey) != null && !StringsKt__StringsKt.isBlank(str)) {
                    this.LIZ = str;
                    return;
                }
                ConcurrentLinkedQueue<String> concurrentLinkedQueue2 = this.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("完成");
                if (bDImageXInfo != null) {
                    lValueOf = Long.valueOf(bDImageXInfo.mErrorCode);
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                sb2.append('-');
                if (bDImageXInfo != null) {
                    str2 = bDImageXInfo.mErrorMsg;
                }
                sb2.append(str2);
                concurrentLinkedQueue2.add(StringBuilderCache.release(sb2));
                return;
            }
            BdpHostStrategyServiceImpl.this.LIZ(i, j, bDImageXInfo, "imageX 图片上传流程结束");
            if (this.LIZIZ) {
                return;
            }
            if (this.LIZLLL.isEmpty()) {
                this.LJ.onResult(true, this.LIZ, "宿主 ImageX 上传完成。", this.LJFF);
            } else {
                BdpHostImageXUploadListener.DefaultImpls.onResult$default(this.LJ, false, this.LIZ, CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL, ";", null, null, 0, null, null, 62, null), null, 8, null);
            }
            this.LIZIZ = true;
        }

        public d(ConcurrentLinkedQueue<String> concurrentLinkedQueue, BdpHostImageXUploadListener bdpHostImageXUploadListener, Map<String, ? extends Object> map) {
            this.LIZLLL = concurrentLinkedQueue;
            this.LJ = bdpHostImageXUploadListener;
            this.LJFF = map;
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void pornCheck(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        BdpPool.runOnAsyncIfMain(new ALambdaS162S0400000_44(jSONObject, taskResultCallback, this, taskConfig, 6));
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void setStrategyConfig(JSONObject jSONObject, boolean z, Function0<? extends JSONObject> function0) {
        if (function0 != null) {
            LinkedList<Pair<Boolean, Function0<JSONObject>>> linkedList = StrategyManager.LIZJ;
            synchronized (linkedList) {
                linkedList.add(TuplesKt.to(Boolean.valueOf(z), function0));
            }
            return;
        }
        StrategyManager.LIZ(jSONObject, z);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void uploadImageByImageX(Map<String, ? extends Object> params, File picFile, BdpHostImageXUploadListener callback) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(picFile, "picFile");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("access_key_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = params.get("secret_access_key");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Object obj3 = params.get("session_token");
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Object obj4 = params.get("service_id");
        if (obj4 instanceof String) {
            str4 = (String) obj4;
        } else {
            str4 = null;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2) && str3 != null && !StringsKt__StringsKt.isBlank(str3) && str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            d dVar = new d(new ConcurrentLinkedQueue(), callback, params);
            BDImageXUploader bDImageXUploader = new BDImageXUploader();
            bDImageXUploader.setUploadDomain("imagex.bytedanceapi.com");
            bDImageXUploader.setTopAccessKey(str);
            bDImageXUploader.setTopSecretKey(str2);
            bDImageXUploader.setTopSessionToken(str3);
            bDImageXUploader.setServiceID(str4);
            bDImageXUploader.setFilePath(1, new String[]{picFile.getPath()});
            bDImageXUploader.setFileStoreKeys(1, new String[]{FilesKt__UtilsKt.getNameWithoutExtension(picFile)});
            bDImageXUploader.setEnableSkipMeta(true);
            bDImageXUploader.setEnableCommitUpload(false);
            bDImageXUploader.setListener(dVar);
            bDImageXUploader.start();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("宿主 ImageX 上报错误，鉴权信息获取失败。\nparams = ");
        sb.append(params);
        callback.onResult(false, null, StringBuilderCache.release(sb), params);
    }

    public final void LIZ(int i, long j, BDImageXInfo bDImageXInfo, String str) {
        String str2;
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        String str3;
        Object[] objArr = new Object[2];
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('\n');
        objArr[0] = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("what = ");
        sb2.append(i);
        sb2.append(", parameter = ");
        sb2.append(j);
        sb2.append(", mImageTosKey = ");
        String str4 = null;
        if (bDImageXInfo != null) {
            str2 = bDImageXInfo.mImageTosKey;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(", mFileIndex = ");
        if (bDImageXInfo != null) {
            numValueOf = Integer.valueOf(bDImageXInfo.mFileIndex);
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", mProgress = ");
        if (bDImageXInfo != null) {
            lValueOf = Long.valueOf(bDImageXInfo.mProgress);
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(", mErrorCode = ");
        if (bDImageXInfo != null) {
            lValueOf2 = Long.valueOf(bDImageXInfo.mErrorCode);
        } else {
            lValueOf2 = null;
        }
        sb2.append(lValueOf2);
        sb2.append(", mMetaInfo = ");
        if (bDImageXInfo != null) {
            str3 = bDImageXInfo.mMetaInfo;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(", mEncryptionMeta = ");
        if (bDImageXInfo != null) {
            str4 = bDImageXInfo.mEncryptionMeta;
        }
        sb2.append(str4);
        sb2.append('\n');
        objArr[1] = StringBuilderCache.release(sb2);
        BdpLogger.i("BdpHostStrategyServiceImpl", objArr);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void executeModel(final TaskConfig taskConfig, final TaskResultCallback taskResultCallback, final JSONObject jSONObject, Map<String, Bitmap> map) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (map != null) {
            map.forEach(new c(new ALambdaS959S0100000_22(jSONObject, 36)));
        }
        init();
        final JSONObject jSONObject2 = new JSONObject();
        final PTYTaskResultCallback pTYTaskResultCallback = new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$executeModel$ptyTaskResultCallback$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                StrategyError strategyError;
                JSONObject params2;
                String name;
                String version;
                String deployment;
                Integer numValueOf;
                Integer numValueOf2;
                List<PTYModelInfo> models;
                long jElapsedRealtime = -1;
                long jOptLong = jSONObject2.optLong("start_time", -1L);
                if (jOptLong != -1) {
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jOptLong;
                }
                jSONObject2.put("algorithm_duration", jElapsedRealtime);
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(taskConfig);
                sb.append(" inference result: ");
                String buildTime = null;
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                sb.append(params);
                sb.append(", error is ");
                sb.append(pTYError);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("BdpHostStrategyServiceImpl", objArr);
                TaskResultCallback taskResultCallback2 = taskResultCallback;
                if (taskResultCallback2 != null) {
                    if (pTYError == null) {
                        strategyError = null;
                    } else {
                        strategyError = new StrategyError(pTYError.getDomain(), pTYError.getCode(), pTYError.getSubCode(), pTYError.getSummary(), pTYError.getStacks());
                    }
                    if (pTYTaskData != null) {
                        params2 = pTYTaskData.getParams();
                    } else {
                        params2 = null;
                    }
                    JSONObject jSONObject3 = jSONObject2;
                    if (pTYPackageInfo != null) {
                        name = pTYPackageInfo.getName();
                        version = pTYPackageInfo.getVersion();
                        deployment = pTYPackageInfo.getDeployment();
                        numValueOf = Integer.valueOf(pTYPackageInfo.getTaskType());
                        numValueOf2 = Integer.valueOf(pTYPackageInfo.getFrom());
                        buildTime = pTYPackageInfo.getBuildTime();
                    } else {
                        name = null;
                        version = null;
                        deployment = null;
                        numValueOf = null;
                        numValueOf2 = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (pTYPackageInfo != null && (models = pTYPackageInfo.getModels()) != null) {
                        for (PTYModelInfo pTYModelInfo : models) {
                            arrayList.add(new C912470ZkA(pTYModelInfo.getName(), pTYModelInfo.getVersion(), pTYModelInfo.getEngineType(), pTYModelInfo.getModelGroup(), pTYModelInfo.getOriginModelPath()));
                        }
                    }
                    taskResultCallback2.onResult(z, strategyError, params2, jSONObject3, new PitayaPackageInfo(null, name, version, deployment, numValueOf, numValueOf2, buildTime, arrayList));
                }
            }
        };
        try {
            d.queryPackage(taskConfig.getKey(), new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$actualExecuteModel$1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                    String str;
                    String version;
                    String name;
                    String version2;
                    String deployment;
                    JSONObject jSONObject3 = jSONObject2;
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    jSONObject3.put("is_local_exist", str);
                    JSONObject jSONObject4 = jSONObject2;
                    if (pTYPackageInfo == null || (version = pTYPackageInfo.getVersion()) == null) {
                        version = "";
                    }
                    jSONObject4.put("package_version", version);
                    Object[] objArr = new Object[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(taskConfig.getKey());
                    sb.append(" queryPackage success: ");
                    sb.append(z);
                    sb.append(", \nerror is ");
                    sb.append(pTYError);
                    sb.append(", \npack_name: ");
                    String str2 = "null";
                    if (pTYPackageInfo == null || (name = pTYPackageInfo.getName()) == null) {
                        name = "null";
                    }
                    sb.append(name);
                    sb.append("\npack_version: ");
                    if (pTYPackageInfo == null || (version2 = pTYPackageInfo.getVersion()) == null) {
                        version2 = "null";
                    }
                    sb.append(version2);
                    sb.append("\npack_deployment: ");
                    if (pTYPackageInfo != null && (deployment = pTYPackageInfo.getDeployment()) != null) {
                        str2 = deployment;
                    }
                    sb.append(str2);
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.i("BdpHostStrategyServiceImpl", objArr);
                    if (z) {
                        IPitayaCore iPitayaCore = BdpHostStrategyServiceImpl.d;
                        String key = taskConfig.getKey();
                        PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
                        TaskConfig taskConfig2 = taskConfig;
                        iPitayaCore.runTask(key, pTYTaskData, new PTYTaskConfig(taskConfig2.b, taskConfig2.c, taskConfig2.d), pTYTaskResultCallback);
                        return;
                    }
                    pTYTaskResultCallback.onResult(false, pTYError, null, null);
                    IPitayaCore iPitayaCore2 = BdpHostStrategyServiceImpl.d;
                    String key2 = taskConfig.getKey();
                    final TaskConfig taskConfig3 = taskConfig;
                    iPitayaCore2.downloadPackage(key2, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$actualExecuteModel$1$onResult$1
                        @Override // com.bytedance.pitaya.api.PTYPackageCallback
                        public void onResult(boolean z2, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(taskConfig3.getKey());
                            sb2.append(" downloadPackage success: ");
                            sb2.append(z2);
                            sb2.append(", error is ");
                            sb2.append(pTYError2);
                            BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
                        }
                    });
                }
            });
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.str.bdp47", "actualExecuteModel", "java/lang/Exception", ProfileManager.VERSION);
            StrategyError.ErrorCode errorCode = StrategyError.ErrorCode.UNKNOWN_EXCEPTION;
            PTYError pTYError = new PTYError(StrategyError.Domain.BDP.getDomain(), errorCode.getCode(), errorCode.getCode(), e2.getMessage(), CollectionsKt__CollectionsJVMKt.listOf(Log.getStackTraceString(e2)));
            pTYTaskResultCallback.onResult(false, pTYError, null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(taskConfig.getKey());
            sb.append(" inference error: ");
            sb.append(pTYError);
            BdpLogger.e("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void inference(final TaskConfig taskConfig, TaskResultCallback taskResultCallback, final JSONObject jSONObject, boolean z) throws JSONException {
        StrategyError.ErrorCode errorCode;
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        init();
        final StrategyManager.Strategy strategy = StrategyManager.getStrategy(taskConfig.getKey(), z);
        final JSONObject jSONObject2 = new JSONObject();
        final BdpHostStrategyServiceImpl$getAdapterCallback$1 bdpHostStrategyServiceImpl$getAdapterCallback$1 = new BdpHostStrategyServiceImpl$getAdapterCallback$1(jSONObject2, strategy, taskResultCallback);
        try {
            if (strategy != null) {
                if (strategy.getEnable()) {
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    d.queryPackage(strategy.getName(), new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$preCheckAndActualInference$1
                        @Override // com.bytedance.pitaya.api.PTYPackageCallback
                        public void onResult(boolean z2, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                            String str;
                            String version;
                            String name;
                            String version2;
                            String deployment;
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            JSONObject jSONObject3 = jSONObject2;
                            if (z2) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            jSONObject3.put("is_local_exist", str);
                            JSONObject jSONObject4 = jSONObject2;
                            if (pTYPackageInfo == null || (version = pTYPackageInfo.getVersion()) == null) {
                                version = "";
                            }
                            jSONObject4.put("package_version", version);
                            jSONObject2.put("pkg_query_duration", jElapsedRealtime2);
                            Object[] objArr = new Object[1];
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strategy);
                            sb.append(" queryPackage success: ");
                            sb.append(z2);
                            sb.append(", \nerror is ");
                            sb.append(pTYError);
                            sb.append(", \npack_name: ");
                            String str2 = "null";
                            if (pTYPackageInfo == null || (name = pTYPackageInfo.getName()) == null) {
                                name = "null";
                            }
                            sb.append(name);
                            sb.append("\npack_version: ");
                            if (pTYPackageInfo == null || (version2 = pTYPackageInfo.getVersion()) == null) {
                                version2 = "null";
                            }
                            sb.append(version2);
                            sb.append("\npack_deployment: ");
                            if (pTYPackageInfo != null && (deployment = pTYPackageInfo.getDeployment()) != null) {
                                str2 = deployment;
                            }
                            sb.append(str2);
                            objArr[0] = StringBuilderCache.release(sb);
                            BdpLogger.i("BdpHostStrategyServiceImpl", objArr);
                            if (z2) {
                                jSONObject2.put("start_time", SystemClock.elapsedRealtime());
                                IPitayaCore iPitayaCore = BdpHostStrategyServiceImpl.d;
                                String name2 = strategy.getName();
                                PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
                                TaskConfig taskConfig2 = taskConfig;
                                iPitayaCore.runTask(name2, pTYTaskData, new PTYTaskConfig(taskConfig2.b, taskConfig2.c, taskConfig2.d), bdpHostStrategyServiceImpl$getAdapterCallback$1);
                                return;
                            }
                            bdpHostStrategyServiceImpl$getAdapterCallback$1.onResult(false, pTYError, null, null);
                            IPitayaCore iPitayaCore2 = BdpHostStrategyServiceImpl.d;
                            String name3 = strategy.getName();
                            final StrategyManager.Strategy strategy2 = strategy;
                            iPitayaCore2.downloadPackage(name3, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$preCheckAndActualInference$1$onResult$1
                                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                public void onResult(boolean z3, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strategy2);
                                    sb2.append(" downloadPackage success: ");
                                    sb2.append(z3);
                                    sb2.append(", error is ");
                                    sb2.append(pTYError2);
                                    BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
                                }
                            });
                        }
                    });
                    return;
                }
                errorCode = StrategyError.ErrorCode.STRATEGY_DISABLE;
            } else {
                errorCode = StrategyError.ErrorCode.STRATEGY_UNKNOWN;
            }
            PTYError pTYError = new PTYError(StrategyError.Domain.BDP.getDomain(), errorCode.getCode(), errorCode.getCode(), errorCode.name(), null);
            bdpHostStrategyServiceImpl$getAdapterCallback$1.onResult(false, pTYError, null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strategy);
            sb.append(" inference error: ");
            sb.append(pTYError);
            BdpLogger.e("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.str.bdp47", "pre1chandact3inf9", "java/lang/Exception", ProfileManager.VERSION);
            StrategyError.ErrorCode errorCode2 = StrategyError.ErrorCode.UNKNOWN_EXCEPTION;
            PTYError pTYError2 = new PTYError(StrategyError.Domain.BDP.getDomain(), errorCode2.getCode(), errorCode2.getCode(), e2.getMessage(), CollectionsKt__CollectionsJVMKt.listOf(Log.getStackTraceString(e2)));
            bdpHostStrategyServiceImpl$getAdapterCallback$1.onResult(false, pTYError2, null, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strategy);
            sb2.append(" inference error: ");
            sb2.append(pTYError2);
            BdpLogger.e("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void partialBlankCheck(Bitmap bitmap, TaskConfig taskConfig, JSONObject data, TaskResultCallback taskResultCallback, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        data.put("image", new PTYCvMat(bitmap, null));
        inference(taskConfig, taskResultCallback, data, z);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public final void inference(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, Map<String, Bitmap> bitmapsInput, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(bitmapsInput, "bitmapsInput");
        if (jSONObject != null) {
            Iterator<T> it = bitmapsInput.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.put((String) entry.getKey(), new PTYCvMat((Bitmap) entry.getValue(), null));
            }
        }
        inference(taskConfig, taskResultCallback, jSONObject, z);
    }
}
