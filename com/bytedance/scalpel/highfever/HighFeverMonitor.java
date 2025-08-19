package com.bytedance.scalpel.highfever;

import X.C0ITO;
import X.C1274430j9y;
import X.InterfaceC1276120jCh;
import X.RunnableC1274030j9K;
import X.RunnableC1274420j9x;
import X.RunnableC1274440j9z;
import X.RunnableC1274900jAj;
import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioManager;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.MethodStackType;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelBlockGcCollector;
import com.bytedance.libcore.perfcollector.ScalpelCpuPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelRunnablePerfCollector;
import com.bytedance.libcore.perfcollector.perflistener.ScalpelCpuPerfListenerManager;
import com.bytedance.libcore.utils.Utils;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.highfever.HighFeverModel;
import com.bytedance.scalpel.highfever.HighFeverMonitor;
import com.bytedance.scalpel.highfever.IHighFeverApi;
import com.bytedance.scalpel.protos.CpuExceptionStackMsg;
import com.bytedance.scalpel.protos.CustomInfo;
import com.bytedance.scalpel.protos.DeviceInfo;
import com.bytedance.scalpel.protos.GcCountInfo;
import com.bytedance.scalpel.protos.HighFever;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import com.bytedance.scalpel.protos.PowerInfoMsg;
import com.bytedance.scalpel.protos.TrafficInfo;
import com.bytedance.scalpel.umw_wrapper.UnwHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class HighFeverMonitor {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static C1274430j9y LIZLLL;
    public static float LIZJ = 100.0f;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(235));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(236));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(238));
    public static final RunnableC1274420j9x LJII = new Runnable() { // from class: X.0j9x
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Float fValueOf;
            float f;
            float f2;
            String strLIZIZ;
            InterfaceC1276120jCh interfaceC1276120jChLIZIZ = HighFeverMonitor.LIZIZ();
            if (interfaceC1276120jChLIZIZ == null) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(interfaceC1276120jChLIZIZ.LIZIZ());
            }
            float fFloatValue = fValueOf.floatValue();
            if (HighFeverMonitor.LIZIZ) {
                PowerInfoMsg.Builder builder = new PowerInfoMsg.Builder();
                builder.time = Long.valueOf(System.currentTimeMillis());
                builder.battery_temperature = Integer.valueOf((int) (fFloatValue * 100));
                C1273370j8G.LIZ.getClass();
                C1273400j8J c1273400j8JLIZ = C1273370j8G.LIZ();
                if (c1273400j8JLIZ == null || (strLIZIZ = c1273400j8JLIZ.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                builder.scene = strLIZIZ;
                ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJ.getValue()).add(builder.build());
            } else {
                C1274430j9y c1274430j9y = HighFeverMonitor.LIZLLL;
                if (c1274430j9y == null) {
                    f = 100.0f;
                } else {
                    f = c1274430j9y.LIZ;
                }
                if (fFloatValue >= f) {
                    HighFeverMonitor.LIZIZ = true;
                    HighFeverMonitor.LIZLLL().LIZ = System.currentTimeMillis();
                    HighFeverMonitor.LIZLLL().LIZIZ = SystemClock.uptimeMillis();
                    HighFeverModel highFeverModelLIZLLL = HighFeverMonitor.LIZLLL();
                    highFeverModelLIZLLL.getClass();
                    boolean z = LightLeakCanary.LIZ;
                    String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
                    Intrinsics.checkExpressionValueIsNotNull(runtimeStat, "Debug.getRuntimeStat(\"art.gc.gc-count\")");
                    highFeverModelLIZLLL.LJIIJ = Long.parseLong(runtimeStat);
                    String runtimeStat2 = Debug.getRuntimeStat("art.gc.gc-time");
                    Intrinsics.checkExpressionValueIsNotNull(runtimeStat2, "Debug.getRuntimeStat(\"art.gc.gc-time\")");
                    highFeverModelLIZLLL.LJIIJJI = Long.parseLong(runtimeStat2);
                    highFeverModelLIZLLL.LJIILJJIL = LightLeakCanary.LIZIZ();
                    highFeverModelLIZLLL.LJIILL = LightLeakCanary.LIZJ();
                    C1274430j9y c1274430j9y2 = HighFeverMonitor.LIZLLL;
                    if (c1274430j9y2 == null) {
                        f2 = 2.0f;
                    } else {
                        f2 = c1274430j9y2.LIZIZ;
                    }
                    HighFeverMonitor.LIZJ = fFloatValue + f2;
                    C0ITO c0ito = C0ITO.LIZ;
                    c0ito.LIZ().postDelayed(HighFeverMonitor.LJIIJ, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    Handler handlerLIZ = c0ito.LIZ();
                    RunnableC1274900jAj runnableC1274900jAj = HighFeverMonitor.LJIIIIZZ;
                    C1274430j9y c1274430j9y3 = HighFeverMonitor.LIZLLL;
                    Intrinsics.checkNotNull(c1274430j9y3);
                    handlerLIZ.postDelayed(runnableC1274900jAj, c1274430j9y3.LIZJ);
                }
            }
            if (HighFeverMonitor.LIZ) {
                C0ITO.LIZ.LIZ().postDelayed(this, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
    };
    public static final RunnableC1274900jAj LJIIIIZZ = new Runnable() { // from class: X.0jAj
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
            Method declaredMethod;
            Method declaredMethod2;
            int iIntValue;
            ContentResolver contentResolver;
            int i;
            Object systemService;
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            int iLJ;
            AudioManager audioManager;
            long j;
            boolean z = HighFeverMonitor.LIZ;
            HighFeverMonitor.LIZIZ = false;
            InterfaceC1276120jCh interfaceC1276120jChLIZIZ = HighFeverMonitor.LIZIZ();
            if (interfaceC1276120jChLIZIZ != null && interfaceC1276120jChLIZIZ.LIZIZ() >= HighFeverMonitor.LIZJ) {
                InterfaceC1276120jCh interfaceC1276120jChLIZIZ2 = HighFeverMonitor.LIZIZ();
                if (interfaceC1276120jChLIZIZ2 == null || !interfaceC1276120jChLIZIZ2.LIZ() || SAppContext.LIZ.isDebug()) {
                    HighFeverModel highFeverModelLIZLLL = HighFeverMonitor.LIZLLL();
                    highFeverModelLIZLLL.getClass();
                    boolean z2 = LightLeakCanary.LIZ;
                    String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
                    Intrinsics.checkExpressionValueIsNotNull(runtimeStat, "Debug.getRuntimeStat(\"art.gc.gc-count\")");
                    highFeverModelLIZLLL.LJIIL = Long.parseLong(runtimeStat);
                    String runtimeStat2 = Debug.getRuntimeStat("art.gc.gc-time");
                    Intrinsics.checkExpressionValueIsNotNull(runtimeStat2, "Debug.getRuntimeStat(\"art.gc.gc-time\")");
                    highFeverModelLIZLLL.LJIILIIL = Long.parseLong(runtimeStat2);
                    highFeverModelLIZLLL.LJIILLIIL = LightLeakCanary.LIZIZ();
                    highFeverModelLIZLLL.LJIIZILJ = LightLeakCanary.LIZJ();
                    InterfaceC1276120jCh interfaceC1276120jChLIZIZ3 = HighFeverMonitor.LIZIZ();
                    if (interfaceC1276120jChLIZIZ3 != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJIJJ.getValue();
                        ScalpelCpuPerfCollector scalpelCpuPerfCollector = ScalpelCpuPerfCollector.LIZIZ;
                        StringBuilder sb = new StringBuilder();
                        List<C1282000jMB> listLJFF = interfaceC1276120jChLIZIZ3.LJFF();
                        if (listLJFF != null) {
                            for (C1281930jM4 c1281930jM4 : listLJFF) {
                                sb.append(Intrinsics.stringPlus(c1281930jM4.LIZ, Constants.COLON_SEPARATOR));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cpu_time-");
                                sb2.append(c1281930jM4.LJII);
                                sb2.append(';');
                                sb.append(StringBuilderCache.release(sb2));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("priority-");
                                sb3.append(c1281930jM4.LJIIIIZZ);
                                sb3.append(';');
                                sb.append(StringBuilderCache.release(sb3));
                                sb.append(Intrinsics.stringPlus("nice-", Integer.valueOf(c1281930jM4.LJIIIZ)));
                                sb.append("\n");
                            }
                        }
                        CustomInfo.Builder builder = new CustomInfo.Builder();
                        builder.title = "线程详情";
                        builder.body = sb.toString();
                        CustomInfo customInfoBuild = builder.build();
                        Intrinsics.checkNotNullExpressionValue(customInfoBuild, "Builder().also { _customBuilder ->\n            _customBuilder.title = \"线程详情\"\n            _customBuilder.body = stringBuilder.toString()\n        }.build()");
                        copyOnWriteArrayList.add(customInfoBuild);
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJIJJ.getValue();
                    CustomInfo.Builder builder2 = new CustomInfo.Builder();
                    builder2.title = "动画信息";
                    if (C1274960jAp.LIZ == null) {
                        try {
                            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.animation.AnimationHandler");
                            C1274960jAp.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mAnimationCallbacks");
                            }
                            Class<?> cls = C1274960jAp.LIZ;
                            if (cls == null) {
                                declaredMethod = null;
                            } else {
                                declaredMethod = cls.getDeclaredMethod("getInstance", new Class[0]);
                            }
                            C1274960jAp.LIZIZ = declaredMethod;
                            Class<?> cls2 = C1274960jAp.LIZ;
                            if (cls2 == null) {
                                declaredMethod2 = null;
                            } else {
                                declaredMethod2 = cls2.getDeclaredMethod("getCallbackSize", new Class[0]);
                            }
                            C1274960jAp.LIZJ = declaredMethod2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.ani1.ScalpelAnimationHelper", "ensin", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    Method method = C1274960jAp.LIZIZ;
                    if (method != null && C1274960jAp.LIZJ != null) {
                        try {
                            Intrinsics.checkNotNull(method);
                            method.setAccessible(true);
                            Method method2 = C1274960jAp.LIZJ;
                            Intrinsics.checkNotNull(method2);
                            method2.setAccessible(true);
                            Method method3 = C1274960jAp.LIZJ;
                            Intrinsics.checkNotNull(method3);
                            Method method4 = C1274960jAp.LIZIZ;
                            Intrinsics.checkNotNull(method4);
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method4, null, new Object[0]), new Object[0]);
                            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                                iIntValue = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.lib.perfcollector.ani1.ScalpelAnimationHelper", "getAnimationSize", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = -1;
                    }
                    builder2.body = Intrinsics.stringPlus("length: ", Integer.valueOf(iIntValue));
                    copyOnWriteArrayList2.add(builder2.build());
                    if (((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJFF.getValue()).isEmpty()) {
                        return;
                    }
                    HighFeverModel highFeverModelLIZLLL2 = HighFeverMonitor.LIZLLL();
                    long jLIZLLL = SAppContext.LIZ.LIZLLL();
                    highFeverModelLIZLLL2.getClass();
                    highFeverModelLIZLLL2.LIZJ = System.currentTimeMillis();
                    highFeverModelLIZLLL2.LIZLLL = SystemClock.uptimeMillis();
                    IHighFeverApi.Companion companion = IHighFeverApi.LIZ;
                    CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJIJI.getValue();
                    ScalpelBlockGcCollector scalpelBlockGcCollector = ScalpelBlockGcCollector.LIZIZ;
                    long j2 = highFeverModelLIZLLL2.LIZIZ;
                    long j3 = highFeverModelLIZLLL2.LIZLLL;
                    scalpelBlockGcCollector.getClass();
                    copyOnWriteArrayList3.addAll(ScalpelBlockGcCollector.LJFF(j2, j3));
                    CopyOnWriteArrayList copyOnWriteArrayList4 = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJIIIIZZ.getValue();
                    ScalpelRunnablePerfCollector scalpelRunnablePerfCollector = ScalpelRunnablePerfCollector.LIZIZ;
                    long j4 = highFeverModelLIZLLL2.LIZIZ;
                    long j5 = highFeverModelLIZLLL2.LIZLLL;
                    scalpelRunnablePerfCollector.getClass();
                    copyOnWriteArrayList4.addAll(ScalpelRunnablePerfCollector.LJFF(j4, j5));
                    HighFever.Builder builder3 = new HighFever.Builder();
                    builder3.triggering_time = Long.valueOf(highFeverModelLIZLLL2.LIZ);
                    builder3.report_time = Long.valueOf(highFeverModelLIZLLL2.LIZJ);
                    builder3.power_info_list = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJ.getValue();
                    builder3.cpu_info_list = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJFF.getValue();
                    builder3.cluster_freq_info = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJI.getValue();
                    CpuExceptionStackMsg.Builder builder4 = new CpuExceptionStackMsg.Builder();
                    builder4.stacks = highFeverModelLIZLLL2.LIZ();
                    builder3.cpu_exception_stack = builder4.build();
                    builder3.runnable_info_list = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJIIIIZZ.getValue();
                    Set<Map.Entry<String, Long>> setEntrySet = highFeverModelLIZLLL2.LIZIZ().entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "trafficInfoMap.entries");
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        List<TrafficInfo> list = builder3.traffic_info;
                        TrafficInfo.Builder builder5 = new TrafficInfo.Builder();
                        builder5.traffic_msg = (String) entry.getKey();
                        builder5.traffic_size = (Long) entry.getValue();
                        list.add(builder5.build());
                    }
                    DeviceInfo.Builder builder6 = new DeviceInfo.Builder();
                    boolean z3 = HighFeverMonitor.LIZ;
                    SAppContext sAppContext = SAppContext.LIZ;
                    Context context = sAppContext.context();
                    if (context == null) {
                        contentResolver = null;
                    } else {
                        contentResolver = context.getContentResolver();
                    }
                    if (contentResolver == null) {
                        i = 0;
                    } else {
                        i = (int) ((Settings.System.getInt(contentResolver, "screen_brightness", 0) / 255.0d) * 100);
                    }
                    builder6.screen_brightness = Integer.valueOf(i);
                    Context context2 = sAppContext.context();
                    if (context2 == null) {
                        systemService = null;
                    } else {
                        systemService = context2.getSystemService("audio");
                    }
                    if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
                        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = (int) (((GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) * 1.0f) / GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3)) * 100);
                    } else {
                        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = 0;
                    }
                    builder6.system_volume = Integer.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume);
                    InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
                    if (interfaceC1273900j97 == null) {
                        iLJ = 60;
                    } else {
                        iLJ = interfaceC1273900j97.LJ();
                    }
                    builder6.refresh_rate = Integer.valueOf(iLJ);
                    builder3.device_info = builder6.build();
                    builder3.gpu_info_list = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJIJ.getValue();
                    builder3.gc_record_list = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJIJI.getValue();
                    GcCountInfo.Builder builder7 = new GcCountInfo.Builder();
                    builder7.normal_gc_count = Integer.valueOf((int) (highFeverModelLIZLLL2.LJIIL - highFeverModelLIZLLL2.LJIIJ));
                    builder7.block_gc_count = Integer.valueOf((int) (highFeverModelLIZLLL2.LJIILLIIL - highFeverModelLIZLLL2.LJIILJJIL));
                    builder7.normal_gc_time = Long.valueOf(highFeverModelLIZLLL2.LJIILIIL - highFeverModelLIZLLL2.LJIIJJI);
                    builder7.block_gc_time = Long.valueOf(highFeverModelLIZLLL2.LJIIZILJ - highFeverModelLIZLLL2.LJIILL);
                    builder3.gc_count_info = builder7.build();
                    builder3.custom_list = (CopyOnWriteArrayList) highFeverModelLIZLLL2.LJIJJ.getValue();
                    PerfData.Builder builder8 = new PerfData.Builder();
                    builder8.timestamp = Long.valueOf(System.currentTimeMillis());
                    builder8.data_type = Integer.valueOf(PerfInfoType.TypeHighFever.getValue());
                    ByteString.Companion companion2 = ByteString.Companion;
                    byte[] bArrEncode = builder3.build().encode();
                    Intrinsics.checkNotNullExpressionValue(bArrEncode, "highFeverBuilder.build().encode()");
                    builder8.data = ByteString.Companion.of$default(companion2, bArrEncode, 0, 0, 3, null);
                    PerfData perfDataBuild = builder8.build();
                    PerfDataRequest.Builder builder9 = new PerfDataRequest.Builder();
                    builder9.build_time = Long.valueOf(jLIZLLL);
                    builder9.datas.add(perfDataBuild);
                    PerfDataRequest perfDataRequest = builder9.build();
                    Intrinsics.checkNotNullExpressionValue(perfDataRequest, "perfDataRequest");
                    C1274920jAl c1274920jAl = new C1274920jAl(perfDataRequest, null);
                    companion.getClass();
                    C1274940jAn.LIZ(new ALambdaS858S0100000_27((InterfaceC1274990jAs) c1274920jAl, 37));
                }
                HighFeverMonitor.LIZ = false;
                Lazy lazy = ScalpelCpuPerfListenerManager.LIZ;
                ((CopyOnWriteArrayList) ScalpelCpuPerfListenerManager.LIZ.getValue()).remove(HighFeverMonitor.LJIIJJI.getValue());
                C0ITO c0ito = C0ITO.LIZ;
                QmiHandler.removeCallbacks2(c0ito.LIZ(), HighFeverMonitor.LJIIJ);
                QmiHandler.removeCallbacks2(c0ito.LIZ(), HighFeverMonitor.LJII);
                Handler handlerLIZ = c0ito.LIZ();
                RunnableC1274440j9z runnableC1274440j9z = HighFeverMonitor.LJIIIZ;
                if (SAppContext.LIZ.isDebug()) {
                    j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                } else {
                    j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                }
                handlerLIZ.postDelayed(runnableC1274440j9z, j);
            }
        }
    };
    public static final RunnableC1274440j9z LJIIIZ = new Runnable() { // from class: X.0j9z
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            HighFeverMonitor.LIZLLL().LIZ = 0L;
            HighFeverMonitor.LIZLLL().LIZIZ = 0L;
            HighFeverMonitor.LIZLLL().LIZJ = 0L;
            HighFeverMonitor.LIZLLL().LIZLLL = 0L;
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJ.getValue()).clear();
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJFF.getValue()).clear();
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJI.getValue()).clear();
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJIIIIZZ.getValue()).clear();
            HighFeverMonitor.LIZLLL().LIZ().clear();
            HighFeverMonitor.LIZLLL().LIZIZ().clear();
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJIJJ.getValue()).clear();
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJIJI.getValue()).clear();
            ((CopyOnWriteArrayList) HighFeverMonitor.LIZLLL().LJIJ.getValue()).clear();
            C1274430j9y c1274430j9y = HighFeverMonitor.LIZLLL;
            Intrinsics.checkNotNull(c1274430j9y);
            HighFeverMonitor.LJ(c1274430j9y);
        }
    };
    public static final RunnableC1274030j9K LJIIJ = new Runnable() { // from class: X.0j9K
        public CallbackRunnable _d_p;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v53, types: [B, java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r0v64, types: [B, java.lang.Boolean] */
        @Override // java.lang.Runnable
        public final void run() {
            String name;
            if (!HighFeverMonitor.LIZIZ) {
                return;
            }
            try {
                Iterator it = HighFeverMonitor.LIZJ().entrySet().iterator();
                while (it.hasNext()) {
                    ((C936540aMz) ((Map.Entry) it.next()).getValue()).LIZIZ = Boolean.TRUE;
                }
                ThreadGroup threadGroup = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getThreadGroup();
                if (threadGroup != null) {
                    int iActiveCount = threadGroup.activeCount();
                    int i = iActiveCount + (iActiveCount / 2);
                    Thread[] threadArr = new Thread[i];
                    threadGroup.enumerate(threadArr);
                    int i2 = 0;
                    while (true) {
                        StackTraceElement[] stackTrace = null;
                        if (i2 >= i) {
                            break;
                        }
                        Thread thread = threadArr[i2];
                        Lazy lazy = Utils.LIZ;
                        if (thread != null && !Intrinsics.areEqual(thread, ThreadMethodProxy.currentThread()) && !Intrinsics.areEqual(thread, ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) && !TextUtils.isEmpty(thread.getName())) {
                            if (thread.getName().length() > 15) {
                                String name2 = thread.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "_thread.name");
                                name = name2.substring(0, 15);
                                Intrinsics.checkNotNullExpressionValue(name, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            } else {
                                name = thread.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "_thread.name");
                            }
                            if (HighFeverMonitor.LIZJ().containsKey(name)) {
                                Object obj = HighFeverMonitor.LIZJ().get(name);
                                Intrinsics.checkNotNull(obj);
                                ((C936540aMz) obj).LIZIZ = Boolean.FALSE;
                                Object obj2 = HighFeverMonitor.LIZJ().get(name);
                                Intrinsics.checkNotNull(obj2);
                                int iIntValue = ((Number) ((C936540aMz) obj2).LIZ).intValue();
                                if (thread != null) {
                                    stackTrace = thread.getStackTrace();
                                }
                                HighFeverMonitor.LIZ(iIntValue, name, stackTrace);
                            }
                        }
                        i2++;
                    }
                    for (Map.Entry entry : HighFeverMonitor.LIZJ().entrySet()) {
                        if (((Boolean) ((C936540aMz) entry.getValue()).LIZIZ).booleanValue()) {
                            try {
                                Lazy lazy2 = Utils.LIZ;
                                int iIntValue2 = ((Number) ((C936540aMz) entry.getValue()).LIZ).intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("proc/");
                                sb.append(((Number) Utils.LIZ.getValue()).intValue());
                                sb.append("/task/");
                                sb.append(iIntValue2);
                                sb.append("/stat");
                                if (new File(StringBuilderCache.release(sb)).exists()) {
                                    boolean z = HighFeverMonitor.LIZ;
                                    HighFeverMonitor.LIZ(((Number) ((C936540aMz) entry.getValue()).LIZ).intValue(), (String) entry.getKey(), null);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.sca8.highfever.HighFeverMonitor$dumpStackRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sca8.highfever.HighFeverMonitor$dumpStackRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (HighFeverMonitor.LIZ) {
                C0ITO.LIZ.LIZ().postDelayed(this, 2000L);
            }
        }
    };
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(237));

    public static InterfaceC1276120jCh LIZIZ() {
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-assistStatImpl>(...)");
        return (InterfaceC1276120jCh) value;
    }

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) LJFF.getValue();
    }

    public static HighFeverModel LIZLLL() {
        return (HighFeverModel) LJI.getValue();
    }

    public static void LJ(C1274430j9y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (LIZ) {
            return;
        }
        LIZ = true;
        LIZLLL = config;
        ScalpelBlockGcCollector scalpelBlockGcCollector = ScalpelBlockGcCollector.LIZIZ;
        scalpelBlockGcCollector.init();
        scalpelBlockGcCollector.LIZ = true;
        Lazy lazy = ScalpelCpuPerfListenerManager.LIZ;
        Object value = LJIIJJI.getValue();
        if (value != null) {
            ((CopyOnWriteArrayList) ScalpelCpuPerfListenerManager.LIZ.getValue()).add(value);
        }
        ScalpelRunnablePerfCollector scalpelRunnablePerfCollector = ScalpelRunnablePerfCollector.LIZIZ;
        scalpelRunnablePerfCollector.init();
        scalpelRunnablePerfCollector.start();
        C0ITO.LIZ.LIZ().postDelayed(LJII, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(int i, String threadName, StackTraceElement[] stackTraceElementArr) {
        Lazy lazy = Utils.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        MethodStack.Builder builder = new MethodStack.Builder();
        builder.time = Long.valueOf(jCurrentTimeMillis);
        builder.thread_name = threadName;
        builder.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
        if (stackTraceElementArr != null) {
            int i2 = 0;
            for (Object obj : ArraysKt___ArraysKt.reversed(stackTraceElementArr)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StackTraceElement stackTraceElement = (StackTraceElement) obj;
                if (i2 < 30) {
                    String methodName = stackTraceElement.getMethodName();
                    if (!TextUtils.equals("getThreadStackTrace", methodName) && !TextUtils.equals("getStackTrace", methodName)) {
                        List<String> list = builder.methods;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) stackTraceElement.getClassName());
                        sb.append('.');
                        sb.append((Object) stackTraceElement.getMethodName());
                        sb.append('(');
                        sb.append((Object) stackTraceElement.getFileName());
                        sb.append(':');
                        sb.append(stackTraceElement.getLineNumber());
                        sb.append(')');
                        list.add(StringBuilderCache.release(sb));
                    }
                }
                i2 = i3;
            }
        }
        if (builder.methods.isEmpty() && i > 0) {
            builder.stack_type = Integer.valueOf(MethodStackType.NativeType.getValue());
            String stack = UnwHelper.dumpNativeStack(i);
            Intrinsics.checkNotNullExpressionValue(stack, "stack");
            if (stack.length() > 0) {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) stack, new String[]{"\n"}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    builder.native_stack.add(it.next());
                }
            }
        }
        MethodStack methodStackBuild = builder.build();
        if (methodStackBuild != null) {
            LIZLLL().LIZ().add(methodStackBuild);
            if (LIZLLL().LIZ().size() >= 400) {
                CollectionsKt__MutableCollectionsKt.removeFirstOrNull(LIZLLL().LIZ());
            }
        }
    }
}
