package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class CommandTransVideo implements Serializable {

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("desc")
    public String desc;

    public String getAuthorName() {
        return this.authorName;
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public UrlModel getCover() {
        return this.cover;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setAuthorName(String str) {
        this.authorName = str;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setDesc(String str) {
        this.desc = str;
    }
}
