package com.bytedance.bdp.app.miniapp.appdownloader.ipc;

import X.C12K0;
import X.C12K4;
import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public class DownloadIpcProviderImpl implements DownloadIpcProvider {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public String getDownloadStatus(String str) {
        return C12K4.LIZ.getDownloadStatus(str);
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void onAppDestroy(String str) {
        C12K4.LIZ.onAppDestroy(str);
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void onAppPause(String str) {
        C12K4.LIZ.onAppPause(str);
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void onAppResume(String str) {
        C12K4.LIZ.onAppResume(str);
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void onProcessDestroy(String str) {
        C12K4.LIZ.onProcessDestroy(str);
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void cancel(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
        } else {
            C12K4.LIZ.LIZJ(bdpDownloadTask).cancel(bdpDownloadTask);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void download(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
        } else {
            C12K4.LIZ.LIZJ(bdpDownloadTask).download(bdpDownloadTask);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
            return null;
        }
        return C12K4.LIZ.LIZJ(bdpDownloadTask).getDownloadResponse(bdpDownloadTask);
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void pause(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
        } else {
            C12K4.LIZ.LIZJ(bdpDownloadTask).pause(bdpDownloadTask);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void resume(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
        } else {
            C12K4.LIZ.LIZJ(bdpDownloadTask).resume(bdpDownloadTask);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void unsubscribe(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
        } else {
            C12K4.LIZ.LIZJ(bdpDownloadTask).unsubscribe(bdpDownloadTask);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider
    public void subscribe(BdpDownloadTask bdpDownloadTask, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        if (bdpDownloadTask == null) {
            BdpLogger.logOrToast("DownloadIpcProviderImpl", "downloadTask == null");
            return;
        }
        C12K4.LIZ.LIZJ(bdpDownloadTask).LIZ(bdpDownloadTask, new C12K0() { // from class: X.11yx
            @Override // X.C12K0
            public final void LIZ(String str) {
                Bundle bundle = new Bundle();
                bundle.putString("package", str);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(8, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LIZIZ(BdpDownloadResponse bdpDownloadResponse) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(4, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LIZJ(BdpDownloadResponse bdpDownloadResponse) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(7, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LIZLLL(BdpDownloadResponse bdpDownloadResponse) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(1, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LJ(BdpDownloadResponse bdpDownloadResponse) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(2, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LJFF(BdpDownloadResponse bdpDownloadResponse) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(5, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LJIIIIZZ(BdpDownloadResponse bdpDownloadResponse) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(3, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LJI(String str, String str2, String str3) {
                Bundle bundle = new Bundle();
                bundle.putString("originPackage", str);
                bundle.putString("filePackage", str2);
                bundle.putString(MiPushMessage.KEY_EXTRA, str3);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(9, null, bundle);
                }
            }

            @Override // X.C12K0
            public final void LJII(BdpDownloadResponse bdpDownloadResponse, int i, String str) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("response", bdpDownloadResponse);
                bundle.putInt("errorCode", i);
                bundle.putString("errorMessage", str);
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(6, null, bundle);
                }
            }
        });
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(0, null, null);
        }
        if (this.LIZ.getAndSet(true)) {
            MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(new ProcessStatusListener() { // from class: X.12K1
                @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                public final void onAlive(ProcessMonitor processMonitor) {
                }

                @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                public final void onDied(List<String> list, ProcessMonitor processMonitor) {
                    C12K4.LIZ.onProcessDestroy(processMonitor.processIdentity);
                }
            });
        }
    }
}
