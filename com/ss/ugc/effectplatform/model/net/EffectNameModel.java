package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectNameModel implements Serializable {
    public long group_id;
    public String name;

    public final EffectNameModel copy(String str, long j) {
        return new EffectNameModel(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectNameModel)) {
            return false;
        }
        EffectNameModel effectNameModel = (EffectNameModel) obj;
        return Intrinsics.areEqual(this.name, effectNameModel.name) && this.group_id == effectNameModel.group_id;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.group_id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectNameModel(name=");
        sb.append((Object) this.name);
        sb.append(", group_id=");
        sb.append(this.group_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getGroup_id() {
        return this.group_id;
    }

    public final String getName() {
        return this.name;
    }

    public EffectNameModel() {
        this(null, 0L);
    }

    public final void setGroup_id(long j) {
        this.group_id = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public EffectNameModel(String str, long j) {
        this.name = str;
        this.group_id = j;
    }
}
