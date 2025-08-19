package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.C1726180uub;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MultiClipAvatarView extends View {
    public static final /* synthetic */ int i = 0;
    public int a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final List<Bitmap> g;
    public final Lazy h;

    public final int getAvatarSize() {
        return this.a;
    }

    private final Bitmap get_placeholderBitmap() {
        return (Bitmap) this.h.getValue();
    }

    public final void setAvatarSize(int i2) {
        this.a = i2;
    }

    public final int LIZLLL(double d) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return ZoomUtils.LJ(context, d);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.MultiClipAvatarView", "com_ss_android_ugc_aweme_im_widget_MultiClipAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiClipAvatarView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        new Paint().setAntiAlias(true);
        this.a = (int) (LIZLLL(10.0d) * 2);
        this.b = R.drawable.im_ic_img_signin_defaultavatar_dark;
        this.c = 1;
        this.e = 1;
        this.g = new ArrayList();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 599));
    }

    public static Bitmap LIZIZ(int i2, Bitmap bitmap) {
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(1);
        Matrix matrix = new Matrix();
        float f = i2;
        matrix.postScale(f / bitmap.getWidth(), f / bitmap.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, tileMode, tileMode));
        float f2 = f / 2;
        canvas.drawCircle(f2, f2, f2, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int iLIZLLL = (0 - (this.f * (-2))) + LIZLLL(2.0d);
        int i4 = this.a;
        if (getLayoutParams().width == -2 && getLayoutParams().height == -2) {
            setMeasuredDimension(iLIZLLL, i4);
        } else if (getLayoutParams().width == -2) {
            setMeasuredDimension(iLIZLLL, size2);
        } else {
            if (getLayoutParams().height != -2) {
                return;
            }
            setMeasuredDimension(size, i4);
        }
    }

    public final void LIZ(Bitmap bitmap, Integer num) {
        boolean z;
        Bitmap bitmapLIZJ = bitmap;
        C1726180uub c1726180uub = ImConvPagePerfOpt1Exp.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cbci = ");
        sb.append(this.d);
        sb.append(' ');
        sb.append(num);
        sb.append(' ');
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog iMLog = IMLog.LIZ;
        if (bitmapLIZJ == null || num == null || this.d >= this.e || num.intValue() > this.e) {
            return;
        }
        while (num.intValue() > ((ArrayList) this.g).size()) {
            ((ArrayList) this.g).add(LIZJ(get_placeholderBitmap(), 1, this.a, this.f, this.c));
        }
        if ((num.intValue() >= this.e || CollectionsKt___CollectionsKt.getOrNull(this.g, num.intValue()) != null) && ((ArrayList) this.g).size() != 0) {
            z = false;
        } else {
            z = true;
        }
        C1726180uub c1726180uub2 = ImConvPagePerfOpt1Exp.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(z);
        sb2.append(' ');
        sb2.append(num);
        sb2.append(' ');
        sb2.append(((ArrayList) this.g).size());
        String msg2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(msg2, "msg");
        IMLog iMLog2 = IMLog.LIZ;
        if (z) {
            if (num.intValue() == 0) {
                List<Bitmap> list = this.g;
                int iIntValue = num.intValue();
                if (!ImConvPagePerfOpt1Exp.LIZIZ()) {
                    bitmapLIZJ = LIZJ(bitmapLIZJ, 0, this.a, 0, 0);
                }
                ((ArrayList) list).add(iIntValue, bitmapLIZJ);
            } else {
                ((ArrayList) this.g).add(num.intValue(), LIZJ(bitmapLIZJ, 1, this.a, this.f, this.c));
            }
            this.d++;
        } else if (num.intValue() == 0) {
            List<Bitmap> list2 = this.g;
            int iIntValue2 = num.intValue();
            if (!ImConvPagePerfOpt1Exp.LIZIZ()) {
                bitmapLIZJ = LIZJ(bitmapLIZJ, 0, this.a, 0, 0);
            }
            ((ArrayList) list2).set(iIntValue2, bitmapLIZJ);
        } else {
            ((ArrayList) this.g).set(num.intValue(), LIZJ(bitmapLIZJ, 1, this.a, this.f, this.c));
        }
        requestLayout();
    }

    public final Bitmap LIZJ(Bitmap originBitmap, int i2, int i3, int i4, int i5) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNullParameter(originBitmap, "originBitmap");
        if (i2 == 0) {
            return LIZIZ(i3, originBitmap);
        }
        Bitmap bitmapLIZIZ = LIZIZ(i3, originBitmap);
        if (ImConvPagePerfOpt1Exp.LIZIZ()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapLIZIZ;
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapLIZIZ, tileMode, tileMode));
        float f = i3;
        float f2 = f / 2;
        canvas.drawCircle(f2, f2, f2, paint);
        paint.reset();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        if (i5 != 0) {
            if (i5 == 1) {
                canvas.drawCircle(i4 - f2, f2, LIZLLL(2.0d) + f2, paint);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        canvas.drawCircle(0.0f, f, f2 + LIZLLL(2.0d), paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
