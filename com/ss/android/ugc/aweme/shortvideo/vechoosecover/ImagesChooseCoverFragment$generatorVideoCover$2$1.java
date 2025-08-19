package com.ss.android.ugc.aweme.shortvideo.vechoosecover;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment$generatorVideoCover$2$1", f = "ImagesChooseCoverFragment.kt", i = {0, 0, 0, 0, 0}, l = {397}, m = "invokeSuspend", n = {"$this$launch", "creationId", "destination$iv$iv", "index$iv$iv", "idx"}, s = {"L$0", "L$1", "L$4", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class ImagesChooseCoverFragment$generatorVideoCover$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ ImagesChooseCoverFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesChooseCoverFragment$generatorVideoCover$2$1(ImagesChooseCoverFragment imagesChooseCoverFragment, CreationData creationData, Continuation<? super ImagesChooseCoverFragment$generatorVideoCover$2$1> continuation) {
        super(2, continuation);
        this.this$0 = imagesChooseCoverFragment;
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImagesChooseCoverFragment$generatorVideoCover$2$1 imagesChooseCoverFragment$generatorVideoCover$2$1 = new ImagesChooseCoverFragment$generatorVideoCover$2$1(this.this$0, this.$creationData, continuation);
        imagesChooseCoverFragment$generatorVideoCover$2$1.L$0 = obj;
        return imagesChooseCoverFragment$generatorVideoCover$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c8 -> B:19:0x007f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01d3 -> B:6:0x003a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment$generatorVideoCover$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
