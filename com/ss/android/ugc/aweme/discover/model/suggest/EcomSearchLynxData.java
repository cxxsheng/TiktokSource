package com.ss.android.ugc.aweme.discover.model.suggest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class EcomSearchLynxData implements Serializable {

    @SerializedName("sug_type")
    public String sugType = "";

    @SerializedName("ui_type")
    public String uiType = "";

    @SerializedName("jump_type")
    public String jumpType = "";

    @SerializedName("jump_schema")
    public String jumpSchema = "";

    @SerializedName("raw_data")
    public String rawData = "";

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getJumpType() {
        return this.jumpType;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSugType() {
        return this.sugType;
    }

    public final String getUiType() {
        return this.uiType;
    }

    public final void setJumpSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpSchema = str;
    }

    public final void setJumpType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpType = str;
    }

    public final void setRawData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rawData = str;
    }

    public final void setSugType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sugType = str;
    }

    public final void setUiType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uiType = str;
    }
}
