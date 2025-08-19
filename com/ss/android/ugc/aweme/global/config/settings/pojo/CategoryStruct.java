package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class CategoryStruct {

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("category_name")
    public String categoryName;

    public String getCategoryId() throws NullValueException {
        String str = this.categoryId;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getCategoryName() throws NullValueException {
        String str = this.categoryName;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public CategoryStruct(String str, String str2) {
        this.categoryName = str;
        this.categoryId = str2;
    }
}
