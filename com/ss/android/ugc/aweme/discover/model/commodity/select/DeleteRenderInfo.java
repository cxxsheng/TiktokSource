package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class DeleteRenderInfo implements Serializable {

    @SerializedName("delete_key")
    public String deleteKey;

    @SerializedName("delete_value")
    public String deleteValue;

    public final String getDeleteKey() {
        return this.deleteKey;
    }

    public final String getDeleteValue() {
        return this.deleteValue;
    }

    public final void setDeleteKey(String str) {
        this.deleteKey = str;
    }

    public final void setDeleteValue(String str) {
        this.deleteValue = str;
    }
}
