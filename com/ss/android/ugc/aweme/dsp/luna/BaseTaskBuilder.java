package com.ss.android.ugc.aweme.dsp.luna;

import X.C12OM;
import X.C12P2;
import X.C19790712Oo;
import X.C19791012Or;
import X.InterfaceC19791812Oz;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationAction;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationType;
import com.ss.android.ugc.aweme.dsp.download.interceptor.LowSpeedDownloadInterceptor;
import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class BaseTaskBuilder {
    public final LunaApkInfo LIZ;
    public final String LIZIZ;
    public final Map<Object, InterfaceC19791812Oz> LIZJ;
    public final Map<Object, C12OM> LIZLLL;
    public final Map<String, Object> LJ;
    public final C19790712Oo LJFF;
    public final C19791012Or LJI;
    public final TransmitHandler LJII;
    public final Lazy LJIIIIZZ;

    public abstract int LIZ();

    public abstract IDownloadListener LIZIZ();

    public final boolean LIZJ(int i, DownloadInfo downloadInfo) {
        Integer numValueOf;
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
                                        String str = C12P2.LIZ;
                                        C12P2.LJFF(false);
                                        return false;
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
                String str2 = C12P2.LIZ;
                C12P2.LJI();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.12Oo] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.12Or] */
    public BaseTaskBuilder(LunaApkInfo apkInfo, String fileName, Map<Object, InterfaceC19791812Oz> eventListeners, Map<Object, C12OM> progressListeners, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(apkInfo, "apkInfo");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(eventListeners, "eventListeners");
        Intrinsics.checkNotNullParameter(progressListeners, "progressListeners");
        this.LIZ = apkInfo;
        this.LIZIZ = fileName;
        this.LIZJ = eventListeners;
        this.LIZLLL = progressListeners;
        this.LJ = map;
        this.LJFF = new INotificationClickCallback() { // from class: X.12Oo
            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
            public final boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
                return true;
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
            public final boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
                LunaNotificationType lunaNotificationType = C12OJ.LIZ;
                C12OJ.LIZ(LunaNotificationAction.GUIDE);
                GuideUseLunaUtils.LIZ.LJIIJ(GuideUseLunaScene.DOWNLOADER_NOTIFICATION, new BaseLunaLaunchLogParams(), null, false, null);
                C12OC.LJIIL(downloadInfo, ActivityStack.isAppBackGround());
                return true;
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
            public final boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
                LunaNotificationType lunaNotificationType = C12OJ.LIZ;
                C12OJ.LIZ(LunaNotificationAction.INSTALL);
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                boolean zIsAppBackGround = ActivityStack.isAppBackGround();
                if (zIsAppBackGround && C19790512Om.LIZ().LIZ()) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(applicationContext, "aweme://main");
                    smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.12Op
                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onActionResult(Object obj) {
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onFail(String str, String str2) {
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onIntercept(String str) {
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onMatched(String str) {
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onMissed(String str) {
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onSuccess() {
                            C19790412Ol c19790412Ol = C19790412Ol.LIZ;
                            LunaAPKInstallScene lunaAPKInstallScene = LunaAPKInstallScene.USER_NOTIFICATION_CLICK;
                            LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                            C19790412Ol.LIZ.LIZ(lunaAPKInstallScene, false, true, false, LunaDownloadUtils.LIZLLL());
                        }
                    });
                    smartRouteBuildRoute.open();
                } else {
                    C19790412Ol c19790412Ol = C19790412Ol.LIZ;
                    LunaAPKInstallScene lunaAPKInstallScene = LunaAPKInstallScene.USER_NOTIFICATION_CLICK;
                    LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                    C19790412Ol.LIZ.LIZ(lunaAPKInstallScene, false, true, false, LunaDownloadUtils.LIZLLL());
                }
                C12OC.LJIIL(downloadInfo, zIsAppBackGround);
                return true;
            }
        };
        this.LJI = new IAppDownloadEventListener() { // from class: X.12Or
            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final String getNotifyProcessName() throws Throwable {
                String strLIZ = C709802j7.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentProcessName(...)");
                return strLIZ;
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final boolean installIntercept(final boolean z) {
                BaseTaskBuilder baseTaskBuilder = this.a;
                for (final Map.Entry<Object, InterfaceC19791812Oz> entry : baseTaskBuilder.LIZJ.entrySet()) {
                    baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12Oy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            entry.getValue().installIntercept(z);
                        }
                    });
                }
                return false;
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppDownloadCancel(final DownloadInfo downloadInfo) {
                BaseTaskBuilder baseTaskBuilder = this.a;
                for (final Map.Entry<Object, InterfaceC19791812Oz> entry : baseTaskBuilder.LIZJ.entrySet()) {
                    baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12Ou
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            entry.getValue().onAppDownloadCancel(downloadInfo);
                        }
                    });
                }
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstalled(final Context context, final String str) {
                DownloadInfo downloadInfoLIZIZ;
                C12P9.LIZIZ = System.currentTimeMillis();
                LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.Installed;
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                if (lunaDownloadDelegate != null) {
                    downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ();
                } else {
                    downloadInfoLIZIZ = null;
                }
                C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, C12P9.LIZ(C12P9.LJ), LunaDownloadUtils.LJIIIZ, null, this.a.LJ);
                BaseTaskBuilder baseTaskBuilder = this.a;
                for (final Map.Entry<Object, InterfaceC19791812Oz> entry : baseTaskBuilder.LIZJ.entrySet()) {
                    baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12Ox
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            entry.getValue().onAppInstalled(context, str);
                        }
                    });
                }
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public void onAppDownloadEvent(final int i, final String str, final int i2, final long j) {
                BaseTaskBuilder baseTaskBuilder = this.a;
                for (final Map.Entry<Object, InterfaceC19791812Oz> entry : baseTaskBuilder.LIZJ.entrySet()) {
                    baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12Ov
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            entry.getValue().onAppDownloadEvent(i, str, i2, j);
                        }
                    });
                }
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstallError(final int i, final String str, final String str2, final String str3) {
                DownloadInfo downloadInfoLIZIZ;
                LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.InstallError;
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                if (lunaDownloadDelegate != null) {
                    downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ();
                } else {
                    downloadInfoLIZIZ = null;
                }
                C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, C12P9.LIZ(C12P9.LJ), LunaDownloadUtils.LJIIIZ, new BaseException(), this.a.LJ);
                BaseTaskBuilder baseTaskBuilder = this.a;
                for (final Map.Entry<Object, InterfaceC19791812Oz> entry : baseTaskBuilder.LIZJ.entrySet()) {
                    baseTaskBuilder.LJII.post(new Runnable() { // from class: X.12Ow
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            entry.getValue().onAppInstallError(i, str, str2, str3);
                        }
                    });
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseTaskBuilder_<init>_mainHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 490));
    }
}
