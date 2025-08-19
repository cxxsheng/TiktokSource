package com.ss.android.ugc.aweme.mate.matelist;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchEvent;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment$initSearch$2", f = "MateListManageFragment.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListManageFragment$initSearch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListManageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListManageFragment$initSearch$2(MateListManageFragment mateListManageFragment, Continuation<? super MateListManageFragment$initSearch$2> continuation) {
        super(2, continuation);
        this.this$0 = mateListManageFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListManageFragment$initSearch$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<MateSearchEvent> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final MateListManageFragment mateListManageFragment = this.this$0;
            MateSearchModule mateSearchModule = mateListManageFragment.c;
            if (mateSearchModule != null && (mutableStateFlow = mateSearchModule.LJIIIZ) != null) {
                FlowCollector<? super MateSearchEvent> flowCollector = new FlowCollector() { // from class: X.0Eaw
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        View view;
                        MateSearchEvent mateSearchEvent = (MateSearchEvent) obj2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive SearchEvent ");
                        sb.append(mateSearchEvent);
                        MateListUtils.LJFF(StringBuilderCache.release(sb));
                        MateListManageFragment mateListManageFragment2 = mateListManageFragment;
                        mateListManageFragment2.getClass();
                        int i2 = C371650Eau.LIZ[mateSearchEvent.ordinal()];
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4 && (view = (View) mateListManageFragment2.f.getValue()) != null) {
                                    IMExtKt.LJJ(view);
                                }
                            } else {
                                View view2 = (View) mateListManageFragment2.f.getValue();
                                if (view2 != null) {
                                    IMExtKt.LJJ(view2);
                                }
                            }
                        } else {
                            View view3 = (View) mateListManageFragment2.f.getValue();
                            if (view3 != null) {
                                IMExtKt.LJI(view3);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
