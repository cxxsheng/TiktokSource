package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
public final class VenusAnchorInfo {

    @SerializedName("author_id")
    public final String authorId;

    public VenusAnchorInfo() {
        this(null);
    }

    public VenusAnchorInfo(String str) {
        this.authorId = str;
    }
}
