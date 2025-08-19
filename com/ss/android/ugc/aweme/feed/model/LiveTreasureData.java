package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveTreasureData implements Serializable {

    @SerializedName("status")
    public final int status;

    @SerializedName("text")
    public final String text;

    public final LiveTreasureData copy(int i, String str) {
        return new LiveTreasureData(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveTreasureData)) {
            return false;
        }
        LiveTreasureData liveTreasureData = (LiveTreasureData) obj;
        return this.status == liveTreasureData.status && Intrinsics.areEqual(this.text, liveTreasureData.text);
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.text;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTreasureData(status=");
        sb.append(this.status);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public LiveTreasureData() {
        this(0, null);
    }

    public LiveTreasureData(int i, String str) {
        this.status = i;
        this.text = str;
    }
}
