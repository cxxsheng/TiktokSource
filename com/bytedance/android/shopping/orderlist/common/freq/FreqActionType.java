package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FreqActionType implements Serializable {

    @SerializedName("click")
    public FreqParam click;

    @SerializedName("close")
    public FreqParam close;

    @SerializedName("view")
    public FreqParam view;

    public final FreqActionType copy(FreqParam freqParam, FreqParam freqParam2, FreqParam freqParam3) {
        return new FreqActionType(freqParam, freqParam2, freqParam3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreqActionType)) {
            return false;
        }
        FreqActionType freqActionType = (FreqActionType) obj;
        return Intrinsics.areEqual(this.view, freqActionType.view) && Intrinsics.areEqual(this.click, freqActionType.click) && Intrinsics.areEqual(this.close, freqActionType.close);
    }

    public int hashCode() {
        FreqParam freqParam = this.view;
        int iHashCode = (freqParam == null ? 0 : freqParam.hashCode()) * 31;
        FreqParam freqParam2 = this.click;
        int iHashCode2 = (iHashCode + (freqParam2 == null ? 0 : freqParam2.hashCode())) * 31;
        FreqParam freqParam3 = this.close;
        return iHashCode2 + (freqParam3 != null ? freqParam3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqActionType(view=");
        sb.append(this.view);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(", close=");
        sb.append(this.close);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FreqParam getClick() {
        return this.click;
    }

    public final FreqParam getClose() {
        return this.close;
    }

    public final FreqParam getView() {
        return this.view;
    }

    public FreqActionType() {
        this(null, null, null);
    }

    public final void setClick(FreqParam freqParam) {
        this.click = freqParam;
    }

    public final void setClose(FreqParam freqParam) {
        this.close = freqParam;
    }

    public final void setView(FreqParam freqParam) {
        this.view = freqParam;
    }

    public FreqActionType(FreqParam freqParam, FreqParam freqParam2, FreqParam freqParam3) {
        this.view = freqParam;
        this.click = freqParam2;
        this.close = freqParam3;
    }
}
