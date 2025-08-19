package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class CommandTransChallenge implements Serializable {

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("cha_name")
    public String chaName;

    public String getAuthorName() {
        return this.authorName;
    }

    public String getChaName() {
        return this.chaName;
    }

    public void setAuthorName(String str) {
        this.authorName = str;
    }

    public void setChaName(String str) {
        this.chaName = str;
    }
}
