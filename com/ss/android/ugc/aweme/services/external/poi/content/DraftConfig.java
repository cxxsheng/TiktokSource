package com.ss.android.ugc.aweme.services.external.poi.content;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DraftConfig {
    public final List<String> contributeImageList;

    public final DraftConfig copy(List<String> list) {
        return new DraftConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DraftConfig) && Intrinsics.areEqual(this.contributeImageList, ((DraftConfig) obj).contributeImageList);
    }

    public int hashCode() {
        List<String> list = this.contributeImageList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftConfig(contributeImageList=");
        sb.append(this.contributeImageList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getContributeImageList() {
        return this.contributeImageList;
    }

    public DraftConfig(List<String> list) {
        this.contributeImageList = list;
    }
}
