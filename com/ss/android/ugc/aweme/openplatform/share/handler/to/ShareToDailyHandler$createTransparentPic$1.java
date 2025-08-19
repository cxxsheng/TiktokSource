package com.ss.android.ugc.aweme.openplatform.share.handler.to;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.share.handler.to.ShareToDailyHandler$createTransparentPic$1", f = "ShareToDailyHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ShareToDailyHandler$createTransparentPic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<File, Unit> $callback;
    public final /* synthetic */ int $height;
    public final /* synthetic */ File $placeholderPic;
    public final /* synthetic */ int $width;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareToDailyHandler$createTransparentPic$1(int i, int i2, File file, Function1<? super File, Unit> function1, Continuation<? super ShareToDailyHandler$createTransparentPic$1> continuation) {
        super(2, continuation);
        this.$width = i;
        this.$height = i2;
        this.$placeholderPic = file;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareToDailyHandler$createTransparentPic$1 shareToDailyHandler$createTransparentPic$1 = new ShareToDailyHandler$createTransparentPic$1(this.$width, this.$height, this.$placeholderPic, this.$callback, continuation);
        shareToDailyHandler$createTransparentPic$1.L$0 = obj;
        return shareToDailyHandler$createTransparentPic$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = this.$width;
            int i2 = this.$height;
            File file = this.$placeholderPic;
            Function1<File, Unit> function1 = this.$callback;
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint = new Paint();
                paint.setColor(0);
                canvas.drawRect(0.0f, 0.0f, i, i2, paint);
                UGFileUtilsKt.saveBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, file.getAbsolutePath(), Bitmap.CompressFormat.PNG, UGPermissionsCert.LIZ.getProviderQrcodeCert());
                if (file.exists()) {
                    function1.invoke(file);
                } else {
                    function1.invoke(null);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.sha.ha.to.ShareToDailyHandler$createTransparentPic$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Function1<File, Unit> function12 = this.$callback;
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                function12.invoke(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
