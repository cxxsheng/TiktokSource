package com.minigame.merge.miniapphost.ad.ipc;

import X.C0JLR;
import X.C19IH;
import X.C21479618v1;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdIpcBridge$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ JSONObject c;
    public final /* synthetic */ C19IH d;

    @Override // java.lang.Runnable
    public final void run() {
        C0JLR.LIZ().adDownload(this.a, this.b, this.c, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$2.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, AdIpcDownloadModel adIpcDownloadModel) {
                C19IH c19ih = AdIpcBridge$2.this.d;
                if (c19ih != null) {
                    if (i == 8) {
                        c19ih.onIpcSuccess();
                    } else if (i == 10) {
                        c19ih.doSomething();
                    } else {
                        c19ih.onIpcFailure();
                    }
                }
            }
        });
    }

    public AdIpcBridge$2(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, C21479618v1 c21479618v1) {
        this.a = jSONObject;
        this.b = jSONObject2;
        this.c = jSONObject3;
        this.d = c21479618v1;
    }
}
