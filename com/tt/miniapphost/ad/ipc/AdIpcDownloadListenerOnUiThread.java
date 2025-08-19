package com.tt.miniapphost.ad.ipc;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes40.dex */
public class AdIpcDownloadListenerOnUiThread implements AdIpcDownloadListener {
    public final AdIpcDownloadListener l;

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onDownloadStart() {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onDownloadStart();
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onIdle() {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onIdle();
            }
        });
    }

    public AdIpcDownloadListenerOnUiThread(AdIpcDownloadListener adIpcDownloadListener) {
        this.l = adIpcDownloadListener;
    }

    private void runOnUiThread(Runnable runnable) {
        BdpPool.execute(BdpTask.TaskType.MAIN, runnable);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onDownloadFailed(final AdIpcDownloadModel adIpcDownloadModel) {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onDownloadFailed(adIpcDownloadModel);
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onDownloadFinished(final AdIpcDownloadModel adIpcDownloadModel) {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onDownloadFinished(adIpcDownloadModel);
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onInstalled(final AdIpcDownloadModel adIpcDownloadModel) {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onInstalled(adIpcDownloadModel);
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onDownloadActive(final AdIpcDownloadModel adIpcDownloadModel, final int i) {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onDownloadActive(adIpcDownloadModel, i);
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
    public void onDownloadPaused(final AdIpcDownloadModel adIpcDownloadModel, final int i) {
        runOnUiThread(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadListenerOnUiThread.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdIpcDownloadListenerOnUiThread.this.l.onDownloadPaused(adIpcDownloadModel, i);
            }
        });
    }
}
