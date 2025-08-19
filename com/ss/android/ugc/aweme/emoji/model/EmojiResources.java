package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import java.util.List;

/* loaded from: classes29.dex */
public class EmojiResources extends Resources {

    @SerializedName("package_type")
    public int packageType;

    @SerializedName("resource_type")
    public int resourceType;

    @SerializedName("stickers")
    public List<Emoji> stickers;

    public int getPackageType() {
        return this.packageType;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public List<Emoji> getStickers() {
        return this.stickers;
    }

    public void setPackageType(int i) {
        this.packageType = i;
    }

    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public void setStickers(List<Emoji> list) {
        this.stickers = list;
    }
}
