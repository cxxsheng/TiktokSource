package com.ss.android.ugc.aweme.crossplatform.prefetch;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes.dex */
public final class HybridPrefetchOptTask extends BaseHybridPrefetchTask {
    @Override // com.ss.android.ugc.aweme.crossplatform.prefetch.BaseHybridPrefetchTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "hybrid";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.crossplatform.prefetch.BaseHybridPrefetchTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        super.run(context);
    }
}
