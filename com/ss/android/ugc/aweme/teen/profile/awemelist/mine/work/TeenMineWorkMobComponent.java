package com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work;

import X.C1304940jxB;
import android.view.View;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenMineWorkMobComponent extends TeenBaseFragmentComponent {
    public final Lazy b = LLFZ(C1304940jxB.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1304940jxB c1304940jxB = (C1304940jxB) this.b.getValue();
        if (c1304940jxB != null) {
            LLIILZL(c1304940jxB.b, new TeenMineWorkMobComponent$initViewModel$1(this));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIILII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLI(new ALambdaS906S0100000_22(this, 677));
    }
}
