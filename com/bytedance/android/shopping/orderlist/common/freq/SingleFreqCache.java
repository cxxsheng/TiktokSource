package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SingleFreqCache implements Serializable {

    @SerializedName("click")
    public List<Long> click;

    @SerializedName("close")
    public List<Long> close;

    @SerializedName("status")
    public FreqStatus status;

    @SerializedName("unfreeze_date")
    public Long unfreezeDate;

    @SerializedName("view")
    public List<Long> view;

    public final SingleFreqCache copy(FreqStatus freqStatus, Long l, List<Long> list, List<Long> list2, List<Long> list3) {
        return new SingleFreqCache(freqStatus, l, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleFreqCache)) {
            return false;
        }
        SingleFreqCache singleFreqCache = (SingleFreqCache) obj;
        return this.status == singleFreqCache.status && Intrinsics.areEqual(this.unfreezeDate, singleFreqCache.unfreezeDate) && Intrinsics.areEqual(this.view, singleFreqCache.view) && Intrinsics.areEqual(this.click, singleFreqCache.click) && Intrinsics.areEqual(this.close, singleFreqCache.close);
    }

    public int hashCode() {
        FreqStatus freqStatus = this.status;
        int iHashCode = (freqStatus == null ? 0 : freqStatus.hashCode()) * 31;
        Long l = this.unfreezeDate;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<Long> list = this.view;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.click;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Long> list3 = this.close;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleFreqCache(status=");
        sb.append(this.status);
        sb.append(", unfreezeDate=");
        sb.append(this.unfreezeDate);
        sb.append(", view=");
        sb.append(this.view);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(", close=");
        sb.append(this.close);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> getClick() {
        return this.click;
    }

    public final List<Long> getClose() {
        return this.close;
    }

    public final FreqStatus getStatus() {
        return this.status;
    }

    public final Long getUnfreezeDate() {
        return this.unfreezeDate;
    }

    public final List<Long> getView() {
        return this.view;
    }

    public SingleFreqCache() {
        this(null, null, new LinkedList(), new LinkedList(), new LinkedList());
    }

    public final void clearActionIfNeeded() {
        if (this.view != null && (!r0.isEmpty())) {
            this.view = new LinkedList();
        }
        if (this.click != null && (!r0.isEmpty())) {
            this.click = new LinkedList();
        }
        if (this.close != null && (!r0.isEmpty())) {
            this.close = new LinkedList();
        }
    }

    public final void setClick(List<Long> list) {
        this.click = list;
    }

    public final void setClose(List<Long> list) {
        this.close = list;
    }

    public final void setStatus(FreqStatus freqStatus) {
        this.status = freqStatus;
    }

    public final void setUnfreezeDate(Long l) {
        this.unfreezeDate = l;
    }

    public final void setView(List<Long> list) {
        this.view = list;
    }

    public SingleFreqCache(FreqStatus freqStatus, Long l, List<Long> list, List<Long> list2, List<Long> list3) {
        this.status = freqStatus;
        this.unfreezeDate = l;
        this.view = list;
        this.click = list2;
        this.close = list3;
    }
}
