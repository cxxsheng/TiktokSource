package com.bytedance.android.shopping.qrcode.dto;

import X.C336970D2u;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CodeCheckResponseDTO extends CommerceBaseResponse {
    public static final C336970D2u Companion = new Object() { // from class: X.0D2u
    };

    @SerializedName("data")
    public final BarCodeResponse data;

    public final CodeCheckResponseDTO copy(BarCodeResponse barCodeResponse) {
        return new CodeCheckResponseDTO(barCodeResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CodeCheckResponseDTO) && Intrinsics.areEqual(this.data, ((CodeCheckResponseDTO) obj).data);
    }

    public int hashCode() {
        BarCodeResponse barCodeResponse = this.data;
        if (barCodeResponse == null) {
            return 0;
        }
        return barCodeResponse.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CodeCheckResponseDTO(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BarCodeResponse getData() {
        return this.data;
    }

    public CodeCheckResponseDTO() {
        this(null);
    }

    public CodeCheckResponseDTO(BarCodeResponse barCodeResponse) {
        this.data = barCodeResponse;
    }
}
