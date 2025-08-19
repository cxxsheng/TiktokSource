package com.ss.android.ugc.aweme.chsi_auth;

import X.C522101tw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChsiOcrResponse extends BaseResponse {

    @SerializedName("ocr_data")
    public final C522101tw a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChsiOcrResponse) && Intrinsics.areEqual(this.a, ((ChsiOcrResponse) obj).a);
    }

    public final int hashCode() {
        C522101tw c522101tw = this.a;
        if (c522101tw == null) {
            return 0;
        }
        return c522101tw.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChsiOcrResponse(ocrData=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C522101tw LJJLIIIJLJLI() {
        return this.a;
    }

    public ChsiOcrResponse() {
        this(null);
    }

    public ChsiOcrResponse(C522101tw c522101tw) {
        this.a = c522101tw;
    }
}
