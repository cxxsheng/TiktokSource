package com.bytedance.android.shopping.orderlist.search.yata.ability;

import X.AbstractC352270Dkk;
import X.AnonymousClass0563;
import X.C0E61;
import X.C358130DuC;
import X.C359670Dwg;
import X.InterfaceC357660DtR;
import X.InterfaceC359680Dwh;
import X.InterfaceC363160E5n;
import X.InterfaceC363180E5p;
import X.InterfaceC363440E6p;
import X.InterfaceC363520E6x;
import android.content.Context;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchResultDefaultAbilityProvider extends AbstractC352270Dkk {
    public final OrderSearchResultActivity LIZ;
    public final OrderSearchResultViewModel LIZIZ;
    public final OrderSearchYataTrackerAbility LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (OrderCommonYataPageCallbackImpl) this.LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (C359670Dwg) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (AnonymousClass0563) ((C358130DuC) this.LIZLLL.getValue()).LIZLLL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (InterfaceC363160E5n) ((C358130DuC) this.LIZLLL.getValue()).LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return (InterfaceC363180E5p) ((C358130DuC) this.LIZLLL.getValue()).LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (InterfaceC363440E6p) ((C358130DuC) this.LIZLLL.getValue()).LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C0E61) ((C358130DuC) this.LIZLLL.getValue()).LJ.getValue();
    }

    public OrderSearchResultDefaultAbilityProvider(OrderSearchResultActivity activity, OrderSearchResultViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = activity;
        this.LIZIZ = viewModel;
        this.LIZJ = new OrderSearchYataTrackerAbility(viewModel);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 925));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 927));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 926));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 923));
    }
}
