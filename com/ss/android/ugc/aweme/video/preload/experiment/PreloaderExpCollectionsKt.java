package com.ss.android.ugc.aweme.video.preload.experiment;

import X.C19929112rW;
import X.C2319031FjG;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.portrait.api.PortraitCenterService;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreloaderExpCollectionsKt {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Lazy LJIILLIIL;
    public static final Lazy LJIIZILJ;
    public static final Lazy LJIJ;
    public static final Lazy LJIJI;
    public static final Lazy LJIJJ;
    public static final Lazy LJIJJLI;
    public static final Lazy LJIL;
    public static final Lazy LJJ;
    public static final Lazy LJJI;
    public static final Lazy LJJIFFI;
    public static final Lazy LJJII;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloadStrategySocketExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String string = null;
                try {
                    JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "player_preloader_strategy_socket", 31744, JsonElement.class, null);
                    if (jsonElement != null) {
                        string = jsonElement.toString();
                        return string;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.PreloaderExpCollectionsKt$preloadStrategySocketExp$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return string;
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$enableSocketDynamicTimeoutStrategyExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_socket_dynamic_timeout_strategy_enable", 31744, 0));
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                TextUtils.isEmpty((String) PreloaderExpCollectionsKt.LIZLLL.getValue());
                TextUtils.isEmpty((String) PreloaderExpCollectionsKt.LJFF.getValue());
                return (String) PreloaderExpCollectionsKt.LJI.getValue();
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExp1$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                JsonArray asJsonArray;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                JsonObject asJsonObject2;
                JsonElement jsonElement2;
                JsonElement jsonElement3;
                JsonArray jsonArray;
                JsonArray asJsonArray2;
                String asString;
                JsonPrimitive asJsonPrimitive;
                String asString2;
                JsonPrimitive asJsonPrimitive2;
                try {
                    PortraitCenterService.LJIIJ.getClass();
                    String strLJI = C19929112rW.LIZ().LJI("play.startup_portraits", "speed_4g_label");
                    String strLJI2 = C19929112rW.LIZ().LJI("play.startup_portraits", "speed_wifi_label");
                    C19929112rW.LIZ().LJI("play.startup_portraits", "speed_4g");
                    C19929112rW.LIZ().LJI("play.startup_portraits", "speed_wifi");
                    String str = new String();
                    NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext());
                    Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(...)");
                    JsonElement jsonElement4 = (JsonElement) ABManager.getInstance().getValueSafely(true, "player_socket_dynamic_timeout_strategy", 31744, JsonElement.class, null);
                    if (jsonElement4 != null) {
                        asJsonArray = jsonElement4.getAsJsonArray();
                    } else {
                        asJsonArray = null;
                    }
                    if (asJsonArray != null) {
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        boolean z = false;
                        loop0: while (it.hasNext()) {
                            JsonElement next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            JsonElement jsonElement5 = next;
                            if (jsonElement5 != null) {
                                asJsonObject = jsonElement5.getAsJsonObject();
                            } else {
                                asJsonObject = null;
                            }
                            if (asJsonObject != null) {
                                jsonElement = asJsonObject.get("condition");
                            } else {
                                jsonElement = null;
                            }
                            if (jsonElement != null) {
                                asJsonObject2 = jsonElement.getAsJsonObject();
                            } else {
                                asJsonObject2 = null;
                            }
                            if (asJsonObject2 != null) {
                                jsonElement2 = asJsonObject2.get("speed_wifi_label");
                            } else {
                                jsonElement2 = null;
                            }
                            if (asJsonObject2 != null) {
                                jsonElement3 = asJsonObject2.get("speed_4g_label");
                            } else {
                                jsonElement3 = null;
                            }
                            if (jsonElement2 == null || (jsonArray = jsonElement2.getAsJsonArray()) == null) {
                                jsonArray = new JsonArray();
                            }
                            if (jsonElement3 == null || (asJsonArray2 = jsonElement3.getAsJsonArray()) == null) {
                                asJsonArray2 = new JsonArray();
                            }
                            if (networkType.is4GOrHigher()) {
                                Intrinsics.checkNotNull(asJsonArray2);
                                Iterator<JsonElement> it2 = asJsonArray2.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    JsonElement next2 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    JsonElement jsonElement6 = next2;
                                    if (jsonElement6 != null && (asJsonPrimitive = jsonElement6.getAsJsonPrimitive()) != null) {
                                        asString = asJsonPrimitive.getAsString();
                                    } else {
                                        asString = null;
                                    }
                                    if (asString != null && asString.equals(strLJI)) {
                                        str = PreloaderExpCollectionsKt.LIZ(asJsonObject);
                                        z = true;
                                    }
                                    if (z) {
                                        break loop0;
                                    }
                                }
                            } else if (networkType.isWifi()) {
                                Intrinsics.checkNotNull(jsonArray);
                                Iterator<JsonElement> it3 = jsonArray.iterator();
                                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                                while (it3.hasNext()) {
                                    JsonElement next3 = it3.next();
                                    Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                    JsonElement jsonElement7 = next3;
                                    if (jsonElement7 != null && (asJsonPrimitive2 = jsonElement7.getAsJsonPrimitive()) != null) {
                                        asString2 = asJsonPrimitive2.getAsString();
                                    } else {
                                        asString2 = null;
                                    }
                                    if (asString2 != null && asString2.equals(strLJI2)) {
                                        str = PreloaderExpCollectionsKt.LIZ(asJsonObject);
                                        z = true;
                                    }
                                    if (z) {
                                        return str;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return str;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExp1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderEnableDynamicSocketTimeoutExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_dynamic_socket_timeout", 31744, 0));
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExp2$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                JsonArray asJsonArray;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                JsonObject asJsonObject2;
                JsonElement jsonElement2;
                JsonArray jsonArray;
                JsonElement jsonElement3;
                JsonArray asJsonArray2;
                String asString;
                JsonPrimitive asJsonPrimitive;
                String asString2;
                JsonPrimitive asJsonPrimitive2;
                try {
                    PortraitCenterService.LJIIJ.getClass();
                    String strLJI = C19929112rW.LIZ().LJI("play.startup_portraits", "block_label");
                    String strLJI2 = C19929112rW.LIZ().LJI("play.startup_portraits", "device_score");
                    String str = new String();
                    JsonElement jsonElement4 = (JsonElement) ABManager.getInstance().getValueSafely(true, "player_socket_dynamic_timeout_strategy", 31744, JsonElement.class, null);
                    if (jsonElement4 != null) {
                        asJsonArray = jsonElement4.getAsJsonArray();
                    } else {
                        asJsonArray = null;
                    }
                    if (asJsonArray != null) {
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        boolean z = false;
                        loop0: while (it.hasNext()) {
                            JsonElement next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            JsonElement jsonElement5 = next;
                            if (jsonElement5 != null) {
                                asJsonObject = jsonElement5.getAsJsonObject();
                            } else {
                                asJsonObject = null;
                            }
                            if (asJsonObject != null) {
                                jsonElement = asJsonObject.get("condition");
                            } else {
                                jsonElement = null;
                            }
                            if (jsonElement != null) {
                                asJsonObject2 = jsonElement.getAsJsonObject();
                            } else {
                                asJsonObject2 = null;
                            }
                            if (asJsonObject2 != null) {
                                jsonElement2 = asJsonObject2.get("block_label");
                            } else {
                                jsonElement2 = null;
                            }
                            if (jsonElement2 == null || (jsonArray = jsonElement2.getAsJsonArray()) == null) {
                                jsonArray = new JsonArray();
                            }
                            if (asJsonObject2 != null) {
                                jsonElement3 = asJsonObject2.get("device_score");
                            } else {
                                jsonElement3 = null;
                            }
                            if (jsonElement3 == null || (asJsonArray2 = jsonElement3.getAsJsonArray()) == null) {
                                asJsonArray2 = new JsonArray();
                            }
                            Intrinsics.checkNotNull(jsonArray);
                            Iterator<JsonElement> it2 = jsonArray.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                JsonElement next2 = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                JsonElement jsonElement6 = next2;
                                if (jsonElement6 != null && (asJsonPrimitive2 = jsonElement6.getAsJsonPrimitive()) != null) {
                                    asString2 = asJsonPrimitive2.getAsString();
                                } else {
                                    asString2 = null;
                                }
                                if (asString2 != null && asString2.equals(strLJI)) {
                                    str = PreloaderExpCollectionsKt.LIZ(asJsonObject);
                                    z = true;
                                }
                                if (z) {
                                    break loop0;
                                }
                            }
                            Intrinsics.checkNotNull(asJsonArray2);
                            Iterator<JsonElement> it3 = asJsonArray2.iterator();
                            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                JsonElement next3 = it3.next();
                                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                JsonElement jsonElement7 = next3;
                                if (jsonElement7 != null && (asJsonPrimitive = jsonElement7.getAsJsonPrimitive()) != null) {
                                    asString = asJsonPrimitive.getAsString();
                                } else {
                                    asString = null;
                                }
                                if (asString != null && asString.equals(strLJI2)) {
                                    str = PreloaderExpCollectionsKt.LIZ(asJsonObject);
                                    z = true;
                                }
                                if (z) {
                                    return str;
                                }
                            }
                        }
                    }
                    return str;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExp2$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        });
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExpDefault$2
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
            
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
                r1 = r1.iterator();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "iterator(...)");
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
            
                if (r1.hasNext() == false) goto L150;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
            
                r0 = r1.next();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "next(...)");
                r0 = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
            
                if (r0 == null) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
            
                r0 = r0.getAsJsonPrimitive();
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
            
                if (r0 == null) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
            
                r0 = r0.getAsString();
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
            
                r0 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
            
                if (r0 == null) goto L157;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
            
                if (r0.equals("0") == false) goto L158;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
            
                r10 = com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt.LIZ(r3);
                r9 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x009c, code lost:
            
                if (r9 == false) goto L159;
             */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.String invoke() {
                /*
                    Method dump skipped, instructions count: 480
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$socketDynamicTimeoutStrategyExpDefault$2.invoke():java.lang.Object");
            }
        });
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderInitSocketTimeoutExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "init_socket_timeout_exp", 31744, 3));
            }
        });
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderMaxSocketReuseNumExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "max_socket_resue_num_exp", 31744, 0));
            }
        });
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderLocalDnsTtlExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "local_dns_default_expired_time", 31744, 60));
            }
        });
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderForceDnsTtlExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "force_dns_expired_time", 31744, 0));
            }
        });
        LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderP2pStratgeValueExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preload_p2p_stratge_value", 31744, 0));
            }
        });
        LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderMaxRetryCountExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "max_medialoader_retry_count_exp", 31744, 0));
            }
        });
        LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderMaxAliveHostNumExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "connect_pool_max_alive_host_num", 31744, 0));
            }
        });
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderConnectPoolStrategyExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "connect_pool_strategy_value", 31744, 0));
            }
        });
        LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$enableEngineInnerApplogExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_engine_inner_applog", 31744, 1));
            }
        });
        LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$MDLMinSpeedCheckExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mdl_min_speed_check", 31744, 0));
            }
        });
        LJIIZILJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$enableLocalServerFileExtendSizeExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue;
                if (C2319031FjG.LJ()) {
                    intValue = 3072;
                } else {
                    intValue = ABManager.getInstance().getIntValue(true, "localserver_file_extend_size", 31744, 8192);
                }
                return Integer.valueOf(intValue);
            }
        });
        LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderBlockHostErrIPCountExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "block_host_err_ip_count", 31744, 0));
            }
        });
        LJIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$dataLoaderMaxFileMemCacheSizeExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dataloader_max_file_cache_size", 31744, 0));
            }
        });
        LJIJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$dataLoaderMaxFileMemCacheNumExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dataloader_max_file_cache_num", 31744, 0));
            }
        });
        LJIJJLI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$dataloaderDownloadMonitorTimeInternalExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "dataloader_download_monitor_time_internal", 31744, 0L));
            }
        });
        LJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$dataloaderDownloadMonitorMinLoadSizeExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "dataloader_download_monitor_min_loadsize", 31744, 0L));
            }
        });
        LJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<HashMap<String, Object>>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$preloaderExpMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                HashMap<String, Object> map = new HashMap<>();
                map.put("DATALOADER_KEY_STR_VDP_ABTEST_ID", ABManager.getInstance().getStringValue(true, "player_p2p_source_pool_exp_id", 31744, ""));
                map.put("DATALOADER_KEY_STR_VDP_ABGROUP_ID", ABManager.getInstance().getStringValue(true, "player_p2p_source_pool_group_id", 31744, ""));
                map.put("DATALOADER_KEY_INT_ENABLE_EARLY_DATA", Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_tls_earlydata_enable", 31744, 0)));
                return map;
            }
        });
        LJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$abrSpeedPredictIsReportTestSpeedInfoExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "abr_speed_predict_is_report_test_speed_info", 31744, 0));
            }
        });
        LJJIFFI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$abrSpeedPredictReportSpeedInfoMaxWindowSizeExp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "abr_speed_predict_report_speed_info_max_window_size", 31744, 100));
            }
        });
        LJJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt$abrSpeedPredictInputType$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "abr_speed_predict_input_type", 31744, 1));
            }
        });
    }

    public static final String LIZ(JsonObject jsonObject) {
        int asInt;
        int asInt2;
        int asInt3;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        int asInt4 = 2;
        if (jsonObject != null && (jsonElement5 = jsonObject.get("min_open_timeout")) != null) {
            asInt = jsonElement5.getAsInt();
        } else {
            asInt = 2;
        }
        int asInt5 = 8;
        if (jsonObject != null && (jsonElement4 = jsonObject.get("max_open_timeout")) != null) {
            asInt2 = jsonElement4.getAsInt();
        } else {
            asInt2 = 8;
        }
        if (jsonObject != null && (jsonElement3 = jsonObject.get("min_rw_timeout")) != null) {
            asInt4 = jsonElement3.getAsInt();
        }
        if (jsonObject != null && (jsonElement2 = jsonObject.get("max_rw_timeout")) != null) {
            asInt5 = jsonElement2.getAsInt();
        }
        if (jsonObject != null && (jsonElement = jsonObject.get("sample_internal")) != null) {
            asInt3 = jsonElement.getAsInt();
        } else {
            asInt3 = 30;
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("min_open_timeout", Integer.valueOf(asInt));
        jsonObject2.addProperty("max_open_timeout", Integer.valueOf(asInt2));
        jsonObject2.addProperty("min_rw_timeout", Integer.valueOf(asInt4));
        jsonObject2.addProperty("max_rw_timeout", Integer.valueOf(asInt5));
        jsonObject2.addProperty("sample_internal", Integer.valueOf(asInt3));
        String string = jsonObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
