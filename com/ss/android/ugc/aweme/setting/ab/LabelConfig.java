package com.ss.android.ugc.aweme.setting.ab;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class LabelConfig implements Serializable {

    @SerializedName("dialog_label")
    public String dialogLabel;

    @SerializedName("switch_label")
    public String switchLabel;

    public final String getDialogLabel() {
        return this.dialogLabel;
    }

    public final String getSwitchLabel() {
        return this.switchLabel;
    }

    public final void setDialogLabel(String str) {
        this.dialogLabel = str;
    }

    public final void setSwitchLabel(String str) {
        this.switchLabel = str;
    }
}
