package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim;

import X.C0ZP2;
import X.InterfaceC1303530juu;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class Animator {
    public final FragmentActivity LIZ;
    public final InterfaceC1303530juu LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;
    public List<C0ZP2> LJ;

    public final void LIZ(int i) {
        Iterator<T> it = this.LJ.iterator();
        while (it.hasNext()) {
            ((C0ZP2) it.next()).LIZIZ.invoke(Integer.valueOf(i));
        }
    }

    public Animator(FragmentActivity activity, InterfaceC1303530juu viewExtractor) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewExtractor, "viewExtractor");
        this.LIZ = activity;
        this.LIZIZ = viewExtractor;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 382));
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
    }
}
