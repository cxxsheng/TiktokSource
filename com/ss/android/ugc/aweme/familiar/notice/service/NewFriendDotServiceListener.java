package com.ss.android.ugc.aweme.familiar.notice.service;

import X.C1024870cfS;
import X.C119Z;
import X.C19362310iI;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NewFriendDotServiceListener implements FTDListener {
    public static volatile NewFriendDotServiceListener LIZ;

    public static NewFriendDotServiceListener LIZ() {
        if (LIZ == null) {
            synchronized (NewFriendDotServiceListener.class) {
                if (LIZ == null) {
                    LIZ = new NewFriendDotServiceListener();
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
            C119Z c119z = C119Z.LIZ;
            NoticeManager.LJIIIZ(new NewFriendDotService$updateData$1(), false, 16);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (i == 53 && C19362310iI.LIZIZ.LJIIIIZZ()) {
            C119Z c119z = C119Z.LIZ;
            C119Z.LJIIIZ("social count response");
            C119Z.LJIIJ();
        }
    }
}
