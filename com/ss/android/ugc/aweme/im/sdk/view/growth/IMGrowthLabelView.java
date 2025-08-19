package com.ss.android.ugc.aweme.im.sdk.view.growth;

import X.C0OCZ;
import X.C0XNL;
import X.C1740710vI2;
import X.C20552415Nn;
import X.C619650OCa;
import X.C961740b1d;
import X.ViewOnLayoutChangeListenerC1864160yV9;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.streak.settings.ABImStreakLabelBgExpConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class IMGrowthLabelView extends LinearLayout {
    public final Context a;
    public final SimpleDraweeView b;
    public final NumberSlipTextView c;
    public int d;
    public int e;
    public C0OCZ f;
    public ViewOnLayoutChangeListenerC1864160yV9 g;
    public C619650OCa h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMGrowthLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ() {
        SimpleDraweeView simpleDraweeView = this.b;
        if (simpleDraweeView != null) {
            simpleDraweeView.removeOnLayoutChangeListener(this.g);
        }
        setBackground(null);
        NumberSlipTextView numberSlipTextView = this.c;
        if (numberSlipTextView != null) {
            numberSlipTextView.setBackground(null);
        }
        this.g = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0yV9, android.view.View$OnLayoutChangeListener] */
    public final void LIZIZ() {
        NumberSlipTextView numberSlipTextView = this.c;
        if (numberSlipTextView != null) {
            numberSlipTextView.setTextSize(2, 11.0f);
        }
        SimpleDraweeView simpleDraweeView = this.b;
        if (simpleDraweeView != null) {
            simpleDraweeView.removeOnLayoutChangeListener(this.g);
        }
        ?? r1 = new View.OnLayoutChangeListener() { // from class: X.0yV9
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int height;
                int width;
                IMGrowthLabelView iMGrowthLabelView = this.a;
                Context context = iMGrowthLabelView.a;
                SimpleDraweeView simpleDraweeView2 = iMGrowthLabelView.b;
                if (simpleDraweeView2 != null) {
                    height = simpleDraweeView2.getHeight();
                } else {
                    height = 0;
                }
                SimpleDraweeView simpleDraweeView3 = this.a.b;
                if (simpleDraweeView3 != null) {
                    width = simpleDraweeView3.getWidth();
                } else {
                    width = 0;
                }
                iMGrowthLabelView.LIZJ(context, height, width, false);
            }
        };
        this.g = r1;
        SimpleDraweeView simpleDraweeView2 = this.b;
        if (simpleDraweeView2 != 0) {
            simpleDraweeView2.addOnLayoutChangeListener(r1);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0yV8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int height;
                IMGrowthLabelView iMGrowthLabelView = this.a;
                Context context = iMGrowthLabelView.a;
                SimpleDraweeView simpleDraweeView3 = iMGrowthLabelView.b;
                int width = 0;
                if (simpleDraweeView3 != null) {
                    height = simpleDraweeView3.getHeight();
                } else {
                    height = 0;
                }
                SimpleDraweeView simpleDraweeView4 = this.a.b;
                if (simpleDraweeView4 != null) {
                    width = simpleDraweeView4.getWidth();
                }
                iMGrowthLabelView.LIZJ(context, height, width, true);
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.gro3.IMGrowthLabelView", "com_ss_android_ugc_aweme_im_sdk_view_growth_IMGrowthLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IMGrowthLabelView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = context;
        this.h = C20552415Nn.LIZ().LIZ();
        LinearLayout.inflate(context, R.layout.__res_0x7f0d18be, this);
        this.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n6e);
        this.c = (NumberSlipTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k78);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0OCZ, android.graphics.drawable.Drawable] */
    public final void LIZJ(Context context, int i, int i2, boolean z) {
        int i3;
        C0OCZ c0ocz;
        if (i != 0 && i2 != 0) {
            if (i == this.e && i2 == this.d) {
                if (z && (c0ocz = this.f) != null) {
                    setBackground(c0ocz);
                    return;
                }
                return;
            }
            if (this.h.LIZ) {
                i3 = R.color.__res_0x7f061adf;
            } else {
                i3 = R.color.__res_0x7f061add;
            }
            if (context == null) {
                context = C1740710vI2.LIZJ();
            }
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3);
            C961740b1d c961740b1d = (C961740b1d) ABImStreakLabelBgExpConfig.LIZIZ.getValue();
            StreakUIConfigParams.Companion.getClass();
            final int i4 = i2 / 2;
            final int iDp2px = UnitUtils.dp2px(c961740b1d.LIZ()) + ((int) ((i - UnitUtils.dp2px(StreakUIConfigParams.DEFAULT_PARAMS.getIconHeight())) * 0.9d));
            final C619650OCa c619650OCa = this.h;
            ?? r3 = new Drawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, i4, iDp2px, c619650OCa) { // from class: X.0OCZ
                public final int LIZ;
                public final int LIZIZ;
                public final int LIZJ;
                public final C619650OCa LIZLLL;
                public final Path LJ;
                public final Paint LJFF;
                public final RectF LJI;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i5) {
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    C619650OCa c619650OCa2 = this.LIZLLL;
                    int[] iArr = c619650OCa2.LJ;
                    int i5 = iArr[0];
                    int i6 = iArr[1];
                    int i7 = iArr[2];
                    int i8 = iArr[3];
                    int i9 = c619650OCa2.LIZIZ;
                    this.LJFF.setColor(this.LIZ);
                    Rect bounds = getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    if (this.LIZLLL.LIZLLL) {
                        this.LJI.set(bounds.left + this.LIZIZ, ((bounds.bottom - bounds.top) - this.LIZJ) / 2, bounds.right, r11 + r10);
                    } else {
                        this.LJI.set(bounds.left + this.LIZIZ, i9, bounds.right, this.LIZJ);
                    }
                    this.LJ.reset();
                    Path path = this.LJ;
                    RectF rectF = this.LJI;
                    path.moveTo(rectF.left, rectF.top - i5);
                    Path path2 = this.LJ;
                    RectF rectF2 = this.LJI;
                    float f = rectF2.left;
                    float f2 = rectF2.top;
                    float f3 = i5 * 2;
                    path2.arcTo(new RectF(f, f2, f + f3, f3 + f2), -180.0f, 90.0f);
                    Path path3 = this.LJ;
                    RectF rectF3 = this.LJI;
                    path3.lineTo(rectF3.right - i6, rectF3.top);
                    Path path4 = this.LJ;
                    RectF rectF4 = this.LJI;
                    float f4 = rectF4.right;
                    float f5 = i6 * 2;
                    float f6 = rectF4.top;
                    path4.arcTo(new RectF(f4 - f5, f6, f4, f5 + f6), -90.0f, 90.0f);
                    Path path5 = this.LJ;
                    RectF rectF5 = this.LJI;
                    path5.lineTo(rectF5.right, rectF5.bottom - i7);
                    Path path6 = this.LJ;
                    RectF rectF6 = this.LJI;
                    float f7 = rectF6.right;
                    float f8 = i7 * 2;
                    float f9 = rectF6.bottom;
                    path6.arcTo(new RectF(f7 - f8, f9 - f8, f7, f9), 0.0f, 90.0f);
                    Path path7 = this.LJ;
                    RectF rectF7 = this.LJI;
                    path7.lineTo(rectF7.left + i8, rectF7.bottom);
                    Path path8 = this.LJ;
                    RectF rectF8 = this.LJI;
                    float f10 = rectF8.left;
                    float f11 = rectF8.bottom;
                    float f12 = i8 * 2;
                    path8.arcTo(new RectF(f10, f11 - f12, f12 + f10, f11), 90.0f, 90.0f);
                    this.LJ.close();
                    canvas.drawPath(this.LJ, this.LJFF);
                }

                {
                    Intrinsics.checkNotNullParameter(c619650OCa, "viewConfig");
                    this.LIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    this.LIZIZ = i4;
                    this.LIZJ = iDp2px;
                    this.LIZLLL = c619650OCa;
                    this.LJ = new Path();
                    this.LJFF = new Paint(1);
                    this.LJI = new RectF();
                }
            };
            this.f = r3;
            setBackground(r3);
            NumberSlipTextView numberSlipTextView = this.c;
            if (numberSlipTextView != null) {
                IMViewExtKt.LIZJ(numberSlipTextView, this.h.LIZJ);
            }
            NumberSlipTextView numberSlipTextView2 = this.c;
            if (numberSlipTextView2 != null) {
                numberSlipTextView2.setPadding(0, 0, 3, 0);
            }
            this.e = i;
            this.d = i2;
        }
    }
}
