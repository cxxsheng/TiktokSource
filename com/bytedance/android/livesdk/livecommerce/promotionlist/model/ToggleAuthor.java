package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class ToggleAuthor implements Serializable {

    @SerializedName("author_id")
    public final long authorId;

    @SerializedName("room_id")
    public final long roomId;

    @SerializedName("sec_author_id")
    public final String secAuthorId;

    public final long getAuthorId() {
        return this.authorId;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }
}
