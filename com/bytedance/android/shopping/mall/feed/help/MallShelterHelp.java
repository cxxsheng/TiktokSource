package com.bytedance.android.shopping.mall.feed.help;

import X.C587170Mtk;
import X.C587520MuJ;
import X.C587550MuM;
import X.C588460Mvp;
import X.C588470Mvq;
import X.InterfaceC587640MuV;
import X.InterfaceC587650MuW;
import X.InterfaceC588430Mvm;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallShelterHelp implements InterfaceC588430Mvm {
    public final C587170Mtk LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Set<Integer> LJFF;
    public final Set<InterfaceC587640MuV> LJI;
    public final Set<InterfaceC587650MuW> LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C587550MuM LJIIJ;

    @Override // X.InterfaceC588430Mvm
    public final int LIZ() {
        if (!this.LIZLLL) {
            return 0;
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC588430Mvm
    public final int LIZLLL() {
        if (this.LJFF.isEmpty()) {
            return 0;
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC588430Mvm
    public final void LIZJ(C588470Mvq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.remove(listener);
    }

    @Override // X.InterfaceC588430Mvm
    public final void LJ(C588460Mvp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI.remove(listener);
    }

    @Override // X.InterfaceC588430Mvm
    public final void LIZIZ(InterfaceC587640MuV listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJI.contains(listener)) {
            return;
        }
        this.LJI.add(listener);
    }

    @Override // X.InterfaceC588430Mvm
    public final void LJI(InterfaceC587650MuW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJII.contains(listener)) {
            return;
        }
        this.LJII.add(listener);
    }

    @Override // X.InterfaceC587630MuU
    public final void LJFF(C587520MuJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJ = params.LIZJ;
        if (!params.LIZIZ) {
            return;
        }
        this.LIZIZ++;
        this.LIZ.LIZ.getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.LJIIJ, false);
        Iterator<InterfaceC587640MuV> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0MuM] */
    public MallShelterHelp(C587170Mtk shelterContext) {
        Intrinsics.checkNotNullParameter(shelterContext, "shelterContext");
        this.LIZ = shelterContext;
        this.LJFF = new LinkedHashSet();
        this.LJI = new LinkedHashSet();
        this.LJII = new LinkedHashSet();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 251));
        this.LJIIIIZZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 250));
        this.LJIIIZ = lazy2;
        ECEventCenter.registerJsEventSubscriber$default("ec.on_popup_show", (ECJsEventSubscriber) lazy.getValue(), shelterContext.LIZJ, 0L, null, 24, null);
        ECEventCenter.registerJsEventSubscriber$default("ec.on_popup_dismiss", (ECJsEventSubscriber) lazy2.getValue(), shelterContext.LIZJ, 0L, null, 24, null);
        this.LJIIJ = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0MuM
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                this.a.LJFF.remove(Integer.valueOf(f.hashCode()));
                if (this.a.LJFF.isEmpty()) {
                    Iterator<InterfaceC587640MuV> it = this.a.LJI.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ();
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFragmentAttached(fm, f, context);
                this.a.LJFF.add(Integer.valueOf(f.hashCode()));
            }
        };
    }
}
