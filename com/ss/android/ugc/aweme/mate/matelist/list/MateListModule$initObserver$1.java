package com.ss.android.ugc.aweme.mate.matelist.list;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListContainerState;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListModule;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListModule$initObserver$1", f = "MateListModule.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListModule$initObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListModule$initObserver$1(MateListModule mateListModule, Continuation<? super MateListModule$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListModule$initObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new MateListDataVM$special$$inlined$mapNotNull$2(this.this$0.LIZIZ().h));
            final MateListModule mateListModule = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Etq
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    MateListState mateListState = (MateListState) obj2;
                    MateListModule mateListModule2 = mateListModule;
                    mateListModule2.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateWithPageState ");
                    sb.append(mateListState);
                    MateListUtils.LJFF(StringBuilderCache.release(sb));
                    int i2 = C383020EtF.LIZ[mateListState.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    mateListModule2.LIZJ().LJFF(new C19334810dr(false, 0, false, 0));
                                    mateListModule2.f11182t = false;
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("updateWithPageState.Empty: isRecUserNotLoaded=");
                                sb2.append(mateListModule2.f11182t);
                                RelationLog.i("MateListModule", StringBuilderCache.release(sb2));
                                if (mateListModule2.f11182t) {
                                    mateListModule2.LIZJ().LJFF(new C19334810dr(true, 0, false, 0));
                                    mateListModule2.f11182t = false;
                                } else {
                                    mateListModule2.LJ(mateListModule2.LIZJ().LIZ());
                                }
                            }
                        } else {
                            mateListModule2.LJFF(MateListContainerState.LOADING);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateWithPageState.Content: isRecUserNotLoaded=");
                        sb3.append(mateListModule2.f11182t);
                        RelationLog.i("MateListModule", StringBuilderCache.release(sb3));
                        if (mateListModule2.f11182t) {
                            int size = mateListModule2.LIZIZ().GL0().size();
                            mateListModule2.LIZJ().LJFF(new C19334810dr(true, size, false, size));
                            mateListModule2.f11182t = false;
                        } else {
                            mateListModule2.LIZ();
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
