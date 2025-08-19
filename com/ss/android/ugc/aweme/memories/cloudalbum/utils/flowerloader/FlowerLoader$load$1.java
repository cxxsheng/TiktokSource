package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader$load$1", f = "FlowerLoader.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FlowerLoader$load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flower $flower;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowerLoader$load$1(Flower flower, Continuation<? super FlowerLoader$load$1> continuation) {
        super(2, continuation);
        this.$flower = flower;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlowerLoader$load$1(this.$flower, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0072 -> B:6:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L4c
            if (r0 != r3) goto L75
            java.lang.Object r1 = r5.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower r2 = (com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower) r2
            kotlin.ResultKt.throwOnFailure(r6)
        L16:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r0 = r6.booleanValue()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader r0 = com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader.LIZ
            r0.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " handle key "
            r1.append(r0)
            java.lang.String r0 = r2.getUrl()
            if (r0 == 0) goto L49
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L49
            java.lang.String r0 = r2.getUrl()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.Md5Utils.hexDigest(r0)
        L40:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L49:
            java.lang.String r0 = ""
            goto L40
        L4c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader r0 = com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader.LIZ
            r0.getClass()
            java.util.List<? extends X.0KOE> r0 = com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader.LIZJ
            com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower r2 = r5.$flower
            java.util.Iterator r1 = r0.iterator()
        L5c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r1.next()
            X.0KOE r0 = (X.C0KOE) r0
            r5.L$0 = r2
            r5.L$1 = r1
            r5.label = r3
            java.lang.Object r6 = r0.LIZ(r2, r5)
            if (r6 != r4) goto L16
            return r4
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader$load$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
