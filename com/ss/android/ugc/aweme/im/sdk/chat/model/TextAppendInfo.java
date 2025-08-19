package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class TextAppendInfo {
    public static final Companion Companion = new Companion();

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final Integer type;

    public static final class Companion {
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public final boolean isValid() {
        String str;
        String str2;
        Integer num = this.type;
        if (num == null || num.intValue() != 1 || (str = this.text) == null || str.length() == 0 || (str2 = this.schema) == null || str2.length() == 0) {
            return false;
        }
        return true;
    }
}
