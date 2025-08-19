package com.ss.android.ugc.aweme.miniluna.idl.user;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NetUserVerification {

    @SerializedName("text")
    public String text = "";

    @SerializedName("type")
    public int type;

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }
}
