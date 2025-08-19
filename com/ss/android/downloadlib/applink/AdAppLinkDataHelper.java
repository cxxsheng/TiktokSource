package com.ss.android.downloadlib.applink;

import X.C11ZY;
import X.C12VK;
import X.C12VO;
import X.C12VQ;
import X.C12WB;
import X.C12WO;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.download.api.config.DownloadEventModelFactory;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.applink.AdAppLinkDataHelper;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdAppLinkDataHelper {
    public static final String TAG = "AdAppLinkDataHelper";

    /* renamed from: com.ss.android.downloadlib.applink.AdAppLinkDataHelper$1, reason: invalid class name */
    public static class AnonymousClass1 implements C12WO {
        public final /* synthetic */ IAdHostUIProvider val$adHostUIProvider;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ boolean val$toastBackUp;

        @Override // X.C12WO
        public AppLinkResult intercept(C12WB c12wb) {
            try {
                Handler mainHandler = DownloadDispatcher.getInstance().getMainHandler();
                final boolean z = this.val$toastBackUp;
                final IAdHostUIProvider iAdHostUIProvider = this.val$adHostUIProvider;
                final Context context = this.val$context;
                mainHandler.post(new Runnable() { // from class: X.11Za
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdAppLinkDataHelper.AnonymousClass1.lambda$intercept$0(z, iAdHostUIProvider, context);
                    }
                });
                return c12wb.LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdAppLinkDataHelper$1", "int", "java/lang/Exception", ProfileManager.VERSION);
                AppLinkResult.Type.Companion.getClass();
                AppLinkResult.Message.Companion.getClass();
                return new AppLinkResult(-1, 32);
            }
        }

        public AnonymousClass1(boolean z, IAdHostUIProvider iAdHostUIProvider, Context context) {
            this.val$toastBackUp = z;
            this.val$adHostUIProvider = iAdHostUIProvider;
            this.val$context = context;
        }

        public static /* synthetic */ void lambda$intercept$0(boolean z, IAdHostUIProvider iAdHostUIProvider, Context context) {
            if (z) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalInfo.getContext(), "前往手机应用商店", 0));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdAppLinkDataHelper$1", "lambda$intercept$0", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderLogger.INSTANCE.innerLogE(AdAppLinkDataHelper.TAG, "generateMarketAppLinkInterceptor", "跳转商店失败，Toast crash");
                    return;
                }
            }
            if (iAdHostUIProvider != null) {
                iAdHostUIProvider.showToast(8, context, null, "前往手机应用商店", null, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<X.C12WO> generateMarketAppLinkInterceptor(android.content.Context r4) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<com.ss.android.download.api.runtime.IAdHostUIProvider> r0 = com.ss.android.download.api.runtime.IAdHostUIProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdHostUIProvider r2 = (com.ss.android.download.api.runtime.IAdHostUIProvider) r2
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r0 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r0 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r0
            if (r0 == 0) goto L27
            int r0 = r0.getToastBackup()
            r1 = 1
            if (r0 != r1) goto L27
        L1e:
            com.ss.android.downloadlib.applink.AdAppLinkDataHelper$1 r0 = new com.ss.android.downloadlib.applink.AdAppLinkDataHelper$1
            r0.<init>(r1, r2, r4)
            r3.add(r0)
            return r3
        L27:
            r1 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkInterceptor(android.content.Context):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<X.C12WO> generateMarketAppLinkInterceptorForWeak(final java.lang.ref.WeakReference<android.content.Context> r4) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<com.ss.android.download.api.runtime.IAdHostUIProvider> r0 = com.ss.android.download.api.runtime.IAdHostUIProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdHostUIProvider r2 = (com.ss.android.download.api.runtime.IAdHostUIProvider) r2
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r0 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r0 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r0
            if (r0 == 0) goto L27
            int r0 = r0.getToastBackup()
            r1 = 1
            if (r0 != r1) goto L27
        L1e:
            X.11ZX r0 = new X.11ZX
            r0.<init>()
            r3.add(r0)
            return r3
        L27:
            r1 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.applink.AdAppLinkDataHelper.generateMarketAppLinkInterceptorForWeak(java.lang.ref.WeakReference):java.util.List");
    }

    public static C12VK generateQuickAppOpenAppLinkModel(DownloadModel downloadModel, String openUrl) {
        String logExtra;
        BizLineType bizLineType;
        C12VO c12vo = new C12VO();
        c12vo.LIZ.LIZIZ = downloadModel.getId();
        if (downloadModel.getLogExtra() == null) {
            logExtra = "";
        } else {
            logExtra = downloadModel.getLogExtra();
        }
        c12vo.LJFF(logExtra);
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        c12vo.LIZ.LJFF = openUrl;
        c12vo.LIZJ(2);
        if (downloadModel.getBizLineType() == null) {
            bizLineType = BizLineType.DEFAULT;
        } else {
            bizLineType = downloadModel.getBizLineType();
        }
        c12vo.LIZIZ(bizLineType);
        return c12vo.LIZ();
    }

    public static C12VK generateIntentAppLinkModel(NativeDownloadModel nativeDownloadModel, Intent intent) {
        String logExtra;
        boolean z;
        BizLineType bizLineType = nativeDownloadModel.getModel().getBizLineType();
        C12VO c12vo = new C12VO();
        c12vo.LIZ.LIZIZ = nativeDownloadModel.getId();
        if (nativeDownloadModel.getLogExtra() == null) {
            logExtra = "";
        } else {
            logExtra = nativeDownloadModel.getLogExtra();
        }
        c12vo.LJFF(logExtra);
        if (nativeDownloadModel.getDownloadScene() != 0) {
            z = true;
        } else {
            z = false;
        }
        c12vo.LIZ.LJIIIIZZ = z;
        c12vo.LJI(nativeDownloadModel.getPackageName());
        Intrinsics.checkNotNullParameter(intent, "intent");
        c12vo.LIZ.LJIILIIL = intent;
        c12vo.LIZJ(2);
        if (bizLineType == null) {
            bizLineType = BizLineType.DEFAULT;
        }
        c12vo.LIZIZ(bizLineType);
        c12vo.LIZLLL(nativeDownloadModel.getController().getCertId());
        c12vo.LJ(nativeDownloadModel.getController().getBizParamsJson());
        return c12vo.LIZ();
    }

    public static C12VK generateOpenUrlAppLinkModel(NativeDownloadModel nativeDownloadModel, String openUrl) {
        String logExtra;
        boolean z;
        if (nativeDownloadModel != null) {
            BizLineType bizLineType = nativeDownloadModel.getModel().getBizLineType();
            C12VO c12vo = new C12VO();
            c12vo.LIZ.LIZIZ = nativeDownloadModel.getId();
            if (nativeDownloadModel.getLogExtra() == null) {
                logExtra = "";
            } else {
                logExtra = nativeDownloadModel.getLogExtra();
            }
            c12vo.LJFF(logExtra);
            if (nativeDownloadModel.getDownloadScene() != 0) {
                z = true;
            } else {
                z = false;
            }
            c12vo.LIZ.LJIIIIZZ = z;
            c12vo.LJI(nativeDownloadModel.getPackageName());
            Intrinsics.checkNotNullParameter(openUrl, "openUrl");
            c12vo.LIZ.LJFF = openUrl;
            c12vo.LIZJ(2);
            if (bizLineType == null) {
                bizLineType = BizLineType.DEFAULT;
            }
            c12vo.LIZIZ(bizLineType);
            c12vo.LIZLLL(nativeDownloadModel.getController().getCertId());
            c12vo.LJ(nativeDownloadModel.getController().getBizParamsJson());
            return c12vo.LIZ();
        }
        C12VO c12vo2 = new C12VO();
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        c12vo2.LIZ.LJFF = openUrl;
        return c12vo2.LIZ();
    }

    public static C12VK generatePackageNameAppLinkModel(NativeDownloadModel nativeDownloadModel, String packageName) {
        String logExtra;
        boolean z;
        if (nativeDownloadModel != null) {
            BizLineType bizLineType = nativeDownloadModel.getModel().getBizLineType();
            C12VO c12vo = new C12VO();
            c12vo.LIZ.LIZIZ = nativeDownloadModel.getId();
            if (nativeDownloadModel.getLogExtra() == null) {
                logExtra = "";
            } else {
                logExtra = nativeDownloadModel.getLogExtra();
            }
            c12vo.LJFF(logExtra);
            if (nativeDownloadModel.getDownloadScene() != 0) {
                z = true;
            } else {
                z = false;
            }
            c12vo.LIZ.LJIIIIZZ = z;
            c12vo.LJI(nativeDownloadModel.getPackageName());
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            c12vo.LIZ.LJI = packageName;
            c12vo.LIZJ(2);
            if (bizLineType == null) {
                bizLineType = BizLineType.DEFAULT;
            }
            c12vo.LIZIZ(bizLineType);
            c12vo.LIZLLL(nativeDownloadModel.getController().getCertId());
            c12vo.LJ(nativeDownloadModel.getController().getBizParamsJson());
            return c12vo.LIZ();
        }
        C12VO c12vo2 = new C12VO();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        c12vo2.LIZ.LJI = packageName;
        c12vo2.LIZJ(2);
        return c12vo2.LIZ();
    }

    public static AppLinkEventConfig generateCommonAppLinkEventConfig(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) {
        String notEmptyStr;
        String eventRefer;
        DownloadEventModelFactory downloadEventModelFactory = GlobalInfo.getDownloadEventModelFactory();
        if (nativeDownloadModel != null) {
            if (nativeDownloadModel.getExtra() != null) {
                notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEventTag(), nativeDownloadModel.getExtra().optString("tag"), "embeded_ad");
            } else {
                notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEventTag(), "embeded_ad");
            }
            C12VQ c12vq = new C12VQ();
            c12vq.LIZ.LIZLLL = notEmptyStr;
            if (!nativeDownloadModel.isV3Event() && TextUtils.isEmpty(nativeDownloadModel.getEventRefer())) {
                if (downloadEventModelFactory != null) {
                    eventRefer = downloadEventModelFactory.getReferForSdk(nativeDownloadModel.getEvent());
                } else {
                    eventRefer = null;
                }
            } else {
                eventRefer = nativeDownloadModel.getEventRefer();
            }
            AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
            appLinkEventConfig.LJ = eventRefer;
            appLinkEventConfig.LJII = jSONObject;
            c12vq.LIZ.LJI = nativeDownloadModel.isV3Event();
            c12vq.LIZ.LJIIJ = nativeDownloadModel.getExtraEventObject();
            return c12vq.LIZ();
        }
        C12VQ c12vq2 = new C12VQ();
        AppLinkEventConfig appLinkEventConfig2 = c12vq2.LIZ;
        appLinkEventConfig2.LIZLLL = "embeded_ad";
        appLinkEventConfig2.LJII = jSONObject;
        return c12vq2.LIZ();
    }

    public static C12VK generateMarketAppLinkModel(NativeDownloadModel nativeDownloadModel, OpenAppResult openAppResult) {
        String logExtra;
        boolean z;
        String openUrl = "";
        if (nativeDownloadModel != null) {
            BizLineType bizLineType = nativeDownloadModel.getModel().getBizLineType();
            C12VO c12vo = new C12VO();
            c12vo.LIZ.LIZIZ = nativeDownloadModel.getModel().getId();
            if (nativeDownloadModel.getModel().getLogExtra() == null) {
                logExtra = "";
            } else {
                logExtra = nativeDownloadModel.getModel().getLogExtra();
            }
            c12vo.LJFF(logExtra);
            if (nativeDownloadModel.getDownloadScene() != 0) {
                z = true;
            } else {
                z = false;
            }
            c12vo.LIZ.LJIIIIZZ = z;
            c12vo.LJI(nativeDownloadModel.getModel().getPackageName());
            if (openAppResult.getJumpOpenUrl() != null) {
                openUrl = openAppResult.getJumpOpenUrl().toString();
            }
            Intrinsics.checkNotNullParameter(openUrl, "openUrl");
            c12vo.LIZ.LJFF = openUrl;
            Intent intent = openAppResult.getJumpIntent();
            Intrinsics.checkNotNullParameter(intent, "intent");
            c12vo.LIZ.LJIILIIL = intent;
            c12vo.LIZJ(2);
            if (bizLineType == null) {
                bizLineType = BizLineType.DEFAULT;
            }
            c12vo.LIZIZ(bizLineType);
            c12vo.LIZLLL(nativeDownloadModel.getController().getCertId());
            c12vo.LJ(nativeDownloadModel.getController().getBizParamsJson());
            return c12vo.LIZ();
        }
        C12VO c12vo2 = new C12VO();
        if (openAppResult.getJumpOpenUrl() != null) {
            openUrl = openAppResult.getJumpOpenUrl().toString();
        }
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        c12vo2.LIZ.LJFF = openUrl;
        Intent intent2 = openAppResult.getJumpIntent();
        Intrinsics.checkNotNullParameter(intent2, "intent");
        c12vo2.LIZ.LJIILIIL = intent2;
        c12vo2.LIZJ(2);
        return c12vo2.LIZ();
    }

    public static C11ZY generateCommonAppLinkActionConfig(int i, boolean z, long j) {
        C11ZY c11zy = new C11ZY();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    TTDownloaderLogger.INSTANCE.innerLogE(TAG, "generateCommonAppLinkActionConfig", "传入的场景值有问题");
                } else {
                    c11zy.LIZJ = true;
                    c11zy.LJFF = z;
                    return c11zy;
                }
            } else {
                c11zy.LIZIZ = true;
                c11zy.LIZ = true;
                return c11zy;
            }
        } else {
            if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_market_jump_show_toast", 0) != 1) {
                z2 = false;
            }
            c11zy.LIZLLL = z2;
            c11zy.LJFF = z;
            if (j >= 0) {
                c11zy.LJ = j;
                return c11zy;
            }
        }
        return c11zy;
    }

    public static /* synthetic */ void lambda$null$0(boolean z, IAdHostUIProvider iAdHostUIProvider, WeakReference weakReference) {
        if (z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalInfo.getContext(), "前往手机应用商店", 0));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdAppLinkDataHelper", "lam125", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderLogger.INSTANCE.innerLogE(TAG, "generateMarketAppLinkInterceptor", "跳转商店失败，Toast crash");
                return;
            }
        }
        if (iAdHostUIProvider != null && weakReference != null && weakReference.get() != null) {
            iAdHostUIProvider.showToast(8, (Context) weakReference.get(), null, "前往手机应用商店", null, 0);
        }
    }

    public static /* synthetic */ AppLinkResult lambda$generateMarketAppLinkInterceptorForWeak$1(final boolean z, final IAdHostUIProvider iAdHostUIProvider, final WeakReference weakReference, C12WB c12wb) {
        try {
            DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: X.11ZZ
                @Override // java.lang.Runnable
                public final void run() {
                    AdAppLinkDataHelper.lambda$null$0(z, iAdHostUIProvider, weakReference);
                }
            });
            return c12wb.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdAppLinkDataHelper", "lambda$generateMarketAppLinkInterceptorForWeak$1", "java/lang/Exception", ProfileManager.VERSION);
            AppLinkResult.Type.Companion.getClass();
            AppLinkResult.Message.Companion.getClass();
            return new AppLinkResult(-1, 32);
        }
    }
}
