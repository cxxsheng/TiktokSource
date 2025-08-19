package com.ss.android.ugc.aweme.social.camera.component;

import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.component.PublishQuickStoryComponent$tryShowBubble$1", f = "PublishQuickStoryComponent.kt", i = {}, l = {178, 183}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class PublishQuickStoryComponent$tryShowBubble$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PublishQuickStoryComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishQuickStoryComponent$tryShowBubble$1(PublishQuickStoryComponent publishQuickStoryComponent, Continuation<? super PublishQuickStoryComponent$tryShowBubble$1> continuation) {
        super(2, continuation);
        this.this$0 = publishQuickStoryComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishQuickStoryComponent$tryShowBubble$1(this.this$0, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(191));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(0L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(BuildConfig.VERSION_CODE));
        this.this$0.getClass();
        CreativeMonitorExperiment.LJII("new_story_publish_toast", AFLambdaS371S0000000_16.get$arr$(337));
        this.label = 2;
        if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(191));
        return Unit.INSTANCE;
    }
}
