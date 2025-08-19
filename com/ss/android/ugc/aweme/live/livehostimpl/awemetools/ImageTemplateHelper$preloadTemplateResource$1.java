package com.ss.android.ugc.aweme.live.livehostimpl.awemetools;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.livehostimpl.awemetools.ImageTemplateHelper$preloadTemplateResource$1", f = "ImageTemplateHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageTemplateHelper$preloadTemplateResource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $templateId;
    public final /* synthetic */ Ref.ObjectRef<IExternalImageTemplateService> $templateService;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateHelper$preloadTemplateResource$1(Ref.ObjectRef<IExternalImageTemplateService> objectRef, String str, Continuation<? super ImageTemplateHelper$preloadTemplateResource$1> continuation) {
        super(2, continuation);
        this.$templateService = objectRef;
        this.$templateId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageTemplateHelper$preloadTemplateResource$1(this.$templateService, this.$templateId, continuation);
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
            IExternalImageTemplateService iExternalImageTemplateService = this.$templateService.element;
            final String str = this.$templateId;
            IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback = new IExternalImageTemplateService.TemplateTaskCallback() { // from class: X.0Jez
                @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService.TemplateTaskCallback
                public final void onComplete(String str2, boolean z) {
                    if (!z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload template ");
                        sb.append(str);
                        sb.append(" fail, ");
                        sb.append(str2);
                        C1EWF.LIZIZ(6, "ImageTemplateHelper", StringBuilderCache.release(sb));
                    }
                }
            };
            this.label = 1;
            if (iExternalImageTemplateService.preLoadTemplateResources(str, ImSdkSlowDbOpCostLimitSettings.DEFAULT, templateTaskCallback, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
