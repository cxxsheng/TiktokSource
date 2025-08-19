package com.ss.android.ugc.aweme.social.camera.text.component;

import X.AbstractC740640Suh;
import X.C0QRY;
import X.InterfaceC533860Kpx;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextEditPageHandlerComponent$tryInterceptClickCancelInput$1", f = "InfiniSocialTextEditPageHandlerComponent.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniSocialTextEditPageHandlerComponent$tryInterceptClickCancelInput$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniSocialTextEditPageHandlerComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSocialTextEditPageHandlerComponent$tryInterceptClickCancelInput$1(InfiniSocialTextEditPageHandlerComponent infiniSocialTextEditPageHandlerComponent, Continuation<? super InfiniSocialTextEditPageHandlerComponent$tryInterceptClickCancelInput$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniSocialTextEditPageHandlerComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSocialTextEditPageHandlerComponent$tryInterceptClickCancelInput$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        View backView;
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
            Log.INSTANCE.d("InfiniSocialTextEditPageHandlerComponent", "tryInterceptCancelInputSticker call");
            InterfaceC730710Seg interfaceC730710SegS0 = this.this$0.s0();
            if (interfaceC730710SegS0 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null) {
                textStickerEditApi.Vz0(new AbstractC740640Suh() { // from class: X.0Suo
                });
            }
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0QRY c0qry = C0QRY.LIZIZ;
        InfiniSocialTextEditPageHandlerComponent infiniSocialTextEditPageHandlerComponent = this.this$0;
        ObjectContainer objectContainer = infiniSocialTextEditPageHandlerComponent.a;
        InterfaceC533860Kpx interfaceC533860Kpx = (InterfaceC533860Kpx) infiniSocialTextEditPageHandlerComponent.c.getValue(infiniSocialTextEditPageHandlerComponent, InfiniSocialTextEditPageHandlerComponent.e[1]);
        if (interfaceC533860Kpx != null) {
            backView = interfaceC533860Kpx.getBackView();
        } else {
            backView = null;
        }
        c0qry.LIZIZ(objectContainer, backView);
        return Unit.INSTANCE;
    }
}
