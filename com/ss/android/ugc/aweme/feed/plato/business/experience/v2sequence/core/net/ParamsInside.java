package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ParamsInside {
    public final String changeType;
    public final String key;

    public final ParamsInside copy(String str, String str2) {
        return new ParamsInside(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamsInside)) {
            return false;
        }
        ParamsInside paramsInside = (ParamsInside) obj;
        return Intrinsics.areEqual(this.key, paramsInside.key) && Intrinsics.areEqual(this.changeType, paramsInside.changeType);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.changeType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsInside(key=");
        sb.append(this.key);
        sb.append(", changeType=");
        sb.append(this.changeType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChangeType() {
        return this.changeType;
    }

    public final String getKey() {
        return this.key;
    }

    public ParamsInside() {
        this(null, null);
    }

    public ParamsInside(String str, String str2) {
        this.key = str;
        this.changeType = str2;
    }
}
