package com.ss.android.ugc.aweme.ecommerce.im.edit;

import X.C2268221DjV;
import X.C431230Goo;
import X.C431240Gop;
import X.C431270Gos;
import X.C706720Rh5;
import X.InterfaceC431250Goq;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity$compile$3", f = "ECommerceIMVideoPreviewActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ECommerceIMVideoPreviewActivity$compile$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ECommerceIMVideoPreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceIMVideoPreviewActivity$compile$3(ECommerceIMVideoPreviewActivity eCommerceIMVideoPreviewActivity, Continuation<? super ECommerceIMVideoPreviewActivity$compile$3> continuation) {
        super(2, continuation);
        this.this$0 = eCommerceIMVideoPreviewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECommerceIMVideoPreviewActivity$compile$3(this.this$0, continuation);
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
            InterfaceC431250Goq interfaceC431250Goq = this.this$0.o;
            C706720Rh5 c706720Rh5 = null;
            if (interfaceC431250Goq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compileApi");
                interfaceC431250Goq = null;
            }
            C706720Rh5 c706720Rh52 = this.this$0.q;
            if (c706720Rh52 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewParams");
            } else {
                c706720Rh5 = c706720Rh52;
            }
            this.this$0.getClass();
            String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("ecommerce-im-video");
            FileUtils.ensureDirExists(new File(strLJ));
            C431230Goo c431230Goo = new C431230Goo();
            String absolutePath = new File(strLJ, C431270Gos.LIZ("record.mp4")).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C431240Gop c431240Gop = c431230Goo.LIZ;
            c431240Gop.getClass();
            c431240Gop.LJ = absolutePath;
            C431240Gop c431240Gop2 = c431230Goo.LIZ;
            c431240Gop2.LIZIZ = 30;
            c431240Gop2.LIZJ = 4194304;
            c431240Gop2.LIZ = 2;
            interfaceC431250Goq.qu(c706720Rh5, c431240Gop2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
