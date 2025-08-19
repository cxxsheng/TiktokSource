package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class MusicDiversionRequestParams implements Serializable {

    @SerializedName("is_install_luna")
    public String isInstallLuna;

    public final String isInstallLuna() {
        return this.isInstallLuna;
    }

    public final void setInstallLuna(String str) {
        this.isInstallLuna = str;
    }
}
