package com.bytedance.lynx.service.settings;

import X.C1566820qlZ;
import X.InterfaceC1566790qlW;
import X.RunnableC1566800qlX;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.lynx.service.settings.LynxSettingsDownloader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LynxSettingsDownloader {
    public static final LynxSettingsDownloader LIZ = new LynxSettingsDownloader();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final TransmitHandler LIZJ;
    public static RunnableC1566800qlX LIZLLL;
    public static LynxServiceConfig LJ;
    public static InterfaceC1566790qlW LJFF;
    public static final Lazy LJI;
    public static int LJII;

    public enum LynxSettingsSource {
        CUSTOM("custom"),
        TIMER("timer"),
        EXPERIMENT("experiment");

        public final String description;

        public final String getDescription() {
            return this.description;
        }

        LynxSettingsSource(String str) {
            this.description = str;
        }
    }

    public static SharedPreferences LIZIZ() {
        Object value = LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mSharedPreferences>(...)");
        return (SharedPreferences) value;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxSettingsDownloader_<clinit>_mHandler");
        LIZJ = transmitHandler;
        LJI = LazyKt__LazyJVMKt.lazy((LynxSettingsDownloader$mSharedPreferences$2) new Function0<SharedPreferences>() { // from class: com.bytedance.lynx.service.settings.LynxSettingsDownloader$mSharedPreferences$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SharedPreferences invoke() {
                LynxServiceConfig lynxServiceConfig = LynxSettingsDownloader.LJ;
                if (lynxServiceConfig == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                    lynxServiceConfig = null;
                }
                return KevaSpAopHook.getSharedPreferences(lynxServiceConfig.LIZ, "sp_lynx_settings_downloader", 0);
            }
        });
        LJII = 3;
    }

    public static void LIZ(final LynxSettingsSource lynxSettingsSource) {
        TraceEvent.instant(1L, "LynxSettingsDownloader.fetchSettings.enter");
        InterfaceC1566790qlW interfaceC1566790qlW = LJFF;
        if (interfaceC1566790qlW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            interfaceC1566790qlW = null;
        }
        interfaceC1566790qlW.fetchSettings(new Function6<Boolean, String, Integer, String, String, Long, Unit>() { // from class: com.bytedance.lynx.service.settings.LynxSettingsDownloader$fetchSettings$1
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Integer num, String str2, String str3, Long l) {
                final String strValueOf;
                final boolean zBooleanValue = bool.booleanValue();
                final String str4 = str;
                final int iIntValue = num.intValue();
                final String str5 = str2;
                final String str6 = str3;
                long jLongValue = l.longValue();
                LynxSettingsDownloader lynxSettingsDownloader = LynxSettingsDownloader.LIZ;
                final LynxSettingsDownloader.LynxSettingsSource lynxSettingsSource2 = lynxSettingsSource;
                TraceEvent.instant(1L, "LynxSettingsDownloader.fetchSettings.finish");
                final String strValueOf2 = "";
                try {
                    strValueOf = String.valueOf(LynxSettingsDownloader.LIZIZ().getLong("lynx_settings_last_sync_time", 0L));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.lyn18", "rfete", "java/lang/ClassCastException", ProfileManager.VERSION);
                    strValueOf = "";
                }
                try {
                    strValueOf2 = String.valueOf(LynxSettingsDownloader.LIZIZ().getLong("lynx_settings_experiment_update_timestamp", 0L));
                } catch (ClassCastException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ly.se.set1.lyn18", "rfete", "java/lang/ClassCastException", ProfileManager.VERSION);
                }
                LynxEventReporter.onEvent("lynxsdk_settings_fetch_event", -1, new LynxEventReporter.PropsBuilder() { // from class: X.0iYq
                    @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                    public final Map build() {
                        String str7;
                        List listSplit$default;
                        LynxSettingsDownloader.LynxSettingsSource source = lynxSettingsSource2;
                        String lastCheckTime = strValueOf;
                        String lastExperimentUpdateTimestamp = strValueOf2;
                        String str8 = str4;
                        boolean z = zBooleanValue;
                        int i = iIntValue;
                        String str9 = str5;
                        String str10 = str6;
                        Intrinsics.checkNotNullParameter(source, "$source");
                        Intrinsics.checkNotNullParameter(lastCheckTime, "$lastCheckTime");
                        Intrinsics.checkNotNullParameter(lastExperimentUpdateTimestamp, "$lastExperimentUpdateTimestamp");
                        HashMap map = new HashMap();
                        map.put("base_source", source.getDescription());
                        map.put("base_current_time", String.valueOf(System.currentTimeMillis() / 1000));
                        map.put("base_last_check_time", lastCheckTime);
                        LynxServiceConfig lynxServiceConfig = LynxSettingsDownloader.LJ;
                        Map map2 = null;
                        if (lynxServiceConfig == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                            lynxServiceConfig = null;
                        }
                        map.put("base_app_id", lynxServiceConfig.LIZLLL);
                        map.put("base_experiment_update_timestamp", lastExperimentUpdateTimestamp);
                        URL url = new URL(str8);
                        String host = url.getHost();
                        Intrinsics.checkNotNullExpressionValue(host, "url.host");
                        map.put("request_host", host);
                        String protocol = url.getProtocol();
                        Intrinsics.checkNotNullExpressionValue(protocol, "url.protocol");
                        map.put("request_scheme", protocol);
                        String path = url.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "url.path");
                        map.put("request_path", path);
                        String query = url.getQuery();
                        if (query != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10)), 16));
                            Iterator it = listSplit$default.iterator();
                            while (it.hasNext()) {
                                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                                Pair pair = TuplesKt.to(listSplit$default2.get(0), listSplit$default2.get(1));
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                String str11 = (String) entry.getKey();
                                Object value = entry.getValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("request_query_");
                                sb.append(str11);
                                map.put(StringBuilderCache.release(sb), value);
                            }
                        }
                        if (z) {
                            str7 = ProfileManager.VERSION;
                        } else {
                            str7 = "0";
                        }
                        map.put("response_succeed", str7);
                        map.put("response_error_code", String.valueOf(i));
                        String str12 = "";
                        if (str9 == null) {
                            str9 = "";
                        }
                        map.put("response_error_domain", str9);
                        if (str10 != null) {
                            str12 = str10;
                        }
                        map.put("response_json", str12);
                        if (str10 != null) {
                            try {
                                map2 = (Map) new Gson().fromJson(new JsonParser().parse(str10).getAsJsonObject().getAsJsonObject("data").getAsJsonObject("settings").getAsJsonObject("lynx_common"), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T4
                                }.getType());
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ly.se.set1.lyn18", "rfeteve5", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("report fetch event parse error: ");
                                sb2.append(th);
                                LLog.e("LynxSettingsDownloader", StringBuilderCache.release(sb2));
                            }
                            if (map2 != null) {
                                map.putAll(map2);
                            }
                        }
                        return map;
                    }
                });
                if (zBooleanValue) {
                    TraceEvent.instant(1L, "LynxSettingsDownloader.updateSettingsData");
                    if (str6 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Will update settings: ");
                        sb.append(str6);
                        LLog.i("LynxSettingsDownloader", StringBuilderCache.release(sb));
                        C1566820qlZ.LIZJ().LJ(str6, jLongValue);
                        LynxSettingsDownloader.LIZIZ().edit().putLong("lynx_settings_last_sync_time", System.currentTimeMillis()).apply();
                    }
                    LynxSettingsDownloader.LJII = 3;
                    LynxSettingsDownloader.LIZJ(Random.Default.nextLong(86400000L, 259200000L));
                } else {
                    LLog.e("LynxSettingsDownloader", "Download settings failed");
                    int i = LynxSettingsDownloader.LJII;
                    if (i > 0) {
                        LynxSettingsDownloader.LJII = i - 1;
                        LynxSettingsDownloader.LIZJ(30000L);
                    } else {
                        LynxSettingsDownloader.LJII = 3;
                        LynxSettingsDownloader.LIZJ(Random.Default.nextLong(86400000L, 259200000L));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0qlX, java.lang.Runnable] */
    public static void LIZJ(long j) {
        RunnableC1566800qlX runnableC1566800qlX = LIZLLL;
        if (runnableC1566800qlX != null) {
            QmiHandler.removeCallbacks2(LIZJ, runnableC1566800qlX);
        }
        ?? r1 = new Runnable() { // from class: X.0qlX
            @Override // java.lang.Runnable
            public final void run() {
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0qlY
                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxSettingsDownloader lynxSettingsDownloader = LynxSettingsDownloader.LIZ;
                        LynxSettingsDownloader.LIZ(LynxSettingsDownloader.LynxSettingsSource.TIMER);
                    }
                }));
            }
        };
        LIZLLL = r1;
        LIZJ.postDelayed(r1, j);
    }
}
