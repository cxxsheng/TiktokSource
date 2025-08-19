package com.ss.android.ugc.aweme.resize;

import X.C1DWT;
import X.C1G59;
import X.C384080Eux;
import X.C542850LAq;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt$resizeImage$2", f = "EffectImageResizeUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EffectImageResizeUtilsKt$resizeImage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Bitmap.Config $config;
    public final /* synthetic */ String $imagePath;
    public final /* synthetic */ String $newPath;
    public final /* synthetic */ int[] $originalSize;
    public final /* synthetic */ C384080Eux $resizeParams;
    public final /* synthetic */ Bitmap.CompressFormat $saveFormat;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectImageResizeUtilsKt$resizeImage$2(String str, String str2, Bitmap.Config config, C384080Eux c384080Eux, int[] iArr, Bitmap.CompressFormat compressFormat, Continuation<? super EffectImageResizeUtilsKt$resizeImage$2> continuation) {
        super(2, continuation);
        this.$imagePath = str;
        this.$newPath = str2;
        this.$config = config;
        this.$resizeParams = c384080Eux;
        this.$originalSize = iArr;
        this.$saveFormat = compressFormat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectImageResizeUtilsKt$resizeImage$2(this.$imagePath, this.$newPath, this.$config, this.$resizeParams, this.$originalSize, this.$saveFormat, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$imagePath.length() != 0 && this.$newPath.length() != 0 && FileUtils.LIZJ(this.$imagePath)) {
                Bitmap bitmapLIZIZ = EffectImageResizeUtilsKt.LIZIZ(this.$imagePath, this.$config, this.$resizeParams, this.$originalSize);
                if (bitmapLIZIZ == null) {
                    return Boxing.boxBoolean(false);
                }
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[resize] resizeImage, format: ");
                sb.append(this.$saveFormat);
                C1G59.LJIILJJIL(c1dwt, "aigc_unify", StringBuilderCache.release(sb));
                if (this.$saveFormat == Bitmap.CompressFormat.PNG) {
                    i = 100;
                } else {
                    i = 80;
                }
                return Boxing.boxBoolean(C542850LAq.LJIIJ(i, this.$saveFormat, bitmapLIZIZ, new File(this.$newPath)));
            }
            return Boxing.boxBoolean(false);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
