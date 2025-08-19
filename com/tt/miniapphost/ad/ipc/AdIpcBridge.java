package com.tt.miniapphost.ad.ipc;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcBridge {
    public static AdIpcProvider getMainIpcProvider() {
        return (AdIpcProvider) getMainIpc().create(AdIpcProvider.class);
    }

    public static BdpIPC getMainIpc() {
        return ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC();
    }

    public static void onTrackEvent(final JSONObject jSONObject) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().onTrackEvent(jSONObject);
            }
        });
    }

    public static AdIpcProvider getMiniProAdIpcProvider(String str) {
        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(str);
        if (bindLaunchInfo != null) {
            return (AdIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(AdIpcProvider.class);
        }
        return null;
    }

    public static void adTrackUrls(final List<String> list, final JSONObject jSONObject) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().adTrackUrls(list, jSONObject);
            }
        });
    }

    public static void cancelAdDownload(final JSONObject jSONObject, final AdIpcListener adIpcListener) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().cancelAdDownload(jSONObject, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.3.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, AdIpcDownloadModel adIpcDownloadModel) {
                        AdIpcListener adIpcListener2 = adIpcListener;
                        if (adIpcListener2 != null) {
                            if (i == 8) {
                                adIpcListener2.onIpcSuccess();
                            } else {
                                adIpcListener2.onIpcFailure();
                            }
                        }
                    }
                });
            }
        });
    }

    public static void logAdEventV3(final String str, final JSONObject jSONObject) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().logAdEventV3(str, jSONObject);
            }
        });
    }

    public static void preload(final String str, final List<String> list) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().preload(str, list);
            }
        });
    }

    public enum MethodType {
        shouldShow("shouldShow"),
        hideComponentOnClose("hideComponentOnClose"),
        hideComponentOnHide("hideComponentOnHide"),
        OpenSchema("OpenSchema");

        public final String value;

        MethodType(String str) {
            this.value = str;
        }
    }

    public static void unbindAdDownload(final JSONObject jSONObject, final int i, final AdIpcListener adIpcListener) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().unbindAdDownload(jSONObject, i, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.4.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str, AdIpcDownloadModel adIpcDownloadModel) {
                        AdIpcListener adIpcListener2 = adIpcListener;
                        if (adIpcListener2 != null) {
                            if (i2 == 8) {
                                adIpcListener2.onIpcSuccess();
                            } else {
                                adIpcListener2.onIpcFailure();
                            }
                        }
                    }
                });
            }
        });
    }

    public static void startLive(String str, String str2, String str3) {
        String uniqueId;
        BdpAppContext appContextByAppId = MiniAppContextManager.INSTANCE.getAppContextByAppId(str3);
        boolean zIsInHostStack = false;
        if (appContextByAppId != null) {
            Activity currentActivity = appContextByAppId.getCurrentActivity();
            if (currentActivity instanceof BaseContainerActivity) {
                zIsInHostStack = ((BaseContainerActivity) currentActivity).isInHostStack();
            }
            uniqueId = appContextByAppId.getUniqueId();
        } else {
            uniqueId = null;
        }
        startLive(str, str2, str3, uniqueId, -1, Boolean.valueOf(zIsInHostStack));
    }

    public static void adDownload(final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final AdIpcListener adIpcListener) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().adDownload(jSONObject, jSONObject2, jSONObject3, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.2.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, AdIpcDownloadModel adIpcDownloadModel) {
                        AdIpcListener adIpcListener2 = adIpcListener;
                        if (adIpcListener2 != null) {
                            if (i == 8) {
                                adIpcListener2.onIpcSuccess();
                            } else if (i == 10) {
                                adIpcListener2.doSomething();
                            } else {
                                adIpcListener2.onIpcFailure();
                            }
                        }
                    }
                });
            }
        });
    }

    public static void bindAdDownload(final JSONObject jSONObject, final int i, final AdIpcDownloadListener adIpcDownloadListener, final AdIpcListener adIpcListener) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                final AdIpcDownloadListenerOnUiThread adIpcDownloadListenerOnUiThread = new AdIpcDownloadListenerOnUiThread(adIpcDownloadListener);
                AdIpcBridge.getMainIpcProvider().bindAdDownload(jSONObject, i, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str, AdIpcDownloadModel adIpcDownloadModel) {
                        int i3 = 0;
                        switch (i2) {
                            case 1:
                                adIpcDownloadListenerOnUiThread.onIdle();
                                break;
                            case 2:
                                adIpcDownloadListenerOnUiThread.onDownloadStart();
                                break;
                            case 3:
                                AdIpcDownloadListener adIpcDownloadListener2 = adIpcDownloadListenerOnUiThread;
                                if (adIpcDownloadModel != null) {
                                    i3 = adIpcDownloadModel.percent;
                                }
                                adIpcDownloadListener2.onDownloadActive(adIpcDownloadModel, i3);
                                break;
                            case 4:
                                AdIpcDownloadListener adIpcDownloadListener3 = adIpcDownloadListenerOnUiThread;
                                if (adIpcDownloadModel != null) {
                                    i3 = adIpcDownloadModel.percent;
                                }
                                adIpcDownloadListener3.onDownloadPaused(adIpcDownloadModel, i3);
                                break;
                            case 5:
                                adIpcDownloadListenerOnUiThread.onDownloadFailed(adIpcDownloadModel);
                                break;
                            case 6:
                                adIpcDownloadListenerOnUiThread.onInstalled(adIpcDownloadModel);
                                break;
                            case 7:
                                adIpcDownloadListenerOnUiThread.onDownloadFinished(adIpcDownloadModel);
                                break;
                            case 8:
                                AdIpcListener adIpcListener2 = adIpcListener;
                                if (adIpcListener2 != null) {
                                    adIpcListener2.onIpcSuccess();
                                    break;
                                }
                                break;
                            default:
                                AdIpcListener adIpcListener3 = adIpcListener;
                                if (adIpcListener3 != null) {
                                    adIpcListener3.onIpcFailure();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        });
    }

    public static void storeAdDataFromIPC(final String str, final String str2, final String str3, final String str4) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().storeAdDataFromIPC(str, str2, str3, str4);
            }
        });
    }

    public static void iLokiReturn(final String str, final String str2, final boolean z, Integer num, final String str3) {
        final int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        if (str3 == null) {
            str3 = "";
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcProvider miniProAdIpcProvider = AdIpcBridge.getMiniProAdIpcProvider(str);
                if (miniProAdIpcProvider != null) {
                    miniProAdIpcProvider.iLokiReturn(str2, z, iIntValue, str3);
                }
            }
        });
    }

    public static void dealMannorMethod(final String str, final String str2, final String str3, final JSONObject jSONObject, final String str4, final IpcBaseCallback<Boolean> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().dealMannorMethod(str, str2, str3, jSONObject, str4, new IpcBaseCallback<Boolean>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.13.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str5, Boolean bool) {
                        IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                        if (ipcBaseCallback2 != null) {
                            ipcBaseCallback2.onResponse(i, str5, bool);
                        }
                    }
                });
            }
        });
    }

    public static void startLive(final String str, final String str2, final String str3, final String str4, final int i, final Boolean bool) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().startLive(str, str2, str3, str4, i, bool);
            }
        });
    }

    public static void logAdEvent(final String str, final String str2, final long j, final long j2, final String str3, final JSONObject jSONObject, final int i) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcBridge.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcBridge.getMainIpcProvider().logAdEvent(str, str2, j, j2, str3, jSONObject, i);
            }
        });
    }
}
