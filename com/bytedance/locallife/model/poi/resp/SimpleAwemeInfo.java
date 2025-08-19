package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class SimpleAwemeInfo implements Serializable {

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("author")
    public User author;

    public final String getAid() {
        return this.aid;
    }

    public final User getAuthor() {
        return this.author;
    }

    public final String getAuthorUid() {
        User user = this.author;
        if (user != null) {
            return user.getUid();
        }
        return null;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setAuthor(User user) {
        this.author = user;
    }
}
