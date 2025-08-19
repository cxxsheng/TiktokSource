package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.AbstractC1217050hfQ;
import X.C1174280gYR;
import X.C1212270hXi;
import X.C1212300hXl;
import X.C383830EuY;
import X.C383840EuZ;
import X.C881690Ybc;
import X.C901920ZJr;
import X.InterfaceC1174800gZH;
import X.InterfaceC1181990gks;
import X.InterfaceC1182210glE;
import X.InterfaceC1184130goK;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes20.dex */
public final class GridCommodityFruitHandler extends BasicFruitHandler {
    public final Lazy C;
    public final C383830EuY D;
    public final Lazy E;
    public final Lazy F;
    public Boolean G;

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler
    public final void LJIIJJI() {
        super.LJIIJJI();
        AbstractC1217050hfQ abstractC1217050hfQ = LJIILJJIL().d;
        if (abstractC1217050hfQ != null) {
            abstractC1217050hfQ.LIZJ();
        }
    }

    public final NestedCoordinatorLayout LJIILJJIL() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NestedCoordinatorLayout) value;
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler, X.InterfaceC1184090goG
    public final void PM0() {
        NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL = LJIILJJIL();
        if (nestedCoordinatorLayoutLJIILJJIL != null) {
            nestedCoordinatorLayoutLJIILJJIL.setDisableChildHelper(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler
    public final void LJI() {
        ECSearchResultFragment eCSearchResultFragmentLIZJ;
        ECSearchParam eCSearchParamAV;
        ECSearchResultFragment eCSearchResultFragmentLIZJ2;
        ICommodityTabScrollListener iCommodityTabScrollListenerLJIILJJIL;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ2;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ3;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ4;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ5;
        ECSearchResultFragment eCSearchResultFragmentLIZJ3;
        C901920ZJr c901920ZJr;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ6;
        ECSearchResultFragment eCSearchResultFragmentLIZJ4;
        C901920ZJr c901920ZJr2;
        ECSearchResultFragment eCSearchResultFragmentLIZJ5;
        InterfaceC1174800gZH interfaceC1174800gZHLIZLLL;
        ECSearchResultFragment eCSearchResultFragmentLIZJ6;
        InterfaceC1182210glE interfaceC1182210glELJIJ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ7;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ8;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ9;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ10;
        InterfaceC1181990gks interfaceC1181990gksIV;
        InterfaceC1181990gks interfaceC1181990gksIV2;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ11;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ12;
        InterfaceC1181990gks interfaceC1181990gksIV3;
        super.LJI();
        InterfaceC1184130goK interfaceC1184130goKLJIIIZ = LJIIIZ();
        if (interfaceC1184130goKLJIIIZ != null) {
            eCSearchResultFragmentLIZJ = interfaceC1184130goKLJIIIZ.LIZJ();
        } else {
            eCSearchResultFragmentLIZJ = null;
        }
        if ((eCSearchResultFragmentLIZJ instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ != null) {
            eCSearchParamAV = eCSearchResultFragmentLIZJ.AV();
        } else {
            eCSearchParamAV = null;
        }
        if (SearchTabIndexRollbackSwitchSettings.LIZIZ(eCSearchParamAV)) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && context != null) {
                InterfaceC1184130goK interfaceC1184130goKLJIIIZ2 = LJIIIZ();
                if (interfaceC1184130goKLJIIIZ2 != null) {
                    eCSearchResultFragmentLIZJ2 = interfaceC1184130goKLJIIIZ2.LIZJ();
                } else {
                    eCSearchResultFragmentLIZJ2 = null;
                }
                if ((eCSearchResultFragmentLIZJ2 instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ2 != null && (interfaceC1181990gksIV3 = eCSearchResultFragmentLIZJ2.IV()) != null) {
                    iCommodityTabScrollListenerLJIILJJIL = interfaceC1181990gksIV3.LJIILJJIL();
                } else {
                    iCommodityTabScrollListenerLJIILJJIL = null;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL = LJIILJJIL();
                if (nestedCoordinatorLayoutLJIILJJIL != null && (commodityNestedCoordinatorControllerLIZ12 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL)) != null) {
                    commodityNestedCoordinatorControllerLIZ12.LJI = iCommodityTabScrollListenerLJIILJJIL;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ = LIZ();
                if (nestedCoordinatorLayoutLIZ != null && (commodityNestedCoordinatorControllerLIZ11 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ)) != null) {
                    commodityNestedCoordinatorControllerLIZ11.LJI = iCommodityTabScrollListenerLJIILJJIL;
                }
                if (C1174280gYR.LIZ()) {
                    InterfaceC1184130goK interfaceC1184130goKLJIIIZ3 = LJIIIZ();
                    if (interfaceC1184130goKLJIIIZ3 != null) {
                        eCSearchResultFragmentLIZJ5 = interfaceC1184130goKLJIIIZ3.LIZJ();
                    } else {
                        eCSearchResultFragmentLIZJ5 = null;
                    }
                    if ((eCSearchResultFragmentLIZJ5 instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ5 != null && (interfaceC1181990gksIV2 = eCSearchResultFragmentLIZJ5.IV()) != null) {
                        interfaceC1174800gZHLIZLLL = interfaceC1181990gksIV2.LIZLLL();
                    } else {
                        interfaceC1174800gZHLIZLLL = null;
                    }
                    InterfaceC1184130goK interfaceC1184130goKLJIIIZ4 = LJIIIZ();
                    if (interfaceC1184130goKLJIIIZ4 != null) {
                        eCSearchResultFragmentLIZJ6 = interfaceC1184130goKLJIIIZ4.LIZJ();
                    } else {
                        eCSearchResultFragmentLIZJ6 = null;
                    }
                    if ((eCSearchResultFragmentLIZJ6 instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ6 != null && (interfaceC1181990gksIV = eCSearchResultFragmentLIZJ6.IV()) != null) {
                        interfaceC1182210glELJIJ = interfaceC1181990gksIV.LJIJ();
                    } else {
                        interfaceC1182210glELJIJ = null;
                    }
                    NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL2 = LJIILJJIL();
                    if (nestedCoordinatorLayoutLJIILJJIL2 != null && (commodityNestedCoordinatorControllerLIZ10 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL2)) != null) {
                        commodityNestedCoordinatorControllerLIZ10.LJII = interfaceC1174800gZHLIZLLL;
                    }
                    NestedCoordinatorLayout nestedCoordinatorLayoutLIZ2 = LIZ();
                    if (nestedCoordinatorLayoutLIZ2 != null && (commodityNestedCoordinatorControllerLIZ9 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ2)) != null) {
                        commodityNestedCoordinatorControllerLIZ9.LJII = interfaceC1174800gZHLIZLLL;
                    }
                    NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL3 = LJIILJJIL();
                    if (nestedCoordinatorLayoutLJIILJJIL3 != null && (commodityNestedCoordinatorControllerLIZ8 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL3)) != null) {
                        commodityNestedCoordinatorControllerLIZ8.LJFF = interfaceC1182210glELJIJ;
                    }
                    NestedCoordinatorLayout nestedCoordinatorLayoutLIZ3 = LIZ();
                    if (nestedCoordinatorLayoutLIZ3 != null && (commodityNestedCoordinatorControllerLIZ7 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ3)) != null) {
                        commodityNestedCoordinatorControllerLIZ7.LJFF = interfaceC1182210glELJIJ;
                    }
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL4 = LJIILJJIL();
                if (nestedCoordinatorLayoutLJIILJJIL4 != null && (commodityNestedCoordinatorControllerLIZ6 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL4)) != null) {
                    InterfaceC1184130goK interfaceC1184130goKLJIIIZ5 = LJIIIZ();
                    if (interfaceC1184130goKLJIIIZ5 != null) {
                        eCSearchResultFragmentLIZJ4 = interfaceC1184130goKLJIIIZ5.LIZJ();
                    } else {
                        eCSearchResultFragmentLIZJ4 = null;
                    }
                    if ((eCSearchResultFragmentLIZJ4 instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ4 != null) {
                        c901920ZJr2 = eCSearchResultFragmentLIZJ4.S;
                    } else {
                        c901920ZJr2 = null;
                    }
                    commodityNestedCoordinatorControllerLIZ6.LJIIIIZZ = c901920ZJr2;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ4 = LIZ();
                if (nestedCoordinatorLayoutLIZ4 != null && (commodityNestedCoordinatorControllerLIZ5 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ4)) != null) {
                    InterfaceC1184130goK interfaceC1184130goKLJIIIZ6 = LJIIIZ();
                    if (interfaceC1184130goKLJIIIZ6 != null) {
                        eCSearchResultFragmentLIZJ3 = interfaceC1184130goKLJIIIZ6.LIZJ();
                    } else {
                        eCSearchResultFragmentLIZJ3 = null;
                    }
                    if ((eCSearchResultFragmentLIZJ3 instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ3 != null) {
                        c901920ZJr = eCSearchResultFragmentLIZJ3.S;
                    } else {
                        c901920ZJr = null;
                    }
                    commodityNestedCoordinatorControllerLIZ5.LJIIIIZZ = c901920ZJr;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL5 = LJIILJJIL();
                if (nestedCoordinatorLayoutLJIILJJIL5 != null && (commodityNestedCoordinatorControllerLIZ4 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL5)) != null) {
                    commodityNestedCoordinatorControllerLIZ4.LJIIJ = Boolean.TRUE;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ5 = LIZ();
                if (nestedCoordinatorLayoutLIZ5 != null && (commodityNestedCoordinatorControllerLIZ3 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ5)) != null) {
                    commodityNestedCoordinatorControllerLIZ3.LJIIJ = Boolean.TRUE;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL6 = LJIILJJIL();
                if (nestedCoordinatorLayoutLJIILJJIL6 != null && (commodityNestedCoordinatorControllerLIZ2 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL6)) != null) {
                    commodityNestedCoordinatorControllerLIZ2.LJIIJJI = Boolean.TRUE;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ6 = LIZ();
                if (nestedCoordinatorLayoutLIZ6 != null && (commodityNestedCoordinatorControllerLIZ = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ6)) != null) {
                    commodityNestedCoordinatorControllerLIZ.LJIIJJI = Boolean.TRUE;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new GridCommodityFruitHandler$attachObserver$2(this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler, X.InterfaceC1184090goG
    public final boolean lx0(C1212270hXi data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (super.lx0(data) && ((Boolean) this.F.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridCommodityFruitHandler(KiwiFruitViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 809));
        this.D = C383840EuZ.LIZ(R.id.w3z, this.b);
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 808));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 807));
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler, X.InterfaceC1184090goG
    public final boolean closeKiwiMode(Function1<? super C1212300hXl, Boolean> function1, Function1<? super C1212300hXl, Boolean> function12) {
        boolean zCloseKiwiMode = super.closeKiwiMode(function1, function12);
        if (zCloseKiwiMode) {
            LJIILJJIL().setNestedScrollingEnabled(false);
            ((NestedAppbarLayout) this.D.getValue()).setNestedScrollingEnabled(false);
        }
        return zCloseKiwiMode;
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler, X.InterfaceC1184090goG
    public final boolean ne1(C1212270hXi data, boolean z, C881690Ybc c881690Ybc) {
        ECSearchResultFragment eCSearchResultFragmentLIZJ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ2;
        Intrinsics.checkNotNullParameter(data, "data");
        boolean zNe1 = super.ne1(data, z, c881690Ybc);
        if (zNe1) {
            LJIILJJIL().setNestedScrollingEnabled(true);
            ((NestedAppbarLayout) this.D.getValue()).setNestedScrollingEnabled(true);
            CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ3 = KiwiFruitHandlerKt.LIZ(LJIILJJIL());
            ALambdaS1012S0100000_26 aLambdaS1012S0100000_26 = new ALambdaS1012S0100000_26(this, 11);
            commodityNestedCoordinatorControllerLIZ3.getClass();
            commodityNestedCoordinatorControllerLIZ3.LIZIZ = aLambdaS1012S0100000_26;
            CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ4 = KiwiFruitHandlerKt.LIZ(LIZ());
            ALambdaS996S0100000_8 aLambdaS996S0100000_8 = new ALambdaS996S0100000_8(this, 24);
            commodityNestedCoordinatorControllerLIZ4.getClass();
            commodityNestedCoordinatorControllerLIZ4.LIZIZ = aLambdaS996S0100000_8;
            InterfaceC1184130goK interfaceC1184130goKLJIIIZ = LJIIIZ();
            ECSearchParam eCSearchParamAV = null;
            if (interfaceC1184130goKLJIIIZ != null) {
                eCSearchResultFragmentLIZJ = interfaceC1184130goKLJIIIZ.LIZJ();
            } else {
                eCSearchResultFragmentLIZJ = null;
            }
            if ((eCSearchResultFragmentLIZJ instanceof ECSearchResultFragment) && eCSearchResultFragmentLIZJ != null) {
                eCSearchParamAV = eCSearchResultFragmentLIZJ.AV();
            }
            if (SearchTabIndexRollbackSwitchSettings.LIZIZ(eCSearchParamAV)) {
                NestedCoordinatorLayout nestedCoordinatorLayoutLJIILJJIL = LJIILJJIL();
                if (nestedCoordinatorLayoutLJIILJJIL != null && (commodityNestedCoordinatorControllerLIZ2 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLJIILJJIL)) != null) {
                    commodityNestedCoordinatorControllerLIZ2.LJIIIZ = new ALambdaS857S0100000_26(this, 810);
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ = LIZ();
                if (nestedCoordinatorLayoutLIZ != null && (commodityNestedCoordinatorControllerLIZ = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ)) != null) {
                    commodityNestedCoordinatorControllerLIZ.LJIIIZ = new ALambdaS857S0100000_26(this, 811);
                }
            }
            LIZIZ().setNeedInterceptScroll(new ALambdaS857S0100000_26(this, 812));
            ((NestedAppbarLayout) this.D.getValue()).setNeedInterceptScroll(new ALambdaS857S0100000_26(this, 813));
        }
        return zNe1;
    }
}
