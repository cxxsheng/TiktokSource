package com.ss.android.ugc.gamora.editor.image.adapter;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$generateImageEditorPreview$2$2$1", f = "ImageEditHelper.kt", i = {1}, l = {307, 901}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$generateImageEditorPreview$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$generateImageEditorPreview$2$2$1(ImageEditHelper imageEditHelper, Continuation<? super ImageEditHelper$generateImageEditorPreview$2$2$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$generateImageEditorPreview$2$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:16:0x0045, B:18:0x0055, B:19:0x0058), top: B:25:0x0045 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r5 = 2
            r0 = 1
            r4 = 0
            if (r1 == 0) goto L23
            if (r1 == r0) goto L31
            if (r1 != r5) goto L1b
            java.lang.Object r3 = r7.L$1
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r3 = (com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper) r3
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            r7.label = r0
            r0 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r6) goto L34
            return r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
        L34:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r3 = r7.this$0
            kotlinx.coroutines.sync.Mutex r2 = r3.k
            r7.L$0 = r2
            r7.L$1 = r3
            r7.label = r5
            java.lang.Object r0 = r2.lock(r4, r7)
            if (r0 != r6) goto L45
            return r6
        L45:
            kotlin.jvm.internal.ALambdaS844S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS844S0100000_13     // Catch: java.lang.Throwable -> L62
            r0 = 749(0x2ed, float:1.05E-42)
            r1.<init>(r3, r0)     // Catch: java.lang.Throwable -> L62
            r3.getClass()     // Catch: java.lang.Throwable -> L62
            int r0 = X.C721710SCo.LIZJ     // Catch: java.lang.Throwable -> L62
            X.0SD9 r0 = r3.l     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L58
            r0.destory()     // Catch: java.lang.Throwable -> L62
        L58:
            r3.l = r4     // Catch: java.lang.Throwable -> L62
            r3.f13844m = r4     // Catch: java.lang.Throwable -> L62
            r2.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L62:
            r0 = move-exception
            r2.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$generateImageEditorPreview$2$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
