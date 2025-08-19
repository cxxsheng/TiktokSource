package com.ss.android.ugc.aweme.socialnotice.quick.uimodule.filter;

import X.C0BGE;
import X.C0LRA;
import X.C2241141Cgv;
import X.C2241611Chg;
import X.C2241891Ci8;
import X.C2241931CiC;
import X.C547240LRn;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NoticePageTagFilterVM extends BaseNoticeVM<C547240LRn> {
    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C547240LRn(false);
    }

    public final C2241611Chg fl1() {
        QContext qContextAl1 = al1();
        if (qContextAl1 == null) {
            return null;
        }
        C2241931CiC c2241931CiCLIZ = C2241891Ci8.LIZ(qContextAl1.activity());
        if (c2241931CiCLIZ != null && c2241931CiCLIZ.a) {
            return (C2241611Chg) C0BGE.LIZ(qContextAl1.activity(), C2241611Chg.class);
        }
        return (C2241611Chg) qContextAl1.vmOfActivity(C2241611Chg.class);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final void el1(QContext qContext, C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        setState(AFLambdaS367S0000000_13.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    }
}
