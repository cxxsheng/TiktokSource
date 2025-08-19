package com.ss.android.ugc.aweme.miniapp.bdp.service.download;

import X.C12K0;
import X.C19577911by;
import X.C19586011dH;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BdpDownloaderImpl extends C19586011dH {
    @Override // X.C19586011dH
    public final IDownloadListener LIZIZ(final BdpDownloadTask bdpDownloadTask, final C12K0 c12k0) {
        return new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.download.BdpDownloaderImpl.2
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("BdpDownloaderImpl", "download onCanceled");
                }
                if (c12k0 != null) {
                    BdpDownloaderImpl bdpDownloaderImpl = BdpDownloaderImpl.this;
                    BdpDownloadTask bdpDownloadTask2 = bdpDownloadTask;
                    bdpDownloaderImpl.getClass();
                    c12k0.LIZJ(C19586011dH.LIZJ(bdpDownloadTask2, downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                BdpLogger.e("BdpDownloaderImpl", "download onPause");
                if (c12k0 != null) {
                    BdpDownloaderImpl bdpDownloaderImpl = BdpDownloaderImpl.this;
                    BdpDownloadTask bdpDownloadTask2 = bdpDownloadTask;
                    bdpDownloaderImpl.getClass();
                    c12k0.LIZIZ(C19586011dH.LIZJ(bdpDownloadTask2, downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                BdpLogger.e("BdpDownloaderImpl", "download onPrepare");
                if (c12k0 != null) {
                    BdpDownloaderImpl bdpDownloaderImpl = BdpDownloaderImpl.this;
                    BdpDownloadTask bdpDownloadTask2 = bdpDownloadTask;
                    bdpDownloaderImpl.getClass();
                    c12k0.LIZLLL(C19586011dH.LIZJ(bdpDownloadTask2, downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onProgress");
                sb.append(downloadInfo.getDownloadProcess());
                BdpLogger.e("BdpDownloaderImpl", StringBuilderCache.release(sb));
                if (c12k0 != null) {
                    BdpDownloaderImpl bdpDownloaderImpl = BdpDownloaderImpl.this;
                    BdpDownloadTask bdpDownloadTask2 = bdpDownloadTask;
                    bdpDownloaderImpl.getClass();
                    c12k0.LJIIIIZZ(C19586011dH.LIZJ(bdpDownloadTask2, downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                BdpLogger.e("BdpDownloaderImpl", "download onStart");
                if (c12k0 != null) {
                    BdpDownloaderImpl bdpDownloaderImpl = BdpDownloaderImpl.this;
                    BdpDownloadTask bdpDownloadTask2 = bdpDownloadTask;
                    bdpDownloaderImpl.getClass();
                    c12k0.LJ(C19586011dH.LIZJ(bdpDownloadTask2, downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("BdpDownloaderImpl", "download onSuccessed(finish)");
                }
                if (c12k0 != null) {
                    BdpDownloaderImpl bdpDownloaderImpl = BdpDownloaderImpl.this;
                    BdpDownloadTask bdpDownloadTask2 = bdpDownloadTask;
                    bdpDownloaderImpl.getClass();
                    c12k0.LJFF(C19586011dH.LIZJ(bdpDownloadTask2, downloadInfo));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0060 A[PHI: r4
              0x0060: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:8:0x002e, B:12:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFailed(com.ss.android.socialbase.downloader.model.DownloadInfo r6, com.ss.android.socialbase.downloader.exception.BaseException r7) {
                /*
                    r5 = this;
                    boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUG
                    r4 = 0
                    if (r0 == 0) goto L1f
                    r0 = 1
                    java.lang.Object[] r2 = new java.lang.Object[r0]
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "download onFailed: "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2[r4] = r0
                    java.lang.String r0 = "BdpDownloaderImpl"
                    com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r2)
                L1f:
                    X.12K0 r0 = r2
                    if (r0 == 0) goto L5f
                    com.ss.android.ugc.aweme.miniapp.bdp.service.download.BdpDownloaderImpl r1 = com.ss.android.ugc.aweme.miniapp.bdp.service.download.BdpDownloaderImpl.this
                    com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask r0 = r3
                    r1.getClass()
                    com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse r3 = X.C19586011dH.LIZJ(r0, r6)
                    if (r7 == 0) goto L60
                    int r4 = r7.getErrorCode()
                    r0 = 1085(0x43d, float:1.52E-42)
                    if (r4 != r0) goto L54
                    java.lang.String r1 = "mp_bpea_api_no_cert"
                    r0 = 0
                    com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r2 = com.bytedance.bdp.appbase.base.event.BdpAppEvent.builder(r1, r0, r0)
                    java.lang.String r1 = "safe_api_name"
                    java.lang.String r0 = "BdpDownloaderImpl_download"
                    r2.kv(r1, r0)
                    java.lang.String r1 = "cert_name"
                    java.lang.String r0 = "bpea-download-impl-AppTaskBuilder"
                    r2.kv(r1, r0)
                    com.bytedance.bdp.appbase.base.event.BdpAppEvent r0 = r2.build()
                    r0.flush()
                L54:
                    if (r7 == 0) goto L60
                    java.lang.String r1 = r7.getErrorMessage()
                L5a:
                    X.12K0 r0 = r2
                    r0.LJII(r3, r4, r1)
                L5f:
                    return
                L60:
                    java.lang.String r1 = ""
                    goto L5a
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.download.BdpDownloaderImpl.AnonymousClass2.onFailed(com.ss.android.socialbase.downloader.model.DownloadInfo, com.ss.android.socialbase.downloader.exception.BaseException):void");
            }
        };
    }

    @Override // X.C19586011dH
    public final AppTaskBuilder LIZLLL(BdpDownloadTask bdpDownloadTask, String str, String str2, String str3, JSONObject jSONObject, IDownloadListener iDownloadListener) throws JSONException {
        C19577911by c19577911byRemove = this.LIZIZ.remove(bdpDownloadTask);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(Scene.SCENE_SERVICE, "downloadApp");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.do.BdpDownloaderImpl", "createTaskBuilder", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpDownloaderImpl", "bizParamsJson 异常", e);
        }
        AppTaskBuilder appTaskBuilder = new AppTaskBuilder(BdpBaseApp.getApplication(), str, TokenCert.with("bpea-download-impl-AppTaskBuilder"));
        appTaskBuilder.name(str2);
        appTaskBuilder.packageName(str3);
        appTaskBuilder.extra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        appTaskBuilder.needIndependentProcess(!ProcessUtil.isMainProcess(BdpBaseApp.getApplication()));
        appTaskBuilder.monitorScene("miniapp_sdk");
        appTaskBuilder.setCacheLifeTimeMax(1209600L);
        appTaskBuilder.notificationListener(iDownloadListener);
        appTaskBuilder.installBizType("miniapp");
        appTaskBuilder.installCertId("16451330");
        appTaskBuilder.installBizParamsJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        appTaskBuilder.monitorDepend(new IDownloadMonitorDepend() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.download.BdpDownloaderImpl.1
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend
            public final String getEventPage() {
                return null;
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend
            public final void monitorLogSend(JSONObject jSONObject3) {
                if (jSONObject3 != null) {
                    BdpAppMonitor.statusRate(null, "app_download_case", 3001, jSONObject3);
                } else {
                    BdpLogger.e("BdpDownloaderImpl", "端监控 返回信息为空");
                }
            }
        });
        if (c19577911byRemove != null) {
            appTaskBuilder.mainThreadListener(c19577911byRemove.LIZ);
            appTaskBuilder.appDownloadEventListener(c19577911byRemove.LIZIZ);
            this.LIZ.put(bdpDownloadTask, c19577911byRemove);
        }
        return appTaskBuilder;
    }
}
