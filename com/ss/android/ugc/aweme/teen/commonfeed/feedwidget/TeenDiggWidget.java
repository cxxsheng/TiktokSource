package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget;

import X.AbstractC1309620k4j;
import X.AbstractC1309630k4k;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDiggWidget extends AbstractC1309620k4j {
    public final boolean i;
    public final Lazy j = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 716));
    public Function0<Unit> k;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        if (this.i) {
            return R.layout.__res_0x7f0d3658;
        }
        return R.layout.__res_0x7f0d3659;
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new TeenDiggWidget$getBaseVideoItemView$1(view, this);
    }

    public TeenDiggWidget(boolean z) {
        this.i = z;
    }
}
