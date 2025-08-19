package com.bytedance.kmp.play_feedback.ui.error_select;

import X.AnonymousClass0974;
import X.C370420EXl;
import X.C370450EXo;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.aweme.AwemeStructV2;
import com.bytedance.kmp.play_feedback.model.VideoHistoryResp;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1", f = "ErrorVideoSelectDetailList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<Boolean> $fetchSuccess$delegate;
    public final /* synthetic */ Function1<List<AwemeStructV2>, Unit> $onAwemeListChange;
    public final /* synthetic */ AnonymousClass0974<VideoHistoryResp> $videoHistoryResp$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1(Function1<? super List<AwemeStructV2>, Unit> function1, AnonymousClass0974<Boolean> anonymousClass0974, AnonymousClass0974<VideoHistoryResp> anonymousClass09742, Continuation<? super ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1> continuation) {
        super(2, continuation);
        this.$onAwemeListChange = function1;
        this.$fetchSuccess$delegate = anonymousClass0974;
        this.$videoHistoryResp$delegate = anonymousClass09742;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1(this.$onAwemeListChange, this.$fetchSuccess$delegate, this.$videoHistoryResp$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1$1", f = "ErrorVideoSelectDetailList.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16, 51}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AnonymousClass0974<Boolean> $fetchSuccess$delegate;
        public final /* synthetic */ Function1<List<AwemeStructV2>, Unit> $onAwemeListChange;
        public final /* synthetic */ AnonymousClass0974<VideoHistoryResp> $videoHistoryResp$delegate;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super List<AwemeStructV2>, Unit> function1, AnonymousClass0974<Boolean> anonymousClass0974, AnonymousClass0974<VideoHistoryResp> anonymousClass09742, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onAwemeListChange = function1;
            this.$fetchSuccess$delegate = anonymousClass0974;
            this.$videoHistoryResp$delegate = anonymousClass09742;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onAwemeListChange, this.$fetchSuccess$delegate, this.$videoHistoryResp$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1$1$1", f = "ErrorVideoSelectDetailList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00921 extends SuspendLambda implements Function3<FlowCollector<? super VideoHistoryResp>, Throwable, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public C00921(Continuation<? super C00921> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super VideoHistoryResp> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00921 c00921 = new C00921(continuation);
                c00921.L$0 = th;
                return c00921.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.L$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getVideoHistoryUseCase error: ");
                    sb.append(obj2);
                    C370450EXo.LIZ(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1$1$2", f = "ErrorVideoSelectDetailList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<VideoHistoryResp, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AnonymousClass0974<Boolean> $fetchSuccess$delegate;
            public final /* synthetic */ Function1<List<AwemeStructV2>, Unit> $onAwemeListChange;
            public final /* synthetic */ AnonymousClass0974<VideoHistoryResp> $videoHistoryResp$delegate;
            public /* synthetic */ Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function1<? super List<AwemeStructV2>, Unit> function1, AnonymousClass0974<Boolean> anonymousClass0974, AnonymousClass0974<VideoHistoryResp> anonymousClass09742, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$onAwemeListChange = function1;
                this.$fetchSuccess$delegate = anonymousClass0974;
                this.$videoHistoryResp$delegate = anonymousClass09742;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onAwemeListChange, this.$fetchSuccess$delegate, this.$videoHistoryResp$delegate, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VideoHistoryResp videoHistoryResp, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(videoHistoryResp, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    VideoHistoryResp videoHistoryResp = (VideoHistoryResp) this.L$0;
                    if (videoHistoryResp != null) {
                        Function1<List<AwemeStructV2>, Unit> function1 = this.$onAwemeListChange;
                        AnonymousClass0974<Boolean> anonymousClass0974 = this.$fetchSuccess$delegate;
                        AnonymousClass0974<VideoHistoryResp> anonymousClass09742 = this.$videoHistoryResp$delegate;
                        List<AwemeStructV2> list = videoHistoryResp.LIZ;
                        if (list != null) {
                            function1.invoke(list);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getVideoHistoryUseCase");
                        sb.append(videoHistoryResp);
                        C370450EXo.LIZ(StringBuilderCache.release(sb));
                        anonymousClass0974.setValue(Boolean.TRUE);
                        anonymousClass09742.setValue(videoHistoryResp);
                    }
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
                this.label = 1;
                obj = C370420EXl.LIZ();
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Flow flowM3542catch = FlowKt.m3542catch((Flow) obj, new C00921(null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onAwemeListChange, this.$fetchSuccess$delegate, this.$videoHistoryResp$delegate, null);
            this.label = 2;
            if (FlowKt.collectLatest(flowM3542catch, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(this.$onAwemeListChange, this.$fetchSuccess$delegate, this.$videoHistoryResp$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
