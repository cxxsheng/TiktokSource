package com.ss.android.ugc.aweme.im.share.sharelist.data;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager$removeExternalDataSource$1", f = "ExternalDataSourceManager.kt", i = {0}, l = {70}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
/* loaded from: classes54.dex */
public final class ExternalDataSourceManager$removeExternalDataSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $sourceList;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalDataSourceManager$removeExternalDataSource$1(List<String> list, Continuation<? super ExternalDataSourceManager$removeExternalDataSource$1> continuation) {
        super(2, continuation);
        this.$sourceList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExternalDataSourceManager$removeExternalDataSource$1(this.$sourceList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003f -> B:6:0x0014). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L42
            if (r0 != r4) goto L4f
            java.lang.Object r2 = r6.L$1
            java.lang.Object r3 = r6.L$0
            java.util.Iterator r3 = (java.util.Iterator) r3
            kotlin.ResultKt.throwOnFailure(r7)
        L14:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0FEu> r0 = com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager.LIZIZ
            r0.remove(r2)
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "removeExternalDataSource: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.L$0 = r3
            r6.L$1 = r2
            r6.label = r4
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r6)
            if (r0 != r5) goto L14
            return r5
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.List<java.lang.String> r0 = r6.$sourceList
            java.util.Iterator r3 = r0.iterator()
            goto L19
        L4c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager$removeExternalDataSource$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
