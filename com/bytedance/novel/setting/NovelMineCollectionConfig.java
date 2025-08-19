package com.bytedance.novel.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NovelMineCollectionConfig {

    @SerializedName("enable_delete_book")
    public final Boolean LIZ;

    @SerializedName("enable_enter_novel_channel")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelMineCollectionConfig)) {
            return false;
        }
        NovelMineCollectionConfig novelMineCollectionConfig = (NovelMineCollectionConfig) obj;
        return Intrinsics.areEqual(this.LIZ, novelMineCollectionConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, novelMineCollectionConfig.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelMineCollectionConfig(enableDeleteBook=");
        sb.append(this.LIZ);
        sb.append(", showBookShelfBar=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public NovelMineCollectionConfig() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public NovelMineCollectionConfig(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
