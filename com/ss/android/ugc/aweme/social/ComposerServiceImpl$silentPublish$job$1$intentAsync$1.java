package com.ss.android.ugc.aweme.social;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishJob;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$silentPublish$job$1$intentAsync$1", f = "ComposerServiceImpl.kt", i = {}, l = {932}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$silentPublish$job$1$intentAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SilentPublishJob.ActionHandler $actionHandler;
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ Ref.ObjectRef<Intent> $intent;
    public final /* synthetic */ SilentPublishCallback $spCallback;
    public Object L$0;
    public int label;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$silentPublish$job$1$intentAsync$1(Ref.ObjectRef<Intent> objectRef, ComposerServiceImpl composerServiceImpl, Activity activity, Creation creation, SilentPublishCallback silentPublishCallback, SilentPublishJob.ActionHandler actionHandler, Continuation<? super ComposerServiceImpl$silentPublish$job$1$intentAsync$1> continuation) {
        super(2, continuation);
        this.$intent = objectRef;
        this.this$0 = composerServiceImpl;
        this.$activity = activity;
        this.$creation = creation;
        this.$spCallback = silentPublishCallback;
        this.$actionHandler = actionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$silentPublish$job$1$intentAsync$1(this.$intent, this.this$0, this.$activity, this.$creation, this.$spCallback, this.$actionHandler, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<Intent> objectRef;
        T intent;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                intent = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$intent;
            ComposerServiceImpl composerServiceImpl = this.this$0;
            Activity activity = this.$activity;
            Creation creation = this.$creation;
            this.L$0 = objectRef;
            this.label = 1;
            ComposerServiceImpl composerServiceImpl2 = ComposerServiceImpl.LJI;
            Object objLJIILIIL = composerServiceImpl.LJIILIIL(activity, creation, false, false, this);
            intent = objLJIILIIL;
            if (objLJIILIIL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (intent == 0) {
            intent = new Intent();
        }
        objectRef.element = intent;
        SilentPublishCallback silentPublishCallback = this.$spCallback;
        if (silentPublishCallback != null) {
            silentPublishCallback.onIntentAction(this.$intent.element);
        }
        this.$actionHandler.setIntent(this.$intent.element);
        return Unit.INSTANCE;
    }
}
