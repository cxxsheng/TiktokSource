package com.ss.android.downloadlib.applink;

import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppLinkOptimiseHelper {
    public static Handler sUIHandler;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppLinkOptimiseHelper_<clinit>_sUIHandler");
        sUIHandler = transmitHandler;
    }

    public static int checkAppLinkSuccessCount(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_check_count", 10);
    }

    public static int checkAppLinkSuccessDelay(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_check_delay", 1);
    }

    public static long checkAppLinkTimeout(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("app_link_check_timeout", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    public static boolean dialogSwitchIsOpen(NativeDownloadModel nativeDownloadModel) {
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_opt_dialog_switch") == 1) {
            return true;
        }
        return false;
    }

    public static boolean installSwitchIsOpen(NativeDownloadModel nativeDownloadModel) {
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_opt_install_switch") == 1) {
            return true;
        }
        return false;
    }

    public static boolean invokeSwitchIsOpen(NativeDownloadModel nativeDownloadModel) {
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_opt_invoke_switch") == 1) {
            return true;
        }
        return false;
    }

    public static boolean switchIsOpen(NativeDownloadModel nativeDownloadModel) {
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_opt_switch") == 1) {
            return true;
        }
        return false;
    }

    public static long getInvokeAppBackTimeLimit(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return PageSessionHandleDelay.DEFAULT;
        }
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_opt_back_time_limit", 3) * 1000;
    }

    public static void checkAppLinkSuccessDelay(final NativeDownloadModel nativeDownloadModel, final int i) {
        if (i <= 0) {
            return;
        }
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.applink.AppLinkOptimiseHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                int i2 = 1;
                if (ToolUtils.isAppActivatedByPKG(nativeDownloadModel.getPackageName())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (!nativeDownloadModel.isDeeplinkAfterBackApp()) {
                            i2 = 2;
                        }
                        jSONObject.putOpt("deeplink_source", Integer.valueOf(i2));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AppLinkOptimiseHelper$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    AdEventHandler.getInstance().sendUnityEvent("deeplink_success_2", jSONObject, nativeDownloadModel);
                    return;
                }
                AppLinkOptimiseHelper.checkAppLinkSuccessDelay(nativeDownloadModel, i - 1);
            }
        }, checkAppLinkSuccessDelay(nativeDownloadModel) * 1000);
    }

    public static void invoke(final NativeDownloadModel nativeDownloadModel, final IAppLinkOptimiseCallback iAppLinkOptimiseCallback) {
        boolean z;
        boolean zIsAppForeground = AppStatusManager.getInstance().isAppForeground();
        if (!zIsAppForeground && Build.VERSION.SDK_INT >= 29) {
            ToolUtils.tryMoveAppToFront();
        }
        boolean zIsAppForeground2 = AppStatusManager.getInstance().isAppForeground();
        boolean z2 = true;
        if (!zIsAppForeground && zIsAppForeground2) {
            z = true;
        } else {
            z = false;
        }
        if (nativeDownloadModel != null) {
            nativeDownloadModel.setDeeplinkAfterBackApp(z);
        }
        if (!z && !zIsAppForeground) {
            z2 = false;
        }
        iAppLinkOptimiseCallback.invoke(z2);
        if (nativeDownloadModel == null) {
            return;
        }
        checkAppLinkSuccessDelay(nativeDownloadModel, checkAppLinkSuccessCount(nativeDownloadModel));
        if (zIsAppForeground2) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AppStatusManager.getInstance().registerAppSwitchListener(new AppStatusManager.AppStatusChangeListener() { // from class: com.ss.android.downloadlib.applink.AppLinkOptimiseHelper.1
            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
            public void onAppBackground() {
            }

            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
            public void onAppForeground() {
                AppStatusManager.getInstance().unregisterAppSwitchListener(this);
                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.applink.AppLinkOptimiseHelper.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        boolean zIsAppActivatedByPKG = ToolUtils.isAppActivatedByPKG(nativeDownloadModel.getPackageName());
                        long invokeAppBackTimeLimit = AppLinkOptimiseHelper.getInvokeAppBackTimeLimit(nativeDownloadModel);
                        if (!zIsAppActivatedByPKG || invokeAppBackTimeLimit >= System.currentTimeMillis() - jCurrentTimeMillis) {
                            long jCheckAppLinkTimeout = AppLinkOptimiseHelper.checkAppLinkTimeout(nativeDownloadModel);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (jCurrentTimeMillis2 - jCurrentTimeMillis > jCheckAppLinkTimeout) {
                                AdEventHandler.getInstance().sendUnityEvent("deeplink_delay_timeout", nativeDownloadModel);
                                return;
                            }
                            nativeDownloadModel.setDeeplinkAfterBackApp(true);
                            AdEventHandler.getInstance().sendUnityEvent("deeplink_delay_invoke", nativeDownloadModel);
                            iAppLinkOptimiseCallback.invoke(true);
                            NativeDownloadModel nativeDownloadModel2 = nativeDownloadModel;
                            AppLinkOptimiseHelper.checkAppLinkSuccessDelay(nativeDownloadModel2, AppLinkOptimiseHelper.checkAppLinkSuccessCount(nativeDownloadModel2));
                        }
                    }
                });
            }
        });
    }
}
