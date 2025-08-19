package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes45.dex */
public class EditInfo {

    @SerializedName("content_is_edited")
    public boolean LIZ;

    @SerializedName("content_editor")
    public long LIZIZ;

    @SerializedName("content_edit_time")
    public long LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditInfo{isEdited=");
        sb.append(this.LIZ);
        sb.append(", editUid=");
        sb.append(this.LIZIZ);
        sb.append(", editTime=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
