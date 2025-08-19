package com.ss.android.ugc.aweme.comment.ui.page.manager;

import X.C1038350d1C;
import X.C1041290d5w;
import X.C1048330dHI;
import X.C1048340dHJ;
import X.C1048390dHO;
import X.C1057070dVO;
import X.C1058840dYF;
import X.C213600lH;
import X.C508510JqA;
import X.InterfaceC1048380dHN;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentManagerEntranceViewModel extends C1038350d1C<C1048330dHI> {
    public final C1057070dVO g;
    public final Lazy h;
    public boolean i;

    public final Fragment getFragment() {
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        C1058840dYF c1058840dYF = this.g.LIZLLL;
        c1048390dHO.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
        if (interfaceC1048380dHNLIZ != null) {
            return interfaceC1048380dHNLIZ.getCommentListFragment();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(X.C08TW r14) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceViewModel.cl1(X.08TW):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentManagerEntranceViewModel(C1057070dVO cmtContext, C1048330dHI initialState) {
        boolean z;
        MutableLiveData<String> mutableLiveData;
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = cmtContext;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 383));
        int i = C213600lH.LIZ;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.i = !z;
        if (i == 1) {
            FragmentActivity fragmentActivity = cmtContext.LIZJ;
            Intrinsics.checkNotNull(fragmentActivity);
            C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(fragmentActivity);
            if (c1048340dHJLIZIZ != null && (mutableLiveData = c1048340dHJLIZIZ.a) != null) {
                mutableLiveData.observe(cmtContext.LIZLLL, new C508510JqA(new ALambdaS908S0100000_24(this, 283)));
            }
        }
    }
}
