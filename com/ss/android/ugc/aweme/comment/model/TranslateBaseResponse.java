package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TranslateBaseResponse {

    @SerializedName("code")
    public final int code;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @SerializedName("traslate_comment")
    public String translateText;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslateBaseResponse)) {
            return false;
        }
        TranslateBaseResponse translateBaseResponse = (TranslateBaseResponse) obj;
        return this.code == translateBaseResponse.code && Intrinsics.areEqual(this.msg, translateBaseResponse.msg) && Intrinsics.areEqual(this.translateText, translateBaseResponse.translateText) && Intrinsics.areEqual(this.textExtra, translateBaseResponse.textExtra);
    }

    public final int hashCode() {
        int i = this.code * 31;
        String str = this.msg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.translateText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TextExtraStruct> list = this.textExtra;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TranslateBaseResponse(code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", translateText=");
        sb.append(this.translateText);
        sb.append(", textExtra=");
        sb.append(this.textExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TextExtraStruct> LIZ() {
        return this.textExtra;
    }

    public final String LIZIZ() {
        return this.translateText;
    }

    public TranslateBaseResponse() {
        this(0, null, null, null);
    }

    public TranslateBaseResponse(int i, String str, String str2, List<TextExtraStruct> list) {
        this.code = i;
        this.msg = str;
        this.translateText = str2;
        this.textExtra = list;
    }
}
