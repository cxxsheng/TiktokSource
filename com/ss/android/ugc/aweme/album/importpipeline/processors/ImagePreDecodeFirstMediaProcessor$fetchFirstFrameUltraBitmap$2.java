package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1880220yv3;
import X.C1880570yvc;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2", f = "ImagePreDecodeFirstMediaProcessor.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1880570yvc $firstMedia;
    public final /* synthetic */ String $firstMediaUrl;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ long $timestamp;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ImagePreDecodeFirstMediaProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2(C1880220yv3 c1880220yv3, C1880570yvc c1880570yvc, String str, ImagePreDecodeFirstMediaProcessor imagePreDecodeFirstMediaProcessor, long j, Continuation<? super ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2> continuation) {
        super(2, continuation);
        this.$pipelineContext = c1880220yv3;
        this.$firstMedia = c1880570yvc;
        this.$firstMediaUrl = str;
        this.this$0 = imagePreDecodeFirstMediaProcessor;
        this.$timestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2(this.$pipelineContext, this.$firstMedia, this.$firstMediaUrl, this.this$0, this.$timestamp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0184  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
