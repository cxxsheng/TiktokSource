package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class FormConfig implements Serializable {

    @SerializedName("items")
    public final List<FormItem> items;

    public final List<FormItem> getItems() {
        return this.items;
    }
}
