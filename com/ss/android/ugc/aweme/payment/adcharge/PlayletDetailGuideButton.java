package com.ss.android.ugc.aweme.payment.adcharge;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PlayletDetailGuideButton implements Serializable {

    @SerializedName("button_type")
    public int buttonType;

    @SerializedName("name")
    public String name = "";

    @SerializedName("schema")
    public String schema = "";

    public final int getButtonType() {
        return this.buttonType;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setButtonType(int i) {
        this.buttonType = i;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }
}
