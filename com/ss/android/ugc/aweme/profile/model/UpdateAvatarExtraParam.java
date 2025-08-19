package com.ss.android.ugc.aweme.profile.model;

import java.io.Serializable;

/* loaded from: classes5.dex */
public final class UpdateAvatarExtraParam implements Serializable {
    public String enterFrom;
    public String enterMethod;
    public boolean isChooseFromCamera;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean isChooseFromCamera() {
        return this.isChooseFromCamera;
    }

    public final void setChooseFromCamera(boolean z) {
        this.isChooseFromCamera = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }
}
