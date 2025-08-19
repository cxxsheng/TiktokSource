package com.ss.android.ugc.aweme.familiar.notice.beat;

import X.C1024870cfS;
import X.C19362310iI;
import X.C1D5L;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarNewFriendsBubbleListener implements FTDListener {
    public static volatile FamiliarNewFriendsBubbleListener LIZ;

    public static FamiliarNewFriendsBubbleListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarNewFriendsBubbleListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarNewFriendsBubbleListener();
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
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            FamiliarNewFriendBubbleCommonBeat.LJ.getClass();
            ((C1D5L) FamiliarNewFriendBubbleCommonBeat.LJI.getValue()).reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
