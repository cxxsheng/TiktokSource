package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0GUX;
import X.C2317371Fga;
import X.C746380T9l;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1", f = "ExternalServicePublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $it;
    public final /* synthetic */ Runnable $onFinish$inlined;
    public int label;
    public final /* synthetic */ C746380T9l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, C746380T9l c746380T9l, Runnable runnable) {
        super(2, continuation);
        this.$it = obj;
        this.this$0 = c746380T9l;
        this.$onFinish$inlined = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.this$0, this.$onFinish$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ICreativeMvTemplateService.IMvThemeUtil iMvThemeUtilLIZJ = C2317371Fga.LJJIII.LJLJL().LIZJ();
            AwemeDraft awemeDraft = this.this$0.LIZLLL;
            AwemeDraft awemeDraft2 = null;
            if (awemeDraft == null) {
                Intrinsics.throwUninitializedPropertyAccessException("draft");
                awemeDraft = null;
            }
            iMvThemeUtilLIZJ.LJ(awemeDraft);
            ICreativeMvTemplateService.IMvThemeUtil iMvThemeUtilLIZJ2 = C2317371Fga.LJJIII.LJLJL().LIZJ();
            AwemeDraft awemeDraft3 = this.this$0.LIZLLL;
            if (awemeDraft3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("draft");
                awemeDraft3 = null;
            }
            iMvThemeUtilLIZJ2.LIZ(this.this$0.LIZ, awemeDraft3);
            C746380T9l c746380T9l = this.this$0;
            FragmentActivity fragmentActivity = c746380T9l.LIZ;
            SavePhotoStickerManager savePhotoStickerManager = new SavePhotoStickerManager(fragmentActivity, new C0GUX(fragmentActivity, c746380T9l.LIZIZ));
            AwemeDraft awemeDraft4 = this.this$0.LIZLLL;
            if (awemeDraft4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("draft");
            } else {
                awemeDraft2 = awemeDraft4;
            }
            savePhotoStickerManager.LIZ(awemeDraft2);
            this.$onFinish$inlined.run();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
