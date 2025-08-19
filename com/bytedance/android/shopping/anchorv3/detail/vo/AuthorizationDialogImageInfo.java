package com.bytedance.android.shopping.anchorv3.detail.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class AuthorizationDialogImageInfo implements Serializable {

    @SerializedName("images")
    public DialogImageInfo values;

    public final DialogImageInfo getValues() {
        return this.values;
    }

    public final void setValues(DialogImageInfo dialogImageInfo) {
        this.values = dialogImageInfo;
    }
}
