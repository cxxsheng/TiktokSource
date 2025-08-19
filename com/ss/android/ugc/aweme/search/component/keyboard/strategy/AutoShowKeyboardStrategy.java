package com.ss.android.ugc.aweme.search.component.keyboard.strategy;

import X.C1182504dA;
import X.InterfaceC1162390gFG;
import X.InterfaceC1163310gGk;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AutoShowKeyboardStrategy implements InterfaceC1162390gFG {
    public static final /* synthetic */ int LIZLLL = 0;
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC1162390gFG
    public final void onPause() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onResume() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStart() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStop() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void unBind() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onBind() {
        this.LIZ.LIZJ().yl1().observe(this.LIZ.LIZIZ, new C1182504dA(new ALambdaS910S0100000_26(this, 434)));
    }

    public AutoShowKeyboardStrategy(SearchComponentContext context, InterfaceC1163310gGk component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
        this.LIZJ = 1;
    }
}
