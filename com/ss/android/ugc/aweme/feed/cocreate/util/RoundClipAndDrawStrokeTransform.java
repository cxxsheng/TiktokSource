package com.ss.android.ugc.aweme.feed.cocreate.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RoundClipAndDrawStrokeTransform implements ITransform {
    public final int LIZ;
    public final float LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(143));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(142));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(422));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(108));

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        return "round_clip_color_stroke";
    }

    public final Bitmap LIZ(Bitmap bitmap) {
        Canvas canvas = new Canvas();
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2;
        int i = iMin * 2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        canvas.setBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Rect rect = (Rect) this.LIZJ.getValue();
        rect.left = (bitmap.getWidth() / 2) - iMin;
        rect.right = (bitmap.getWidth() / 2) + iMin;
        rect.top = (bitmap.getHeight() / 2) - iMin;
        rect.bottom = (bitmap.getHeight() / 2) + iMin;
        Rect rect2 = (Rect) this.LIZLLL.getValue();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = i;
        rect2.bottom = i;
        ((Paint) this.LJ.getValue()).setXfermode(null);
        float f = iMin;
        canvas.drawCircle(f, f, f, (Paint) this.LJ.getValue());
        ((Paint) this.LJ.getValue()).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (Rect) this.LIZJ.getValue(), (Rect) this.LIZLLL.getValue(), (Paint) this.LJ.getValue());
        ((Paint) this.LJFF.getValue()).setColor(this.LIZ);
        ((Paint) this.LJFF.getValue()).setStrokeWidth(this.LIZIZ);
        canvas.drawCircle(f, f, f - (this.LIZIZ / 2), (Paint) this.LJFF.getValue());
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public RoundClipAndDrawStrokeTransform(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(factory, "factory");
        try {
            Bitmap bitmapLIZ = LIZ(srcBitmap);
            Result.m1866constructorimpl(bitmapLIZ);
            bitmap = bitmapLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.coc.uti.rou16", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            bitmap = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(bitmap) == null) {
            srcBitmap = bitmap;
        }
        BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(srcBitmap);
        Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "let(...)");
        return bitmapSupplierCreateBitmap;
    }
}
