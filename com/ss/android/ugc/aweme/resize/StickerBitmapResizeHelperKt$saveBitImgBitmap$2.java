package com.ss.android.ugc.aweme.resize;

import X.C542850LAq;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt$saveBitImgBitmap$2", f = "StickerBitmapResizeHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StickerBitmapResizeHelperKt$saveBitImgBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ String $destPath;
    public final /* synthetic */ Bitmap.CompressFormat $saveFormat;
    public final /* synthetic */ String $srcPath;
    public final /* synthetic */ int $targetH;
    public final /* synthetic */ int $targetW;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerBitmapResizeHelperKt$saveBitImgBitmap$2(String str, int i, int i2, int i3, String str2, Bitmap.CompressFormat compressFormat, Continuation<? super StickerBitmapResizeHelperKt$saveBitImgBitmap$2> continuation) {
        super(2, continuation);
        this.$srcPath = str;
        this.$targetW = i;
        this.$targetH = i2;
        this.$type = i3;
        this.$destPath = str2;
        this.$saveFormat = compressFormat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerBitmapResizeHelperKt$saveBitImgBitmap$2(this.$srcPath, this.$targetW, this.$targetH, this.$type, this.$destPath, this.$saveFormat, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!FileUtils.LIZJ(this.$srcPath)) {
                return Boxing.boxBoolean(false);
            }
            FileMetaInfoQueryManager.LJ(6, this.$srcPath);
            Bitmap bitmapLJIIL = C542850LAq.LJIIL(this.$srcPath, this.$targetW, this.$targetH, this.$type, Bitmap.Config.RGB_565, false);
            if (bitmapLJIIL == null) {
                return Boxing.boxBoolean(false);
            }
            return Boxing.boxBoolean(C542850LAq.LJIIJ(100, this.$saveFormat, bitmapLJIIL, new File(this.$destPath)));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
