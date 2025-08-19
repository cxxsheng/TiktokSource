package com.ss.android.ugc.aweme.sticker.core;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.FileNotFoundException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$resizeStickerBitmap$2$1", f = "RecordStickerLogicComponent.kt", i = {}, l = {2416}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecordStickerLogicComponent$resizeStickerBitmap$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int[] $compileSize;
    public final /* synthetic */ CancellableContinuation<String> $cont;
    public final /* synthetic */ String $newPath;
    public final /* synthetic */ String $path;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecordStickerLogicComponent$resizeStickerBitmap$2$1(String str, String str2, int[] iArr, int i, CancellableContinuation<? super String> cancellableContinuation, Continuation<? super RecordStickerLogicComponent$resizeStickerBitmap$2$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$newPath = str2;
        this.$compileSize = iArr;
        this.$type = i;
        this.$cont = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordStickerLogicComponent$resizeStickerBitmap$2$1(this.$path, this.$newPath, this.$compileSize, this.$type, this.$cont, continuation);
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
                String str = this.$path;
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
                CancellableContinuation<String> cancellableContinuation = this.$cont;
                String str3 = this.$newPath;
                Result.m1866constructorimpl(str3);
                cancellableContinuation.resumeWith(str3);
            } else {
                CancellableContinuation<String> cancellableContinuation2 = this.$cont;
                String str4 = this.$path;
                Result.m1866constructorimpl(str4);
                cancellableContinuation2.resumeWith(str4);
            }
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.co.RecordStickerLogicComponent$resizeStickerBitmap$2$1", "invokeSuspend", "java/io/FileNotFoundException", ProfileManager.VERSION);
            CancellableContinuation<String> cancellableContinuation3 = this.$cont;
            String str5 = this.$path;
            Result.m1866constructorimpl(str5);
            cancellableContinuation3.resumeWith(str5);
        }
        return Unit.INSTANCE;
    }
}
