package com.bytedance.dux.avatar;

import X.C0XNL;
import X.C555990LkY;
import X.C556000LkZ;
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
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class DuxAvatarQueueViewV2WithClip extends View {
    public final Paint a;
    public C556000LkZ b;
    public final List<Bitmap> c;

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
                CatcherTrace.reportThrowable(e, "c.b.du.ava.dux23", "com_bytedance_dux_avatar_DuxAvatarQueueViewV2WithClip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b == null || ((ArrayList) this.c).size() <= 0) {
            return;
        }
        C556000LkZ c556000LkZ = this.b;
        if (c556000LkZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inParam");
            c556000LkZ = null;
        }
        int i = C555990LkY.LIZ[c556000LkZ.LIZIZ.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                C556000LkZ c556000LkZ2 = this.b;
                if (c556000LkZ2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inParam");
                    c556000LkZ2 = null;
                }
                int size = c556000LkZ2.LIZJ.size();
                while (i2 < size) {
                    if (i2 == 0) {
                        canvas.drawBitmap((Bitmap) ((ArrayList) this.c).get(i2), 0.0f, 0.0f, this.a);
                    } else {
                        Bitmap bitmap = (Bitmap) ((ArrayList) this.c).get(i2);
                        C556000LkZ c556000LkZ3 = this.b;
                        if (c556000LkZ3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inParam");
                            c556000LkZ3 = null;
                        }
                        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ3.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        C556000LkZ c556000LkZ4 = this.b;
                        if (c556000LkZ4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inParam");
                            c556000LkZ4 = null;
                        }
                        canvas.drawBitmap(bitmap, (fRoundToInt - c556000LkZ4.LIZLLL) * i2, 0.0f, this.a);
                    }
                    i2++;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C556000LkZ c556000LkZ5 = this.b;
        if (c556000LkZ5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inParam");
            c556000LkZ5 = null;
        }
        int size2 = c556000LkZ5.LIZJ.size();
        while (i2 < size2) {
            if (i2 == 0) {
                Bitmap bitmap2 = (Bitmap) ((ArrayList) this.c).get(i2);
                C556000LkZ c556000LkZ6 = this.b;
                if (c556000LkZ6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inParam");
                    c556000LkZ6 = null;
                }
                canvas.drawBitmap(bitmap2, 0.0f, (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ6.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2) - 1, this.a);
            } else {
                Bitmap bitmap3 = (Bitmap) ((ArrayList) this.c).get(i2);
                C556000LkZ c556000LkZ7 = this.b;
                if (c556000LkZ7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inParam");
                    c556000LkZ7 = null;
                }
                canvas.drawBitmap(bitmap3, (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ7.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2) - 1, 0.0f, this.a);
            }
            i2++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxAvatarQueueViewV2WithClip(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.a = paint;
        this.c = new ArrayList();
    }

    public static Bitmap LIZ(int i, Bitmap bitmap) {
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(1);
        Matrix matrix = new Matrix();
        float f = i;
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
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C556000LkZ c556000LkZ = this.b;
        if (c556000LkZ != null) {
            C556000LkZ c556000LkZ2 = null;
            if (c556000LkZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                c556000LkZ = null;
            }
            if (c556000LkZ.LIZIZ == DuxAvatarQueueShape.Queue) {
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                C556000LkZ c556000LkZ3 = this.b;
                if (c556000LkZ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inParam");
                    c556000LkZ3 = null;
                }
                int size3 = c556000LkZ3.LIZJ.size();
                C556000LkZ c556000LkZ4 = this.b;
                if (c556000LkZ4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inParam");
                    c556000LkZ4 = null;
                }
                int iRoundToInt = size3 * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ4.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                C556000LkZ c556000LkZ5 = this.b;
                if (c556000LkZ5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inParam");
                } else {
                    c556000LkZ2 = c556000LkZ5;
                }
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ2.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (getLayoutParams().width == -2 && getLayoutParams().height == -2) {
                    setMeasuredDimension(iRoundToInt, iRoundToInt2);
                } else if (getLayoutParams().width == -2) {
                    setMeasuredDimension(iRoundToInt, size2);
                } else {
                    if (getLayoutParams().height != -2) {
                        return;
                    }
                    setMeasuredDimension(size, iRoundToInt2);
                }
            }
        }
    }

    public static Bitmap LIZIZ(int i, int i2, Bitmap bitmap, int i3, DuxAvatarQueueShape duxAvatarQueueShape) {
        if (i == 0) {
            return LIZ(i2, bitmap);
        }
        Bitmap bitmapLIZ = LIZ(i2, bitmap);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapLIZ, tileMode, tileMode));
        float f = i2;
        float f2 = f / 2;
        canvas.drawCircle(f2, f2, f2, paint);
        paint.reset();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        int i4 = C555990LkY.LIZ[duxAvatarQueueShape.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                canvas.drawCircle(i3 - f2, f2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + f2, paint);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            throw new NoWhenBranchMatchedException();
        }
        canvas.drawCircle(0.0f, f, f2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
