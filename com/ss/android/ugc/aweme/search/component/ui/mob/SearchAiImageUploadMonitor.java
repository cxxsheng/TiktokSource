package com.ss.android.ugc.aweme.search.component.ui.mob;

import com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiImageUploadMonitor<T extends SearchAiImageUploadMonitor<T>> extends BaseSearchMobEvent<T> {
    public SearchAiImageUploadMonitor() {
        super("search_ai_image_upload_monitor");
    }

    public final void LJLJL(long j) {
        LJJI("client_cost", String.valueOf(j));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
    }

    public final void LJLJLJ(long j) {
        LJJI("cost", String.valueOf(j));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
    }

    public final void LJLJLLL(long j) {
        LJJI("server_cost", String.valueOf(j));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
    }

    public final void LJLL(int i) {
        LJJI("status", String.valueOf(i));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
    }
}
