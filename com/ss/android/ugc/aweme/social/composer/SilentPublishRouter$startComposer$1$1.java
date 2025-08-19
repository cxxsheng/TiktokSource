package com.ss.android.ugc.aweme.social.composer;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.composer.SilentPublishRouter$startComposer$1$1", f = "IComposerRouter.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SilentPublishRouter$startComposer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ BizData $bizData;
    public final /* synthetic */ Callback $callback;
    public final /* synthetic */ EditComposerCompat $editComposerCompat;
    public final /* synthetic */ PublishComposer $publishComposer;
    public final /* synthetic */ IExternalService $this_execute;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SilentPublishRouter$startComposer$1$1(IExternalService iExternalService, Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super SilentPublishRouter$startComposer$1$1> continuation) {
        super(2, continuation);
        this.$this_execute = iExternalService;
        this.$activity = activity;
        this.$editComposerCompat = editComposerCompat;
        this.$publishComposer = publishComposer;
        this.$bizData = bizData;
        this.$callback = callback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SilentPublishRouter$startComposer$1$1(this.$this_execute, this.$activity, this.$editComposerCompat, this.$publishComposer, this.$bizData, this.$callback, continuation);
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
            IComposerService iComposerServiceComposerService = this.$this_execute.composerService();
            Activity activity = this.$activity;
            EditComposerCompat editComposerCompat = this.$editComposerCompat;
            PublishComposer publishComposer = this.$publishComposer;
            BizData bizData = this.$bizData;
            Callback callback = this.$callback;
            this.label = 1;
            if (iComposerServiceComposerService.silentPublish(activity, editComposerCompat, publishComposer, bizData, callback, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
