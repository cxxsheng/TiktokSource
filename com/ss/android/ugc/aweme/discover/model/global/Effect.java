package com.ss.android.ugc.aweme.discover.model.global;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Effect implements Serializable {

    @SerializedName("id")
    public final String id;

    public final Effect copy(String str) {
        return new Effect(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Effect) && Intrinsics.areEqual(this.id, ((Effect) obj).id);
    }

    public int hashCode() {
        String str = this.id;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect(id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public Effect() {
        this(null);
    }

    public Effect(String str) {
        this.id = str;
    }
}
