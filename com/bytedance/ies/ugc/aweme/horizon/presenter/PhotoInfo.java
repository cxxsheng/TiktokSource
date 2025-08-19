package com.bytedance.ies.ugc.aweme.horizon.presenter;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PhotoInfo {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<Object, Object> extra;

    @SerializedName("view_info")
    public List<ViewInfo> viewInfo;

    public final PhotoInfo copy(List<ViewInfo> list, Map<Object, Object> map) {
        return new PhotoInfo(list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoInfo)) {
            return false;
        }
        PhotoInfo photoInfo = (PhotoInfo) obj;
        return Intrinsics.areEqual(this.viewInfo, photoInfo.viewInfo) && Intrinsics.areEqual(this.extra, photoInfo.extra);
    }

    public int hashCode() {
        List<ViewInfo> list = this.viewInfo;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<Object, Object> map = this.extra;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoInfo(viewInfo=");
        sb.append(this.viewInfo);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Object, Object> getExtra() {
        return this.extra;
    }

    public final List<ViewInfo> getViewInfo() {
        return this.viewInfo;
    }

    public PhotoInfo() {
        this(new ArrayList(), new LinkedHashMap());
    }

    public final void setExtra(Map<Object, Object> map) {
        this.extra = map;
    }

    public final void setViewInfo(List<ViewInfo> list) {
        this.viewInfo = list;
    }

    public PhotoInfo(List<ViewInfo> list, Map<Object, Object> map) {
        this.viewInfo = list;
        this.extra = map;
    }
}
