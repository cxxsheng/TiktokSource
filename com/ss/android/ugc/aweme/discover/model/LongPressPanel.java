package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongPressPanel implements Serializable {

    @SerializedName("dislike_info_list")
    public final List<DislikeInfoList> dislikeInfoList;

    @SerializedName("photo_search_schema_template")
    public final String photoSearchSchema;

    public final LongPressPanel copy(List<DislikeInfoList> list, String str) {
        return new LongPressPanel(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongPressPanel)) {
            return false;
        }
        LongPressPanel longPressPanel = (LongPressPanel) obj;
        return Intrinsics.areEqual(this.dislikeInfoList, longPressPanel.dislikeInfoList) && Intrinsics.areEqual(this.photoSearchSchema, longPressPanel.photoSearchSchema);
    }

    public int hashCode() {
        List<DislikeInfoList> list = this.dislikeInfoList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.photoSearchSchema;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressPanel(dislikeInfoList=");
        sb.append(this.dislikeInfoList);
        sb.append(", photoSearchSchema=");
        sb.append(this.photoSearchSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DislikeInfoList> getDislikeInfoList() {
        return this.dislikeInfoList;
    }

    public final String getPhotoSearchSchema() {
        return this.photoSearchSchema;
    }

    public LongPressPanel() {
        this(null, null);
    }

    public LongPressPanel(List<DislikeInfoList> list, String str) {
        this.dislikeInfoList = list;
        this.photoSearchSchema = str;
    }
}
