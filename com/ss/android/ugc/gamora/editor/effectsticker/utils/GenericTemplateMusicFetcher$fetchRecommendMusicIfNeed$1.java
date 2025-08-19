package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher$fetchRecommendMusicIfNeed$1", f = "GenericTemplateMusicFetcher.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class GenericTemplateMusicFetcher$fetchRecommendMusicIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CKGenericTemplateModel $ckModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplateMusicFetcher$fetchRecommendMusicIfNeed$1(CKGenericTemplateModel cKGenericTemplateModel, Continuation<? super GenericTemplateMusicFetcher$fetchRecommendMusicIfNeed$1> continuation) {
        super(2, continuation);
        this.$ckModel = cKGenericTemplateModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenericTemplateMusicFetcher$fetchRecommendMusicIfNeed$1(this.$ckModel, continuation);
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
            GenericTemplateMusicFetcher genericTemplateMusicFetcher = GenericTemplateMusicFetcher.LIZ;
            CKGenericTemplateModel cKGenericTemplateModel = this.$ckModel;
            this.label = 1;
            if (genericTemplateMusicFetcher.LIZJ(cKGenericTemplateModel, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
