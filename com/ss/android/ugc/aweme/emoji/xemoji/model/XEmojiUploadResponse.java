package com.ss.android.ugc.aweme.emoji.xemoji.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class XEmojiUploadResponse extends BaseResponse {

    @SerializedName("is_ilegal")
    public final boolean a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XEmojiUploadResponse) {
            return CheckNpe.checkEqual(((XEmojiUploadResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("XEmojiUploadResponse:%s", getObjects());
    }

    public final boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public XEmojiUploadResponse() {
        this(true);
    }

    public XEmojiUploadResponse(boolean z) {
        this.a = z;
    }
}
