package com.ss.android.ugc.aweme.familiar.notice;

import X.C1024190ceM;
import X.C1024870cfS;
import X.C1D3X;
import X.C21290018Df;
import X.C21290118Dg;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes44.dex */
public final class FamiliarNumDotReduceListener implements FTDListener {
    public static volatile FamiliarNumDotReduceListener LIZ;

    public static FamiliarNumDotReduceListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarNumDotReduceListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarNumDotReduceListener();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void p1(C1024870cfS c1024870cfS) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void o1() {
        C1D3X c1d3x = C1D3X.LIZ;
        c1d3x.getClass();
        C1D3X.LIZLLL.LIZIZ(c1d3x, C1D3X.LIZIZ[0], 0);
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "cold_launch") && i == 53) {
            Lazy lazy = NoticeManager.LIZ;
            int iLJI = NoticeManager.LJI(new int[]{53});
            C1D3X c1d3x = C1D3X.LIZ;
            c1d3x.getClass();
            C1D3X.LIZJ = true;
            C21290018Df c21290018Df = C21290118Dg.LIZ;
            if (iLJI <= c21290018Df.LIZIZ()) {
                C1D3X.LIZLLL.LIZIZ(c1d3x, C1D3X.LIZIZ[0], 0);
                return;
            }
            C1024190ceM c1024190ceM = C1D3X.LIZLLL;
            KProperty<?>[] kPropertyArr = C1D3X.LIZIZ;
            if (c1024190ceM.LIZ(c1d3x, kPropertyArr[0]) > c21290018Df.LIZLLL()) {
                return;
            }
            c1024190ceM.LIZIZ(c1d3x, kPropertyArr[0], c1024190ceM.LIZ(c1d3x, kPropertyArr[0]) + 1);
        }
    }
}
