package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FirstFeedRequestSequenceData {
    public final boolean enable;
    public final boolean needVideoCache;
    public final List<String> sequences;

    public final FirstFeedRequestSequenceData copy(boolean z, List<String> list, boolean z2) {
        return new FirstFeedRequestSequenceData(z, list, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirstFeedRequestSequenceData)) {
            return false;
        }
        FirstFeedRequestSequenceData firstFeedRequestSequenceData = (FirstFeedRequestSequenceData) obj;
        return this.enable == firstFeedRequestSequenceData.enable && Intrinsics.areEqual(this.sequences, firstFeedRequestSequenceData.sequences) && this.needVideoCache == firstFeedRequestSequenceData.needVideoCache;
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<String> list = this.sequences;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.needVideoCache ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstFeedRequestSequenceData(enable=");
        sb.append(this.enable);
        sb.append(", sequences=");
        sb.append(this.sequences);
        sb.append(", needVideoCache=");
        sb.append(this.needVideoCache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getNeedVideoCache() {
        return this.needVideoCache;
    }

    public final List<String> getSequences() {
        return this.sequences;
    }

    public FirstFeedRequestSequenceData() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), true);
    }

    public FirstFeedRequestSequenceData(boolean z, List<String> list, boolean z2) {
        this.enable = z;
        this.sequences = list;
        this.needVideoCache = z2;
    }
}
