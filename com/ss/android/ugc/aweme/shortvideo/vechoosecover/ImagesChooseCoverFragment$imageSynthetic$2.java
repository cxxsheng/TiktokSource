package com.ss.android.ugc.aweme.shortvideo.vechoosecover;

import X.C0SDQ;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment$imageSynthetic$2", f = "ImagesChooseCoverFragment.kt", i = {0, 0}, l = {1052}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class ImagesChooseCoverFragment$imageSynthetic$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0SDQ>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ InfiniPackData $pack;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ ImagesChooseCoverFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesChooseCoverFragment$imageSynthetic$2(ImagesChooseCoverFragment imagesChooseCoverFragment, InfiniPackData infiniPackData, String str, Continuation<? super ImagesChooseCoverFragment$imageSynthetic$2> continuation) {
        super(2, continuation);
        this.this$0 = imagesChooseCoverFragment;
        this.$pack = infiniPackData;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImagesChooseCoverFragment$imageSynthetic$2 imagesChooseCoverFragment$imageSynthetic$2 = new ImagesChooseCoverFragment$imageSynthetic$2(this.this$0, this.$pack, this.$creationId, continuation);
        imagesChooseCoverFragment$imageSynthetic$2.L$0 = obj;
        return imagesChooseCoverFragment$imageSynthetic$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0SDQ> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[Catch: all -> 0x0104, TryCatch #1 {all -> 0x0104, blocks: (B:11:0x0042, B:20:0x0074, B:23:0x007b, B:25:0x0080, B:26:0x0083, B:19:0x0062), top: B:39:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment$imageSynthetic$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
