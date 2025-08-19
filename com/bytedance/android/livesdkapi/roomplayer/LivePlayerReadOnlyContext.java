package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZP4;
import X.C903530ZPw;

/* loaded from: classes16.dex */
public final class LivePlayerReadOnlyContext {
    public final ILivePlayerClient LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final int getClientCode() {
        return this.LIZIZ;
    }

    public final String getCreateScene() {
        return this.LIZJ;
    }

    public final String getUseScene() {
        return this.LIZLLL;
    }

    public LivePlayerReadOnlyContext(ILivePlayerClient iLivePlayerClient) {
        int iHashCode;
        C903530ZPw c903530ZPwContext;
        C0ZP4 c0zp4;
        String strLIZ;
        C903530ZPw c903530ZPwContext2;
        C0ZP4 c0zp42;
        String strLIZ2;
        this.LIZ = iLivePlayerClient;
        if (iLivePlayerClient != null) {
            iHashCode = iLivePlayerClient.hashCode();
        } else {
            iHashCode = -1;
        }
        this.LIZIZ = iHashCode;
        String str = "";
        this.LIZJ = (iLivePlayerClient == null || (c903530ZPwContext2 = iLivePlayerClient.context()) == null || (c0zp42 = c903530ZPwContext2.LIZIZ) == null || (strLIZ2 = c0zp42.LIZ()) == null) ? "" : strLIZ2;
        if (iLivePlayerClient != null && (c903530ZPwContext = iLivePlayerClient.context()) != null && (c0zp4 = c903530ZPwContext.LIZJ) != null && (strLIZ = c0zp4.LIZ()) != null) {
            str = strLIZ;
        }
        this.LIZLLL = str;
    }
}
