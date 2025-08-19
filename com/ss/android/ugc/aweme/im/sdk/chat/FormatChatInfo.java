package com.ss.android.ugc.aweme.im.sdk.chat;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatChatInfo implements Serializable {

    @SerializedName("block_format_post")
    public boolean blockFormatPost;

    @SerializedName("format_enter_from")
    public String formatEnterFrom = "";

    public final boolean getBlockFormatPost() {
        return this.blockFormatPost;
    }

    public final String getFormatEnterFrom() {
        return this.formatEnterFrom;
    }

    public final void setBlockFormatPost(boolean z) {
        this.blockFormatPost = z;
    }

    public final void setFormatEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatEnterFrom = str;
    }
}
