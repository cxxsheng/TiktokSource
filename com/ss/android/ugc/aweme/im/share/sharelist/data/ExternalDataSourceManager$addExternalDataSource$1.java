package com.ss.android.ugc.aweme.im.share.sharelist.data;

import X.AbstractC391050FEu;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager$addExternalDataSource$1", f = "ExternalDataSourceManager.kt", i = {0}, l = {MotionEventCompat.AXIS_TILT, GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
/* loaded from: classes54.dex */
public final class ExternalDataSourceManager$addExternalDataSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<AbstractC391050FEu> $sourceList;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExternalDataSourceManager$addExternalDataSource$1(List<? extends AbstractC391050FEu> list, Continuation<? super ExternalDataSourceManager$addExternalDataSource$1> continuation) {
        super(2, continuation);
        this.$sourceList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExternalDataSourceManager$addExternalDataSource$1(this.$sourceList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005f -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L62
            if (r0 == r3) goto L40
            if (r0 != r4) goto L6f
            java.lang.Object r6 = r7.L$0
            java.util.Iterator r6 = (java.util.Iterator) r6
            kotlin.ResultKt.throwOnFailure(r8)
        L15:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r2 = r6.next()
            X.0FEu r2 = (X.AbstractC391050FEu) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addExternalDataSource: "
            r1.append(r0)
            java.lang.String r0 = r2.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.L$0 = r6
            r7.L$1 = r2
            r7.label = r3
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r7)
            if (r0 != r5) goto L4b
            return r5
        L40:
            java.lang.Object r2 = r7.L$1
            X.0FEu r2 = (X.AbstractC391050FEu) r2
            java.lang.Object r6 = r7.L$0
            java.util.Iterator r6 = (java.util.Iterator) r6
            kotlin.ResultKt.throwOnFailure(r8)
        L4b:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0FEu> r1 = com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager.LIZIZ
            java.lang.String r0 = r2.LIZ
            r1.put(r0, r2)
            com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager r1 = com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager.LIZ
            r7.L$0 = r6
            r0 = 0
            r7.L$1 = r0
            r7.label = r4
            java.lang.Object r0 = r1.LIZIZ(r2, r7)
            if (r0 != r5) goto L15
            return r5
        L62:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List<X.0FEu> r0 = r7.$sourceList
            java.util.Iterator r6 = r0.iterator()
            goto L15
        L6c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager$addExternalDataSource$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
