package com.ss.android.ugc.aweme.external.ui;

import X.C1339120kqJ;
import X.C1G59;
import android.content.Context;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;

/* loaded from: classes5.dex */
public final class PreFetchBeautyData extends AVLegoTask {
    @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        IEffectFetchService effectFetchService;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "PreFetchBeautyData", "start preFetch");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
            effectFetchService.preFetchBeauty();
        }
    }
}
