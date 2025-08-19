package com.bytedance.creationkit.domainservice.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ILAC3300 {
    public final long id;
    public final String name;
    public final float prob;
    public final int type;

    public final ILAC3300 copy(long j, String str, int i, float f) {
        return new ILAC3300(j, str, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAC3300)) {
            return false;
        }
        ILAC3300 ilac3300 = (ILAC3300) obj;
        return this.id == ilac3300.id && Intrinsics.areEqual(this.name, ilac3300.name) && this.type == ilac3300.type && Intrinsics.areEqual((Object) Float.valueOf(this.prob), (Object) Float.valueOf(ilac3300.prob));
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.type) * 31) + Float.floatToIntBits(this.prob);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILAC3300(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append((Object) this.name);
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

    public ILAC3300() {
        this(0L, null, 300, 0.0f);
    }

    public ILAC3300(long j, String str, int i, float f) {
        this.id = j;
        this.name = str;
        this.type = i;
        this.prob = f;
    }
}
