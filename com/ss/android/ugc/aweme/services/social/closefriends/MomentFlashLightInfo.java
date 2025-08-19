package com.ss.android.ugc.aweme.services.social.closefriends;

/* loaded from: classes30.dex */
public final class MomentFlashLightInfo {
    public final int drawable;
    public final int mode;

    public final int getDrawable() {
        return this.drawable;
    }

    public final int getMode() {
        return this.mode;
    }

    public final boolean isOn() {
        if (this.mode == 1) {
            return true;
        }
        return false;
    }

    public MomentFlashLightInfo(int i, int i2) {
        this.mode = i;
        this.drawable = i2;
    }
}
