package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C566230M2o;
import X.C915890Zpg;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes6.dex */
public final class RollingDigitView extends FrameLayout {
    public static final int d = C915890Zpg.LIZIZ(22);
    public static final int e = C915890Zpg.LIZIZ(30);
    public static final float f = C915890Zpg.LIZ(20);
    public static final List<Integer> g = CollectionsKt__CollectionsJVMKt.shuffled(CollectionsKt___CollectionsKt.toList(new IntRange(0, 9)));
    public static final Lazy<Bitmap> h = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(120));
    public final ImageView a;
    public int b;
    public final Lazy c;

    private final Paint getGradientPaint() {
        return (Paint) this.c.getValue();
    }

    public final void setTo(int i) {
        this.b = i;
        this.a.setTranslationY(-C566230M2o.LIZ(i, 0));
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.RollingDigitView", "com_ss_android_ugc_aweme_feed_ui_RollingDigitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollingDigitView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        Lazy<Bitmap> lazy = h;
        imageView.setImageBitmap(lazy.getValue());
        this.a = imageView;
        addView(imageView, new FrameLayout.LayoutParams(lazy.getValue().getWidth(), lazy.getValue().getHeight()));
        setWillNotDraw(false);
        setLayerType(1, null);
        setTo(0);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(BuildConfig.VERSION_CODE));
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDrawForeground(canvas);
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight() * 0.2f, getGradientPaint());
        canvas.rotate(180.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight() * 0.2f, getGradientPaint());
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(d, e);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getGradientPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2 * 0.2f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), Shader.TileMode.CLAMP));
    }
}
