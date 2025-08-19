package com.ss.android.ugc.gamora.editor.text;

import X.C535310KsI;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.EditTextRootScene$buildModelByCoroutine$2", f = "EditTextRootScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EditTextRootScene$buildModelByCoroutine$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ String $imgPath;
    public final /* synthetic */ BitmapFactory.Options $op;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextRootScene$buildModelByCoroutine$2(String str, BitmapFactory.Options options, Continuation<? super EditTextRootScene$buildModelByCoroutine$2> continuation) {
        super(2, continuation);
        this.$imgPath = str;
        this.$op = options;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditTextRootScene$buildModelByCoroutine$2(this.$imgPath, this.$op, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!FileUtils.LIZJ(this.$imgPath)) {
                C535310KsI.LIZIZ("publish makeSnapShot error");
            }
            BitmapFactory.Options options = this.$op;
            options.inJustDecodeBounds = true;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.$imgPath, options);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
