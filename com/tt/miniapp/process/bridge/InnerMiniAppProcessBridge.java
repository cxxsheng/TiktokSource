package com.tt.miniapp.process.bridge;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InnerMiniAppProcessBridge {
    public static void broadcastLangChangeEvent(final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ProcessMonitor appXProcessMonitor = MiniAppLaunchInfoPool.getAppXProcessMonitor();
                if (!ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), appXProcessMonitor.processName)) {
                    return;
                }
                ((MiniAppInnerIpcProvider) appXProcessMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).notifyLangChangeEvent(str);
            }
        });
    }

    public static void notifyAllMiniAppUpdateAnchorBtnState(final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ProcessMonitor appXProcessMonitor = MiniAppLaunchInfoPool.getAppXProcessMonitor();
                if (!ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), appXProcessMonitor.processName)) {
                    return;
                }
                ((MiniAppInnerIpcProvider) appXProcessMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).updateAnchorBtnState(str);
            }
        });
    }

    public static void notifyUpdateSnapshotEvent(String str) {
        final LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(str);
        if (bindLaunchInfo == null) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ((MiniAppInnerIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).notifyUpdateSnapshot();
            }
        });
    }

    public static String getAppXContextCurrentUrl(String str) {
        ProcessMonitor appXProcessMonitor = MiniAppLaunchInfoPool.getAppXProcessMonitor();
        if (ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), appXProcessMonitor.processName)) {
            return ((MiniAppInnerIpcProvider) appXProcessMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).getAppXContextCurrentUrl(str);
        }
        return null;
    }

    public static void notifyLiveCastCommand(final String str, final String str2, final Bundle bundle) {
        Surface surface;
        if (str2.equals("command_live_cast_stop") && bundle != null && bundle.getBoolean("key_is_success")) {
            BdpLogger.i("miniapp_live_cast", "notifyLiveCastCommand  command:", str2, str, Boolean.valueOf(bundle.getBoolean("key_is_success")));
        } else if (str2.equals("command_live_cast_start") && bundle != null) {
            boolean z = bundle.getBoolean("key_is_success");
            if (z) {
                Parcelable parcelable = bundle.getParcelable("key_surface");
                IFrameReader hostReader = LiveCastController.getHostReader(str);
                CustomerProcessFrameReader customerProcessFrameReader = null;
                if (parcelable instanceof Surface) {
                    surface = (Surface) parcelable;
                } else {
                    surface = null;
                }
                if (hostReader instanceof CustomerProcessFrameReader) {
                    customerProcessFrameReader = (CustomerProcessFrameReader) hostReader;
                }
                LiveCastController.setLiveCoreSurface(str, surface, customerProcessFrameReader);
            }
            BdpLogger.i("miniapp_live_cast", "notifyLiveCastCommand  command:", str2, str, Boolean.valueOf(z), bundle.getParcelable("key_surface"));
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ProcessMonitor appXProcessMonitor = MiniAppLaunchInfoPool.getAppXProcessMonitor();
                if (ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), appXProcessMonitor.processName)) {
                    ((MiniAppInnerIpcProvider) appXProcessMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).notifyLiveCastCommand(str, str2, bundle);
                }
            }
        });
    }

    public static void getSnapshot(final String str, final String str2, final int i, final IpcBaseCallback<String> ipcBaseCallback) {
        final LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(str);
        if (bindLaunchInfo == null) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ((MiniAppInnerIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).getSnapShot(str, str2, i, ipcBaseCallback);
            }
        });
    }

    public static void preloadContext(ProcessMonitor processMonitor, String str, PreloadEntryType preloadEntryType, ExtraParams extraParams) {
        Bundle bundle;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerMiniAppProcessBridge", "in main process preloadContext to child process");
        }
        MiniAppInnerIpcProvider miniAppInnerIpcProvider = (MiniAppInnerIpcProvider) processMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class);
        String str2 = preloadEntryType.name;
        if (extraParams != null) {
            bundle = extraParams.toBundle();
        } else {
            bundle = null;
        }
        miniAppInnerIpcProvider.preloadContext(str, str2, bundle);
    }

    public static void dispatchHostEventToMiniApp(final String str, final LaunchInfo launchInfo, final String str2, final String str3, JSONObject jSONObject) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerMiniAppProcessBridge", "in main process dispatchHostEventToMiniApp to child process");
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    ((MiniAppInnerIpcProvider) launchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).dispatchHostEventToMiniApp(str3, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } else {
                    ((MiniAppInnerIpcProvider) launchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).dispatchHostEventToMiniApp(str, str3, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        });
    }
}
