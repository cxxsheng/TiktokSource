package com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OftenWatchCard {
    public final List<Aweme> item_list;
    public final String status_code;

    public final OftenWatchCard copy(String str, List<? extends Aweme> list) {
        return new OftenWatchCard(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OftenWatchCard)) {
            return false;
        }
        OftenWatchCard oftenWatchCard = (OftenWatchCard) obj;
        return Intrinsics.areEqual(this.status_code, oftenWatchCard.status_code) && Intrinsics.areEqual(this.item_list, oftenWatchCard.item_list);
    }

    public int hashCode() {
        String str = this.status_code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Aweme> list = this.item_list;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OftenWatchCard(status_code=");
        sb.append(this.status_code);
        sb.append(", item_list=");
        sb.append(this.item_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getItem_list() {
        return this.item_list;
    }

    public final String getStatus_code() {
        return this.status_code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OftenWatchCard(String str, List<? extends Aweme> list) {
        this.status_code = str;
        this.item_list = list;
    }
}
