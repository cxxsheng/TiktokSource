package com.ss.android.ugc.aweme.external.ui;

import android.content.Context;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;

/* loaded from: classes5.dex */
public final class CleanUselessCacheTask extends AVLegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Lazy lazy = GeneralPostCleanRemainingCache.LIZ;
        if (((Boolean) GeneralPostCleanRemainingCache.LIZ.getValue()).booleanValue()) {
            IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(257));
        }
    }
}
