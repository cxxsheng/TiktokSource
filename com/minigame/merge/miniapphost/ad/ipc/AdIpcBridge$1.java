package com.minigame.merge.miniapphost.ad.ipc;

import X.C0JLR;
import X.C19IE;
import X.C19IH;
import X.C21557219Hz;
import X.C21560119Jc;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdIpcBridge$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C19IE a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C19IH d;

    @Override // java.lang.Runnable
    public final void run() {
        final C21560119Jc c21560119Jc = new C21560119Jc(this.a);
        C0JLR.LIZ().bindAdDownload(this.b, this.c, new IpcBaseCallback<AdIpcDownloadModel>() { // from class: com.minigame.merge.miniapphost.ad.ipc.AdIpcBridge$1.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, AdIpcDownloadModel adIpcDownloadModel) {
                int i2 = 0;
                switch (i) {
                    case 1:
                        c21560119Jc.onIdle();
                        break;
                    case 2:
                        c21560119Jc.onDownloadStart();
                        break;
                    case 3:
                        C19IE c19ie = c21560119Jc;
                        if (adIpcDownloadModel != null) {
                            i2 = adIpcDownloadModel.h;
                        }
                        c19ie.LIZ(adIpcDownloadModel, i2);
                        break;
                    case 4:
                        C19IE c19ie2 = c21560119Jc;
                        if (adIpcDownloadModel != null) {
                            i2 = adIpcDownloadModel.h;
                        }
                        c19ie2.LJ(adIpcDownloadModel, i2);
                        break;
                    case 5:
                        c21560119Jc.LIZJ(adIpcDownloadModel);
                        break;
                    case 6:
                        c21560119Jc.LIZLLL(adIpcDownloadModel);
                        break;
                    case 7:
                        c21560119Jc.LIZIZ(adIpcDownloadModel);
                        break;
                    case 8:
                        C19IH c19ih = AdIpcBridge$1.this.d;
                        if (c19ih != null) {
                            c19ih.onIpcSuccess();
                            break;
                        }
                        break;
                    default:
                        C19IH c19ih2 = AdIpcBridge$1.this.d;
                        if (c19ih2 != null) {
                            c19ih2.onIpcFailure();
                            break;
                        }
                        break;
                }
            }
        });
    }

    public AdIpcBridge$1(int i, C19IE c19ie, C21557219Hz c21557219Hz, JSONObject jSONObject) {
        this.a = c19ie;
        this.b = jSONObject;
        this.c = i;
        this.d = c21557219Hz;
    }
}
