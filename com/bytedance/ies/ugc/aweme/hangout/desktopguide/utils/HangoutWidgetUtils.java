package com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils;

import O.O;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class HangoutWidgetUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(98));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(113));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(99));

    public static void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZJ.getValue(), null, null, new HangoutWidgetUtils$callInBackground$1(block, null), 3, null);
    }

    public static void LJFF(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZ.getValue(), null, null, new HangoutWidgetUtils$runPost$1(0L, block, null), 3, null);
    }

    public static void LIZJ(String msg, String tag) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            LogLevel logLevel = LogLevel.VERBOSE;
        }
    }

    public static void LIZLLL(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(th, O.C("hangout_widget: ", msg));
        } else {
            LogLevel logLevel2 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(O.C("hangout_widget: ", msg));
        }
    }

    public static void LJ(Object lock, Function0 filter, Function0 block) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!((Boolean) filter.invoke()).booleanValue()) {
            return;
        }
        synchronized (lock) {
            if (!((Boolean) filter.invoke()).booleanValue()) {
                return;
            }
            block.invoke();
        }
    }

    public static Bitmap LIZIZ(int i, Bitmap bitmap, int i2, int i3) {
        float fMax;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (Math.min(width, height) <= 0) {
                fMax = 1.0f;
            } else {
                fMax = Math.max(i / width, i2 / height);
            }
            Matrix matrix = new Matrix();
            matrix.setScale(fMax, fMax);
            float f = 2;
            matrix.postTranslate((((i / fMax) - width) / f) * fMax, (((i2 / fMax) - height) / f) * fMax);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(0);
            Paint paint = new Paint(3);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            float f2 = i3;
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()), f2, f2, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, matrix, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ut.han13", "cli1rou2bit", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                LIZLLL("clipRoundBitmap", thM1869exceptionOrNullimpl);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Bitmap) objCreateFailure;
        }
    }
}
