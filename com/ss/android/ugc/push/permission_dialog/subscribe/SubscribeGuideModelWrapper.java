package com.ss.android.ugc.push.permission_dialog.subscribe;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class SubscribeGuideModelWrapper implements Serializable {

    @SerializedName("subscribe_dialog_params")
    public SubscribeGuideModel subscribeGuideModel;

    public final SubscribeGuideModel getSubscribeGuideModel() {
        return this.subscribeGuideModel;
    }

    public final void setSubscribeGuideModel(SubscribeGuideModel subscribeGuideModel) {
        this.subscribeGuideModel = subscribeGuideModel;
    }
}
