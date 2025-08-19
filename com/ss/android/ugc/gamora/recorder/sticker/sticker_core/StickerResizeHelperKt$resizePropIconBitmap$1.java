package com.ss.android.ugc.gamora.recorder.sticker.sticker_core;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt$resizePropIconBitmap$1", f = "StickerResizeHelper.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StickerResizeHelperKt$resizePropIconBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int[] $compileSize;
    public final /* synthetic */ String $newPath;
    public final /* synthetic */ String $originPath;
    public final /* synthetic */ Function1<String, Unit> $resultProcessor;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickerResizeHelperKt$resizePropIconBitmap$1(String str, String str2, int[] iArr, Function1<? super String, Unit> function1, Continuation<? super StickerResizeHelperKt$resizePropIconBitmap$1> continuation) {
        super(2, continuation);
        this.$originPath = str;
        this.$newPath = str2;
        this.$compileSize = iArr;
        this.$resultProcessor = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerResizeHelperKt$resizePropIconBitmap$1(this.$originPath, this.$newPath, this.$compileSize, this.$resultProcessor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.$originPath;
            String str2 = this.$newPath;
            int[] iArr = this.$compileSize;
            int i2 = iArr[0];
            int i3 = iArr[1];
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            this.label = 1;
            obj = StickerBitmapResizeHelperKt.LJ(str, i2, i3, 4, str2, compressFormat, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue() && FileUtils.LIZJ(this.$newPath)) {
            Function1<String, Unit> function1 = this.$resultProcessor;
            if (function1 != null) {
                function1.invoke(this.$newPath);
            }
        } else {
            Function1<String, Unit> function12 = this.$resultProcessor;
            if (function12 != null) {
                function12.invoke(this.$originPath);
            }
        }
        return Unit.INSTANCE;
    }
}
