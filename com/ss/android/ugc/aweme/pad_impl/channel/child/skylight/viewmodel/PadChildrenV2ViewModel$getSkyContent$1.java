package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel;

import X.C0G9H;
import com.ss.android.ugc.aweme.feed.model.Extra;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel$getSkyContent$1", f = "PadChildrenV2ViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadChildrenV2ViewModel$getSkyContent$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $userAge;
    public final /* synthetic */ Integer $userGender;
    public int label;
    public final /* synthetic */ PadChildrenV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChildrenV2ViewModel$getSkyContent$1(PadChildrenV2ViewModel padChildrenV2ViewModel, Integer num, Integer num2, Continuation<? super PadChildrenV2ViewModel$getSkyContent$1> continuation) {
        super(1, continuation);
        this.this$0 = padChildrenV2ViewModel;
        this.$userAge = num;
        this.$userGender = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PadChildrenV2ViewModel$getSkyContent$1(this.this$0, this.$userAge, this.$userGender, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$userAge, this.$userGender, null);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel$getSkyContent$1$1", f = "PadChildrenV2ViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel$getSkyContent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Integer $userAge;
        public final /* synthetic */ Integer $userGender;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ PadChildrenV2ViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PadChildrenV2ViewModel padChildrenV2ViewModel, Integer num, Integer num2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = padChildrenV2ViewModel;
            this.$userAge = num;
            this.$userGender = num2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$userAge, this.$userGender, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String strLIZIZ = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new PadChildrenV2ViewModel$getSkyContent$1$1$response$1(this.this$0, this.$userAge, this.$userGender, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0G9H c0g9h = (C0G9H) obj;
            PadChildrenV2ViewModel padChildrenV2ViewModel = this.this$0;
            Extra extraLIZ = c0g9h.LIZ();
            if (extraLIZ != null) {
                strLIZIZ = extraLIZ.LIZIZ();
            }
            padChildrenV2ViewModel.bl1(strLIZIZ, c0g9h.LIZJ(), c0g9h.LIZLLL(), true, new ALambdaS534S0200000_9(padChildrenV2ViewModel, c0g9h, 18));
            return Unit.INSTANCE;
        }
    }
}
