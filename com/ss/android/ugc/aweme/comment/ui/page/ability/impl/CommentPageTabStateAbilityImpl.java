package com.ss.android.ugc.aweme.comment.ui.page.ability.impl;

import X.C1048390dHO;
import X.C1057280dVj;
import X.C1059960da3;
import X.InterfaceC1048380dHN;
import X.InterfaceC1053180dP7;
import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPageTabStateAbilityImpl implements InterfaceC1053180dP7 {
    public final CommentListPageFragment a;
    public int b;
    public final List<Consumer<Integer>> c;

    @Override // X.InterfaceC1053180dP7
    public final boolean tX0() {
        if (this.a.isShowing() && this.b == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1053180dP7
    public final int Hg() {
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        CommentListPageFragment commentListPageFragment = this.a;
        c1048390dHO.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(commentListPageFragment);
        if (interfaceC1048380dHNLIZ != null) {
            return interfaceC1048380dHNLIZ.YJ0(this.b);
        }
        return 1;
    }

    public CommentPageTabStateAbilityImpl(CommentListPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new ArrayList();
        C1059960da3.LIZLLL(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(this, 277));
    }
}
