package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class HotSearchCommentDataSource implements Serializable {

    @SerializedName("params")
    public Map<String, String> params;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    public final HotSearchCommentDataSource copy(String str, Map<String, String> map) {
        return new HotSearchCommentDataSource(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSearchCommentDataSource)) {
            return false;
        }
        HotSearchCommentDataSource hotSearchCommentDataSource = (HotSearchCommentDataSource) obj;
        return Intrinsics.areEqual(this.path, hotSearchCommentDataSource.path) && Intrinsics.areEqual(this.params, hotSearchCommentDataSource.params);
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSearchCommentDataSource(path=");
        sb.append(this.path);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final String getPath() {
        return this.path;
    }

    public HotSearchCommentDataSource() {
        this(null, null);
    }

    public final void setParams(Map<String, String> map) {
        this.params = map;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public HotSearchCommentDataSource(String str, Map<String, String> map) {
        this.path = str;
        this.params = map;
    }
}
