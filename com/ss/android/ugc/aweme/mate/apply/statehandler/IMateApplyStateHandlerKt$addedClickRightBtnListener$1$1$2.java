package com.ss.android.ugc.aweme.mate.apply.statehandler;

import X.C378970Emi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.mate.apply.api.MateApplyHeyUtil;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2", f = "IMateApplyStateHandler.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C378970Emi $item;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2(C378970Emi c378970Emi, Continuation<? super IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2> continuation) {
        super(2, continuation);
        this.$item = c378970Emi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2(this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2$1", f = "IMateApplyStateHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super BaseResponse>, Throwable, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addedClickRightBtnListener report failed: ");
                sb.append(th.getMessage());
                RelationLog.LIZ("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                Lazy lazy = IMateApplyStateHandlerKt.LIZ;
                RelationLog.i("IMateApplyStateHandler", "request failed..");
                EnsureManager.ensureNotReachHere(th);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addedClickRightBtnListener reporting hey for applyId: ");
            sb.append(this.$item.LJFF());
            RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
            Flow flowM3542catch = FlowKt.m3542catch(MateApplyHeyUtil.LIZ(this.$item.LJFF()), new AnonymousClass1(null));
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EZ8
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    RelationLog.i("Social_Friends_IMateApplyStateHandler", "addedClickRightBtnListener report success");
                    Lazy lazy = IMateApplyStateHandlerKt.LIZ;
                    RelationLog.i("IMateApplyStateHandler", "request success");
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
