package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.bd.im.model.group.tag.TagCustomizedType;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class TagApplication implements Serializable {

    @SerializedName("application_id")
    public final String applicationId;

    @SerializedName("customized_type")
    public final Integer customizedType = Integer.valueOf(TagCustomizedType.DEFAULT.getType());

    @SerializedName("head_id")
    public String headId;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("name")
    public final String name;

    @SerializedName("tag_key")
    public final String tagKey;

    @SerializedName("tags")
    public final List<TagDisplayStyle> tags;

    @SerializedName("tips")
    public final TagApplicationTips tips;

    public final String getApplicationId() {
        return this.applicationId;
    }

    public final Integer getCustomizedType() {
        return this.customizedType;
    }

    public final String getHeadId() {
        return this.headId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTagKey() {
        return this.tagKey;
    }

    public final List<TagDisplayStyle> getTags() {
        return this.tags;
    }

    public final TagApplicationTips getTips() {
        return this.tips;
    }

    public final void setHeadId(String str) {
        this.headId = str;
    }
}
