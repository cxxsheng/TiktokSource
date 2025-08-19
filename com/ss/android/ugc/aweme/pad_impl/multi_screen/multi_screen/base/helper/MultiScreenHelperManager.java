package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper;

import X.InterfaceC2266021Dfx;
import X.InterfaceC2266101Dg5;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MultiScreenHelperManager {
    public final FragmentActivity LIZ;
    public final MultiScreenContainerRefactorFragment LIZIZ;
    public final InterfaceC2266021Dfx LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public final List<InterfaceC2266101Dg5> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public MultiScreenHelperManager(FragmentActivity fragmentActivity, MultiScreenContainerRefactorFragment fragment, InterfaceC2266021Dfx interfaceC2266021Dfx) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragmentActivity;
        this.LIZIZ = fragment;
        this.LIZJ = interfaceC2266021Dfx;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 374));
        this.LJFF = new ArrayList();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 373));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 372));
    }
}
