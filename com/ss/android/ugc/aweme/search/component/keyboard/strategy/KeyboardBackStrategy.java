package com.ss.android.ugc.aweme.search.component.keyboard.strategy;

import X.C1168140gOX;
import X.C874203Mz;
import X.InterfaceC1162390gFG;
import X.InterfaceC1163310gGk;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardResultBackExp;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KeyboardBackStrategy implements InterfaceC1162390gFG {
    public static final /* synthetic */ int LJFF = 0;
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;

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

    public final boolean LIZ() {
        if (((Boolean) SearchKeyboardResultBackExp.LIZ.getValue()).booleanValue() && C1168140gOX.LJIILIIL(this.LIZ.LIZ) && this.LIZ.LIZJ().Dl1()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1162390gFG
    public final void onBind() {
        ((LiveData) ((InterceptTouchEventViewModel) this.LIZ.LJFF.getValue()).c.getValue()).observe(this.LIZ.LIZIZ, new C874203Mz(new ALambdaS910S0100000_26(this, 435)));
    }

    public KeyboardBackStrategy(SearchComponentContext context, InterfaceC1163310gGk component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(697));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(696));
    }
}
