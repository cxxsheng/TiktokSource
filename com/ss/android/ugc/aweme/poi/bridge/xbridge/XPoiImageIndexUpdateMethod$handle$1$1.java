package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.InterfaceC520310KLy;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiImageIndexUpdateMethod$handle$1$1", f = "XPoiImageIndexUpdateMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XPoiImageIndexUpdateMethod$handle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC520310KLy> $callback;
    public final /* synthetic */ Throwable $error;
    public final /* synthetic */ boolean $succeed;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiImageIndexUpdateMethod$handle$1$1(boolean z, CompletionBlock<InterfaceC520310KLy> completionBlock, Throwable th, Continuation<? super XPoiImageIndexUpdateMethod$handle$1$1> continuation) {
        super(2, continuation);
        this.$succeed = z;
        this.$callback = completionBlock;
        this.$error = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XPoiImageIndexUpdateMethod$handle$1$1(this.$succeed, this.$callback, this.$error, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$succeed) {
                CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC520310KLy.class), null, 2, null);
            } else {
                CompletionBlock<InterfaceC520310KLy> completionBlock = this.$callback;
                Throwable th = this.$error;
                if (th == null || (message = th.getMessage()) == null) {
                    message = "更新失败";
                }
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
