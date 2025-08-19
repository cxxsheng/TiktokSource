package com.ss.android.ugc.aweme.resize;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.FileNotFoundException;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt$resizeStickerBitmap$1", f = "StickerBitmapResizeHelper.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StickerBitmapResizeHelperKt$resizeStickerBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int[] $compileSize;
    public final /* synthetic */ String $newPath;
    public final /* synthetic */ String $originPath;
    public final /* synthetic */ Function1<String, Unit> $resultProcessor;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickerBitmapResizeHelperKt$resizeStickerBitmap$1(String str, String str2, int[] iArr, int i, Function1<? super String, Unit> function1, Continuation<? super StickerBitmapResizeHelperKt$resizeStickerBitmap$1> continuation) {
        super(2, continuation);
        this.$originPath = str;
        this.$newPath = str2;
        this.$compileSize = iArr;
        this.$type = i;
        this.$resultProcessor = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerBitmapResizeHelperKt$resizeStickerBitmap$1(this.$originPath, this.$newPath, this.$compileSize, this.$type, this.$resultProcessor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                String str = this.$originPath;
                String str2 = this.$newPath;
                int[] iArr = this.$compileSize;
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = this.$type;
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                this.label = 1;
                obj = StickerBitmapResizeHelperKt.LJ(str, i2, i3, i4, str2, compressFormat, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((Boolean) obj).booleanValue() && FileUtils.LIZJ(this.$newPath)) {
                this.$resultProcessor.invoke(this.$newPath);
            } else {
                this.$resultProcessor.invoke(this.$originPath);
            }
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.res23.StickerBitmapResizeHelperKt$resizeStickerBitmap$1", "invokeSuspend", "java/io/FileNotFoundException", ProfileManager.VERSION);
            this.$resultProcessor.invoke(this.$originPath);
        }
        return Unit.INSTANCE;
    }
}
