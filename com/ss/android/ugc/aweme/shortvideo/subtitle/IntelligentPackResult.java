package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IntelligentPackResult {

    @SerializedName("intelligentPack")
    public final String intelligentPack;

    public final IntelligentPackResult copy(String str) {
        return new IntelligentPackResult(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntelligentPackResult) && Intrinsics.areEqual(this.intelligentPack, ((IntelligentPackResult) obj).intelligentPack);
    }

    public int hashCode() {
        String str = this.intelligentPack;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntelligentPackResult(intelligentPack=");
        sb.append(this.intelligentPack);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIntelligentPack() {
        return this.intelligentPack;
    }

    public IntelligentPackResult() {
        this(null);
    }

    public IntelligentPackResult(String str) {
        this.intelligentPack = str;
    }
}
