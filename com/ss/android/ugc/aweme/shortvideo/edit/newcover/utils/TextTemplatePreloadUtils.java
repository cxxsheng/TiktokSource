package com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils;

import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.NewCoverTextTemplatePreloadExperiment;
import kotlin.jvm.internal.ALambdaS60S1000000_9;

/* loaded from: classes11.dex */
public final class TextTemplatePreloadUtils {
    public static void LIZ() {
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            return;
        }
        String businessKey = NewCoverTextTemplatePreloadExperiment.INSTANCE.getBusinessKey();
        if (businessKey.length() > 0) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS60S1000000_9(businessKey, 36));
        }
    }
}
