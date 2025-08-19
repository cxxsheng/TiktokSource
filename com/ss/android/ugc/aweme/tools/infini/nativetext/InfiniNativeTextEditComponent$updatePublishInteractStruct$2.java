package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.C736460Snx;
import X.C736560So7;
import X.C736570So8;
import X.InterfaceC732660Shp;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewWindowSizeManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS29S0102000_17;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent$updatePublishInteractStruct$2", f = "NativeTextEditComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniNativeTextEditComponent$updatePublishInteractStruct$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniNativeTextEditComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniNativeTextEditComponent$updatePublishInteractStruct$2(InfiniNativeTextEditComponent infiniNativeTextEditComponent, Continuation<? super InfiniNativeTextEditComponent$updatePublishInteractStruct$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniNativeTextEditComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniNativeTextEditComponent$updatePublishInteractStruct$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736460Snx c736460Snx;
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager2;
        C736570So8 c736570So82;
        C736460Snx c736460Snx2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C736560So7 fullScreenHelper = this.this$0.x0().FW0().getFullScreenHelper();
            if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZLLL) != null && (c736460Snx = (C736460Snx) c736570So8.getValue()) != null) {
                int i = c736460Snx.LIZLLL;
                C736560So7 fullScreenHelper2 = this.this$0.x0().FW0().getFullScreenHelper();
                if (fullScreenHelper2 != null && (infiniPreviewWindowSizeManager2 = fullScreenHelper2.LIZJ) != null && (c736570So82 = infiniPreviewWindowSizeManager2.LIZLLL) != null && (c736460Snx2 = (C736460Snx) c736570So82.getValue()) != null) {
                    this.this$0.t0().hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS29S0102000_17(this.this$0, c736460Snx2.LIZJ, i, 3));
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
