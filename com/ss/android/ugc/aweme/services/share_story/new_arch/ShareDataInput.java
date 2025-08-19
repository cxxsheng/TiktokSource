package com.ss.android.ugc.aweme.services.share_story.new_arch;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareDataInput {
    public final Aweme aweme;
    public final ShareBizData bizData;
    public final VideoShareToDailyListener callback;
    public final Context context;
    public final boolean isDegradeTask;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final ShareBizData getBizData() {
        return this.bizData;
    }

    public final VideoShareToDailyListener getCallback() {
        return this.callback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean isDegradeTask() {
        return this.isDegradeTask;
    }

    public ShareDataInput(Context context, Aweme aweme, ShareBizData bizData, boolean z, VideoShareToDailyListener callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.aweme = aweme;
        this.bizData = bizData;
        this.isDegradeTask = z;
        this.callback = callback;
    }
}
