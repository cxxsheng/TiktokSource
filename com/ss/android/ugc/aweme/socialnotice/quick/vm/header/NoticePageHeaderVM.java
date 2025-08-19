package com.ss.android.ugc.aweme.socialnotice.quick.vm.header;

import X.C0LRA;
import X.C1396030mK6;
import X.C205160159n;
import X.C2241141Cgv;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoticePageHeaderVM extends BaseNoticeVM<C1396030mK6> {
    public NoticePageHeaderVM() {
        C205160159n.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C1396030mK6(false);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final void el1(QContext qContext, C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        setState(new ALambdaS502S0200000_29(this, nContext, 85));
    }
}
