package com.bytedance.android.shopping.qrcode.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BarCodeResponse implements Serializable {

    @SerializedName("bar_code")
    public final List<Object> barCode;

    @SerializedName("detail_url")
    public final String detailUrl;

    public final BarCodeResponse copy(List<Object> list, String str) {
        return new BarCodeResponse(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarCodeResponse)) {
            return false;
        }
        BarCodeResponse barCodeResponse = (BarCodeResponse) obj;
        return Intrinsics.areEqual(this.barCode, barCodeResponse.barCode) && Intrinsics.areEqual(this.detailUrl, barCodeResponse.detailUrl);
    }

    public int hashCode() {
        List<Object> list = this.barCode;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.detailUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarCodeResponse(barCode=");
        sb.append(this.barCode);
        sb.append(", detailUrl=");
        sb.append(this.detailUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getBarCode() {
        return this.barCode;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public BarCodeResponse() {
        this(null, null);
    }

    public BarCodeResponse(List<Object> list, String str) {
        this.barCode = list;
        this.detailUrl = str;
    }
}
