package com.bytedance.bdp.app.miniapp.se.business.aweme;

import X.C0J00;
import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;

/* loaded from: classes4.dex */
public class CallbackNotifier {
    public IpcBaseCallback<Bundle> LIZ;

    public static CallbackNotifier getInst() {
        return C0J00.LIZ;
    }

    public void notifyFollowAwemeState(boolean z) {
        if (this.LIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("followAwemeState", z);
            this.LIZ.onResponse(100, "notifyFollowAwemeState", bundle);
        }
        this.LIZ = null;
    }
}
