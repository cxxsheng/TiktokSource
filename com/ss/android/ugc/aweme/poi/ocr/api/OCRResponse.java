package com.ss.android.ugc.aweme.poi.ocr.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OCRResponse extends BaseResponse {

    @SerializedName("data")
    public final String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OCRResponse) && Intrinsics.areEqual(this.a, ((OCRResponse) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OCRResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.a;
    }

    public OCRResponse() {
        this(null);
    }

    public OCRResponse(String str) {
        this.a = str;
    }
}
