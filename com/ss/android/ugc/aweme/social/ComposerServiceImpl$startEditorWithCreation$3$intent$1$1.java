package com.ss.android.ugc.aweme.social;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.ugc.aweme.creation.BizData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startEditorWithCreation$3$intent$1$1", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$startEditorWithCreation$3$intent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Creation $creation;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startEditorWithCreation$3$intent$1$1(Creation creation, Continuation<? super ComposerServiceImpl$startEditorWithCreation$3$intent$1$1> continuation) {
        super(2, continuation);
        this.$creation = creation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$startEditorWithCreation$3$intent$1$1(this.$creation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EditCallback editCallback;
        EditCallback editCallback2;
        BizDataCompat bizDataCompat;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String callbackBusinessId = null;
            ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
            BizData bizData = this.$creation.getBizData();
            if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                callbackBusinessId = bizDataCompat.getCallbackBusinessId();
            }
            Callback callback = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
            if (callback != null && (editCallback2 = callback.getEditCallback()) != null) {
                editCallback2.onNavEditAction(false);
            }
            Callback callback2 = this.$creation.getCallback();
            if (callback2 != null && (editCallback = callback2.getEditCallback()) != null) {
                editCallback.onNavEditAction(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
