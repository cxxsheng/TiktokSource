package com.bytedance.kmp.play_feedback.viewmodel;

import X.C370420EXl;
import X.C370430EXm;
import X.C370450EXo;
import X.C372490EcG;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.play_feedback.model.FeedbackResp;
import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3", f = "PlayerFeedbackViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13, 60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PlayerFeedbackViewModel$sendFeedback$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $detailIssueName;
    public final /* synthetic */ String $errorVideoRange;
    public final /* synthetic */ String $issueGroupName;
    public final /* synthetic */ String $qrId;
    public final /* synthetic */ List<UploadImageResponse> $screenShotList;
    public int label;
    public final /* synthetic */ C372490EcG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerFeedbackViewModel$sendFeedback$3(String str, String str2, String str3, String str4, List<UploadImageResponse> list, C372490EcG c372490EcG, Continuation<? super PlayerFeedbackViewModel$sendFeedback$3> continuation) {
        super(2, continuation);
        this.$issueGroupName = str;
        this.$detailIssueName = str2;
        this.$qrId = str3;
        this.$errorVideoRange = str4;
        this.$screenShotList = list;
        this.this$0 = c372490EcG;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerFeedbackViewModel$sendFeedback$3(this.$issueGroupName, this.$detailIssueName, this.$qrId, this.$errorVideoRange, this.$screenShotList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3$1", f = "PlayerFeedbackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super FeedbackResp>, Throwable, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C372490EcG this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C372490EcG c372490EcG, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = c372490EcG;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FeedbackResp> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C370430EXm value;
            Boolean boolBoxBoolean;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayerFeedbackViewModel ");
                sb.append(obj2);
                sb.append(' ');
                C370450EXo.LIZ(StringBuilderCache.release(sb));
                MutableStateFlow<C370430EXm> mutableStateFlow = this.this$0.LIZ;
                do {
                    value = mutableStateFlow.getValue();
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    value.getClass();
                } while (!mutableStateFlow.compareAndSet(value, new C370430EXm(false, boolBoxBoolean)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3$2", f = "PlayerFeedbackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FeedbackResp, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C372490EcG this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C372490EcG c372490EcG, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c372490EcG;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FeedbackResp feedbackResp, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(feedbackResp, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            C370430EXm value;
            Boolean boolBoxBoolean;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FeedbackResp feedbackResp = (FeedbackResp) this.L$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayerFeedbackViewModel ");
                String str = null;
                if (feedbackResp != null) {
                    numBoxInt = Boxing.boxInt(feedbackResp.LIZ);
                } else {
                    numBoxInt = null;
                }
                sb.append(numBoxInt);
                sb.append(" message:");
                if (feedbackResp != null) {
                    str = feedbackResp.LIZIZ;
                }
                sb.append(str);
                C370450EXo.LIZ(StringBuilderCache.release(sb));
                MutableStateFlow<C370430EXm> mutableStateFlow = this.this$0.LIZ;
                do {
                    value = mutableStateFlow.getValue();
                    boolBoxBoolean = Boxing.boxBoolean(true);
                    value.getClass();
                } while (!mutableStateFlow.compareAndSet(value, new C370430EXm(false, boolBoxBoolean)));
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.$issueGroupName;
            String str2 = this.$detailIssueName;
            String str3 = this.$qrId;
            String str4 = this.$errorVideoRange;
            List<UploadImageResponse> list = this.$screenShotList;
            this.label = 1;
            obj = C370420EXl.LIZIZ(str, str2, str3, str4, list);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Flow flowM3542catch = FlowKt.m3542catch((Flow) obj, new AnonymousClass1(this.this$0, null));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
        this.label = 2;
        if (FlowKt.collectLatest(flowM3542catch, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
