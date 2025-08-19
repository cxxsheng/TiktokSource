package com.ss.android.ugc.aweme.closefriends.notes.view;

import X.C0XNL;
import X.C1072340du1;
import X.C1501905na;
import X.C1853010yDA;
import X.C845930X0i;
import X.InterfaceC1406930mbg;
import X.InterfaceC2207908eA;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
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
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.usercenter.model.NotesType;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class MomentNotesBubbleView extends FrameLayout implements InterfaceC2207908eA {
    public static final Lambda C;
    public ImageView A;
    public InterfaceC1406930mbg B;
    public final String a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8932m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final String f8933t;
    public int u;
    public boolean v;
    public int w;
    public TextView x;
    public FrameLayout y;
    public ImageView z;

    static {
        AFLambdaS429S0000000_16 aFLambdaS429S0000000_16;
        if (IMMessageTabBigFontOpt.LIZ()) {
            aFLambdaS429S0000000_16 = AFLambdaS449S0000000_36.get$arr$(4);
        } else {
            aFLambdaS429S0000000_16 = AFLambdaS429S0000000_16.get$arr$(3);
        }
        C = aFLambdaS429S0000000_16;
    }

    private final void setBubbleTextViewHorizontalPadding(int i) {
        TextView textView = this.x;
        if (textView != null) {
            C1072340du1.LJ(textView, i);
            C1072340du1.LIZ(textView, i);
        }
    }

    @Override // X.InterfaceC2207908eA
    public final void LIZIZ(float f) {
        setAlpha(f);
        setScaleX(f);
        setScaleY(f);
    }

    @Override // X.InterfaceC2207908eA
    public final void LIZJ(boolean z) {
        float f;
        float f2;
        setVisibility(0);
        float f3 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        setAlpha(f);
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        setScaleX(f2);
        if (!z) {
            f3 = 1.0f;
        }
        setScaleY(f3);
    }

    @Override // X.InterfaceC2207908eA
    public final void LIZ(boolean z) {
        float f;
        float f2;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        setAlpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        setScaleX(f2);
        if (!z) {
            f3 = 0.0f;
        }
        setScaleY(f3);
        if (!z) {
            setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.not8.v.MomentNotesBubbleView", "com_ss_android_ugc_aweme_closefriends_notes_view_MomentNotesBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    public MomentNotesBubbleView(Context context, AttributeSet attributeSet) throws Throwable {
        int iLIZIZ;
        int iLIZIZ2;
        ViewGroup.LayoutParams layoutParams;
        Drawable drawable;
        ViewGroup.LayoutParams layoutParams2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "MomentBubbleViewLayout";
        this.j = true;
        this.f8933t = "…";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d108b, this, true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402db, R.attr.__res_0x7f0402dc, R.attr.__res_0x7f0402dd, R.attr.__res_0x7f0402de, R.attr.__res_0x7f0402df, R.attr.__res_0x7f0402e0, R.attr.__res_0x7f0402e1, R.attr.__res_0x7f0402e2, R.attr.__res_0x7f0402e4, R.attr.__res_0x7f0402e5, R.attr.__res_0x7f0402e6, R.attr.__res_0x7f0402e7, R.attr.__res_0x7f0402e8, R.attr.__res_0x7f0402ed, R.attr.__res_0x7f0408e3, R.attr.__res_0x7f040924, R.attr.__res_0x7f040925, R.attr.__res_0x7f040946, R.attr.__res_0x7f040c5b, R.attr.__res_0x7f040c5c});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, C1501905na.LIZIZ(12));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, C1501905na.LIZIZ(8));
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, C1501905na.LIZIZ(8));
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, C1501905na.LIZIZ(6));
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, C1501905na.LIZIZ(6));
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, C1501905na.LIZIZ(C1853010yDA.LIZ().LIZJ()));
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, C1501905na.LIZIZ(62));
        this.j = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, C1501905na.LIZIZ(44));
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, C1501905na.LIZIZ(76));
        ?? r6 = C;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, ((Number) r6.invoke(13, context2)).intValue());
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, C1501905na.LIZIZ(18));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, ((Number) r6.invoke(11, context3)).intValue());
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, C1501905na.LIZIZ(14));
        this.s = typedArrayObtainStyledAttributes.getInt(14, 2);
        this.f8932m = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, C1501905na.LIZIZ(44));
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, C1501905na.LIZIZ(5));
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, C1501905na.LIZIZ(C1853010yDA.LIZ().LIZ()));
        this.v = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.w = typedArrayObtainStyledAttributes.getColor(13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0607fb));
        typedArrayObtainStyledAttributes.recycle();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wav);
        this.y = frameLayout;
        if (frameLayout != null) {
            frameLayout.setPadding(this.d, this.f, this.e, this.g);
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        GradientDrawable gradientDrawableLIZ = C845930X0i.LIZ(this.c, context4);
        if (gradientDrawableLIZ != null) {
            FrameLayout frameLayout2 = this.y;
            if (frameLayout2 != null) {
                frameLayout2.setBackground(gradientDrawableLIZ);
            }
        } else {
            FrameLayout frameLayout3 = this.y;
            if (frameLayout3 != null) {
                frameLayout3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081d38));
            }
        }
        if (this.j) {
            FrameLayout frameLayout4 = this.y;
            if (frameLayout4 != null && (layoutParams2 = frameLayout4.getLayoutParams()) != null) {
                layoutParams2.height = this.k;
            }
        } else {
            FrameLayout frameLayout5 = this.y;
            if (frameLayout5 != null) {
                frameLayout5.setMinimumHeight(this.l);
            }
        }
        FrameLayout frameLayout6 = this.y;
        if (frameLayout6 != null) {
            frameLayout6.setMinimumWidth(this.i);
        }
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ti_res_0x7f0ab4d3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1th_res_0x7f0ab4d2);
        this.z = imageView;
        if (imageView != null && (drawable = imageView.getDrawable()) != null) {
            Context context5 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            DrawableCompat.setTint(drawable, C845930X0i.LIZIZ(context5, false));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mol);
        this.A = imageView2;
        if (imageView2 != null) {
            try {
                imageView2.setBackgroundResource(R.drawable.__res_0x7f081dc9);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.not8.v.MomentNotesBubbleView", "initBubbleArrowBackground", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
        ImageView imageView3 = this.A;
        if (imageView3 != null && (layoutParams = imageView3.getLayoutParams()) != null) {
            layoutParams.width = this.f8932m;
            layoutParams.height = this.n;
        }
        FrameLayout frameLayout7 = this.y;
        if (frameLayout7 != null) {
            frameLayout7.setElevation(this.u);
            LayoutParamExtensionsKt.LJII(this.u - C1501905na.LIZIZ(2), frameLayout7);
            if (this.v) {
                iLIZIZ = this.u + C1501905na.LIZIZ(4);
            } else {
                iLIZIZ = this.u;
            }
            LayoutParamExtensionsKt.LJI(iLIZIZ, frameLayout7);
            if (this.v) {
                iLIZIZ2 = this.u + C1501905na.LIZIZ(4);
            } else {
                iLIZIZ2 = this.u;
            }
            LayoutParamExtensionsKt.LJ(frameLayout7, iLIZIZ2);
        }
        ImageView imageView4 = this.A;
        if (imageView4 != null) {
            imageView4.setElevation(this.u);
            LayoutParamExtensionsKt.setLayoutMarginBottom(imageView4, this.u);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            FrameLayout frameLayout8 = this.y;
            if (frameLayout8 != null) {
                frameLayout8.setOutlineAmbientShadowColor(this.w);
            }
            FrameLayout frameLayout9 = this.y;
            if (frameLayout9 != null) {
                frameLayout9.setOutlineSpotShadowColor(this.w);
            }
            ImageView imageView5 = this.A;
            if (imageView5 != null) {
                imageView5.setOutlineAmbientShadowColor(this.w);
            }
            ImageView imageView6 = this.A;
            if (imageView6 != null) {
                imageView6.setOutlineSpotShadowColor(this.w);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    public final void LIZLLL(Integer num, String str, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBubbleContent and textContent = ");
        sb.append(str);
        sb.append(", isPublishBubble = ");
        sb.append(z);
        Log.d(str2, StringBuilderCache.release(sb));
        if (z) {
            ImageView imageView = this.z;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = this.x;
            if (textView != null) {
                textView.setVisibility(0);
                TextView textView2 = this.x;
                if (textView2 != null) {
                    Context context = textView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView2.setTextColor(C845930X0i.LIZIZ(context, true));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("喊话");
                sb2.append(this.f8933t);
                textView.setText(StringBuilderCache.release(sb2));
                ?? r3 = C;
                Intrinsics.checkNotNullExpressionValue(textView.getContext(), "getContext(...)");
                textView.setTextSize(0, ((Number) r3.invoke(14, r0)).intValue());
            }
            this.b = false;
        } else if (str != null) {
            TextView textView3 = this.x;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.x;
            if (textView4 != null) {
                Context context2 = textView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView4.setTextColor(C845930X0i.LIZIZ(context2, false));
            }
            TextView textView5 = this.x;
            if (textView5 != null) {
                textView5.setTextSize(0, this.o);
                if (Build.VERSION.SDK_INT >= 28) {
                    textView5.setLineHeight(this.p);
                } else {
                    setBubbleTextViewHorizontalPadding((this.p - this.o) / 2);
                }
            }
            ImageView imageView2 = this.z;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            int i = (this.h - this.d) - this.e;
            int value = NotesType.TYPE_AUDIO.getValue();
            if (num != null && num.intValue() == value) {
                this.b = false;
                TextView textView6 = this.x;
                if (textView6 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    int iLIZIZ = DimensUtilKt.LIZIZ(19);
                    int iLIZIZ2 = DimensUtilKt.LIZIZ(16);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.TextPrimary);
                    Drawable drawable = ContextCompat.getDrawable(context3, R.drawable.__res_0x7f081d66);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        Drawable drawableMutate = drawable.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                        DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        drawableMutate.setBounds(0, 0, iLIZIZ, iLIZIZ2);
                        CenterImageSpan centerImageSpan = new CenterImageSpan(drawableMutate);
                        centerImageSpan.a = iLIZIZ;
                        centerImageSpan.b = iLIZIZ2;
                        WeakReference<Drawable> weakReference = centerImageSpan.e;
                        if (weakReference != null) {
                            weakReference.clear();
                        }
                        centerImageSpan.LIZ(DimensUtilKt.LIZIZ(0), DimensUtilKt.LIZIZ(3));
                        SpannableString spannableString = new SpannableString(" ");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerImageSpan, 0, 1, 33);
                        spannableStringBuilder.append((CharSequence) spannableString);
                    }
                    spannableStringBuilder.append((CharSequence) str);
                    textView6.setText(spannableStringBuilder);
                }
            } else if (C845930X0i.LIZLLL(this.x, str, i)) {
                this.b = false;
                TextView textView7 = this.x;
                if (textView7 != null) {
                    textView7.setText(str);
                }
            } else {
                this.b = true;
                TextView textView8 = this.x;
                if (textView8 != null) {
                    textView8.setTextSize(0, this.q);
                    if (Build.VERSION.SDK_INT >= 28) {
                        textView8.setLineHeight(this.r);
                    } else {
                        setBubbleTextViewHorizontalPadding((this.r - this.q) / 2);
                    }
                }
                TextView textView9 = this.x;
                if (textView9 != null) {
                    textView9.setText(C845930X0i.LIZJ(textView9, str, i, this.s, !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIIIIZZ()));
                }
            }
        }
        if (this.b) {
            FrameLayout frameLayout = this.y;
            if (frameLayout != null && (layoutParams2 = frameLayout.getLayoutParams()) != null) {
                layoutParams2.width = this.h;
            }
        } else {
            FrameLayout frameLayout2 = this.y;
            if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
                layoutParams.width = -2;
            }
        }
        FrameLayout frameLayout3 = this.y;
        if (frameLayout3 != null) {
            frameLayout3.requestLayout();
        }
        TextView textView10 = this.x;
        if (textView10 != null) {
            textView10.requestLayout();
        }
        requestLayout();
    }
}
