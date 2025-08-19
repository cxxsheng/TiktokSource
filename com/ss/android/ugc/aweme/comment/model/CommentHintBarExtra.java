package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentHintBarExtra implements Serializable {

    @SerializedName("opinion_version")
    public String opinionVersion;

    public final String getOpinionVersion() {
        return this.opinionVersion;
    }

    public final void setOpinionVersion(String str) {
        this.opinionVersion = str;
    }
}
