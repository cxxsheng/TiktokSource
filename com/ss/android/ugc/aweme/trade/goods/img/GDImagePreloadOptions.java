package com.ss.android.ugc.aweme.trade.goods.img;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GDImagePreloadOptions implements Serializable {

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName("imageConfigList")
    public final List<String> imageConfigList;

    public final GDImagePreloadOptions copy(Boolean bool, List<String> list) {
        return new GDImagePreloadOptions(bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GDImagePreloadOptions)) {
            return false;
        }
        GDImagePreloadOptions gDImagePreloadOptions = (GDImagePreloadOptions) obj;
        return Intrinsics.areEqual(this.enable, gDImagePreloadOptions.enable) && Intrinsics.areEqual(this.imageConfigList, gDImagePreloadOptions.imageConfigList);
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.imageConfigList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GDImagePreloadOptions(enable=");
        sb.append(this.enable);
        sb.append(", imageConfigList=");
        sb.append(this.imageConfigList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final List<String> getImageConfigList() {
        return this.imageConfigList;
    }

    public GDImagePreloadOptions() {
        this(null, null);
    }

    public GDImagePreloadOptions(Boolean bool, List<String> list) {
        this.enable = bool;
        this.imageConfigList = list;
    }
}
