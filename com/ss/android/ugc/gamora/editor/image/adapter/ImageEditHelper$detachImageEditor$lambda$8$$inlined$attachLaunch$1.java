package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C548980LYf;
import android.view.Surface;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1", f = "ImageEditHelper.kt", i = {0, 1, 2, 2}, l = {901, 905, 910}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "start"}, s = {"L$0", "L$0", "L$0", "J$0"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0 $onDetach$inlined;
    public final /* synthetic */ Surface $surface$inlined;
    public final /* synthetic */ C548980LYf $this_run$inlined;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;
    public final /* synthetic */ ImageEditHelper this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1(ImageEditHelper imageEditHelper, Continuation continuation, ImageEditHelper imageEditHelper2, C548980LYf c548980LYf, Surface surface, Function0 function0) {
        super(2, continuation);
        this.this$0$inline_fun = imageEditHelper;
        this.this$0 = imageEditHelper2;
        this.$this_run$inlined = c548980LYf;
        this.$surface$inlined = surface;
        this.$onDetach$inlined = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1(this.this$0$inline_fun, continuation, this.this$0, this.$this_run$inlined, this.$surface$inlined, this.$onDetach$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0087, code lost:
    
        if (com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.LJ(r0) != false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:29:0x00af, B:30:0x00b2, B:32:0x00b6, B:34:0x00db, B:35:0x00de, B:36:0x00ef, B:38:0x00f7, B:37:0x00f4), top: B:46:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$detachImageEditor$lambda$8$$inlined$attachLaunch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
