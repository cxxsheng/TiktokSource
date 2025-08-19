package com.ss.android.ugc.aweme.interaction.api.browserecord.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CachedVisitorStruct implements Serializable {
    public final int sourceType;
    public final String uid;

    public final CachedVisitorStruct copy(String str, int i) {
        return new CachedVisitorStruct(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachedVisitorStruct)) {
            return false;
        }
        CachedVisitorStruct cachedVisitorStruct = (CachedVisitorStruct) obj;
        return Intrinsics.areEqual(this.uid, cachedVisitorStruct.uid) && this.sourceType == cachedVisitorStruct.sourceType;
    }

    public int hashCode() {
        String str = this.uid;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.sourceType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CachedVisitorStruct(uid=");
        sb.append(this.uid);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final String getUid() {
        return this.uid;
    }

    public CachedVisitorStruct() {
        this(null, 0);
    }

    public CachedVisitorStruct(String str, int i) {
        this.uid = str;
        this.sourceType = i;
    }
}
