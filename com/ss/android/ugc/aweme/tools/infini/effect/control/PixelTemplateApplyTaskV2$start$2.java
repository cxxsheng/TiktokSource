package com.ss.android.ugc.aweme.tools.infini.effect.control;

import X.C771160U6t;
import X.InterfaceC771180U6v;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$start$2", f = "PixelTemplateApplyTaskV2.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PixelTemplateApplyTaskV2$start$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC771180U6v $callback;
    public final /* synthetic */ GenericTemplate $currentGenericTemplate;
    public final /* synthetic */ C771160U6t $photoConfig;
    public int label;
    public final /* synthetic */ PixelTemplateApplyTaskV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelTemplateApplyTaskV2$start$2(PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2, GenericTemplate genericTemplate, InterfaceC771180U6v interfaceC771180U6v, C771160U6t c771160U6t, Continuation<? super PixelTemplateApplyTaskV2$start$2> continuation) {
        super(2, continuation);
        this.this$0 = pixelTemplateApplyTaskV2;
        this.$currentGenericTemplate = genericTemplate;
        this.$callback = interfaceC771180U6v;
        this.$photoConfig = c771160U6t;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelTemplateApplyTaskV2$start$2(this.this$0, this.$currentGenericTemplate, this.$callback, this.$photoConfig, continuation);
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
            PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2 = this.this$0;
            NLEModel nLEModelLJIIIZ = pixelTemplateApplyTaskV2.LIZLLL.LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            GenericTemplate genericTemplate = this.$currentGenericTemplate;
            this.label = 1;
            obj = pixelTemplateApplyTaskV2.LIZIZ(nLEModelLJIIIZ, genericTemplate, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this.this$0, this.$currentGenericTemplate, this.$callback, 49));
            return Unit.INSTANCE;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this.this$0, this.$currentGenericTemplate, this.$photoConfig, 50));
        return Unit.INSTANCE;
    }
}
