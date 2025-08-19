package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class UnReadCountStruct implements Serializable {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 42;

    @SerializedName("user_id")
    public final String uid;

    @SerializedName("video_unread_info")
    public final UnReadVideoInfo unReadVideoInfo;

    public static final class Companion {
    }

    public final String getUid() {
        return this.uid;
    }

    public final UnReadVideoInfo getUnReadVideoInfo() {
        return this.unReadVideoInfo;
    }
}
