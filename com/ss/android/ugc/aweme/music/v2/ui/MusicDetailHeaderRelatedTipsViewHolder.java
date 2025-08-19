package com.ss.android.ugc.aweme.music.v2.ui;

import X.AbstractC1336940kmn;
import X.C1336870kmg;
import X.C2234501CQz;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailHeaderRelatedTipsViewHolder extends AbstractC1336940kmn {
    public final Lazy a;

    @Override // X.AbstractC1336940kmn
    public final void h2() {
        TextView textView = (TextView) this.a.getValue();
        if (textView != null) {
            textView.setText(C1336870kmg.LIZ.LIZIZ());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MusicDetailHeaderRelatedTipsViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d2654, parent, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        super(viewLIZIZ);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 537));
    }
}
