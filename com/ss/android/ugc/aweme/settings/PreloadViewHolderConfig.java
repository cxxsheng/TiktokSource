package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class PreloadViewHolderConfig implements Serializable {

    @SerializedName("is_double")
    public boolean isDouble;

    @SerializedName("number")
    public int number;

    @SerializedName("schema")
    public String schema;

    public final int getNumber() {
        return this.number;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean isDouble() {
        return this.isDouble;
    }

    public final void setDouble(boolean z) {
        this.isDouble = z;
    }

    public final void setNumber(int i) {
        this.number = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
