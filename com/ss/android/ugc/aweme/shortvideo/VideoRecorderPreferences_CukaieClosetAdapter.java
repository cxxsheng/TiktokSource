package com.ss.android.ugc.aweme.shortvideo;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class VideoRecorderPreferences_CukaieClosetAdapter extends C1I0P implements VideoRecorderPreferences {
    public String getActivationCode() {
        return getStore().getString("activationCode", "");
    }

    public VideoRecorderPreferences_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    public void setActivationCode(String str) {
        getStore().saveString("activationCode", str);
    }
}
