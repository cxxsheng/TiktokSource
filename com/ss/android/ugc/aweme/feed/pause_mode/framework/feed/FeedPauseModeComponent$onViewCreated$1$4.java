package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeComponent$onViewCreated$1$4", f = "FeedPauseModeComponent.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FeedPauseModeComponent$onViewCreated$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedPauseModeComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPauseModeComponent$onViewCreated$1$4(FeedPauseModeComponent feedPauseModeComponent, Continuation<? super FeedPauseModeComponent$onViewCreated$1$4> continuation) {
        super(2, continuation);
        this.this$0 = feedPauseModeComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPauseModeComponent$onViewCreated$1$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<PreviewState> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.this$0.k.getValue();
            if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                final FeedPauseModeComponent feedPauseModeComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.0mQs
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Aweme aweme;
                        if (!Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
                            if (Intrinsics.areEqual(obj2, PreviewState.NORMAL.INSTANCE)) {
                                IFeedViewHolder currentViewHolderP = feedPauseModeComponent.a.getCurrentViewHolderP();
                                if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null) {
                                    if (feedPauseModeComponent.LJJZ(aweme) && feedPauseModeComponent.a.feedPlayerContext().LJIJI(aweme)) {
                                        feedPauseModeComponent.LJL().LIZIZ();
                                    }
                                } else {
                                    return Unit.INSTANCE;
                                }
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("enter previewState, state = ");
                            sb.append(obj2);
                            C901903Xq.LIZ(StringBuilderCache.release(sb));
                            feedPauseModeComponent.LJL().LIZ();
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
