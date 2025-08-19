package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMusicMiddlePageLynxBean {
    public final String rawData;
    public final String schema;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchMusicMiddlePageLynxBean)) {
            return false;
        }
        SearchMusicMiddlePageLynxBean searchMusicMiddlePageLynxBean = (SearchMusicMiddlePageLynxBean) obj;
        return Intrinsics.areEqual(this.schema, searchMusicMiddlePageLynxBean.schema) && Intrinsics.areEqual(this.rawData, searchMusicMiddlePageLynxBean.rawData);
    }

    public final int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rawData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchMusicMiddlePageLynxBean(schema=");
        sb.append(this.schema);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.rawData;
    }

    public final String LIZIZ() {
        return this.schema;
    }

    public SearchMusicMiddlePageLynxBean() {
        this(null, null);
    }

    public SearchMusicMiddlePageLynxBean(String str, String str2) {
        this.schema = str;
        this.rawData = str2;
    }
}
