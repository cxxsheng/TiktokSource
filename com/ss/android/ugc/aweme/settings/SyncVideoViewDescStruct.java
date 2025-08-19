package com.ss.android.ugc.aweme.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SyncVideoViewDescStruct {

    @SerializedName("should_show")
    public boolean shouldShow;

    @SerializedName("text")
    public String text;

    public final SyncVideoViewDescStruct copy(boolean z, String str) {
        return new SyncVideoViewDescStruct(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncVideoViewDescStruct)) {
            return false;
        }
        SyncVideoViewDescStruct syncVideoViewDescStruct = (SyncVideoViewDescStruct) obj;
        return this.shouldShow == syncVideoViewDescStruct.shouldShow && Intrinsics.areEqual(this.text, syncVideoViewDescStruct.text);
    }

    public int hashCode() {
        int i = (this.shouldShow ? 1231 : 1237) * 31;
        String str = this.text;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncVideoViewDescStruct(shouldShow=");
        sb.append(this.shouldShow);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final String getText() {
        return this.text;
    }

    public SyncVideoViewDescStruct() {
        this(false, "及今日头条系列产品懂车帝、幸福里等");
    }

    public final void setShouldShow(boolean z) {
        this.shouldShow = z;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public SyncVideoViewDescStruct(boolean z, String str) {
        this.shouldShow = z;
        this.text = str;
    }
}
