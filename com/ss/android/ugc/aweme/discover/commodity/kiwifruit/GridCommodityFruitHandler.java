package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.AbstractC1217050hfQ;
import X.C0ZIW;
import X.C1212290hXk;
import X.C1212310hXm;
import X.C1216940hfF;
import X.C1216950hfG;
import X.C877770YOu;
import X.InterfaceC1212070hXO;
import X.InterfaceC1217010hfM;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBehavior;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes20.dex */
public final class GridCommodityFruitHandler extends BasicFruitHandler {
    public final Lazy a;
    public final C1216950hfG b;
    public final C1216950hfG c;
    public final Lazy d;
    public Boolean e;

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final NestedCoordinatorLayout LIZ() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NestedCoordinatorLayout) value;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler
    public final void interruptTouch() {
        super.interruptTouch();
        AbstractC1217050hfQ abstractC1217050hfQ = LIZ().d;
        if (abstractC1217050hfQ != null) {
            abstractC1217050hfQ.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler
    public final void attachObserver() {
        FragmentActivity fragmentActivity;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ2;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ3;
        SearchGridCommodityFragment searchGridCommodityFragmentLIZJ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ4;
        SearchGridCommodityFragment searchGridCommodityFragmentLIZJ2;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ5;
        ICommodityTabScrollListener iCommodityTabScrollListenerLJJJI;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ6;
        ICommodityTabScrollListener iCommodityTabScrollListenerLJJJI2;
        super.attachObserver();
        if (C0ZIW.LIZ(getContext())) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ = LIZ();
                if (nestedCoordinatorLayoutLIZ != null && (commodityNestedCoordinatorControllerLIZ6 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ)) != null) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null) {
                        iCommodityTabScrollListenerLJJJI2 = iCommodityBusinessServiceLIZ.LJJJI(fragmentActivity);
                    } else {
                        iCommodityTabScrollListenerLJJJI2 = null;
                    }
                    commodityNestedCoordinatorControllerLIZ6.LJI = iCommodityTabScrollListenerLJJJI2;
                }
                NestedCoordinatorLayout bottomSheet = getBottomSheet();
                if (bottomSheet != null && (commodityNestedCoordinatorControllerLIZ5 = KiwiFruitHandlerKt.LIZ(bottomSheet)) != null) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ2 != null) {
                        iCommodityTabScrollListenerLJJJI = iCommodityBusinessServiceLIZ2.LJJJI(fragmentActivity);
                    } else {
                        iCommodityTabScrollListenerLJJJI = null;
                    }
                    commodityNestedCoordinatorControllerLIZ5.LJI = iCommodityTabScrollListenerLJJJI;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ2 = LIZ();
                if (nestedCoordinatorLayoutLIZ2 != null && (commodityNestedCoordinatorControllerLIZ4 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ2)) != null) {
                    InterfaceC1217010hfM kiwiFruitHost = getKiwiFruitHost();
                    if (kiwiFruitHost != null) {
                        searchGridCommodityFragmentLIZJ2 = kiwiFruitHost.LIZJ();
                    } else {
                        searchGridCommodityFragmentLIZJ2 = null;
                    }
                    if (!(searchGridCommodityFragmentLIZJ2 instanceof InterfaceC1212070hXO)) {
                        searchGridCommodityFragmentLIZJ2 = null;
                    }
                    commodityNestedCoordinatorControllerLIZ4.LJIIIIZZ = searchGridCommodityFragmentLIZJ2;
                }
                NestedCoordinatorLayout bottomSheet2 = getBottomSheet();
                if (bottomSheet2 != null && (commodityNestedCoordinatorControllerLIZ3 = KiwiFruitHandlerKt.LIZ(bottomSheet2)) != null) {
                    InterfaceC1217010hfM kiwiFruitHost2 = getKiwiFruitHost();
                    if (kiwiFruitHost2 != null) {
                        searchGridCommodityFragmentLIZJ = kiwiFruitHost2.LIZJ();
                    } else {
                        searchGridCommodityFragmentLIZJ = null;
                    }
                    if (!(searchGridCommodityFragmentLIZJ instanceof InterfaceC1212070hXO)) {
                        searchGridCommodityFragmentLIZJ = null;
                    }
                    commodityNestedCoordinatorControllerLIZ3.LJIIIIZZ = searchGridCommodityFragmentLIZJ;
                }
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ3 = LIZ();
                if (nestedCoordinatorLayoutLIZ3 != null && (commodityNestedCoordinatorControllerLIZ2 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ3)) != null) {
                    commodityNestedCoordinatorControllerLIZ2.LJIIJ = Boolean.TRUE;
                }
                NestedCoordinatorLayout bottomSheet3 = getBottomSheet();
                if (bottomSheet3 != null && (commodityNestedCoordinatorControllerLIZ = KiwiFruitHandlerKt.LIZ(bottomSheet3)) != null) {
                    commodityNestedCoordinatorControllerLIZ.LJIIJ = Boolean.TRUE;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(getMScope(), null, null, new AnonymousClass2(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean checkKiwiMode(C1212290hXk data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (super.checkKiwiMode(data) && ((Boolean) this.d.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler$attachObserver$2", f = "KiwiFruitHandler.kt", i = {}, l = {1000}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler$attachObserver$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GridCommodityFruitHandler.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<Boolean> stateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                FilterViewModel filterViewModel = GridCommodityFruitHandler.this.getFilterViewModel();
                if (filterViewModel != null && (stateFlow = filterViewModel.s) != null) {
                    final GridCommodityFruitHandler gridCommodityFruitHandler = GridCommodityFruitHandler.this;
                    FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0hfI
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            AppBarLayout.LayoutParams layoutParams;
                            boolean z;
                            int i2;
                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                            ViewGroup.LayoutParams layoutParams2 = gridCommodityFruitHandler.getKiwiAppBarRound().getLayoutParams();
                            if (layoutParams2 instanceof AppBarLayout.LayoutParams) {
                                layoutParams = (AppBarLayout.LayoutParams) layoutParams2;
                            } else {
                                layoutParams = null;
                            }
                            if (layoutParams != null) {
                                GridCommodityFruitHandler gridCommodityFruitHandler2 = gridCommodityFruitHandler;
                                View kiwiAppBarRound = gridCommodityFruitHandler2.getKiwiAppBarRound();
                                if (!zBooleanValue && gridCommodityFruitHandler2.getViewModel().isKiwiFruitMode()) {
                                    i2 = 17;
                                } else {
                                    i2 = 0;
                                }
                                layoutParams.setScrollFlags(i2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(kiwiAppBarRound, layoutParams);
                            }
                            gridCommodityFruitHandler.setNeedInterceptKiwiAppbarUiUpdate(zBooleanValue);
                            KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1216980hfJ.LIZ(gridCommodityFruitHandler.getBottomSheet());
                            if (gridCommodityFruitHandler.getViewModel().isKiwiFruitMode() && !zBooleanValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            kiwiFruitBehaviorLIZ.g = z;
                            if (zBooleanValue && !gridCommodityFruitHandler.getKiwiAppBar().LIZ()) {
                                gridCommodityFruitHandler.e = Boxing.boxBoolean(false);
                                ViewExtensionsKt.makeGone(gridCommodityFruitHandler.getKiwiAppBarRound());
                            } else {
                                if (gridCommodityFruitHandler.getViewModel().isKiwiFruitMode()) {
                                    ViewExtensionsKt.LJIIIIZZ(gridCommodityFruitHandler.getKiwiAppBarRound());
                                }
                                if (Intrinsics.areEqual(gridCommodityFruitHandler.e, Boxing.boxBoolean(false))) {
                                    gridCommodityFruitHandler.getKiwiAppBar().setExpanded(false, false);
                                    gridCommodityFruitHandler.e = null;
                                }
                            }
                            if (gridCommodityFruitHandler.getViewModel().isKiwiFruitMode()) {
                                gridCommodityFruitHandler.getViewModel().closeTipTask();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridCommodityFruitHandler(KiwiFruitViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 93));
        this.b = C1216940hfF.LIZ(R.id.w33, getRootView());
        this.c = C1216940hfF.LIZ(R.id.cj, getRootView());
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 92));
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean closeKiwiMode(Function1<? super C1212310hXm, Boolean> function1, Function1<? super C1212310hXm, Boolean> function12) {
        boolean zCloseKiwiMode = super.closeKiwiMode(function1, function12);
        if (zCloseKiwiMode) {
            LIZ().setNestedScrollingEnabled(false);
            ((NestedAppbarLayout) this.b.getValue()).setNestedScrollingEnabled(false);
        }
        return zCloseKiwiMode;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean onBindData(C1212290hXk data, boolean z) {
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ;
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ2;
        Intrinsics.checkNotNullParameter(data, "data");
        boolean zOnBindData = super.onBindData(data, z);
        if (zOnBindData) {
            LIZ().setNestedScrollingEnabled(true);
            ((NestedAppbarLayout) this.b.getValue()).setNestedScrollingEnabled(true);
            CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ3 = KiwiFruitHandlerKt.LIZ(LIZ());
            ALambdaS1012S0100000_26 aLambdaS1012S0100000_26 = new ALambdaS1012S0100000_26(this, 0);
            commodityNestedCoordinatorControllerLIZ3.getClass();
            commodityNestedCoordinatorControllerLIZ3.LIZIZ = aLambdaS1012S0100000_26;
            CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ4 = KiwiFruitHandlerKt.LIZ(getBottomSheet());
            ALambdaS996S0100000_8 aLambdaS996S0100000_8 = new ALambdaS996S0100000_8(this, 9);
            commodityNestedCoordinatorControllerLIZ4.getClass();
            commodityNestedCoordinatorControllerLIZ4.LIZIZ = aLambdaS996S0100000_8;
            if (C0ZIW.LIZ(getContext())) {
                NestedCoordinatorLayout nestedCoordinatorLayoutLIZ = LIZ();
                if (nestedCoordinatorLayoutLIZ != null && (commodityNestedCoordinatorControllerLIZ2 = KiwiFruitHandlerKt.LIZ(nestedCoordinatorLayoutLIZ)) != null) {
                    commodityNestedCoordinatorControllerLIZ2.LJIIIZ = new ALambdaS857S0100000_26(this, 94);
                }
                NestedCoordinatorLayout bottomSheet = getBottomSheet();
                if (bottomSheet != null && (commodityNestedCoordinatorControllerLIZ = KiwiFruitHandlerKt.LIZ(bottomSheet)) != null) {
                    commodityNestedCoordinatorControllerLIZ.LJIIIZ = new ALambdaS857S0100000_26(this, 95);
                }
            }
            getKiwiAppBar().setNeedInterceptScroll(new ALambdaS839S0100000_8(this, NitaOptAB.OPEN_ALL));
            ((NestedAppbarLayout) this.b.getValue()).setNeedInterceptScroll(new ALambdaS839S0100000_8(this, 128));
        }
        return zOnBindData;
    }
}
