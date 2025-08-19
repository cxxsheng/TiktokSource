package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video;

import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC1651506Ry;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VideoButtonLayout extends LinearLayout {
    public static final int h = C357840Dtj.LIZ(44);
    public static final int i = C357840Dtj.LIZ(16);
    public static final int j = C357840Dtj.LIZ(20);
    public static final int k = C357840Dtj.LIZ(72);
    public final Paint a;
    public final RectF b;
    public final ImageView c;
    public final ImageView d;
    public int e;
    public int f;
    public InterfaceC1651506Ry g;

    public final void setCallback(InterfaceC1651506Ry interfaceC1651506Ry) {
        this.g = interfaceC1651506Ry;
    }

    public final void setAudioState(boolean z) {
        int i2;
        ImageView imageView = this.c;
        if (z) {
            i2 = R.drawable.__res_0x7f08043b;
        } else {
            i2 = R.drawable.__res_0x7f08043c;
        }
        imageView.setImageResource(i2);
    }

    public final void setPlayState(boolean z) {
        int i2;
        ImageView imageView = this.d;
        if (z) {
            i2 = R.drawable.__res_0x7f08043d;
        } else {
            i2 = R.drawable.__res_0x7f08043e;
        }
        imageView.setImageResource(i2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.vi.VideoButtonLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_video_VideoButtonLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final ViewGroup LIZ(boolean z) {
        int i2;
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(frameLayout.getContext());
        int i3 = i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i3);
        if (z) {
            i2 = 8388693;
        } else {
            i2 = 80;
        }
        layoutParams.gravity = i2;
        if (z) {
            layoutParams.rightMargin = C357840Dtj.LIZ(8);
        } else {
            layoutParams.leftMargin = C357840Dtj.LIZ(8);
        }
        layoutParams.bottomMargin = C357840Dtj.LIZ(2);
        frameLayout.addView(imageView, layoutParams);
        int i4 = h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(i4, i4));
        return frameLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.setColor(this.e);
        int i2 = j;
        float f = i2 / 2.0f;
        float f2 = k / 2.0f;
        float dpFloat = DimensUtilKt.getDpFloat(Double.valueOf(0.5d));
        this.a.setStyle(Paint.Style.FILL);
        this.b.set((getWidth() / 2.0f) - f2, getHeight() - i2, (getWidth() / 2.0f) + f2, getHeight());
        this.b.inset(dpFloat, dpFloat);
        canvas.drawRoundRect(this.b, f, f, this.a);
        float f3 = (-dpFloat) / 2;
        this.b.inset(f3, f3);
        this.a.setStrokeWidth(dpFloat);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setColor(this.f);
        canvas.drawRoundRect(this.b, f, f, this.a);
        this.a.setStyle(Paint.Style.FILL);
        this.a.setColor(872415231);
        canvas.drawLine(getWidth() / 2.0f, getHeight() - C357840Dtj.LIZ(17), getWidth() / 2.0f, getHeight() - C357840Dtj.LIZ(3), this.a);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(DimensUtilKt.getDpFloat(1));
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.a = paint;
        this.b = new RectF();
        this.e = 1461065763;
        this.f = 536870911;
        ViewGroup viewGroupLIZ = LIZ(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroupLIZ, new ACListenerS41S0100000_3(this, 247));
        View childAt = viewGroupLIZ.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.ImageView");
        this.c = (ImageView) childAt;
        addView(viewGroupLIZ);
        ViewGroup viewGroupLIZ2 = LIZ(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroupLIZ2, new ACListenerS41S0100000_3(this, 248));
        View childAt2 = viewGroupLIZ2.getChildAt(0);
        Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.ImageView");
        this.d = (ImageView) childAt2;
        addView(viewGroupLIZ2);
        setOrientation(0);
    }
}
