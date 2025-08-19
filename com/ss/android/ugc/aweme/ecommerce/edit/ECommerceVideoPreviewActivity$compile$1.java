package com.ss.android.ugc.aweme.ecommerce.edit;

import X.C706610Rgu;
import X.C706640Rgx;
import X.C706710Rh4;
import X.InterfaceC706600Rgt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.edit.ECommerceVideoPreviewActivity$compile$1", f = "ECommerceVideoPreviewActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ECommerceVideoPreviewActivity$compile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ECommerceVideoPreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceVideoPreviewActivity$compile$1(ECommerceVideoPreviewActivity eCommerceVideoPreviewActivity, Continuation<? super ECommerceVideoPreviewActivity$compile$1> continuation) {
        super(2, continuation);
        this.this$0 = eCommerceVideoPreviewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECommerceVideoPreviewActivity$compile$1(this.this$0, continuation);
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
            InterfaceC706600Rgt interfaceC706600Rgt = this.this$0.o;
            C706710Rh4 c706710Rh4 = null;
            if (interfaceC706600Rgt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compileApi");
                interfaceC706600Rgt = null;
            }
            C706710Rh4 c706710Rh42 = this.this$0.q;
            if (c706710Rh42 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewParams");
            } else {
                c706710Rh4 = c706710Rh42;
            }
            this.this$0.getClass();
            C706640Rgx c706640Rgx = new C706640Rgx();
            String path = ECommerceVideoPreviewActivity.v;
            Intrinsics.checkNotNullParameter(path, "path");
            C706610Rgu c706610Rgu = c706640Rgx.LIZ;
            c706610Rgu.getClass();
            c706610Rgu.LJ = path;
            C706610Rgu c706610Rgu2 = c706640Rgx.LIZ;
            c706610Rgu2.LIZIZ = 30;
            c706610Rgu2.LIZJ = 4194304;
            c706610Rgu2.LIZ = 2;
            interfaceC706600Rgt.p00(c706710Rh4, c706610Rgu2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
