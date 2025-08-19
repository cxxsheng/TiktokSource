package com.ss.android.ugc.aweme.familiar.notice.utils;

import X.C1024870cfS;
import X.C1D4O;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarSocialCountListener implements FTDListener {
    public static volatile FamiliarSocialCountListener LIZ;

    public static FamiliarSocialCountListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarSocialCountListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarSocialCountListener();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    @Deprecated(message = "后续迁移至朋友页生命周期")
    public final void o1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void p1(C1024870cfS c1024870cfS) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        boolean zAreEqual = Intrinsics.areEqual(source, "cold_launch");
        if (i == 53 && !zAreEqual) {
            C1D4O c1d4o = C1D4O.LIZ;
            c1d4o.getClass();
            C1D4O.LJ.LIZIZ(c1d4o, C1D4O.LIZIZ[2], System.currentTimeMillis());
        }
    }
}
