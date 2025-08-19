package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.StreamAlphaSpanHandler$loop$1", f = "StreamAlphaSpanHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class StreamAlphaSpanHandler$loop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public StreamAlphaSpanHandler$loop$1(Continuation<? super StreamAlphaSpanHandler$loop$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamAlphaSpanHandler$loop$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00fa -> B:6:0x000e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r3 = 1
            if (r0 == 0) goto Lef
            if (r0 != r3) goto Lfd
            kotlin.ResultKt.throwOnFailure(r10)
        Le:
            long r5 = X.C468420IIj.LJFF
            double r0 = (double) r5
            r5 = 4643176031446892544(0x406fe00000000000, double:255.0)
            double r5 = r5 / r0
            long r7 = X.C468420IIj.LIZ
            double r0 = (double) r7
            double r5 = r5 * r0
            int r0 = (int) r5
            int r7 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            java.util.Map<java.lang.String, X.0IIi> r1 = X.C468420IIj.LIZJ
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L2e
            r0 = 0
            X.C468420IIj.LJ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r5 = r0.iterator()
        L3d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            X.0IIi r0 = (X.C468410IIi) r0
            java.util.Map<java.lang.Integer, java.lang.Integer> r0 = r0.LIZJ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3d
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r6.put(r1, r0)
            goto L3d
        L63:
            java.util.Set r0 = r6.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L6b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            kotlinx.coroutines.CoroutineScope r0 = X.C468420IIj.LIZIZ
            java.lang.Object r1 = r1.getKey()
            java.lang.String r0 = "messageId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Map<java.lang.String, android.widget.TextView> r0 = X.C468420IIj.LIZLLL
            r0.remove(r1)
            java.util.Map<java.lang.String, X.0IIi> r0 = X.C468420IIj.LIZJ
            r0.remove(r1)
            goto L6b
        L8d:
            java.util.Map<java.lang.String, X.0IIi> r0 = X.C468420IIj.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L99:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lf2
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r5 = r0.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.getValue()
            X.0IIi r0 = (X.C468410IIi) r0
            java.util.Map<java.lang.Integer, java.lang.Integer> r0 = r0.LIZJ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        Lbb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Leb
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + r7
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.setValue(r0)
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 255(0xff, float:3.57E-43)
            if (r1 < r0) goto Lbb
            r2.remove()
            goto Lbb
        Leb:
            X.C468420IIj.LIZ(r5)
            goto L99
        Lef:
            kotlin.ResultKt.throwOnFailure(r10)
        Lf2:
            long r0 = X.C468420IIj.LIZ
            r9.label = r3
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r4) goto Le
            return r4
        Lfd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.StreamAlphaSpanHandler$loop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
