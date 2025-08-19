package com.bytedance.bdp.bdpbase.event;

import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpPreloadTimelineUtil {
    public static final BdpPreloadTimelineUtil INSTANCE = new BdpPreloadTimelineUtil();
    public static final PreloadTimelineService LIZ = (PreloadTimelineService) BdpManager.getInst().getService(PreloadTimelineService.class);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(227));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(225));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(226));

    @JvmStatic
    public static final void adDependInitStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.adDependInitStart(preloadId);
    }

    @JvmStatic
    public static final void adDependInitSuc(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.adDependInitSuc(preloadId);
    }

    @JvmStatic
    public static final void asyncSdkInitStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.asyncSdkInitStart(preloadId);
    }

    @JvmStatic
    public static final void asyncSdkInitSuc(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.asyncSdkInitSuc(preloadId);
    }

    @JvmStatic
    public static final void cloudInitStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.cloudInitStart(preloadId);
    }

    @JvmStatic
    public static final void cloudInitSuc(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.cloudInitSuc(preloadId);
    }

    @JvmStatic
    public static final void jscCreatedStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.jscCreatedStart(preloadId);
    }

    @JvmStatic
    public static final void lynxEnvInitStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.lynxEnvInitStart(preloadId);
    }

    @JvmStatic
    public static final void lynxEnvInitSuc(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.lynxEnvInitSuc(preloadId);
    }

    @JvmStatic
    public static final void sdkInitStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.sdkInitStart(preloadId);
    }

    @JvmStatic
    public static final void workerCreatedStart(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.workerCreatedStart(preloadId);
    }

    public final boolean needCollectMemCpu(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        return StringsKt__StringsJVMKt.startsWith$default(preloadId, ProfileManager.VERSION, false, 2, null);
    }

    @JvmStatic
    public static final void preStartNextContext(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.preStart(preloadId, PreloadEntryType.StartNextContext.INSTANCE, null, null, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void preStartReadyNextContext(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.preStart(preloadId, PreloadEntryType.ReadyNextContext.INSTANCE, null, null, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final String createPreloadId(PreloadEntryType preloadEntryType) {
        boolean zCheckCollectMemCpuEnable;
        String str;
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            if (preloadEntryType != null) {
                zCheckCollectMemCpuEnable = LIZ.checkCollectMemCpuEnable(preloadEntryType);
            } else {
                zCheckCollectMemCpuEnable = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            if (zCheckCollectMemCpuEnable) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            sb.append(str);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            String strSubstring = string.substring(0, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append(System.nanoTime());
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    @JvmStatic
    public static final void jscUsed(String preloadId, String routeId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        LIZ.jscUsed(preloadId, routeId);
    }

    @JvmStatic
    public static final void pitayaReady(String preloadId, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.pitayaReady(preloadId, z);
    }

    @JvmStatic
    public static final void preloadClassSuc(String preloadId, long j) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.preloadClassSuc(preloadId, j);
    }

    @JvmStatic
    public static final void sdkInitUsed(String preloadId, String routeId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        LIZ.sdkInitUsed(preloadId, routeId);
    }

    @JvmStatic
    public static final void videoEngineCreatedSuc(String preloadId, long j) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.videoEngineCreatedSuc(preloadId, j);
    }

    @JvmStatic
    public static final void webCreatedStart(String preloadId, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.webCreatedStart(preloadId, z);
    }

    @JvmStatic
    public static final void webUsed(String preloadId, String routeId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        LIZ.webUsed(preloadId, routeId);
    }

    @JvmStatic
    public static final void workerUsed(String preloadId, String routeId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        LIZ.workerUsed(preloadId, routeId);
    }

    @JvmStatic
    public static final void preStartPendingJsc(String preloadId, String mpId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        LIZ.preStart(preloadId, PreloadEntryType.PendingJsc.INSTANCE, mpId, null, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void preStartPendingWeb(String preloadId, String mpId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        LIZ.preStart(preloadId, PreloadEntryType.PendingWeb.INSTANCE, mpId, null, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void preStartSubPageWeb(String preloadId, String mpId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        LIZ.preStart(preloadId, PreloadEntryType.SubPageWeb.INSTANCE, mpId, null, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void ctrScore(String preloadId, double d, double d2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.ctrScore(preloadId, d, d2);
    }

    @JvmStatic
    public static final void delayFinish(String preloadId, long j, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.delayFinish(preloadId, j, z);
    }

    @JvmStatic
    public static final void pkgUsed(String preloadId, long j, String routeId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        LIZ.pkgUsed(preloadId, j, routeId);
    }

    @JvmStatic
    public static final void preloadModeConfig(String preloadId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.preloadModeConfig(preloadId, z, z2);
    }

    @JvmStatic
    public static final void sdkInitSuc(String preloadId, long j, String cpuMemoryLevel) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(cpuMemoryLevel, "cpuMemoryLevel");
        LIZ.sdkInitSuc(preloadId, j, cpuMemoryLevel);
    }

    @JvmStatic
    public static final void viewCreatedSuc(String preloadId, long j, long j2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.viewCreatedSuc(preloadId, j, j2);
    }

    @JvmStatic
    public static final void pkgDownloadFailed(String preloadId, String type, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.pkgDownloadFailed(preloadId, type, msg);
    }

    @JvmStatic
    public static final void preStartOuterInit(String preloadId, PreloadEntryType.OuterInit entryType, String techType) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(techType, "techType");
        LIZ.preStart(preloadId, entryType, null, null, techType);
    }

    @JvmStatic
    public static final void preloadFinish(String preloadId, PreloadFinishType finishType, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.preloadFinish(preloadId, finishType, msg);
    }

    @JvmStatic
    public static final void pkgDownloadSuc(String preloadId, long j, int i, boolean z, long j2, long j3) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.pkgDownloadSuc(preloadId, j, i, j2, j3, z);
    }

    @JvmStatic
    public static final void otherPreloadTasksSuc(String preloadId, long j, long j2, long j3, long j4, long j5, long j6) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.otherPreloadTasksSuc(preloadId, j, j2, j3, j4, j5, j6);
    }

    @JvmStatic
    public static final void pitayaInferResult(String preloadId, boolean z, boolean z2, String str, JSONObject jSONObject, JSONObject jSONObject2, String str2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        LIZ.pitayaInferResult(preloadId, z, z2, str, jSONObject, jSONObject2, str2);
    }
}
