package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C0SD9;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$exportCurrentBitmap$2", f = "ImageEditHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ImageEditHelper$exportCurrentBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ int $maxWidth;
    public final /* synthetic */ C0SD9 $this_exportCurrentBitmap;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$exportCurrentBitmap$2(C0SD9 c0sd9, int i, Continuation<? super ImageEditHelper$exportCurrentBitmap$2> continuation) {
        super(2, continuation);
        this.$this_exportCurrentBitmap = c0sd9;
        this.$maxWidth = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageEditHelper$exportCurrentBitmap$2 imageEditHelper$exportCurrentBitmap$2 = new ImageEditHelper$exportCurrentBitmap$2(this.$this_exportCurrentBitmap, this.$maxWidth, continuation);
        imageEditHelper$exportCurrentBitmap$2.L$0 = obj;
        return imageEditHelper$exportCurrentBitmap$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0SD9 c0sd9 = this.$this_exportCurrentBitmap;
            int i = this.$maxWidth;
            try {
                Bitmap bitmapLJIILL = c0sd9.LJIILL();
                if (bitmapLJIILL != null) {
                    int iCeil = (int) Math.ceil(bitmapLJIILL.getWidth() / i);
                    obj3 = bitmapLJIILL;
                    if (iCeil > 1) {
                        Object objCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapLJIILL, bitmapLJIILL.getWidth() / iCeil, bitmapLJIILL.getHeight() / iCeil, true);
                        bitmapLJIILL.recycle();
                        obj3 = objCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                    }
                } else {
                    obj3 = null;
                }
                Result.m1866constructorimpl(obj3);
                obj2 = obj3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.ima.ada.ImageEditHelper$exportCurrentBitmap$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj2 = objCreateFailure;
            }
            if (Result.m1872isFailureimpl(obj2)) {
                return null;
            }
            return obj2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
