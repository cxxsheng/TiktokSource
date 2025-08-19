package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C548980LYf;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$doImageCompileCache$2", f = "ImageEditHelper.kt", i = {0}, l = {232}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$doImageCompileCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C548980LYf $attachInfo;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$doImageCompileCache$2(C548980LYf c548980LYf, ImageEditHelper imageEditHelper, Continuation<? super ImageEditHelper$doImageCompileCache$2> continuation) {
        super(2, continuation);
        this.$attachInfo = c548980LYf;
        this.this$0 = imageEditHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageEditHelper$doImageCompileCache$2 imageEditHelper$doImageCompileCache$2 = new ImageEditHelper$doImageCompileCache$2(this.$attachInfo, this.this$0, continuation);
        imageEditHelper$doImageCompileCache$2.L$0 = obj;
        return imageEditHelper$doImageCompileCache$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ImageEditHelper imageEditHelper;
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                imageEditHelper = (ImageEditHelper) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C548980LYf c548980LYf = this.$attachInfo;
            imageEditHelper = this.this$0;
            imageEditHelper.LJIIJ("doImageCompileCache start =====>");
            jCurrentTimeMillis = System.currentTimeMillis();
            Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageEditHelper$doImageCompileCache$2$1$syntheticJob$1(c548980LYf, imageEditHelper, jCurrentTimeMillis, null), 2, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageEditHelper$doImageCompileCache$2$1$previewJob$1(imageEditHelper, c548980LYf, jCurrentTimeMillis, null), 2, null)};
            this.L$0 = imageEditHelper;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doImageCompileCache end =====>, cost = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        imageEditHelper.LJIIJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
