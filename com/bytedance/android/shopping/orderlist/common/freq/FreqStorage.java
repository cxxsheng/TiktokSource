package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FreqStorage implements Serializable {

    @SerializedName("click")
    public final Map<String, List<Long>> click;

    @SerializedName("close")
    public final Map<String, List<Long>> close;

    @SerializedName("view")
    public final Map<String, List<Long>> view;

    public final FreqStorage copy(Map<String, List<Long>> map, Map<String, List<Long>> map2, Map<String, List<Long>> map3) {
        return new FreqStorage(map, map2, map3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreqStorage)) {
            return false;
        }
        FreqStorage freqStorage = (FreqStorage) obj;
        return Intrinsics.areEqual(this.view, freqStorage.view) && Intrinsics.areEqual(this.click, freqStorage.click) && Intrinsics.areEqual(this.close, freqStorage.close);
    }

    public int hashCode() {
        Map<String, List<Long>> map = this.view;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, List<Long>> map2 = this.click;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<Long>> map3 = this.close;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqStorage(view=");
        sb.append(this.view);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(", close=");
        sb.append(this.close);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<Long>> getClick() {
        return this.click;
    }

    public final Map<String, List<Long>> getClose() {
        return this.close;
    }

    public final Map<String, List<Long>> getView() {
        return this.view;
    }

    public FreqStorage() {
        this(null, null, null);
    }

    public final boolean containsContent() {
        if (this.view == null && this.click == null && this.close == null) {
            return false;
        }
        return true;
    }

    public FreqStorage(Map<String, List<Long>> map, Map<String, List<Long>> map2, Map<String, List<Long>> map3) {
        this.view = map;
        this.click = map2;
        this.close = map3;
    }
}
