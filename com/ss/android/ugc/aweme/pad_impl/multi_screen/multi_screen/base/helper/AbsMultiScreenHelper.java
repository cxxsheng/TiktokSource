package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper;

import X.C109X;
import X.C20317114Va;
import X.C2265891Dfk;
import X.InterfaceC2266021Dfx;
import X.InterfaceC2266061Dg1;
import X.InterfaceC2266101Dg5;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsMultiScreenHelper implements InterfaceC2266101Dg5 {
    public final MultiScreenHelperManager LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC2266101Dg5
    public void LIZ() {
    }

    @Override // X.InterfaceC2266101Dg5
    public void LIZIZ(int i) {
    }

    @Override // X.InterfaceC2266101Dg5
    public void LIZJ(View drawerView, boolean z) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }

    @Override // X.InterfaceC2266101Dg5
    public void LIZLLL(float f, int i, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC2266101Dg5
    public void LJ() {
    }

    @Override // X.InterfaceC2266101Dg5
    public void LJFF(String splitType) {
        Intrinsics.checkNotNullParameter(splitType, "splitType");
    }

    @Override // X.InterfaceC2266101Dg5
    public void LJI(boolean z) {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onDestory() {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onDestroyView() {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onDrawerOpened(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }

    @Override // X.InterfaceC2266101Dg5
    public void onDrawerStateChanged(int i) {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onOrientationChange(int i) {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onPause() {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onResume() {
    }

    @Override // X.InterfaceC2266101Dg5
    public void onViewCreated() {
    }

    public final InterfaceC2266061Dg1 LJIIIIZZ() {
        return this.LIZ.LIZIZ.d;
    }

    public final C20317114Va LJIIIZ() {
        return (C20317114Va) this.LIZLLL.getValue();
    }

    public final C2265891Dfk LJIIJ() {
        return (C2265891Dfk) this.LIZJ.getValue();
    }

    public final View LJIIJJI() {
        return (View) this.LJ.getValue();
    }

    public AbsMultiScreenHelper(MultiScreenHelperManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 368));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 370));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 369));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 371));
    }

    public final void LJII(boolean z) {
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
        if (interfaceC2266021Dfx != null) {
            interfaceC2266021Dfx.LLLLL(z, true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close from ");
        sb.append(getClass());
        C109X.LIZLLL("MultiScreenDefaultHelper", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2266101Dg5
    public void onDrawerSlide(View drawerView, float f) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }
}
