package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C548980LYf;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1", f = "ImageEditHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $start;
    public final /* synthetic */ C548980LYf $this_run;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1(C548980LYf c548980LYf, ImageEditHelper imageEditHelper, long j, Continuation<? super ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1> continuation) {
        super(2, continuation);
        this.$this_run = c548980LYf;
        this.this$0 = imageEditHelper;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1(this.$this_run, this.this$0, this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto La2
            kotlin.ResultKt.throwOnFailure(r7)
            X.0LYf r1 = r6.$this_run
            boolean r0 = r1.LIZLLL
            if (r0 != 0) goto L5b
            com.ss.android.ugc.aweme.images.ImageEditBean r2 = r1.LIZIZ
            com.ss.android.ugc.aweme.images.ImageEditBean r1 = r1.LJ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "originImageBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0SDN r0 = r0.LJJLI()
            boolean r0 = r0.LJIIIIZZ(r2, r1)
            if (r0 != 0) goto L5b
            X.0LYf r0 = r6.$this_run
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.images.ImageSyntheticData r0 = r0.getSyntheticData()
            if (r0 != 0) goto L53
            X.0LYf r0 = r6.$this_run
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = r0.LIZIZ
            boolean r0 = X.C0SDK.LIZ(r0)
            if (r0 == 0) goto L53
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r6.this$0
            java.lang.String r0 = "do syntheticJob due to has not SyntheticData"
            r1.LJIIJ(r0)
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r6.this$0
            X.0LYf r0 = r6.$this_run
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = r0.LIZIZ
            r1.LIZJ(r0)
        L50:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L53:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r6.this$0
            java.lang.String r0 = "do nothing"
            r1.LJIIJ(r0)
            goto L50
        L5b:
            X.0LYf r0 = r6.$this_run
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = r0.LIZIZ
            boolean r0 = X.C0SDK.LIZ(r0)
            if (r0 == 0) goto L92
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r6.this$0
            java.lang.String r0 = "start syntheticJob job with effect after edit"
            r1.LJIIJ(r0)
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r6.this$0
            X.0LYf r0 = r6.$this_run
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = r0.LIZIZ
            r1.LIZJ(r0)
        L75:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r5 = r6.this$0
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "end syntheticJob after edit, cost = "
            r4.append(r0)
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r6.$start
            long r2 = r2 - r0
            r4.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r5.LJIIJ(r0)
            goto L50
        L92:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r6.this$0
            java.lang.String r0 = "reset syntheticData due to can not precompile"
            r1.LJIIJ(r0)
            X.0LYf r0 = r6.$this_run
            com.ss.android.ugc.aweme.images.ImageEditBean r1 = r0.LIZIZ
            r0 = 0
            r1.setSyntheticData(r0)
            goto L75
        La2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
