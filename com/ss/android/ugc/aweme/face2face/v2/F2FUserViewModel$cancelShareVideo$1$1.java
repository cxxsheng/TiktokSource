package com.ss.android.ugc.aweme.face2face.v2;

import X.C2331608y7;
import com.ss.android.ugc.aweme.face2face.v2.api.InstantShareRepo;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareResponse;
import com.ss.ttm.player.MediaPlayer;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$cancelShareVideo$1$1", f = "F2FUserViewModel.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FUserViewModel$cancelShareVideo$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $it;
    public final /* synthetic */ String $uid;
    public int label;
    public final /* synthetic */ F2FUserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FUserViewModel$cancelShareVideo$1$1(String str, F2FUserViewModel f2FUserViewModel, String str2, Continuation<? super F2FUserViewModel$cancelShareVideo$1$1> continuation) {
        super(2, continuation);
        this.$it = str;
        this.this$0 = f2FUserViewModel;
        this.$uid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FUserViewModel$cancelShareVideo$1$1(this.$it, this.this$0, this.$uid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$cancelShareVideo$1$1$1", f = "F2FUserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$cancelShareVideo$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super InstantShareResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $uid;
        public int label;
        public final /* synthetic */ F2FUserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(F2FUserViewModel f2FUserViewModel, String str, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = f2FUserViewModel;
            this.$uid = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super InstantShareResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass1(this.this$0, this.$uid, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.f9727t.remove(this.$uid);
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
            InstantShareRepo instantShareRepo = InstantShareRepo.LIZ;
            C2331608y7 c2331608y7 = new C2331608y7(this.$it);
            instantShareRepo.getClass();
            Flow flowM3542catch = FlowKt.m3542catch(InstantShareRepo.LIZJ(c2331608y7), new AnonymousClass1(this.this$0, this.$uid, null));
            final F2FUserViewModel f2FUserViewModel = this.this$0;
            final String str = this.$uid;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08y6
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    f2FUserViewModel.f9727t.remove(str);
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
