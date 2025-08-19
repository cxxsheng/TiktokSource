package com.ss.android.ugc.aweme.task.business;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BizTaskServiceDowngrade implements IBizTaskService {
    @Override // com.ss.android.ugc.aweme.task.business.IBizTaskService
    public void updateShareButtonTittle(String tittle) {
        Intrinsics.checkNotNullParameter(tittle, "tittle");
    }

    @Override // com.ss.android.ugc.aweme.task.business.IBizTaskService
    public void updateShareExperimentData(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
    }
}
