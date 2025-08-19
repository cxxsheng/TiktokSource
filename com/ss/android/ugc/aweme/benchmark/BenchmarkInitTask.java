package com.ss.android.ugc.aweme.benchmark;

import android.content.Context;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes21.dex */
public final class BenchmarkInitTask extends AVLegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoRequest) new BenchmarkInitRequest());
        transaction.commit();
    }
}
