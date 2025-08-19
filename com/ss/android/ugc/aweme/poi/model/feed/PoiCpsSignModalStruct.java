package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiCpsSignModalStruct implements Serializable {

    @SerializedName("mandatory")
    public final int mandatory;

    @SerializedName("pop")
    public final int pop;

    @SerializedName("url")
    public final String url;

    public final PoiCpsSignModalStruct copy(int i, int i2, String str) {
        return new PoiCpsSignModalStruct(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCpsSignModalStruct)) {
            return false;
        }
        PoiCpsSignModalStruct poiCpsSignModalStruct = (PoiCpsSignModalStruct) obj;
        return this.pop == poiCpsSignModalStruct.pop && this.mandatory == poiCpsSignModalStruct.mandatory && Intrinsics.areEqual(this.url, poiCpsSignModalStruct.url);
    }

    public int hashCode() {
        int i = ((this.pop * 31) + this.mandatory) * 31;
        String str = this.url;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCpsSignModalStruct(pop=");
        sb.append(this.pop);
        sb.append(", mandatory=");
        sb.append(this.mandatory);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getMandatory() {
        return this.mandatory;
    }

    public final int getPop() {
        return this.pop;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiCpsSignModalStruct() {
        this(0, 0, null);
    }

    public PoiCpsSignModalStruct(int i, int i2, String str) {
        this.pop = i;
        this.mandatory = i2;
        this.url = str;
    }
}
