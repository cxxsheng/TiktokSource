package com.ss.android.ugc.aweme.story.api.model.redpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public class ThirdPlatformInfo implements Serializable {

    @SerializedName("is_from_duo_shan")
    public boolean isFromDuoshan;

    public boolean isFromDuoshan() {
        return this.isFromDuoshan;
    }

    public void setFromDuoshan(boolean z) {
        this.isFromDuoshan = z;
    }
}
