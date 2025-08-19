package com.ss.android.ugc.aweme.im.sdk.group.model;

import X.C899450ZAe;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchNilInfo implements Serializable {
    public static final C899450ZAe Companion = new Object() { // from class: X.0ZAe
    };

    @SerializedName("search_nil_item")
    public String nilItem;

    @SerializedName("text_type")
    public Integer textType;

    public final String getNilItem() {
        return this.nilItem;
    }

    public final Integer getTextType() {
        return this.textType;
    }

    public final boolean isHate() {
        return "hate_speech".equals(this.nilItem);
    }

    public final boolean isHitLimit() {
        return "hit_limit".equals(this.nilItem);
    }

    public final boolean isSensitive() {
        Integer num = 12;
        return num.equals(this.textType);
    }

    public final void setNilItem(String str) {
        this.nilItem = str;
    }

    public final void setTextType(Integer num) {
        this.textType = num;
    }
}
