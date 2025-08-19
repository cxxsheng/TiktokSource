package com.ss.android.ugc.aweme.commerce.sdk.legou_download.task;

import X.C12O8;
import X.C12OB;
import X.C12OE;
import X.C12OF;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.APKDownloadStatus;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadFakeProgressUtil;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouDownloadDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab.LegouDownloadOptAB;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.task.BaseTaskBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.task.LowSpeedDownloadInterceptor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public abstract class BaseTaskBuilder {
    public final LegouDownloadDelegate LIZ;
    public final C12O8 LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Lazy LJ;
    public final C12OE LJFF;
    public final C12OB LJI;
    public final TransmitHandler LJII;
    public final Lazy LJIIIIZZ;

    public final IDownloadListener LIZ() {
        return (IDownloadListener) this.LJ.getValue();
    }

    public final boolean LIZIZ(int i, DownloadInfo downloadInfo) {
        LegouAppTaskBuilder legouAppTaskBuilder;
        Integer numValueOf;
        LegouAppTaskBuilder legouAppTaskBuilder2;
        LowSpeedDownloadInterceptor lowSpeedDownloadInterceptor = (LowSpeedDownloadInterceptor) this.LJIIIIZZ.getValue();
        if (lowSpeedDownloadInterceptor != null) {
            if (i != -2) {
                if (i != 2) {
                    if (i == 4) {
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getStatus());
                        } else {
                            numValueOf = null;
                        }
                        if (lowSpeedDownloadInterceptor.LIZLLL) {
                            if (numValueOf == null || (numValueOf.intValue() != 4 && numValueOf.intValue() != -2)) {
                                lowSpeedDownloadInterceptor.LIZLLL = false;
                            } else if (!lowSpeedDownloadInterceptor.LJ && lowSpeedDownloadInterceptor.LJFF < ((Number) lowSpeedDownloadInterceptor.LIZIZ.getValue()).intValue()) {
                                if (lowSpeedDownloadInterceptor.LJI < 0) {
                                    lowSpeedDownloadInterceptor.LJI = System.currentTimeMillis();
                                    return false;
                                }
                                if (System.currentTimeMillis() - lowSpeedDownloadInterceptor.LJI >= ((Number) lowSpeedDownloadInterceptor.LIZJ.getValue()).longValue()) {
                                    lowSpeedDownloadInterceptor.LIZLLL = true;
                                    double downloadSpeed = downloadInfo.getDownloadSpeed();
                                    if (downloadSpeed >= 0.0d && downloadSpeed <= ((Number) lowSpeedDownloadInterceptor.LIZ.getValue()).floatValue()) {
                                        lowSpeedDownloadInterceptor.LJ = true;
                                        String str = C12OF.LIZ;
                                        LegouDownloadDelegate legouDownloadDelegate = C12OF.LIZJ;
                                        if (legouDownloadDelegate != null && (legouAppTaskBuilder2 = legouDownloadDelegate.LIZ) != null) {
                                            ((IAppDownloadService) legouDownloadDelegate.LIZJ.getValue()).pause(legouAppTaskBuilder2.LIZJ());
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    lowSpeedDownloadInterceptor.LIZLLL = true;
                    lowSpeedDownloadInterceptor.LJ = false;
                    lowSpeedDownloadInterceptor.LJI = -1L;
                    return false;
                }
            } else if (lowSpeedDownloadInterceptor.LIZLLL && lowSpeedDownloadInterceptor.LJ) {
                lowSpeedDownloadInterceptor.LJFF++;
                String str2 = C12OF.LIZ;
                LegouDownloadDelegate legouDownloadDelegate2 = C12OF.LIZJ;
                if (legouDownloadDelegate2 != null && (legouAppTaskBuilder = legouDownloadDelegate2.LIZ) != null) {
                    ((IAppDownloadService) legouDownloadDelegate2.LIZJ.getValue()).resume(legouAppTaskBuilder.LIZJ());
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.12OE] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.12OB] */
    public BaseTaskBuilder(LegouDownloadDelegate delegate, final C12O8 apkInfo, String fileName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(apkInfo, "apkInfo");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = delegate;
        this.LIZIZ = apkInfo;
        this.LIZJ = fileName;
        this.LIZLLL = map;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(401));
        this.LJFF = new IAppDownloadEventListener() { // from class: X.12OE
            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final boolean installIntercept(boolean z) {
                return false;
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public void onAppDownloadEvent(int i, String str, int i2, long j) {
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final String getNotifyProcessName() throws Throwable {
                String strLIZ = C709802j7.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentProcessName(...)");
                return strLIZ;
            }

            {
                System.currentTimeMillis();
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstalled(Context context, String str) {
                C12ON.LIZJ = System.currentTimeMillis();
                C12O4.LJ(APKDownloadStatus.Installed, C12OF.LIZIZ(), null, apkInfo, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LegouDownloadDelegate legouDownloadDelegate = baseTaskBuilder.LIZ;
                        if (legouDownloadDelegate.LIZ != null) {
                            C19789512Oc c19789512Oc = legouDownloadDelegate.LIZIZ;
                            c19789512Oc.LIZIZ = -1L;
                            c19789512Oc.LIZ = -1;
                            legouDownloadDelegate.LIZ = null;
                        }
                    }
                });
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstallError(int i, String str, String str2, String str3) {
                APKDownloadStatus aPKDownloadStatus = APKDownloadStatus.InstallError;
                C12O5 c12o5LIZ = C12ON.LIZ();
                String str4 = C12OF.LIZ;
                C12O4.LJ(aPKDownloadStatus, null, c12o5LIZ, C12OF.LIZIZ, new BaseException() { // from class: com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouAPKInstallError$DownloaderError
                    {
                        StartInstallStatus.DOWNLOADER_ERROR.getValue();
                    }
                }, this.LIZLLL);
            }
        };
        this.LJI = new IDownloadListener() { // from class: X.12OB
            public final long a = System.currentTimeMillis();

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onCanceled(downloadInfo);
                }
                C12O4.LIZIZ(APKDownloadStatus.Canceled, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onCanceled");
                        LegouDownloadDelegate legouDownloadDelegate = baseTaskBuilder.LIZ;
                        if (legouDownloadDelegate.LIZ != null) {
                            C19789512Oc c19789512Oc = legouDownloadDelegate.LIZIZ;
                            c19789512Oc.LIZIZ = -1L;
                            c19789512Oc.LIZ = -1;
                            legouDownloadDelegate.LIZ = null;
                        }
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onFirstStart(downloadInfo);
                }
                C12O4.LIZIZ(APKDownloadStatus.FirstStart, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onFirstStart");
                        C19789512Oc c19789512Oc = baseTaskBuilder.LIZ.LIZIZ;
                        c19789512Oc.LIZIZ = -1L;
                        c19789512Oc.LIZ = -1;
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(final DownloadInfo downloadInfo) {
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onFirstSuccess(downloadInfo);
                }
                C12O4.LIZIZ(APKDownloadStatus.FirstSuccess, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onFirstSuccess");
                        DownloadInfo downloadInfo2 = downloadInfo;
                        if (downloadInfo2 != null) {
                            BaseTaskBuilder baseTaskBuilder2 = baseTaskBuilder;
                            C19789512Oc c19789512Oc = baseTaskBuilder2.LIZ.LIZIZ;
                            downloadInfo2.getDownloadProcess();
                            c19789512Oc.getClass();
                            C19789512Oc c19789512Oc2 = baseTaskBuilder2.LIZ.LIZIZ;
                            downloadInfo2.getRealDownloadTime();
                            c19789512Oc2.getClass();
                        }
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                if (this.LIZIZ(-2, downloadInfo)) {
                    return;
                }
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onPause(downloadInfo);
                }
                C12O4.LIZIZ(APKDownloadStatus.Pause, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        baseTaskBuilder.LIZ.LIZIZ.getClass();
                        C12O4.LIZLLL("GlobalListener: onPause");
                        baseTaskBuilder.LIZ.LIZIZ.LIZIZ = -1L;
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onPrepare(downloadInfo);
                }
                C12O4.LIZIZ(APKDownloadStatus.Prepare, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                this.LJII.post(new Runnable() { // from class: X.12OZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onPrepare");
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(final DownloadInfo downloadInfo) {
                if (this.LIZIZ(2, downloadInfo)) {
                    return;
                }
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onStart(downloadInfo);
                }
                C12O4.LIZIZ(APKDownloadStatus.Start, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int downloadProcess;
                        C19789512Oc c19789512Oc = baseTaskBuilder.LIZ.LIZIZ;
                        if (c19789512Oc.LIZ < 0) {
                            DownloadInfo downloadInfo2 = downloadInfo;
                            if (downloadInfo2 != null) {
                                downloadProcess = downloadInfo2.getDownloadProcess();
                            } else {
                                downloadProcess = 0;
                            }
                            c19789512Oc.LIZ = downloadProcess;
                        }
                        C12O4.LIZLLL("GlobalListener: onStart");
                        C19789512Oc c19789512Oc2 = baseTaskBuilder.LIZ.LIZIZ;
                        c19789512Oc2.getClass();
                        c19789512Oc2.LIZIZ = System.currentTimeMillis();
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(final DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                Integer numValueOf2;
                Long lValueOf;
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onSuccessed(downloadInfo);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                float fLIZJ = DownloadFakeProgressUtil.LIZJ(downloadInfo);
                Long lValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("status", numValueOf2);
                jSONObject.put("progress", (int) fLIZJ);
                if (downloadInfo != null) {
                    lValueOf = Long.valueOf(downloadInfo.getCurBytes());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("current_bytes", lValueOf);
                if (downloadInfo != null) {
                    lValueOf2 = Long.valueOf(downloadInfo.getTotalBytes());
                }
                jSONObject.put("total_bytes", lValueOf2);
                String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZJ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                jSONObject.put("float_progress", str);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                C12O4.LIZIZ(APKDownloadStatus.Success, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onSuccessed");
                        C19789512Oc c19789512Oc = baseTaskBuilder.LIZ.LIZIZ;
                        if (c19789512Oc.LIZIZ >= 0) {
                            c19789512Oc.LIZIZ = System.currentTimeMillis();
                        }
                        c19789512Oc.LIZIZ = -1L;
                        DownloadInfo downloadInfoLIZIZ = C12OF.LIZIZ();
                        if (downloadInfoLIZIZ != null) {
                            downloadInfoLIZIZ.getRealDownloadTime();
                        }
                        BaseTaskBuilder baseTaskBuilder2 = baseTaskBuilder;
                        DownloadInfo downloadInfo2 = downloadInfo;
                        baseTaskBuilder2.getClass();
                        if (ActivityStack.isAppBackGround()) {
                            C12O4.LJ(APKDownloadStatus.InstallError, downloadInfo2, C12ON.LIZ(), C12OF.LIZIZ, new BaseException() { // from class: com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouAPKInstallError$AppBackground
                                {
                                    StartInstallStatus.APP_BACKGROUND.getValue();
                                }
                            }, null);
                        } else if (!C12OF.LIZJ()) {
                            C12O4.LJ(APKDownloadStatus.InstallError, downloadInfo2, C12ON.LIZ(), C12OF.LIZIZ, new BaseException() { // from class: com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouAPKInstallError$ApkIsNotExist
                                {
                                    StartInstallStatus.APK_IS_NOT_EXIST.getValue();
                                }
                            }, null);
                        } else {
                            baseTaskBuilder2.LIZ.LIZ(downloadInfo2);
                        }
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(final DownloadInfo downloadInfo) throws JSONException {
                long totalBytes;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                long curBytes;
                long realDownloadTime;
                Float fLIZIZ;
                if (this.LIZIZ(4, downloadInfo)) {
                    return;
                }
                float fLIZJ = DownloadFakeProgressUtil.LIZJ(downloadInfo);
                float fLIZJ2 = DownloadFakeProgressUtil.LIZJ(downloadInfo);
                if (LegouDownloadOptAB.LIZ() && (fLIZIZ = DownloadFakeProgressUtil.LIZIZ(downloadInfo)) != null && fLIZIZ.floatValue() >= 0.0f) {
                    fLIZJ2 = DownloadFakeProgressUtil.LIZLLL(fLIZJ2, fLIZIZ.floatValue());
                }
                long jLIZ = DownloadFakeProgressUtil.LIZ(downloadInfo, LegouDownloadOptAB.LIZ());
                long totalBytes2 = 1;
                if (downloadInfo != null) {
                    totalBytes = downloadInfo.getTotalBytes();
                } else {
                    totalBytes = 1;
                }
                JSONObject jSONObject = new JSONObject();
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("status", numValueOf2);
                jSONObject.put("progress", Float.valueOf(fLIZJ));
                jSONObject.put("current_bytes", jLIZ);
                jSONObject.put("total_bytes", totalBytes);
                if (downloadInfo != null) {
                    if (downloadInfo.getCurBytes() > 0) {
                        curBytes = downloadInfo.getCurBytes();
                    } else {
                        curBytes = 1;
                    }
                    if (downloadInfo.getRealDownloadTime() > 0) {
                        realDownloadTime = downloadInfo.getRealDownloadTime();
                    } else {
                        realDownloadTime = 1;
                    }
                    if (downloadInfo.getTotalBytes() - downloadInfo.getCurBytes() > 0) {
                        totalBytes2 = downloadInfo.getTotalBytes() - downloadInfo.getCurBytes();
                    }
                    int i = (int) ((totalBytes2 * realDownloadTime) / (curBytes * 1000));
                    if (i < 0) {
                        i = -1;
                    }
                    numValueOf3 = Integer.valueOf(i);
                } else {
                    numValueOf3 = null;
                }
                jSONObject.put("remain_time", numValueOf3);
                String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZJ2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                jSONObject.put("float_progress", str);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
                APKDownloadStatus aPKDownloadStatus = APKDownloadStatus.Progress;
                C12O8 c12o8 = apkInfo;
                Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.a);
                LowSpeedDownloadInterceptor lowSpeedDownloadInterceptor = (LowSpeedDownloadInterceptor) this.LJIIIIZZ.getValue();
                if (lowSpeedDownloadInterceptor != null) {
                    numValueOf4 = Integer.valueOf(lowSpeedDownloadInterceptor.LJFF);
                } else {
                    numValueOf4 = null;
                }
                C12O4.LIZIZ(aPKDownloadStatus, downloadInfo, c12o8, lValueOf, null, numValueOf4, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DownloadInfo downloadInfo2 = downloadInfo;
                        if (downloadInfo2 != null) {
                            BaseTaskBuilder baseTaskBuilder2 = baseTaskBuilder;
                            C19789512Oc c19789512Oc = baseTaskBuilder2.LIZ.LIZIZ;
                            downloadInfo2.getDownloadProcess();
                            c19789512Oc.getClass();
                            C19789512Oc c19789512Oc2 = baseTaskBuilder2.LIZ.LIZIZ;
                            downloadInfo2.getRealDownloadTime();
                            c19789512Oc2.getClass();
                        }
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onRetry(downloadInfo, baseException);
                }
                C12O4.LIZIZ(APKDownloadStatus.Retry, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), baseException, null, this.LIZLLL);
                this.LJII.post(new Runnable() { // from class: X.12Oa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onRetry");
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            @Deprecated(message = "Deprecated in Java")
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onRetryDelay(downloadInfo, baseException);
                }
                C12O4.LIZIZ(APKDownloadStatus.RetryDelay, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), baseException, null, this.LIZLLL);
                this.LJII.post(new Runnable() { // from class: X.12Ob
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C12O4.LIZLLL("GlobalListener: onRetryDelay");
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, final BaseException baseException) {
                String strValueOf;
                Integer numValueOf;
                String errorMessage;
                String value;
                IDownloadListener iDownloadListenerLIZ = this.LIZ();
                if (iDownloadListenerLIZ != null) {
                    iDownloadListenerLIZ.onFailed(downloadInfo, baseException);
                }
                Map<String, Object> map2 = this.LIZLLL;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("issue_name", "on_retry");
                if (downloadInfo == null || (strValueOf = String.valueOf(ObjectExtKt.toInt(downloadInfo.isAutoResumed()))) == null) {
                    strValueOf = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_auto_resumed", strValueOf);
                if (baseException != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    eventMapBuilderNewBuilder.appendParam("throwable_name", baseException.getClass().getSimpleName());
                    StackTraceElement[] stackTrace = baseException.getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    if (stackTrace.length != 0) {
                        String className = baseException.getStackTrace()[0].getClassName();
                        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) className, new char[]{'.'}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() > 1) {
                            className = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
                        }
                        eventMapBuilderNewBuilder.appendParam("throwable_from_class", className);
                        String fileName2 = baseException.getStackTrace()[0].getFileName();
                        if (fileName2 == null) {
                            fileName2 = "unknown";
                        }
                        eventMapBuilderNewBuilder.appendParam("throwable_from_file", fileName2);
                        eventMapBuilderNewBuilder.appendParam("throwable_from_method", baseException.getStackTrace()[0].getMethodName());
                    }
                }
                if (downloadInfo != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    eventMapBuilderNewBuilder.appendParam("info_name", downloadInfo.getName());
                    eventMapBuilderNewBuilder.appendParam("info_progress", downloadInfo.getDownloadProcess());
                    eventMapBuilderNewBuilder.appendParam("info_url", downloadInfo.getUrl());
                    eventMapBuilderNewBuilder.appendParam("info_status", downloadInfo.getRealStatus());
                    eventMapBuilderNewBuilder.appendParam("info_file_length", downloadInfo.getExpectFileLength());
                    eventMapBuilderNewBuilder.appendParam("info_real_download_time", downloadInfo.getRealDownloadTime());
                    BaseException failedException = downloadInfo.getFailedException();
                    String strSubstring = null;
                    if (failedException != null) {
                        numValueOf = Integer.valueOf(failedException.getErrorCode());
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("info_exception_error_code", numValueOf);
                    BaseException failedException2 = downloadInfo.getFailedException();
                    if (failedException2 != null && (errorMessage = failedException2.getErrorMessage()) != null) {
                        MatchResult matchResultFind$default = Regex.find$default(new Regex(".\\w*Exception"), errorMessage, 0, 2, null);
                        if (matchResultFind$default != null && (value = matchResultFind$default.getValue()) != null && value.length() != 0) {
                            strSubstring = value.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = "[UnknownClass]";
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("info_exception_error_class", strSubstring);
                    eventMapBuilderNewBuilder.appendParam("info_http_status_message", downloadInfo.getHttpStatusMessage());
                    eventMapBuilderNewBuilder.appendParam("info_retry_time", downloadInfo.getCurRetryTime());
                    eventMapBuilderNewBuilder.appendParam("info_retry_total_time", downloadInfo.getCurRetryTimeInTotal());
                    eventMapBuilderNewBuilder.appendParam("info_retry_count", downloadInfo.getRetryCount());
                    eventMapBuilderNewBuilder.appendParam("info_throttle_speed", downloadInfo.getThrottleNetSpeed());
                }
                if (map2 != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue().toString());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("custom_download_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadLogUtils", "com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadLogUtils", "logDownloadRetry", "(Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Ljava/lang/Throwable;Ljava/util/Map;)V", "0");
                C12O4.LIZIZ(APKDownloadStatus.Fail, downloadInfo, apkInfo, Long.valueOf(System.currentTimeMillis() - this.a), baseException, null, this.LIZLLL);
                final BaseTaskBuilder baseTaskBuilder = this;
                baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12OK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message;
                        baseTaskBuilder.LIZ.LIZIZ.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GlobalListener: onFailed ");
                        BaseException baseException2 = baseException;
                        if (baseException2 != null) {
                            message = baseException2.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        C12O4.LIZLLL(StringBuilderCache.release(sb));
                        baseTaskBuilder.LIZ.LIZIZ.LIZIZ = -1L;
                    }
                });
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseTaskBuilder_<init>_mainHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 478));
    }
}
