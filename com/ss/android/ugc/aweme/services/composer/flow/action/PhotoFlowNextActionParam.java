package com.ss.android.ugc.aweme.services.composer.flow.action;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class PhotoFlowNextActionParam implements Serializable {

    @SerializedName("is_callback_after_file_save")
    public boolean isCallbackAfterFileSave;

    public final boolean isCallbackAfterFileSave() {
        return this.isCallbackAfterFileSave;
    }

    public final void setCallbackAfterFileSave(boolean z) {
        this.isCallbackAfterFileSave = z;
    }
}
