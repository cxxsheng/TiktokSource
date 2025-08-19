package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view;

import O.O;
import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class AlienCardTemplateInteractionView extends LinearLayout {
    public final DuxTextView a;
    public final SmartImageView b;
    public final int c;
    public final Lazy d;
    public final int e;
    public final int f;

    public final int getActActionColor() {
        return this.f;
    }

    public final int getActDislikeColor() {
        return this.e;
    }

    public final DuxTextView getTextView() {
        return this.a;
    }

    private final GradientDrawable getLayoutBackground() {
        return (GradientDrawable) this.d.getValue();
    }

    public final void setButtonColor(int i) {
        getLayoutBackground().setColor(i);
    }

    public final void setTextColor(int i) {
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setTextColor(i);
        }
    }

    public final void setTextSize(float f) {
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setTextSize(1, f);
        }
    }

    public final void setIconFromUrl(String str) {
        if (str == null) {
            return;
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0WkE
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                SmartImageView smartImageView2 = this.LIZIZ.b;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(8);
                }
            }
        });
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            int length = text.length();
            int i = this.c;
            if (length > i) {
                text = text.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(text, "substring(...)");
            }
            duxTextView.setText(text);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.ali14", "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_view_AlienCardTemplateInteractionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIcon(Object obj) {
        if (obj == null) {
            return;
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        try {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(obj);
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0WkD
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    SmartImageView smartImageView2 = this.LIZIZ.b;
                    if (smartImageView2 != null) {
                        smartImageView2.setVisibility(8);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.ali14", "seic", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "ACTInteractionView", O.C("setIcon error:", e.getMessage()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateInteractionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 8;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 323));
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        float f = 24;
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        smartImageView.setActualImageScaleType(ScaleType.CENTER);
        this.b = smartImageView;
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setTextColor(-1);
        duxTextView.setTextSize(1, 15.0f);
        duxTextView.setTypeface(Typeface.create("PingFang SC", 0));
        duxTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTextView.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        float f2 = 13;
        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
        this.a = duxTextView;
        addView(smartImageView);
        addView(duxTextView);
        setBackground(getLayoutBackground());
    }
}
