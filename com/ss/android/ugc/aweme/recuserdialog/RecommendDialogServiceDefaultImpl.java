package com.ss.android.ugc.aweme.recuserdialog;

import X.InterfaceC1145690foK;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RecommendDialogServiceDefaultImpl implements IRecommendDialogService {
    public static volatile RecommendDialogServiceDefaultImpl LIZ;

    public static RecommendDialogServiceDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (RecommendDialogServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new RecommendDialogServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.recuserdialog.IRecommendDialogService
    public final void LIZ(InterfaceC1145690foK dismissListener, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
