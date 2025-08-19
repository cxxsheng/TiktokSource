package com.ss.android.ugc.aweme.challenge.ui.title;

import X.AbstractC785280UkV;
import X.C1330340kc9;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public abstract class AbsTitleBarWidget extends CommonWidget {
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void setAlpha(float f) {
    }

    public final int LJIJJLI() {
        return this.b.getHeight();
    }

    public final C1330340kc9 LJJ() {
        return (C1330340kc9) this.l.getValue();
    }

    @Override // X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        ((ArrayList) LJJ().LIZ).clear();
    }

    public AbsTitleBarWidget() {
        super(0);
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(92));
    }

    public void LJJI(int i) {
        Iterator it = ((ArrayList) LJJ().LIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC785280UkV) it.next()).LIZIZ(Integer.valueOf(i));
        }
    }
}
