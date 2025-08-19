package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MusicCategory {
    public final String categoryName = "";
    public final String categoryId = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicCategory)) {
            return false;
        }
        MusicCategory musicCategory = (MusicCategory) obj;
        return Intrinsics.areEqual(this.categoryName, musicCategory.categoryName) && Intrinsics.areEqual(this.categoryId, musicCategory.categoryId);
    }

    public final int hashCode() {
        String str = this.categoryName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.categoryId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCategory(categoryName=");
        sb.append(this.categoryName);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
