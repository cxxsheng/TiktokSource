package com.ss.android.ugc.aweme.aicreation.dynamic.algorithm;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CreativeC330Ext {

    @SerializedName("tagId")
    public final long id;

    @SerializedName("tagName")
    public final String name;

    @SerializedName("tagProb")
    public final float prob;

    @SerializedName("type")
    public final int type;

    public final CreativeC330Ext copy(long j, String str, int i, float f) {
        return new CreativeC330Ext(j, str, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreativeC330Ext)) {
            return false;
        }
        CreativeC330Ext creativeC330Ext = (CreativeC330Ext) obj;
        return this.id == creativeC330Ext.id && Intrinsics.areEqual(this.name, creativeC330Ext.name) && this.type == creativeC330Ext.type && Float.compare(this.prob, creativeC330Ext.prob) == 0;
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.type) * 31) + Float.floatToIntBits(this.prob);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativeC330Ext(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", prob=");
        sb.append(this.prob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final float getProb() {
        return this.prob;
    }

    public final int getType() {
        return this.type;
    }

    public CreativeC330Ext() {
        this(0L, null, 300, 0.0f);
    }

    public CreativeC330Ext(long j, String str, int i, float f) {
        this.id = j;
        this.name = str;
        this.type = i;
        this.prob = f;
    }
}
