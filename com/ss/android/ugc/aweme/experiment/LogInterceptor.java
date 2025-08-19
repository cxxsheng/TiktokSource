package com.ss.android.ugc.aweme.experiment;

import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer;
import com.ss.android.ugc.aweme.loginterceptor.PerformanceLogOpt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LogInterceptor {
    public static final List<AbstractConfigContainer> LIZ;
    public static final TransmitHandler LIZIZ;
    public static final Map<String, LogInterceptorInfo> LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Map] */
    static {
        ?? EmptyMap;
        List<AbstractConfigContainer> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractConfigContainer[]{AppLogOptAB.LIZJ, PerformanceLogOpt.LIZJ});
        LIZ = listListOf;
        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("AppLogInterceptorThread", 1);
        LIZJ = new LinkedHashMap();
        LIZLLL = LazyKt__LazyJVMKt.lazy((LogInterceptor$samplingDid$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.LogInterceptor$samplingDid$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                boolean z;
                String deviceId = DeviceRegisterManager.getDeviceId();
                long j = -1;
                if (deviceId != null) {
                    if (deviceId.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && StringsKt__StringNumberConversionsKt.toLongOrNull(deviceId) != null) {
                        try {
                            j = Long.parseLong(deviceId) % 10000;
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.LogInterceptor$samplingDid$2", "inv1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                    }
                }
                return Long.valueOf(j);
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(738));
        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
        TransmitHandler transmitHandler = new TransmitHandler(handlerThreadObtainReuseHandlerThreadForASM.getLooper());
        QmiHandler.setName2(transmitHandler, "LogInterceptor_<clinit>_handler");
        LIZIZ = transmitHandler;
        for (AbstractConfigContainer abstractConfigContainer : listListOf) {
            if (((Boolean) abstractConfigContainer.LIZIZ.getValue()).booleanValue()) {
                Map map = LIZJ;
                map.putAll(abstractConfigContainer.LIZ());
                String string = abstractConfigContainer.LJ().getString(abstractConfigContainer.LIZLLL(), "");
                Intrinsics.checkNotNull(string);
                if (string.length() == 0) {
                    EmptyMap = MapsKt__MapsKt.emptyMap();
                } else {
                    try {
                        List list = (List) GsonUtil.getGson().fromJson(string, new TypeToken<List<? extends LogInterceptorInfo>>() { // from class: X.0iiE
                        }.getType());
                        if (list != null) {
                            EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                            for (Object obj : list) {
                                String event = ((LogInterceptorInfo) obj).getEvent();
                                if (event == null) {
                                    event = "";
                                }
                                EmptyMap.put(event, obj);
                            }
                        } else {
                            EmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log50.abs97", "grem1ma", "java/lang/Exception", ProfileManager.VERSION);
                        EmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                }
                map.putAll(EmptyMap);
            }
        }
    }

    @JvmStatic
    public static final boolean LIZ(final String str, JSONObject jSONObject) {
        if (!((Boolean) LJ.getValue()).booleanValue() || str == null || jSONObject == null) {
            return false;
        }
        LogInterceptorInfo logInterceptorInfo = (LogInterceptorInfo) ((LinkedHashMap) LIZJ).get(str);
        if (((Number) LIZLLL.getValue()).longValue() < 0 || logInterceptorInfo == null) {
            return false;
        }
        Set<String> cuttingProperties = logInterceptorInfo.getCuttingProperties();
        if (cuttingProperties != null && !cuttingProperties.isEmpty()) {
            for (String str2 : cuttingProperties) {
                if (str2 != null) {
                    jSONObject.remove(str2);
                }
            }
        }
        if (((Number) LIZLLL.getValue()).longValue() < logInterceptorInfo.getSampling()) {
            return false;
        }
        if (logInterceptorInfo.getTransferStorage()) {
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LIZIZ.post(new Runnable() { // from class: X.0Uc6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALog.i(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            });
        }
        return true;
    }
}
