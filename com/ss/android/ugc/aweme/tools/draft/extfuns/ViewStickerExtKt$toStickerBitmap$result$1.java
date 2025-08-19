package com.ss.android.ugc.aweme.tools.draft.extfuns;

import X.C540660L2f;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$result$1", f = "ViewStickerExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ViewStickerExtKt$toStickerBitmap$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ String $stickerPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewStickerExtKt$toStickerBitmap$result$1(Bitmap bitmap, String str, Continuation<? super ViewStickerExtKt$toStickerBitmap$result$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$stickerPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewStickerExtKt$toStickerBitmap$result$1(this.$bitmap, this.$stickerPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, this.$bitmap, new File(this.$stickerPath))) {
                return Boxing.boxBoolean(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(new File(this.$stickerPath));
            return Boxing.boxBoolean(false);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
