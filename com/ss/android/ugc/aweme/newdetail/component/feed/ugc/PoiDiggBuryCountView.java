package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes38.dex */
public final class PoiDiggBuryCountView extends LinearLayoutCompat {
    public ImageView a;
    public ImageSwitcher b;
    public TextView c;
    public TextView d;
    public LinearLayoutCompat e;
    public boolean f;
    public long g;
    public Drawable h;
    public int i;
    public int j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11434m;
    public float n;
    public int o;
    public boolean p;
    public long q;
    public Function1<? super Long, String> r;
    public long s;

    public final long getCount() {
        return this.q;
    }

    public final Function1<Long, String> getCountFormat() {
        return this.r;
    }

    public final long getCountSwitcherDuration() {
        return this.s;
    }

    public final Drawable getIcon() {
        return this.h;
    }

    public final int getIconMarginTop() {
        return this.j;
    }

    public final int getIconSize() {
        return this.i;
    }

    public final long getIconSwitcherDuration() {
        return this.g;
    }

    public final boolean getShowCount() {
        return this.l;
    }

    public final boolean getShowText() {
        return this.f11434m;
    }

    public final String getText() {
        return this.k;
    }

    public final int getTextCountColor() {
        return this.o;
    }

    public final float getTextCountSize() {
        return this.n;
    }

    public final boolean getUsingCountSwitcher() {
        return this.p;
    }

    public final boolean getUsingIconSwitcher() {
        return this.f;
    }

    public final ImageView getIconIv() {
        ImageView imageView = this.a;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconIv");
        return null;
    }

