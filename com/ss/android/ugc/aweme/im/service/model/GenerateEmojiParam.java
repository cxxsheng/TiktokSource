package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GenerateEmojiParam implements Serializable {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("uniqueKey")
    public String uniqueKey;

    public final String getPath() {
        return this.path;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setUniqueKey(String str) {
        this.uniqueKey = str;
    }
}
