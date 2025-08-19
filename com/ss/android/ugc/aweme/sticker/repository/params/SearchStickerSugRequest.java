package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SearchStickerSugRequest {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchStickerSugRequest)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final String getEnterFrom() {
        return null;
    }

    public final String getGroupId() {
        return null;
    }

    public final String getKeyWords() {
        return null;
    }

    public final int getNeedPersonalRecommend() {
        return 0;
    }

    public final String getSource() {
        return null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchStickerSugRequest(keyWords=");
        sb.append((String) null);
        sb.append(", source=");
        sb.append((String) null);
        sb.append(", groupId=");
        sb.append((String) null);
        sb.append(", enterFrom=");
        sb.append((String) null);
        sb.append(", needPersonalRecommend=");
        sb.append(0);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
