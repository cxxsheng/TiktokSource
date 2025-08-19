package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class EcomTagStruct implements Serializable {

    @SerializedName("category")
    public final List<String> category;

    @SerializedName("id")
    public final String id;

    @SerializedName("image")
    public final ECUrlModel imageUrl;

    @SerializedName("import_count")
    public final String importCount;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final Integer type;

    public final List<String> getCategory() {
        return this.category;
    }

    public final String getId() {
        return this.id;
    }

    public final ECUrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getImportCount() {
        return this.importCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }
}
