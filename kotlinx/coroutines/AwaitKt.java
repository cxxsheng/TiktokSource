package kotlinx.coroutines;

import androidx.core.view.MotionEventCompat;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes6.dex */
public final class AwaitKt {

    @DebugMetadata(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "joinAll", n = {"$this$forEach$iv"}, s = {"L$0"})
    /* renamed from: kotlinx.coroutines.AwaitKt$joinAll$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwaitKt.joinAll((Job[]) null, this);
        }
    }

    @DebugMetadata(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {}, l = {58}, m = "joinAll", n = {}, s = {})
    /* renamed from: kotlinx.coroutines.AwaitKt$joinAll$3, reason: invalid class name */
    public static final class AnonymousClass3 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwaitKt.joinAll((Collection<? extends Job>) null, this);
        }
    }

    public static final <T> Object awaitAll(Deferred<? extends T>[] deferredArr, Continuation<? super List<? extends T>> continuation) {
        if (deferredArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return new AwaitAll(deferredArr).await(continuation);
    }

    public static final <T> Object awaitAll(Collection<? extends Deferred<? extends T>> collection, Continuation<? super List<? extends T>> continuation) {
        if (collection.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return new AwaitAll((Deferred[]) collection.toArray(new Deferred[0])).await(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003c -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object joinAll(kotlinx.coroutines.Job[] r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.AwaitKt.AnonymousClass1
            if (r0 == 0) goto L45
            r5 = r7
            kotlinx.coroutines.AwaitKt$joinAll$1 r5 = (kotlinx.coroutines.AwaitKt.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L45
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L3f
            if (r0 != r3) goto L4e
            int r0 = r5.I$1
            int r2 = r5.I$0
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.Job[] r6 = (kotlinx.coroutines.Job[]) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            int r2 = r2 + 1
        L2c:
            if (r2 >= r0) goto L4b
            r1 = r6[r2]
            r5.L$0 = r6
            r5.I$0 = r2
            r5.I$1 = r0
            r5.label = r3
            java.lang.Object r1 = r1.join(r5)
            if (r1 != r4) goto L2a
            return r4
        L3f:
            kotlin.ResultKt.throwOnFailure(r1)
            int r0 = r6.length
            r2 = 0
            goto L2c
        L45:
            kotlinx.coroutines.AwaitKt$joinAll$1 r5 = new kotlinx.coroutines.AwaitKt$joinAll$1
            r5.<init>(r7)
            goto L12
        L4b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.AwaitKt.joinAll(kotlinx.coroutines.Job[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object joinAll(java.util.Collection<? extends kotlinx.coroutines.Job> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.AwaitKt.AnonymousClass3
            if (r0 == 0) goto L45
            r5 = r7
            kotlinx.coroutines.AwaitKt$joinAll$3 r5 = (kotlinx.coroutines.AwaitKt.AnonymousClass3) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L45
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L3d
            if (r0 != r2) goto L4e
            java.lang.Object r1 = r5.L$0
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r1.next()
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r5.L$0 = r1
            r5.label = r2
            java.lang.Object r0 = r0.join(r5)
            if (r0 != r3) goto L26
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.Iterator r1 = r6.iterator()
            goto L26
        L45:
            kotlinx.coroutines.AwaitKt$joinAll$3 r5 = new kotlinx.coroutines.AwaitKt$joinAll$3
            r5.<init>(r7)
            goto L12
        L4b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.AwaitKt.joinAll(java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
