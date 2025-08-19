package com.ss.android.ugc.aweme.closefriends.impls;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S1101000_12;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.impls.MomentPublishServiceImpl$publishWithEditComposer$3", f = "MomentPublishServiceImpl.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MomentPublishServiceImpl$publishWithEditComposer$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ BizDataCompat $bizData;
    public final /* synthetic */ Ref.ObjectRef<EditComposerCompat> $editComposer;
    public final /* synthetic */ int $original;
    public final /* synthetic */ String $plusIconType;
    public final /* synthetic */ PublishComposer $publishComposer;
    public final /* synthetic */ PublishModel $publishModel;
    public final /* synthetic */ IExternalService $service;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPublishServiceImpl$publishWithEditComposer$3(IExternalService iExternalService, Activity activity, Ref.ObjectRef<EditComposerCompat> objectRef, PublishComposer publishComposer, BizDataCompat bizDataCompat, int i, String str, PublishModel publishModel, Continuation<? super MomentPublishServiceImpl$publishWithEditComposer$3> continuation) {
        super(2, continuation);
        this.$service = iExternalService;
        this.$activity = activity;
        this.$editComposer = objectRef;
        this.$publishComposer = publishComposer;
        this.$bizData = bizDataCompat;
        this.$original = i;
        this.$plusIconType = str;
        this.$publishModel = publishModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentPublishServiceImpl$publishWithEditComposer$3(this.$service, this.$activity, this.$editComposer, this.$publishComposer, this.$bizData, this.$original, this.$plusIconType, this.$publishModel, continuation);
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
            IComposerService iComposerServiceComposerService = this.$service.composerService();
            Activity activity = this.$activity;
            EditComposerCompat editComposerCompat = this.$editComposer.element;
            PublishComposer publishComposer = this.$publishComposer;
            BizDataCompat bizDataCompat = this.$bizData;
            Callback callback = CreationDslKt.callback(new ALambdaS16S1101000_12(this.$original, this.$plusIconType, this.$publishModel, 5));
            this.label = 1;
            if (iComposerServiceComposerService.silentPublish(activity, editComposerCompat, publishComposer, bizDataCompat, callback, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
