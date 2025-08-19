package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1868280ybn;
import X.C1868540ycD;
import android.util.Pair;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.NativeCard;
import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.script.ScriptEngineNew;
import com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree;
import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S0600000_37;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt$handleEvent$1$1$1", f = "BuildViewTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class BuildViewTreeTaskKt$handleEvent$$inlined$forEach$lambda$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ALambdaS16S0600000_37 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildViewTreeTaskKt$handleEvent$$inlined$forEach$lambda$1$1(ALambdaS16S0600000_37 aLambdaS16S0600000_37, Continuation continuation) {
        super(1, continuation);
        this.this$0 = aLambdaS16S0600000_37;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new BuildViewTreeTaskKt$handleEvent$$inlined$forEach$lambda$1$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ALambdaS16S0600000_37 aLambdaS16S0600000_37 = this.this$0;
            Card card = (Card) aLambdaS16S0600000_37.l0;
            EvilStretchNode evilStretchNode = (EvilStretchNode) aLambdaS16S0600000_37.l2;
            C1868540ycD c1868540ycD = (C1868540ycD) aLambdaS16S0600000_37.l4;
            Map.Entry entry = (Map.Entry) aLambdaS16S0600000_37.l3;
            if (card.LJFF.LIZIZ != Lifecycle.State.UNLOADED) {
                NativeCard nativeCard = (NativeCard) card;
                if (nativeCard.LJIJ.isValid()) {
                    JData jData = new JData();
                    jData.putAll(evilStretchNode.getNodeData());
                    if (nativeCard.LJIILL.isValid()) {
                        C1868280ybn c1868280ybn = nativeCard.LJIIJJI;
                        if (c1868280ybn != null) {
                            if (((NativeProtoTree) c1868280ybn).isValid()) {
                                String s = String.valueOf(entry.getValue());
                                C1868280ybn c1868280ybn2 = nativeCard.LJIIJJI;
                                if (c1868280ybn2 != null) {
                                    long protoTreeNativePtr = ((NativeProtoTree) c1868280ybn2).getProtoTreeNativePtr();
                                    long nativePtr = nativeCard.LJIILL.getNativePtr();
                                    long nativePtr2 = jData.getNativePtr();
                                    long nativePtr3 = nativeCard.LJIJ.getNativePtr();
                                    IScriptMethodContext scriptContext = c1868540ycD.LIZ().LIZIZ;
                                    LogMonitor logMonitor = c1868540ycD.LJIIL;
                                    Intrinsics.checkNotNullParameter(s, "s");
                                    Intrinsics.checkNotNullParameter(scriptContext, "scriptContext");
                                    ScriptEngineNew.LIZ.LIZ(s, protoTreeNativePtr, nativePtr, nativePtr2, nativePtr3, c1868540ycD.LIZ().LIZJ, scriptContext, logMonitor);
                                    if (!jData.isValid()) {
                                        c1868540ycD.LJIIL.logExpressionWarn(-10520, "无效的node_data地址", new Pair[0]);
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree");
                                }
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree");
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
