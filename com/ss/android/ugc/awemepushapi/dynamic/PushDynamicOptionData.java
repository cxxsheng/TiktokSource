package com.ss.android.ugc.awemepushapi.dynamic;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes23.dex */
public final class PushDynamicOptionData extends BasePushDynamicData {

    @SerializedName("selected_checkbox_image")
    public final String selectedImage = "";

    @SerializedName("unselected_checkbox_image")
    public final String unselectedImage = "";

    public final String getSelectedImage() {
        return this.selectedImage;
    }

    public final String getUnselectedImage() {
        return this.unselectedImage;
    }
}
