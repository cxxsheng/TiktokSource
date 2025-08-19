package com.minigame.merge.miniapphost.ad.ipc;

import X.C0JLR;
import X.C19IH;
import X.C21557219Hz;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdIpcBridge$4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ int b;
    public final /* synthetic */ C19IH c;

    @Override // java.lang.Runnable
    public final void run() {
        C0JLR.LIZ().unbindAdDownload(this.a, this.b, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$4.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, AdIpcDownloadModel adIpcDownloadModel) {
                C19IH c19ih = AdIpcBridge$4.this.c;
                if (c19ih != null) {
                    if (i == 8) {
                        c19ih.onIpcSuccess();
                    } else {
                        c19ih.onIpcFailure();
                    }
                }
            }
        });
    }

    public AdIpcBridge$4(JSONObject jSONObject, int i, C21557219Hz c21557219Hz) {
        this.a = jSONObject;
        this.b = i;
        this.c = c21557219Hz;
    }
}
