package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$callAdjustAlgorithmOpti$2$1", f = "ImageTemplateUtils.kt", i = {0, 0}, l = {316}, m = "invokeSuspend", n = {"autoAdjustData", "start"}, s = {"L$0", "J$0"})
/* loaded from: classes11.dex */
public final class ImageTemplateUtils$callAdjustAlgorithmOpti$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<String> $continuation;
    public final /* synthetic */ String $imgUri;
    public final /* synthetic */ String $mediaId;
    public final /* synthetic */ ImageTemplateParams $templateParams;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageTemplateUtils$callAdjustAlgorithmOpti$2$1(String str, ImageTemplateParams imageTemplateParams, String str2, CancellableContinuation<? super String> cancellableContinuation, Continuation<? super ImageTemplateUtils$callAdjustAlgorithmOpti$2$1> continuation) {
        super(2, continuation);
        this.$mediaId = str;
        this.$templateParams = imageTemplateParams;
        this.$imgUri = str2;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageTemplateUtils$callAdjustAlgorithmOpti$2$1 imageTemplateUtils$callAdjustAlgorithmOpti$2$1 = new ImageTemplateUtils$callAdjustAlgorithmOpti$2$1(this.$mediaId, this.$templateParams, this.$imgUri, this.$continuation, continuation);
        imageTemplateUtils$callAdjustAlgorithmOpti$2$1.L$0 = obj;
        return imageTemplateUtils$callAdjustAlgorithmOpti$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0126  */
    /* JADX WARN: Type inference failed for: r2v21, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$callAdjustAlgorithmOpti$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
