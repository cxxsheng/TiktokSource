package com.ss.android.ugc.aweme.c2page.common.c2_image.store;

import X.InterfaceC534800KrT;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class C2CustomDiskCacheEvent implements InterfaceC534800KrT {

    @SerializedName("list")
    public final List<C2LocalImgInfo> list;

    @SerializedName("total_cost")
    public Long totalCost;

    public final C2CustomDiskCacheEvent copy(List<C2LocalImgInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new C2CustomDiskCacheEvent(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2CustomDiskCacheEvent) && Intrinsics.areEqual(this.list, ((C2CustomDiskCacheEvent) obj).list);
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public final List<C2LocalImgInfo> getList() {
        return this.list;
    }

    public final Long getTotalCost() {
        return this.totalCost;
    }

    public C2CustomDiskCacheEvent() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final boolean isSuccess() {
        Integer status;
        if (!this.list.isEmpty()) {
            for (Object obj : this.list) {
                C2LocalImgInfo c2LocalImgInfo = (C2LocalImgInfo) obj;
                Integer status2 = c2LocalImgInfo.getStatus();
                if ((status2 != null && status2.intValue() == 0) || ((status = c2LocalImgInfo.getStatus()) != null && status.intValue() == 1)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public String toString() {
        double dDoubleValue;
        Iterator<T> it = this.list.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            Double size = ((C2LocalImgInfo) it.next()).getSize();
            if (size != null) {
                dDoubleValue = size.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            d += dDoubleValue;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreResult(listSize=");
        sb.append(this.list.size());
        sb.append(", copySize=");
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append("KB, totalCost=");
        sb.append(this.totalCost);
        sb.append("ms)");
        return StringBuilderCache.release(sb);
    }

    public final void setTotalCost(Long l) {
        this.totalCost = l;
    }

    public C2CustomDiskCacheEvent(List<C2LocalImgInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.totalCost = 0L;
    }
}
