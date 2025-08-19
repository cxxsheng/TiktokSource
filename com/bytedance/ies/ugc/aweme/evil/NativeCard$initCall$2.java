package com.bytedance.ies.ugc.aweme.evil;

import X.C1868280ybn;
import com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree;
import com.bytedance.ies.ugc.aweme.script.core.method.NativeScriptMethodContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.NativeCard$initCall$2", f = "NativeCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class NativeCard$initCall$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NativeCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeCard$initCall$2(NativeCard nativeCard, Continuation continuation) {
        super(1, continuation);
        this.this$0 = nativeCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new NativeCard$initCall$2(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868280ybn c1868280ybn = this.this$0.LJIIJJI;
            if (c1868280ybn != null) {
                if (((NativeProtoTree) c1868280ybn).isValid() && this.this$0.LJIILL.isValid() && this.this$0.LJIJ.isValid()) {
                    NativeScriptMethodContext nativeScriptMethodContext = this.this$0.LJIIJ.LIZ().LIZJ;
                    synchronized (nativeScriptMethodContext) {
                        if (nativeScriptMethodContext.LIZ != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        NativeCard nativeCard = this.this$0;
                        C1868280ybn c1868280ybn2 = nativeCard.LJIIJJI;
                        if (c1868280ybn2 != null) {
                            ((NativeProtoTree) c1868280ybn2).initCall(nativeCard.LJIILL, nativeCard.LJIJ, nativeCard.LJIIJ.LIZ().LIZIZ, this.this$0.LJIIJ.LIZ().LIZJ.LIZ, this.this$0.LJIIJ.LJIIL);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree");
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
