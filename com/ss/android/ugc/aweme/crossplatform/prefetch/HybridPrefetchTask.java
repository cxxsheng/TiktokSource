package com.ss.android.ugc.aweme.crossplatform.prefetch;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes.dex */
public final class HybridPrefetchTask extends BaseHybridPrefetchTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.crossplatform.prefetch.BaseHybridPrefetchTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        super.run(context);
    }
}
