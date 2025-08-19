package com.bytedance.android.livesdk.log.model;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes27.dex */
public class LinkCrossRoomLog {
    public long LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public long LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public String LJIIIIZZ;

    public String getGuestUserId() {
        return this.LIZIZ;
    }

    public LinkCrossRoomLog setGuestUserId(String str) {
        this.LIZIZ = str;
        return this;
    }

    public final void LIZ(Boolean bool) {
        String str;
        if (bool.booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LJI = str;
    }
}
