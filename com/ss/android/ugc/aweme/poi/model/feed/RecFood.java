package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecFood implements Serializable {

    @SerializedName("end")
    public final int end;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("start")
    public final int start;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final RecFood copy(String str, String str2, int i, int i2) {
        return new RecFood(str, str2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecFood)) {
            return false;
        }
        RecFood recFood = (RecFood) obj;
        return Intrinsics.areEqual(this.itemId, recFood.itemId) && Intrinsics.areEqual(this.title, recFood.title) && this.start == recFood.start && this.end == recFood.end;
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.start) * 31) + this.end;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecFood(itemId=");
        sb.append(this.itemId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEnd() {
        return this.end;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getStart() {
        return this.start;
    }

    public final String getTitle() {
        return this.title;
    }

    public RecFood() {
        this(null, null, 0, 0);
    }

    public RecFood(String str, String str2, int i, int i2) {
        this.itemId = str;
        this.title = str2;
        this.start = i;
        this.end = i2;
    }
}
