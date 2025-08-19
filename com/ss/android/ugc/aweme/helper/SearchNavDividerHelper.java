package com.ss.android.ugc.aweme.helper;

import X.C0YYA;
import android.view.View;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public final class SearchNavDividerHelper extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public int a;
    public View b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 762));
    public C0YYA d;

    public final void Yk1(boolean z) {
        View view = this.b;
        if (view != null) {
            if (z) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }
}
