package com.ss.android.ugc.aweme.search.common.kiwifruit;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler;
import com.ss.android.ugc.aweme.search.common.kiwifruit.behavior.KiwiFruitBehavior;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler$attachObserver$2", f = "KiwiFruitHandler.kt", i = {}, l = {1132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GridCommodityFruitHandler$attachObserver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GridCommodityFruitHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridCommodityFruitHandler$attachObserver$2(GridCommodityFruitHandler gridCommodityFruitHandler, Continuation<? super GridCommodityFruitHandler$attachObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = gridCommodityFruitHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GridCommodityFruitHandler$attachObserver$2(this.this$0, continuation);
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
            FilterViewModel filterViewModelLJIIIIZZ = this.this$0.LJIIIIZZ();
            if (filterViewModelLJIIIIZZ != null && (stateFlow = filterViewModelLJIIIIZZ.s) != null) {
                final GridCommodityFruitHandler gridCommodityFruitHandler = this.this$0;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0hXU
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        AppBarLayout.LayoutParams layoutParams;
                        boolean z;
                        int i2;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        ViewGroup.LayoutParams layoutParams2 = gridCommodityFruitHandler.LIZLLL().getLayoutParams();
                        if (layoutParams2 instanceof AppBarLayout.LayoutParams) {
                            layoutParams = (AppBarLayout.LayoutParams) layoutParams2;
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams != null) {
                            GridCommodityFruitHandler gridCommodityFruitHandler2 = gridCommodityFruitHandler;
                            View viewLIZLLL = gridCommodityFruitHandler2.LIZLLL();
                            if (!zBooleanValue && gridCommodityFruitHandler2.k.isKiwiFruitMode()) {
                                i2 = 17;
                            } else {
                                i2 = 0;
                            }
                            layoutParams.setScrollFlags(i2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZLLL, layoutParams);
                        }
                        GridCommodityFruitHandler gridCommodityFruitHandler3 = gridCommodityFruitHandler;
                        gridCommodityFruitHandler3.r = zBooleanValue;
                        KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1212170hXY.LIZ(gridCommodityFruitHandler3.LIZ());
                        if (gridCommodityFruitHandler.k.isKiwiFruitMode() && !zBooleanValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        kiwiFruitBehaviorLIZ.f = z;
                        if (zBooleanValue && !gridCommodityFruitHandler.LIZIZ().LIZ()) {
                            gridCommodityFruitHandler.G = Boxing.boxBoolean(false);
                            ViewExtensionsKt.makeGone(gridCommodityFruitHandler.LIZLLL());
                        } else {
                            if (gridCommodityFruitHandler.k.isKiwiFruitMode()) {
                                ViewExtensionsKt.LJIIIIZZ(gridCommodityFruitHandler.LIZLLL());
                            }
                            if (Intrinsics.areEqual(gridCommodityFruitHandler.G, Boxing.boxBoolean(false))) {
                                gridCommodityFruitHandler.LIZIZ().setExpanded(false, false);
                                gridCommodityFruitHandler.G = null;
                            }
                        }
                        if (gridCommodityFruitHandler.k.isKiwiFruitMode()) {
                            gridCommodityFruitHandler.k.closeTipTask();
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
