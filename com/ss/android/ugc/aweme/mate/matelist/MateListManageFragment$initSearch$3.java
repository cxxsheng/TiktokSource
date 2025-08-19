package com.ss.android.ugc.aweme.mate.matelist;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$special$$inlined$mapNotNull$2;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListModule;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchEvent;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment$initSearch$3", f = "MateListManageFragment.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListManageFragment$initSearch$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListManageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListManageFragment$initSearch$3(MateListManageFragment mateListManageFragment, Continuation<? super MateListManageFragment$initSearch$3> continuation) {
        super(2, continuation);
        this.this$0 = mateListManageFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListManageFragment$initSearch$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowDistinctUntilChanged;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MateListModule mateListModule = this.this$0.d;
            if (mateListModule != null && (flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new MateListDataVM$special$$inlined$mapNotNull$2(mateListModule.LIZIZ().h))) != null) {
                final MateListManageFragment mateListManageFragment = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0F8s
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean z;
                        float f;
                        DisplayMetrics displayMetrics;
                        if (obj2 == MateListState.Content) {
                            z = true;
                        } else {
                            z = false;
                        }
                        MateSearchModule mateSearchModule = mateListManageFragment.c;
                        if (mateSearchModule != null) {
                            View view = mateSearchModule.LIZJ;
                            if (view != null) {
                                ViewExtentionKt.LIZIZ(view, z);
                            }
                            if (!z) {
                                MateSearchEvent value = mateSearchModule.LJIIIZ.getValue();
                                if (value != MateSearchEvent.Init && value != MateSearchEvent.Quit) {
                                    MateListUtils.LJFF("quitSearch when switch search invisible");
                                    mateSearchModule.LIZLLL();
                                }
                                f = 0;
                                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                            }
                            f = 56;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        } else if (!z) {
                            f = 0;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        } else {
                            f = 56;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
                        View view2 = (View) mateListManageFragment.f.getValue();
                        if (view2 != null) {
                            ViewExKt.LIZJ(iRoundToInt, view2);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
