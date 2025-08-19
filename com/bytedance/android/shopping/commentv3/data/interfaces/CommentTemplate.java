package com.bytedance.android.shopping.commentv3.data.interfaces;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentTemplate implements Serializable {

    @SerializedName("name")
    public String name;

    @SerializedName("type")
    public String type = "";

    @SerializedName("url")
    public String url;

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CommentTemplate)) {
            return false;
        }
        CommentTemplate commentTemplate = (CommentTemplate) obj;
        if (!Intrinsics.areEqual(this.url, commentTemplate.url) || !Intrinsics.areEqual(this.name, commentTemplate.name) || !Intrinsics.areEqual(this.type, commentTemplate.type)) {
            return false;
        }
        return true;
    }
}
