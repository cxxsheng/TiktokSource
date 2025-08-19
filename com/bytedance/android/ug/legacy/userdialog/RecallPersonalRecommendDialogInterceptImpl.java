package com.bytedance.android.ug.legacy.userdialog;

import X.C1110110esw;
import X.C112J;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.recall.IRecallPersonalRecommendDialogInterceptService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RecallPersonalRecommendDialogInterceptImpl implements IRecallPersonalRecommendDialogInterceptService {
    public static volatile RecallPersonalRecommendDialogInterceptImpl LIZ;

    public static RecallPersonalRecommendDialogInterceptImpl LIZ() {
        if (LIZ == null) {
            synchronized (RecallPersonalRecommendDialogInterceptImpl.class) {
                if (LIZ == null) {
                    LIZ = new RecallPersonalRecommendDialogInterceptImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.recall.IRecallPersonalRecommendDialogInterceptService
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync() called with: popupStrategyId = ");
        sb.append("RecallPersonalRecommendDialogRegistry");
        CrashlyticsWrapper.log(4, "RecallPersonalRecommendDialogInterceptImpl", StringBuilderCache.release(sb));
        return !C1110110esw.LIZ("RecallPersonalRecommendDialogRegistry");
    }
}
