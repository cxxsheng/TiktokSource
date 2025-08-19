package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class LogControl implements Serializable {

    @SerializedName("upload_mix_card_log")
    public boolean uploadMixCardLog;

    public final boolean getUploadMixCardLog() {
        return this.uploadMixCardLog;
    }

    public final void setUploadMixCardLog(boolean z) {
        this.uploadMixCardLog = z;
    }
}
