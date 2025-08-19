package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class LogInfo implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("follow_status")
    public String followStatus;

    @SerializedName("is_from_kol_window")
    public Integer isFromKolWindow;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final Integer isFromKolWindow() {
        return this.isFromKolWindow;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setFollowStatus(String str) {
        this.followStatus = str;
    }

    public final void setFromKolWindow(Integer num) {
        this.isFromKolWindow = num;
    }
}
