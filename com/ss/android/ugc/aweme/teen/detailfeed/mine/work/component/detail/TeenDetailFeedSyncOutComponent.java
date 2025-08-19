package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.detail;

import X.C1304650jwi;
import X.C1305870jyg;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDetailFeedSyncOutComponent extends TeenBaseFragmentComponent {
    public final Lazy b = LLII(C1304650jwi.class);
    public final Lazy c = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(567));

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1304650jwi c1304650jwi;
        C1304650jwi c1304650jwi2 = (C1304650jwi) this.b.getValue();
        if (c1304650jwi2 != null) {
            LLIILZL(c1304650jwi2.l, new ALambdaS912S0100000_28(this, 440));
            LLIILZL(c1304650jwi2.i, new ALambdaS912S0100000_28(this, 441));
        }
        C1304650jwi c1304650jwi3 = (C1304650jwi) this.c.getValue();
        if (c1304650jwi3 != null && (c1304650jwi = (C1304650jwi) this.b.getValue()) != null) {
            LLIILZL(c1304650jwi3.a, new ALambdaS893S0100000_9(c1304650jwi, 681));
            LLIILZL(c1304650jwi3.d, new ALambdaS893S0100000_9(c1304650jwi, 682));
            LLIILZL(c1304650jwi3.e, new ALambdaS893S0100000_9(c1304650jwi, 683));
        }
        Object value = this.c.getValue();
        C1304650jwi c1304650jwi4 = C1305870jyg.LIZ;
        if (c1304650jwi4 != null && Intrinsics.areEqual(c1304650jwi4, value)) {
            C1305870jyg.LIZ = null;
        }
    }
}
