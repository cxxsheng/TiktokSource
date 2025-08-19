package com.ss.android.ugc.aweme.payment.util;

import Y.AConsumerS100S0100000_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.filter.RenderScriptBlurFilter;
import com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AdsPaymentUIUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function1 result, final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (bitmap == null) {
            result.invoke(Boolean.FALSE);
            return;
        }
        final int width = bitmap.getWidth();
        final int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.024V
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Boolean> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    int i = width;
                    int i2 = height;
                    if (i > i2) {
                        int i3 = i / i2;
                        for (int i4 = 0; i4 < width; i4++) {
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, i4 * i3, i4) != 0) {
                                emitter.onNext(Boolean.TRUE);
                                return;
                            }
                        }
                        emitter.onNext(Boolean.FALSE);
                        emitter.onComplete();
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS885S0100000_1(result, (Function1<? super Boolean, Unit>) 233), 93), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils$checkBlurViewIsValid$dispose$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    result.invoke(Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            }, 93));
        } else {
            result.invoke(Boolean.FALSE);
        }
    }

    public static Bitmap LIZIZ(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = 1;
        if (i > 0 && i2 > 0 && (height > i2 || width > i)) {
            int i4 = height / 2;
            int i5 = width / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i && i3 > 0) {
                i3 *= 2;
            }
        }
        float f = 1.0f / i3;
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width2, height2, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static void LIZJ(final Context context, final Bitmap bitmap, final int i, final int i2, final Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (bitmap == null) {
            callback.invoke(null);
            return;
        }
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth() + 20, bitmap.getHeight() + 20, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0));
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        final int i3 = 10;
        float f = 10;
        canvas.drawBitmap(bitmap, f, f, (Paint) null);
        canvas.drawRect(0.0f, 0.0f, f, bitmap.getHeight() + 20, paint);
        canvas.drawRect(bitmap.getWidth() + 10, 0.0f, bitmap.getWidth() + 20, bitmap.getHeight() + 20, paint);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth() + 20, f, paint);
        canvas.drawRect(0.0f, bitmap.getHeight() + 10, bitmap.getWidth() + 20, bitmap.getHeight() + 20, paint);
        Observable.create(new ObservableOnSubscribe() { // from class: X.0Loq
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Bitmap> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Context context2 = context;
                try {
                    Bitmap bitmapCopy = AdsPaymentUIUtils.LIZIZ(i / 10, i2 / 10, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).copy(Bitmap.Config.ARGB_8888, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    RenderScriptBlurFilter.blurBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, bitmapCopy, context2, 15);
                    emitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.uti.AdsPaymentUIUtils", "blu", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                emitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils$generateBlockBlurBg$dispose$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap2) {
                Bitmap bitmap3 = bitmap2;
                if (bitmap3 != null) {
                    int iMin = Math.min(bitmap3.getWidth() - i3, bitmap.getWidth() / 10);
                    int iMin2 = Math.min(bitmap3.getHeight() - i3, bitmap.getHeight() / 10);
                    int i4 = i3;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap3, i4, i4, iMin, iMin2);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    callback.invoke(new BitmapDrawable(context.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2));
                } else {
                    callback.invoke(null);
                }
                return Unit.INSTANCE;
            }
        }, 93), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(callback, (Function1<Object, ? extends Object>) 602), 93));
    }
}
