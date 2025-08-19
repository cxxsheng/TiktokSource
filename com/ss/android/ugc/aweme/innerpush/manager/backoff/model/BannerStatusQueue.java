package com.ss.android.ugc.aweme.innerpush.manager.backoff.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushSPUtils;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class BannerStatusQueue {
    public static final Companion Companion = new Companion();
    public final String key;
    public final LinkedList<BannerStatus> queue;

    public static final class Companion {
    }

    public final String getKey() {
        return this.key;
    }

    public final LinkedList<BannerStatus> toList() {
        return this.queue;
    }

    public final void clear() {
        this.queue.clear();
        InnerPushSPUtils.INSTANCE.clearBannerStatus(this.key);
    }

    public final BannerStatus getLatestBannerStatus() {
        if (this.queue.size() <= 0) {
            return null;
        }
        return this.queue.get(r1.size() - 1);
    }

    public final int countSlideUp() {
        int i = 0;
        if (this.queue.size() <= 0) {
            return 0;
        }
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this.queue); -1 < lastIndex && Intrinsics.areEqual(this.queue.get(lastIndex).getState(), "slide"); lastIndex--) {
            i++;
        }
        return i;
    }

    public final int countUnClick() {
        int i = 0;
        if (this.queue.size() <= 0) {
            return 0;
        }
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this.queue); -1 < lastIndex; lastIndex--) {
            if (!Intrinsics.areEqual(this.queue.get(lastIndex).getState(), "overtime") && !Intrinsics.areEqual(this.queue.get(lastIndex).getState(), "slide")) {
                return i;
            }
            i++;
        }
        return i;
    }

    public final void offer(BannerStatus e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.queue.offer(e);
    }

    public BannerStatusQueue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        LinkedList<BannerStatus> bannerStatus = InnerPushSPUtils.INSTANCE.getBannerStatus(key);
        this.queue = bannerStatus;
        Iterator<BannerStatus> it = bannerStatus.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            BannerStatus next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            BannerStatus bannerStatus2 = next;
            if (!StringsKt__StringsJVMKt.startsWith$default(bannerStatus2.getId(), "last", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("last_");
                sb.append(bannerStatus2.getId());
                bannerStatus2.setId(StringBuilderCache.release(sb));
            }
        }
    }

    public final String updateStatus(String id, String newStatus) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        Iterator<BannerStatus> it = this.queue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            BannerStatus next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            BannerStatus bannerStatus = next;
            if (Intrinsics.areEqual(bannerStatus.getId(), id) && Intrinsics.areEqual(bannerStatus.getState(), "default")) {
                bannerStatus.setState(newStatus);
                return bannerStatus.getScene();
            }
        }
        return "update_failed";
    }
}
