package com.ss.android.ugc.aweme.c2page.common.c2_image.store;

import X.C501050Je8;
import X.C534820KrV;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.common.c2_image.store.FrescoDiskCopyLruCache$concurrentCopyToCache$1", f = "FrescoDiskCopyLruCache.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {"diskCache", "retList"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class FrescoDiskCopyLruCache$concurrentCopyToCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C2CustomDiskCacheEvent>, Object> {
    public final /* synthetic */ List<C501050Je8> $urlList;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C534820KrV this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrescoDiskCopyLruCache$concurrentCopyToCache$1(C534820KrV c534820KrV, List<C501050Je8> list, Continuation<? super FrescoDiskCopyLruCache$concurrentCopyToCache$1> continuation) {
        super(2, continuation);
        this.this$0 = c534820KrV;
        this.$urlList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FrescoDiskCopyLruCache$concurrentCopyToCache$1 frescoDiskCopyLruCache$concurrentCopyToCache$1 = new FrescoDiskCopyLruCache$concurrentCopyToCache$1(this.this$0, this.$urlList, continuation);
        frescoDiskCopyLruCache$concurrentCopyToCache$1.L$0 = obj;
        return frescoDiskCopyLruCache$concurrentCopyToCache$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C2CustomDiskCacheEvent> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x00b3
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a8 -> B:16:0x008c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r19
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r8 = r18
            int r0 = r8.label
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "invokeSuspend"
            java.lang.String r3 = "c.s.a.u.aw.c2p.com.c2_image.sto.FrescoDiskCopyLruCache$concurrentCopyToCache$1"
            r9 = 1
            if (r0 == 0) goto L30
            if (r0 != r9) goto L28
            java.lang.Object r10 = r8.L$2
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r2 = r8.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r9 = r8.L$0
            X.0jg1 r9 = (X.C1294300jg1) r9
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L88
            goto La8
        L28:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r12 = r8.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2page.common.c2_image.store.util.StoreFileHelper.LIZ
            X.0KrV r0 = r8.this$0
            java.lang.String r0 = r0.LIZ
            java.io.File r2 = com.ss.android.ugc.aweme.c2page.common.c2_image.store.util.StoreFileHelper.LIZ(r0)
            X.0KrV r0 = r8.this$0
            long r0 = r0.LIZIZ
            X.0jg1 r9 = X.C1294300jg1.LJIIL(r2, r9, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List<X.0Je8> r11 = r8.$urlList
            X.0KrV r10 = r8.this$0
            java.util.ArrayList r1 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r11, r0)
            r1.<init>(r0)
            java.util.Iterator r11 = r11.iterator()
        L61:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r11.next()
            X.0Je8 r0 = (X.C501050Je8) r0
            kotlinx.coroutines.CoroutineDispatcher r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r14 = 0
            com.ss.android.ugc.aweme.c2page.common.c2_image.store.FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1 r15 = new com.ss.android.ugc.aweme.c2page.common.c2_image.store.FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1
            r15.<init>(r10, r9, r0, r14)
            r16 = 2
            r17 = r14
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r12, r13, r14, r15, r16, r17)
            r1.add(r0)
            goto L61
        L83:
            java.util.Iterator r10 = r1.iterator()
            goto L8c
        L88:
            r0 = move-exception
        L89:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L8c:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r1 = r10.next()
            kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
            r8.L$0 = r9     // Catch: java.lang.Exception -> Lb3
            r8.L$1 = r2     // Catch: java.lang.Exception -> Lb3
            r8.L$2 = r10     // Catch: java.lang.Exception -> Lb3
            r0 = 1
            r8.label = r0     // Catch: java.lang.Exception -> Lb1
            java.lang.Object r1 = r1.await(r8)     // Catch: java.lang.Exception -> Lb1
            if (r1 != r7) goto La8
            goto Lb5
        La8:
            com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2LocalImgInfo r1 = (com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2LocalImgInfo) r1     // Catch: java.lang.Exception -> Lb1
            r2.add(r1)     // Catch: java.lang.Exception -> Lb1
            r1.toString()     // Catch: java.lang.Exception -> Lb1
            goto L8c
        Lb1:
            r0 = move-exception
            goto L89
        Lb3:
            r0 = move-exception
            goto L89
        Lb5:
            return r7
        Lb6:
            r9.flush()     // Catch: java.lang.Exception -> Lba
            goto Lbe
        Lba:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        Lbe:
            r9.close()     // Catch: java.lang.Exception -> Lc2
            goto Lc6
        Lc2:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        Lc6:
            com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2CustomDiskCacheEvent r0 = new com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2CustomDiskCacheEvent
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.common.c2_image.store.FrescoDiskCopyLruCache$concurrentCopyToCache$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
