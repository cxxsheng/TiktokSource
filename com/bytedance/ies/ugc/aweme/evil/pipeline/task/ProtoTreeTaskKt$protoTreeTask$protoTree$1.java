package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1868280ybn;
import X.C1868540ycD;
import X.C1869100yd7;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.ProtoTreeTaskKt$protoTreeTask$protoTree$1", f = "ProtoTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class ProtoTreeTaskKt$protoTreeTask$protoTree$1 extends SuspendLambda implements Function1<Continuation<? super C1868280ybn>, Object> {
    public final /* synthetic */ C1868540ycD $loadContext;
    public final /* synthetic */ PreCreateNodeView $preCreateNodeView;
    public final /* synthetic */ C1869100yd7 $template;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoTreeTaskKt$protoTreeTask$protoTree$1(C1868540ycD c1868540ycD, C1869100yd7 c1869100yd7, PreCreateNodeView preCreateNodeView, Continuation continuation) {
        super(1, continuation);
        this.$loadContext = c1868540ycD;
        this.$template = c1869100yd7;
        this.$preCreateNodeView = preCreateNodeView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new ProtoTreeTaskKt$protoTreeTask$protoTree$1(this.$loadContext, this.$template, this.$preCreateNodeView, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C1868280ybn> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868540ycD loadContext = this.$loadContext;
            C1869100yd7 template = this.$template;
            PreCreateNodeView preCreateNodeView = this.$preCreateNodeView;
            NativeStreeTask nativeStreeTask = NativeStreeTask.LIZ;
            nativeStreeTask.getClass();
            Intrinsics.checkNotNullParameter(loadContext, "loadContext");
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(preCreateNodeView, "preCreateNodeView");
            loadContext.LJIIL.logLoadDebug(AFLambdaS335S0000000_37.get$arr$(138));
            byte[] bArr = template.LIZIZ;
            if (bArr != null) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                byteBufferAllocateDirect.put(bArr);
                long jNative_load_prototree = nativeStreeTask.native_load_prototree(loadContext.LJFF, loadContext.LJIIL, template.LIZ, byteBufferAllocateDirect, preCreateNodeView, false);
                byteBufferAllocateDirect.flip();
                byteBufferAllocateDirect.clear();
                if (jNative_load_prototree > 0) {
                    NativeProtoTree nativeProtoTree = new NativeProtoTree(template, jNative_load_prototree);
                    EvilEngine evilEngine = loadContext.LJFF;
                    evilEngine.getClass();
                    CacheController cacheController = evilEngine.LIZ;
                    cacheController.getClass();
                    String uniqueID = nativeProtoTree.getUniqueID();
                    if (((LinkedHashMap) cacheController.LIZLLL).get(uniqueID) == null) {
                        cacheController.LIZLLL.put(uniqueID, nativeProtoTree);
                    }
                    return nativeProtoTree;
                }
                return null;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
