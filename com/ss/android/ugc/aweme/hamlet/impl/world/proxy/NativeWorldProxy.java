package com.ss.android.ugc.aweme.hamlet.impl.world.proxy;

import X.AbstractC19797012Qz;
import X.AbstractC19801112So;
import X.C0HF2;
import X.C0WUC;
import X.C1223300hpV;
import X.C12Q4;
import X.C12Q5;
import X.C12QL;
import X.C12QM;
import X.C12QU;
import X.C12QW;
import X.C12QZ;
import X.C12RF;
import X.C12RG;
import X.C12RH;
import X.C12TL;
import X.C19793812Pt;
import X.InterfaceC19793612Pr;
import android.provider.Settings;
import android.widget.TextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXMgr;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.hamlet.impl.api.InternalErrorCode;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.model.NotificationInfo;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NativeWorldProxy extends C12QU {
    public static final /* synthetic */ int LJFF = 0;
    public NotificationInfo LIZJ;
    public Boolean LIZLLL;
    public Integer LJ;

    @Override // X.C12QU
    public final String LJFF() {
        return "SC";
    }

    @Override // X.C12QU
    public final ISCXGameProxy LJ() {
        ISCXGameProxy iSCXGameProxyLIZIZ = SCXMgr.LIZ.LIZIZ("SC");
        if (!(iSCXGameProxyLIZIZ instanceof SCGameEngineProxy)) {
            return null;
        }
        return iSCXGameProxyLIZIZ;
    }

    public final void LJIIJJI() {
        WorldActivity worldActivity;
        if ((C12TL.LIZJ() || C12TL.LIZIZ()) && (worldActivity = this.LIZ) != null) {
            TextView textView = worldActivity.h;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("displayDelay");
                textView = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前画质:");
            sb.append(DebugHelper.LIZJ());
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C12QU
    public final boolean LIZ() {
        if (Intrinsics.areEqual(this.LIZLLL, Boolean.TRUE)) {
            LogUtil.LIZ("NativeWorldProxy", "checkPermission, skip by variable");
            WorldTechMonitor.containerFlow(0L, "SkipReqPermission", null, null);
            return true;
        }
        if (!C12QM.LIZ().LJFF()) {
            LogUtil.LIZ("NativeWorldProxy", "checkPermission, skip by settings");
            WorldTechMonitor.containerFlow(0L, "SkipReqPermission", null, null);
            return true;
        }
        WorldActivity worldActivity = this.LIZ;
        if (worldActivity != null && !C0HF2.LIZ(worldActivity) && !C12QW.LIZIZ("float_window_permission_showed")) {
            WorldTechMonitor.containerFlow(0L, "ReqPermission", null, null);
            C12RF c12rf = C12RF.LIZ;
            ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, BuildConfig.VERSION_CODE);
            c12rf.getClass();
            C12RF.LIZ(worldActivity, aLambdaS870S0100000_39);
            C12QW.LJ().storeBoolean("float_window_permission_showed", true);
            return false;
        }
        WorldTechMonitor.containerFlow(0L, "NoNeedReqPermission", null, null);
        return true;
    }

    @Override // X.C12QU
    public final void LIZIZ() {
        String apkVersion = this.LIZIZ.getApkVersion();
        final String apkMd5 = this.LIZIZ.getApkMd5();
        final String apkUrl = this.LIZIZ.getApkUrl();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInitEngine, apkVersion:");
        sb.append(apkVersion);
        sb.append(", apkMd5:");
        sb.append(apkMd5);
        sb.append(", apkUrl:");
        sb.append(apkUrl);
        LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb));
        C12QZ.LIZLLL(new InterfaceC19793612Pr() { // from class: com.ss.android.ugc.aweme.hamlet.impl.world.proxy.NativeWorldProxy$checkInitEngine$2
            @Override // X.InterfaceC19793612Pr
            public final void onPause(DownloadInfo downloadInfo) {
            }

            @Override // X.InterfaceC19793612Pr
            public final void onCanceled(DownloadInfo downloadInfo) {
                Lazy lazy2 = LogUtil.LIZ;
                LogUtil.LIZ("NativeWorldProxy", "onCanceled");
                this.LIZ.LJ = null;
            }

            @Override // X.InterfaceC19793612Pr
            public final void onProgress(float f) {
                if (this.LIZ.LIZ != null) {
                    C12QL.LIZ("apkDownloadProgress", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress", Float.valueOf(f))), null);
                }
            }

            @Override // X.InterfaceC19793612Pr
            public final void onSuccess(String localPath) {
                Intrinsics.checkNotNullParameter(localPath, "localPath");
                NativeWorldProxy nativeWorldProxy = this.LIZ;
                nativeWorldProxy.LJ = null;
                if (nativeWorldProxy.LIZ != null) {
                    C12QL.LIZ("apkDownloadResult", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", Boolean.TRUE)), null);
                }
            }

            @Override // X.InterfaceC19793612Pr
            public final void onPrepare(DownloadInfo downloadInfo) {
                Integer numValueOf;
                NativeWorldProxy nativeWorldProxy = this.LIZ;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                nativeWorldProxy.LJ = numValueOf;
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPrepare, downloadId:");
                sb2.append(this.LIZ.LJ);
                LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC19793612Pr
            public final void onStart(DownloadInfo downloadInfo) {
                Integer numValueOf;
                NativeWorldProxy nativeWorldProxy = this.LIZ;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                nativeWorldProxy.LJ = numValueOf;
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStart, downloadId:");
                sb2.append(this.LIZ.LJ);
                LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC19793612Pr
            public final void onFailed(BaseException baseException) {
                String worldName;
                NativeWorldProxy nativeWorldProxy = this.LIZ;
                nativeWorldProxy.LJ = null;
                if (nativeWorldProxy.LIZ != null) {
                    C12QL.LIZ("apkDownloadResult", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", Boolean.FALSE)), null);
                    WorldActivity worldActivity = this.LIZ.LIZ;
                    if (worldActivity != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        NotificationInfo notificationInfo = this.LIZ.LIZJ;
                        if (notificationInfo == null || (worldName = notificationInfo.getWorldName()) == null) {
                            worldName = "精灵海岛";
                        }
                        sb2.append(worldName);
                        sb2.append("包体下载失败，是否重试下载？");
                        WorldActivity.j4(worldActivity, "下载失败", StringBuilderCache.release(sb2), "重试", new ALambdaS870S0100000_39(this.LIZ, 503), null, 48);
                    }
                }
            }
        }, new C12Q4<C12Q5>() { // from class: X.12QA
            @Override // X.C12Q4
            public final void LIZ(C12Q5 c12q5) {
                boolean z;
                if (this.LIZ.LIZ == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Lazy lazy2 = LogUtil.LIZ;
                    LogUtil.LJI("NativeWorldProxy", "checkInitEngine onCall, released");
                    return;
                }
                if (c12q5.LIZ != null) {
                    Lazy lazy3 = LogUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prepareSCApk success :");
                    sb2.append(c12q5.LIZ);
                    LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb2));
                    WorldTechMonitor.setPreload(false);
                    WorldActivityManager.LIZJ(c12q5.LIZ, apkMd5);
                    return;
                }
                Lazy lazy4 = LogUtil.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("prepareSCApk failed, url:");
                sb3.append(apkUrl);
                LogUtil.LIZIZ("NativeWorldProxy", StringBuilderCache.release(sb3));
                if (c12q5.LIZIZ == InternalErrorCode.MD5_CHECK_FAIL) {
                    this.LIZ.LJIIJ("apk md5校验失败，请检查apk包是否被篡改", true);
                    C12QO.LIZIZ(null, "APK md5 check failed");
                }
                C12QL.LIZ.LIZLLL(c12q5.LIZIZ.name());
            }
        }, apkVersion, apkMd5, apkUrl);
    }

    @Override // X.C12QU
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, downloadId:");
        sb.append(this.LJ);
        LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb));
        Integer num = this.LJ;
        if (num != null) {
            int iIntValue = num.intValue();
            IDownloadService downloadService = DownloadServiceManager.INSTANCE.getDownloadService();
            boolean zIsDownloading = downloadService.isDownloading(iIntValue);
            boolean zLIZJ = NetworkStateManager.getInstance().LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("release, downloadId:");
            sb2.append(this.LJ);
            sb2.append(", downloading:");
            sb2.append(zIsDownloading);
            sb2.append(", isWifi:");
            sb2.append(zLIZJ);
            LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb2));
            if (zIsDownloading && !zLIZJ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("release, cancel downloading id :");
                sb3.append(this.LJ);
                LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb3));
                downloadService.cancel(iIntValue);
            }
        }
        if (!NetworkStateManager.getInstance().LIZJ()) {
            for (Map.Entry<String, Integer> entry : C19793812Pt.LIZIZ.entrySet()) {
                DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                if (downloadServiceManager.getDownloadService().isDownloading(entry.getValue().intValue())) {
                    downloadServiceManager.getDownloadService().cancel(entry.getValue().intValue());
                    Lazy lazy2 = LogUtil.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[Downloader] cancelDownloadingTasks:");
                    sb4.append(entry.getKey());
                    LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb4));
                }
            }
            C19793812Pt.LIZIZ.clear();
        }
        HamletCacheManager.LJI();
        Lazy lazy3 = HamletPool.LIZ;
        HamletPool.LIZ(new Runnable() { // from class: X.12QV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Iterator it = ((LinkedHashMap) HamletCacheManager.LIZ).entrySet().iterator();
                while (it.hasNext()) {
                    AbstractC19801112So abstractC19801112So = (AbstractC19801112So) ((Map.Entry) it.next()).getValue();
                    WorldTechMonitor.monitorResCacheDirSize(abstractC19801112So.LJIIIIZZ(), abstractC19801112So.LJI());
                }
            }
        });
        C0WUC.LJIIIIZZ = true;
        C0WUC.LJIIIZ = false;
        C0WUC.LJIIJ = 2;
        C0WUC.LJIIJJI = 2;
        C0WUC.LJIIL = 20;
    }

    @Override // X.C12QU
    public final void LJII(JSONObject jSONObject) {
        super.LJII(jSONObject);
        LJIIJJI();
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        HamletCacheManager.LJIIIIZZ(HamletCacheManager.ResType.SC_APK_INSTALL);
        HamletCacheManager.LJIIIIZZ(HamletCacheManager.ResType.UNITY_SANDBOX);
        C12RG.LIZ("memory_unity").LIZ(0.0f);
        C12RH c12rhLIZ = C12RG.LIZ("memory_unity");
        c12rhLIZ.LJII = new ALambdaS923S0100000_39(this, 478);
        long j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        c12rhLIZ.LIZLLL(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        C12RH c12rhLIZ2 = C12RG.LIZ("fps");
        c12rhLIZ2.LJII = new ALambdaS923S0100000_39(this, 479);
        if (DebugHelper.LIZ() && DebugHelper.LJII) {
            j = 1000;
        }
        c12rhLIZ2.LIZLLL(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c8  */
    @Override // X.C12QU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEngineEvent(X.C12QG r14) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.proxy.NativeWorldProxy.onEngineEvent(X.12QG):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeWorldProxy(WorldActivity worldActivity, WorldMetaData metaData) {
        super(worldActivity, metaData);
        Intrinsics.checkNotNullParameter(worldActivity, "worldActivity");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
    }

    @Override // X.C12QU
    public final AbstractC19797012Qz LIZLLL(String gameUrl, String str) {
        Intrinsics.checkNotNullParameter(gameUrl, "gameUrl");
        return C12QZ.LIZJ(gameUrl, str, this.LIZJ);
    }

    @Override // X.C12QU
    public final void LJI(int i, int i2) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult, requestCode:");
        sb.append(i);
        sb.append(", resultCode:");
        sb.append(i2);
        LogUtil.LIZ("NativeWorldProxy", StringBuilderCache.release(sb));
        if (i == 1000) {
            if (i2 == -1) {
                C12RF.LIZ.getClass();
                if (Settings.canDrawOverlays(C1223300hpV.LIZ())) {
                    LogUtil.LIZ("NativeWorldProxy", "onAllPermGranted");
                    WorldTechMonitor.containerFlow(0L, "ReqPermissionResult", "granted", null);
                    LIZIZ();
                    return;
                }
            }
            LogUtil.LIZ("NativeWorldProxy", "onPermDenied");
            WorldTechMonitor.containerFlow(0L, "ReqPermissionResult", "denied", null);
            LIZIZ();
        }
    }
}
