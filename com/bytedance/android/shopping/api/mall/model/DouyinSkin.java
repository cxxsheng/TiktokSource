package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DouyinSkin {

    @SerializedName("data")
    public final List<DouyinSkinConfig> data;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final DouyinSkin copy(Integer num, List<DouyinSkinConfig> list) {
        return new DouyinSkin(num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DouyinSkin)) {
            return false;
        }
        DouyinSkin douyinSkin = (DouyinSkin) obj;
        return Intrinsics.areEqual(this.statusCode, douyinSkin.statusCode) && Intrinsics.areEqual(this.data, douyinSkin.data);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<DouyinSkinConfig> list = this.data;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouyinSkin(statusCode=");
        sb.append(this.statusCode);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DouyinSkinConfig> getData() {
        return this.data;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public DouyinSkin() {
        this(0, null);
    }

    public DouyinSkin(Integer num, List<DouyinSkinConfig> list) {
        this.statusCode = num;
        this.data = list;
    }
}
