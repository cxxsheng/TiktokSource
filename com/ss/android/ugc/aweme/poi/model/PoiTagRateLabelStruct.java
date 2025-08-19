package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiTagRateLabelStruct implements Serializable {

    @SerializedName("count")
    public final long count;

    @SerializedName("id")
    public final long id;
    public final boolean selectState;

    @SerializedName("style_type")
    public final int styleType;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    public final PoiTagRateLabelStruct copy(int i, long j, String str, long j2, int i2, boolean z) {
        return new PoiTagRateLabelStruct(i, j, str, j2, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateLabelStruct)) {
            return false;
        }
        PoiTagRateLabelStruct poiTagRateLabelStruct = (PoiTagRateLabelStruct) obj;
        return this.type == poiTagRateLabelStruct.type && this.id == poiTagRateLabelStruct.id && Intrinsics.areEqual(this.text, poiTagRateLabelStruct.text) && this.count == poiTagRateLabelStruct.count && this.styleType == poiTagRateLabelStruct.styleType && this.selectState == poiTagRateLabelStruct.selectState;
    }

    public int hashCode() {
        int i = this.type * 31;
        long j = this.id;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.text;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.count;
        return ((((((i2 + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.styleType) * 31) + (this.selectState ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTagRateLabelStruct(type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", styleType=");
        sb.append(this.styleType);
        sb.append(", selectState=");
        sb.append(this.selectState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCount() {
        return this.count;
    }

    public final long getId() {
        return this.id;
    }

    public final boolean getSelectState() {
        return this.selectState;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public PoiTagRateLabelStruct() {
        this(0, 0L, null, 0L, 0, false);
    }

    public PoiTagRateLabelStruct(int i, long j, String str, long j2, int i2, boolean z) {
        this.type = i;
        this.id = j;
        this.text = str;
        this.count = j2;
        this.styleType = i2;
        this.selectState = z;
    }
}