    public final ImageSwitcher getIconSwitcher() {
        ImageSwitcher imageSwitcher = this.b;
        if (imageSwitcher != null) {
            return imageSwitcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconSwitcher");
        return null;
    }

    public final void setCountSwitcherDuration(long j) {
        this.s = j;
    }

    public final void setIconSwitcherDuration(long j) {
        this.g = j;
    }

    public final void setCountFormat(Function1<? super Long, String> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.r = function1;
    }

    public final void setIconIv(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.a = imageView;
    }

    public final void setIconSwitcher(ImageSwitcher imageSwitcher) {
        Intrinsics.checkNotNullParameter(imageSwitcher, "<set-?>");
        this.b = imageSwitcher;
    }

    public final void setIcon(Drawable drawable) {
        LJ(drawable, this.h, false);
        this.h = drawable;
    }

    public final TextView LIZIZ(Context context) {
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, -1));
        textView.setTextSize(this.n);
        textView.setGravity(17);
        textView.setTextColor(this.o);
        return textView;
    }

    public final void setCount(long j) {
        if (this.l) {
            LIZJ(j, this.q, false);
        } else {
            LIZJ(j, this.q, true);
        }
        this.q = j;
    }

    public final void setShowCount(boolean z) {
        this.l = z;
        LIZLLL(z, this.p);
        LIZJ(this.q, 0L, true);
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.k = value;
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textTv");
            textView = null;
        }
        textView.setText(this.k);
    }

    public final void setTextCountSize(float f) {
        this.n = f;
        TextView textView = this.c;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textTv");
            textView = null;
        }
        textView.setTextSize(f);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countTv");
        } else {
            textView2 = textView3;
        }
        textView2.setTextSize(f);
    }

    public final void setUsingCountSwitcher(boolean z) {
        this.p = z;
        LIZLLL(this.l, z);
        LIZJ(this.q, 0L, true);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.PoiDiggBuryCountView", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiDiggBuryCountView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIconMarginTop(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams = getIconSwitcher().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getIconSwitcher(), marginLayoutParams2);
        }
        ViewGroup.LayoutParams layoutParams2 = getIconIv().getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getIconIv(), marginLayoutParams);
        }
        this.j = i;
    }

    public final void setIconSize(int i) {
        ViewGroup.LayoutParams layoutParams = getIconSwitcher().getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getIconSwitcher(), layoutParams);
        ViewGroup.LayoutParams layoutParams2 = getIconIv().getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getIconIv(), layoutParams2);
        this.i = i;
    }

    public final void setShowText(boolean z) {
        this.f11434m = z;
        TextView textView = null;
        if (z) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textTv");
            } else {
                textView = textView2;
            }
            textView.setVisibility(0);
            return;
        }
        TextView textView3 = this.c;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textTv");
        } else {
            textView = textView3;
        }
        textView.setVisibility(8);
    }

    public final void setTextCountColor(int i) {
        this.o = i;
        TextView textView = this.c;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textTv");
            textView = null;
        }
        textView.setTextColor(this.o);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countTv");
        } else {
            textView2 = textView3;
        }
        textView2.setTextColor(this.o);
    }

    public final void setUsingIconSwitcher(boolean z) {
        this.f = z;
        if (z) {
            getIconSwitcher().setVisibility(0);
            getIconIv().setVisibility(8);
        } else {
            getIconSwitcher().setVisibility(8);
            getIconIv().setVisibility(0);
        }
        LJ(this.h, null, true);
    }

    public final void LIZLLL(boolean z, boolean z2) {
        int i;
        LinearLayoutCompat linearLayoutCompat = this.e;
        TextView textView = null;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countSwitchGroup");
            linearLayoutCompat = null;
        }
        int i2 = 0;
        if (z && z2) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayoutCompat.setVisibility(i);
        TextView textView2 = this.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countTv");
        } else {
            textView = textView2;
        }
        if (!z || z2) {
            i2 = 8;
        }
        textView.setVisibility(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDiggBuryCountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = 300L;
        this.i = DimensUtilKt.LIZ(16);
        this.k = "";
        this.f11434m = true;
        this.n = 12.0f;
        this.o = ResourcesCompat.getColor(getResources(), R.color.__res_0x7f060245, null);
        this.r = (PoiDiggBuryCountView$countFormat$1) new Function1<Long, String>() { // from class: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiDiggBuryCountView$countFormat$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Long l) {
                return String.valueOf(Math.abs(l.longValue()));
            }
        };
        this.s = 300L;
        setClipChildren(false);
        setClipToPadding(false);
        setOrientation(0);
        setGravity(17);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d29b7, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.trm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setIconIv((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.trl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setIconSwitcher((ImageSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        ImageSwitcher iconSwitcher = getIconSwitcher();
        long j = this.g;
        final float f = 0.0f;
        final float f2 = 1.0f;
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2) { // from class: X.16FY
            @Override // android.view.animation.ScaleAnimation, android.view.animation.Animation
            public final void initialize(int i, int i2, int i3, int i4) {
                super.initialize(i3, i4, i3, i4);
            }
        };
        scaleAnimation.setDuration(j);
        iconSwitcher.setInAnimation(scaleAnimation);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(f2, f, f2, f) { // from class: X.16FY
            @Override // android.view.animation.ScaleAnimation, android.view.animation.Animation
            public final void initialize(int i, int i2, int i3, int i4) {
                super.initialize(i3, i4, i3, i4);
            }
        };
        scaleAnimation2.setDuration(j);
        iconSwitcher.setOutAnimation(scaleAnimation2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.trn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.trk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.trj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (LinearLayoutCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409b3, R.attr.__res_0x7f0409b4}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            String string = typedArrayObtainStyledAttributes.getString(1);
            setText(string != null ? string : "");
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setIcon(typedArrayObtainStyledAttributes.getDrawable(0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LJ(Drawable drawable, Drawable drawable2, boolean z) {
        if (Intrinsics.areEqual(drawable, drawable2) && !z) {
            return;
        }
        if (this.f) {
            if (z) {
                View currentView = getIconSwitcher().getCurrentView();
                Intrinsics.checkNotNull(currentView, "null cannot be cast to non-null type android.widget.ImageView");
                ((ImageView) currentView).setImageDrawable(drawable);
                return;
            }
            getIconSwitcher().setImageDrawable(drawable);
            return;
        }
        getIconIv().setImageDrawable(drawable);
    }

    public final void LIZJ(long j, long j2, boolean z) {
        boolean z2;
        float f;
        float f2;
        if (j == j2 && !z) {
            return;
        }
        if (this.p) {
            String strInvoke = this.r.invoke(Long.valueOf(j));
            String strInvoke2 = this.r.invoke(Long.valueOf(j2));
            int length = strInvoke.length();
            LinearLayoutCompat linearLayoutCompat = this.e;
            if (linearLayoutCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countSwitchGroup");
                linearLayoutCompat = null;
            }
            int childCount = linearLayoutCompat.getChildCount();
            if (length > childCount) {
                int i = length - childCount;
                for (int i2 = 0; i2 < i; i2++) {
                    LinearLayoutCompat linearLayoutCompat2 = this.e;
                    if (linearLayoutCompat2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countSwitchGroup");
                        linearLayoutCompat2 = null;
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TextSwitcher textSwitcher = new TextSwitcher(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textSwitcher, new ViewGroup.LayoutParams(-2, -1));
                    textSwitcher.addView(LIZIZ(context));
                    textSwitcher.addView(LIZIZ(context));
                    linearLayoutCompat2.addView(textSwitcher);
                }
            } else {
                LinearLayoutCompat linearLayoutCompat3 = this.e;
                if (linearLayoutCompat3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countSwitchGroup");
                    linearLayoutCompat3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayoutCompat3, 0, childCount - length);
            }
            for (int i3 = 0; i3 < length; i3++) {
                if (!Intrinsics.areEqual(StringsKt___StringsKt.getOrNull(strInvoke, i3), StringsKt___StringsKt.getOrNull(strInvoke2, i3))) {
                    LinearLayoutCompat linearLayoutCompat4 = this.e;
                    if (linearLayoutCompat4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countSwitchGroup");
                        linearLayoutCompat4 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayoutCompat4, i3);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.TextSwitcher");
                        TextSwitcher textSwitcher2 = (TextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        if (j > j2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        long j3 = this.s;
                        if (z2) {
                            f = 1.0f;
                        } else {
                            f = -1.0f;
                        }
                        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, f, 1, 0.0f);
                        translateAnimation.setDuration(j3);
                        textSwitcher2.setInAnimation(translateAnimation);
                        if (z2) {
                            f2 = -1.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, f2);
                        translateAnimation2.setDuration(j3);
                        textSwitcher2.setOutAnimation(translateAnimation2);
                        String strSubstring = strInvoke.substring(i3, i3 + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (z) {
                            textSwitcher2.setCurrentText(strSubstring);
                        } else {
                            textSwitcher2.setText(strSubstring);
                        }
                    }
                }
            }
            return;
        }
        TextView textView = this.d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countTv");
            textView = null;
        }
        textView.setText(this.r.invoke(Long.valueOf(j)));
    }
}
