package com.ss.android.ugc.aweme.profile.widget.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ProfileCollectWidgetData implements Serializable {

    @SerializedName("cover")
    public final ImageModel cover;

    @SerializedName("subtitle")
    public String subTitle = "";

    @SerializedName("collection_type")
    public final int type = -1;

    @SerializedName("item_id")
    public final String id = "";

    @SerializedName("create_time")
    public final String createTime = "";

    public final ImageModel getCover() {
        return this.cover;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final int getType() {
        return this.type;
    }

    public final void setSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }
}
