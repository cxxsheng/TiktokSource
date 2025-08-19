package com.bytedance.novel.open_novel_impl.feed;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FeedWebExtraItem {
    public String LIZ;
    public long LIZIZ;

    public FeedWebExtraItem(String feedExtraValue) {
        Intrinsics.checkNotNullParameter(feedExtraValue, "feedExtraValue");
        this.LIZ = "";
        this.LIZIZ = SystemClock.elapsedRealtime();
        this.LIZ = feedExtraValue;
    }
}
