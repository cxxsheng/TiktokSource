package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes25.dex */
public final class XTCategory implements Serializable {

    @SerializedName("category_id")
    public String mCategoryId;

    @SerializedName("category_name")
    public String mCategoryName;

    @SerializedName("game_category_id")
    public String mGameCategoryId;

    @SerializedName("game_category_name")
    public String mGameCategoryName;

    public final String getMCategoryId() {
        return this.mCategoryId;
    }

    public final String getMCategoryName() {
        return this.mCategoryName;
    }

    public final String getMGameCategoryId() {
        return this.mGameCategoryId;
    }

    public final String getMGameCategoryName() {
        return this.mGameCategoryName;
    }

    public final void setMCategoryId(String str) {
        this.mCategoryId = str;
    }

    public final void setMCategoryName(String str) {
        this.mCategoryName = str;
    }

    public final void setMGameCategoryId(String str) {
        this.mGameCategoryId = str;
    }

    public final void setMGameCategoryName(String str) {
        this.mGameCategoryName = str;
    }
}
