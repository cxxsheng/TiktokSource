package com.ss.android.ugc.aweme.im.business.notes;

import X.C0XNL;
import X.C1501905na;
import X.InterfaceC1406930mbg;
import X.InterfaceC1851510yAk;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MomentBubbleViewLayout extends FrameLayout {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10546m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10547t;
    public int u;
    public TextView v;
    public FrameLayout w;
    public ImageView x;
    public ImageView y;
    public InterfaceC1406930mbg z;

    private final void setBubbleTextViewHorizontalPadding(int i) {
        TextView textView = this.v;
        if (textView != null) {
            IMViewExtKt.LJII(textView, i);
            IMViewExtKt.LJ(textView, i);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.not8.MomentBubbleViewLayout", "com_ss_android_ugc_aweme_im_business_notes_MomentBubbleViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (str != null) {
            TextView textView = this.v;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.v;
            if (textView2 != null) {
                InterfaceC1851510yAk moment = PlatformAbility.LIZIZ.getMoment();
                Context context = textView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView2.setTextColor(moment.LJIJI(context, false));
            }
            TextView textView3 = this.v;
            if (textView3 != null) {
                textView3.setTextSize(0, this.n);
                if (Build.VERSION.SDK_INT >= 28) {
                    textView3.setLineHeight(this.o);
                } else {
                    setBubbleTextViewHorizontalPadding((this.o - this.n) / 2);
                }
            }
            ImageView imageView = this.x;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            int i = (this.g - this.c) - this.d;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getMoment().LJJIFFI(this.v, str, i)) {
                this.a = false;
                TextView textView4 = this.v;
                if (textView4 != null) {
                    textView4.setText(str);
                }
            } else {
                this.a = true;
                TextView textView5 = this.v;
                if (textView5 != null) {
                    textView5.setTextSize(0, this.p);
                    if (Build.VERSION.SDK_INT >= 28) {
                        textView5.setLineHeight(this.q);
                    } else {
                        setBubbleTextViewHorizontalPadding((this.q - this.p) / 2);
                    }
                }
                TextView textView6 = this.v;
                if (textView6 != null) {
                    textView6.setText(platformAbility.getMoment().LJJ(i, this.r, this.v, str));
                }
            }
        }
        if (this.a) {
            FrameLayout frameLayout = this.w;
            if (frameLayout != null && (layoutParams2 = frameLayout.getLayoutParams()) != null) {
                layoutParams2.width = this.g;
            }
        } else {
            FrameLayout frameLayout2 = this.w;
            if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
                layoutParams.width = -2;
            }
        }
        FrameLayout frameLayout3 = this.w;
        if (frameLayout3 != null) {
            frameLayout3.requestLayout();
        }
        TextView textView7 = this.v;
        if (textView7 != null) {
            textView7.requestLayout();
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentBubbleViewLayout(Context context, AttributeSet attributeSet) throws Throwable {
        int iLIZIZ;
        int iLIZIZ2;
        ViewGroup.LayoutParams layoutParams;
        Drawable drawable;
        ViewGroup.LayoutParams layoutParams2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a8b, this, true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402db, R.attr.__res_0x7f0402dc, R.attr.__res_0x7f0402dd, R.attr.__res_0x7f0402de, R.attr.__res_0x7f0402df, R.attr.__res_0x7f0402e0, R.attr.__res_0x7f0402e1, R.attr.__res_0x7f0402e2, R.attr.__res_0x7f0402e4, R.attr.__res_0x7f0402e5, R.attr.__res_0x7f0402e6, R.attr.__res_0x7f0402e7, R.attr.__res_0x7f0402e8, R.attr.__res_0x7f0402ed, R.attr.__res_0x7f0408e3, R.attr.__res_0x7f040924, R.attr.__res_0x7f040925, R.attr.__res_0x7f040946, R.attr.__res_0x7f040c5b, R.attr.__res_0x7f040c5c});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, C1501905na.LIZIZ(12));
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, C1501905na.LIZIZ(8));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, C1501905na.LIZIZ(8));
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, C1501905na.LIZIZ(6));
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, C1501905na.LIZIZ(6));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, C1501905na.LIZIZ(platformAbility.getMoment().LJJIJIL()));
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, C1501905na.LIZIZ(60));
        this.i = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, C1501905na.LIZIZ(44));
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, C1501905na.LIZIZ(76));
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, C1501905na.LIZIZ(13));
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, C1501905na.LIZIZ(18));
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, C1501905na.LIZIZ(11));
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, C1501905na.LIZIZ(14));
        this.r = typedArrayObtainStyledAttributes.getInt(14, 2);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, C1501905na.LIZIZ(44));
        this.f10546m = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, C1501905na.LIZIZ(5));
        this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, C1501905na.LIZIZ(platformAbility.getMoment().LJIJJLI()));
        this.f10547t = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.u = typedArrayObtainStyledAttributes.getColor(13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b85));
        typedArrayObtainStyledAttributes.recycle();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wav);
        this.w = frameLayout;
        if (frameLayout != null) {
            frameLayout.setPadding(this.c, this.e, this.d, this.f);
        }
        InterfaceC1851510yAk moment = platformAbility.getMoment();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        GradientDrawable gradientDrawableLJJJJL = moment.LJJJJL(this.b, context2);
        if (gradientDrawableLJJJJL != null) {
            FrameLayout frameLayout2 = this.w;
            if (frameLayout2 != null) {
                frameLayout2.setBackground(gradientDrawableLJJJJL);
            }
        } else {
            FrameLayout frameLayout3 = this.w;
            if (frameLayout3 != null) {
                frameLayout3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.im_bubble_new_moment_bg));
            }
        }
        if (this.i) {
            FrameLayout frameLayout4 = this.w;
            if (frameLayout4 != null && (layoutParams2 = frameLayout4.getLayoutParams()) != null) {
                layoutParams2.height = this.j;
            }
        } else {
            FrameLayout frameLayout5 = this.w;
            if (frameLayout5 != null) {
                frameLayout5.setMinimumHeight(this.k);
            }
        }
        FrameLayout frameLayout6 = this.w;
        if (frameLayout6 != null) {
            frameLayout6.setMinimumWidth(this.h);
        }
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ti_res_0x7f0ab4d3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1th_res_0x7f0ab4d2);
        this.x = imageView;
        if (imageView != null && (drawable = imageView.getDrawable()) != null) {
            InterfaceC1851510yAk moment2 = platformAbility.getMoment();
            Context context3 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            DrawableCompat.setTint(drawable, moment2.LJIJI(context3, false));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mol);
        this.y = imageView2;
        if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
            layoutParams.width = this.l;
            layoutParams.height = this.f10546m;
        }
        FrameLayout frameLayout7 = this.w;
        if (frameLayout7 != null) {
            frameLayout7.setElevation(this.s);
            LayoutParamsExtKt.LJ(this.s - C1501905na.LIZIZ(2), frameLayout7);
            if (this.f10547t) {
                iLIZIZ = this.s + C1501905na.LIZIZ(4);
            } else {
                iLIZIZ = this.s;
            }
            LayoutParamsExtKt.LIZLLL(iLIZIZ, frameLayout7);
            if (this.f10547t) {
                iLIZIZ2 = this.s + C1501905na.LIZIZ(4);
            } else {
                iLIZIZ2 = this.s;
            }
            LayoutParamsExtKt.setLayoutMarginEnd(frameLayout7, iLIZIZ2);
        }
        ImageView imageView3 = this.y;
        if (imageView3 != null) {
            imageView3.setElevation(this.s);
            LayoutParamsExtKt.setLayoutMarginBottom(imageView3, this.s);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            FrameLayout frameLayout8 = this.w;
            if (frameLayout8 != null) {
                frameLayout8.setOutlineAmbientShadowColor(this.u);
            }
            FrameLayout frameLayout9 = this.w;
            if (frameLayout9 != null) {
                frameLayout9.setOutlineSpotShadowColor(this.u);
            }
            ImageView imageView4 = this.y;
            if (imageView4 != null) {
                imageView4.setOutlineAmbientShadowColor(this.u);
            }
            ImageView imageView5 = this.y;
            if (imageView5 != null) {
                imageView5.setOutlineSpotShadowColor(this.u);
            }
        }
    }
}
