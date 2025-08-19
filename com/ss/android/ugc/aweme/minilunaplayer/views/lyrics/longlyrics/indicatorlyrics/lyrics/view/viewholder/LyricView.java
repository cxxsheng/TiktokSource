package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder;

import X.C0XNL;
import X.C1098904Bk;
import X.C1900440zRf;
import X.C21754619yH;
import X.C2198641AuZ;
import X.C2198981Av7;
import X.InterfaceC675090QTg;
import X.InterpolatorC299830BiM;
import Y.ACListenerS53S0100000_16;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricTextView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SentenceType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LyricView extends FrameLayout {
    public static final InterpolatorC299830BiM q = new InterpolatorC299830BiM(0.25f, 0.1f, 0.25f, 1.0f);
    public FrameLayout a;
    public LinearLayout b;
    public LyricTextView c;
    public LyricTextView d;
    public final Lazy e;
    public final Lazy f;
    public C2198641AuZ g;
    public InterfaceC675090QTg h;
    public LongLyricsTheme i;
    public ObjectAnimator j;
    public ObjectAnimator k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ConstraintLayout f11285m;
    public TextView n;
    public ImageView o;
    public boolean p;

    private final ValueAnimator getMZoomInAnimator() {
        return (ValueAnimator) this.e.getValue();
    }

    private final ValueAnimator getMZoomOutAnimator() {
        return (ValueAnimator) this.f.getValue();
    }

    public final void LIZIZ() {
        Object tag = getTag(R.id.tmh);
        if (!(tag instanceof Boolean)) {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, Boolean.TRUE)) {
            return;
        }
        setLyricViewZoomState(true);
        ValueAnimator mZoomInAnimator = getMZoomInAnimator();
        if (mZoomInAnimator != null) {
            mZoomInAnimator.cancel();
        }
        ValueAnimator mZoomOutAnimator = getMZoomOutAnimator();
        if (mZoomOutAnimator != null) {
            mZoomOutAnimator.cancel();
        }
        LyricTextView lyricTextView = this.c;
        if (lyricTextView != null) {
            lyricTextView.setTextColor(this.i.g);
        }
        LyricTextView lyricTextView2 = this.d;
        if (lyricTextView2 != null) {
            lyricTextView2.setTextColor(this.i.h);
        }
        ValueAnimator mZoomInAnimator2 = getMZoomInAnimator();
        if (mZoomInAnimator2 != null) {
            mZoomInAnimator2.start();
        }
    }

    public final void LIZJ() {
        Object tag = getTag(R.id.tmh);
        if (!(tag instanceof Boolean)) {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, Boolean.FALSE)) {
            return;
        }
        setLyricViewZoomState(false);
        ValueAnimator mZoomInAnimator = getMZoomInAnimator();
        if (mZoomInAnimator != null) {
            mZoomInAnimator.cancel();
        }
        ValueAnimator mZoomOutAnimator = getMZoomOutAnimator();
        if (mZoomOutAnimator != null) {
            mZoomOutAnimator.cancel();
        }
        LyricTextView lyricTextView = this.c;
        if (lyricTextView != null) {
            lyricTextView.setTextColor(this.i.i);
        }
        LyricTextView lyricTextView2 = this.d;
        if (lyricTextView2 != null) {
            lyricTextView2.setTextColor(this.i.i);
        }
        ValueAnimator mZoomOutAnimator2 = getMZoomOutAnimator();
        if (mZoomOutAnimator2 != null) {
            mZoomOutAnimator2.start();
        }
    }

    public void setListener(InterfaceC675090QTg interfaceC675090QTg) {
        this.h = interfaceC675090QTg;
    }

    private final void setLyricViewZoomState(boolean z) {
        setTag(R.id.tmh, Boolean.valueOf(z));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lon6.indicatorlyrics.lyr1.v.vie.LyricView", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_longlyrics_indicatorlyrics_lyrics_view_viewholder_LyricView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 875));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 876));
        Parcelable.Creator<LongLyricsTheme> creator = LongLyricsTheme.CREATOR;
        this.i = LongLyricsTheme.f11286J;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d281c, this, true);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tly);
        this.c = (LyricTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tlx);
        this.d = (LyricTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmo);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tlo);
        this.f11285m = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tlu);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tlv);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p2q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS53S0100000_16(this, 89));
    }

    public final void LIZ(C2198641AuZ lyricViewData) {
        String str;
        float f;
        Intrinsics.checkNotNullParameter(lyricViewData, "lyricViewData");
        this.g = lyricViewData;
        if (lyricViewData.LJIIIIZZ) {
            InterfaceC675090QTg interfaceC675090QTg = this.h;
            if (interfaceC675090QTg != null) {
                interfaceC675090QTg.ko0(this);
            }
            setLyricViewZoomState(true);
        } else {
            setLyricViewZoomState(false);
        }
        ValueAnimator mZoomInAnimator = getMZoomInAnimator();
        if (mZoomInAnimator != null) {
            mZoomInAnimator.cancel();
        }
        ValueAnimator mZoomOutAnimator = getMZoomOutAnimator();
        if (mZoomOutAnimator != null) {
            mZoomOutAnimator.cancel();
        }
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                int i = lyricViewData.LIZJ;
                LongLyricsTheme longLyricsTheme = this.i;
                layoutParams.height = (((i - longLyricsTheme.r) - longLyricsTheme.f11288t) - longLyricsTheme.f11287m) - longLyricsTheme.n;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        }
        LJ(lyricViewData);
        LyricTextView lyricTextView = this.c;
        if (lyricTextView != null) {
            lyricTextView.setTextAppearance(lyricTextView.getContext(), R.style.__res_0x7f1209e5);
            lyricTextView.setTextSize(0, this.i.d);
            lyricTextView.setText(lyricViewData.LJ.a);
            if (lyricViewData.LJIIIIZZ) {
                this.i.getClass();
                f = 1.0f;
            } else {
                LongLyricsTheme longLyricsTheme2 = this.i;
                f = longLyricsTheme2.e / longLyricsTheme2.d;
            }
            lyricTextView.setPivotX(0.0f);
            LongLyricsTheme longLyricsTheme3 = this.i;
            lyricTextView.setPivotY((lyricViewData.LIZJ * 0.5f) - (longLyricsTheme3.f11287m + longLyricsTheme3.r));
            lyricTextView.setScaleX(f);
            lyricTextView.setScaleY(f);
            C2198981Av7 c2198981Av7LIZLLL = LIZLLL(lyricViewData, false);
            if (c2198981Av7LIZLLL != null) {
                lyricTextView.LJIJJ(c2198981Av7LIZLLL);
            }
        }
        Sentence sentence = lyricViewData.LJI;
        if (sentence != null && (str = sentence.a) != null && str.length() != 0 && !Intrinsics.areEqual(str, lyricViewData.LJ.a)) {
            LyricTextView lyricTextView2 = this.d;
            if (lyricTextView2 != null) {
                C1900440zRf.LJII(lyricTextView2);
            }
            LyricTextView lyricTextView3 = this.d;
            if (lyricTextView3 != null) {
                lyricTextView3.setTextAppearance(lyricTextView3.getContext(), R.style.__res_0x7f1209e4);
                lyricTextView3.setTextSize(0, this.i.f);
                lyricTextView3.setText(str);
                C2198981Av7 c2198981Av7LIZLLL2 = LIZLLL(lyricViewData, true);
                if (c2198981Av7LIZLLL2 != null) {
                    lyricTextView3.LJIJJ(c2198981Av7LIZLLL2);
                    return;
                }
                return;
            }
            return;
        }
        LyricTextView lyricTextView4 = this.d;
        if (lyricTextView4 == null) {
            return;
        }
        lyricTextView4.setVisibility(8);
    }

    public final void LJ(C2198641AuZ c2198641AuZ) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        GradientDrawable gradientDrawable;
        if (!Intrinsics.areEqual(Boolean.valueOf(this.l), c2198641AuZ.LJIIJ) && c2198641AuZ.LJIIJ != null) {
            boolean z = true;
            boolean z2 = false;
            if (!this.p) {
                ConstraintLayout constraintLayout = this.f11285m;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                Drawable drawableLJ = C1900440zRf.LJ(R.drawable.__res_0x7f084be8);
                Drawable background = null;
                if ((drawableLJ instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableLJ) != null) {
                    gradientDrawable.setColor(this.i.l);
                }
                FrameLayout frameLayout = this.a;
                if (frameLayout != null) {
                    frameLayout.setBackground(drawableLJ);
                }
                FrameLayout frameLayout2 = this.a;
                if (frameLayout2 != null) {
                    background = frameLayout2.getBackground();
                }
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(background, "alpha", 0, 255);
                objectAnimatorOfInt.setDuration(200L);
                this.j = objectAnimatorOfInt;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f11285m, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                this.k = objectAnimatorOfFloat;
                this.p = true;
            }
            if (Intrinsics.areEqual(c2198641AuZ.LJIIJ, Boolean.TRUE)) {
                if (c2198641AuZ.LJFF != SentenceType.LYRIC_CONTRIBUTOR) {
                    z2 = true;
                }
                ObjectAnimator objectAnimator3 = this.j;
                if (objectAnimator3 != null) {
                    objectAnimator3.start();
                }
                if (z2 && (objectAnimator2 = this.k) != null) {
                    objectAnimator2.start();
                }
                this.l = true;
                long j = c2198641AuZ.LJ.b;
                TextView textView = this.n;
                if (textView != null) {
                    textView.setText(C21754619yH.LIZ(3, j));
                    return;
                }
                return;
            }
            this.l = false;
            if (c2198641AuZ.LJFF == SentenceType.LYRIC_CONTRIBUTOR) {
                z = false;
            }
            ObjectAnimator objectAnimator4 = this.j;
            if (objectAnimator4 != null) {
                objectAnimator4.reverse();
            }
            if (!z || (objectAnimator = this.k) == null) {
                return;
            }
            objectAnimator.reverse();
        }
    }

    public void setLyricsTheme(LongLyricsTheme lyricsTheme) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(lyricsTheme, "lyricsTheme");
        this.i = lyricsTheme;
        FrameLayout frameLayout2 = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (frameLayout2 != null) {
            layoutParams = frameLayout2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(lyricsTheme.q);
            marginLayoutParams.topMargin = lyricsTheme.r;
            marginLayoutParams.setMarginEnd(lyricsTheme.s);
            marginLayoutParams.bottomMargin = lyricsTheme.f11288t;
        }
        FrameLayout frameLayout3 = this.a;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, marginLayoutParams);
        }
        FrameLayout frameLayout4 = this.a;
        if (frameLayout4 != null) {
            frameLayout4.setPadding(lyricsTheme.o, lyricsTheme.f11287m, lyricsTheme.p, lyricsTheme.n);
        }
        if (lyricsTheme.A && (frameLayout = this.a) != null) {
            int i = lyricsTheme.z;
            float fLIZIZ = C1098904Bk.LIZIZ(5);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i);
            gradientDrawable.setCornerRadius(fLIZIZ);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable);
            frameLayout.setBackground(stateListDrawable);
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setTextColor(this.i.i);
        }
        ImageView imageView = this.o;
        if (imageView != null) {
            ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(this.i.i));
        }
    }

    public final C2198981Av7 LIZLLL(C2198641AuZ c2198641AuZ, boolean z) {
        Sentence sentence;
        int i;
        int iIntValue;
        if (z) {
            sentence = c2198641AuZ.LJI;
        } else {
            sentence = c2198641AuZ.LJ;
        }
        if (sentence == null) {
            return null;
        }
        boolean z2 = c2198641AuZ.LJIIIIZZ;
        Boolean bool = c2198641AuZ.LJIIJ;
        LongLyricsTheme longLyricsTheme = this.i;
        Integer num = longLyricsTheme.k;
        if (z) {
            if (c2198641AuZ.LJ.d != null) {
                i = longLyricsTheme.j;
            } else {
                i = longLyricsTheme.h;
            }
        } else {
            i = longLyricsTheme.g;
        }
        if (!z2 && Intrinsics.areEqual(bool, Boolean.TRUE) && num != null) {
            iIntValue = num.intValue();
        } else if (z) {
            iIntValue = this.i.j;
        } else {
            iIntValue = this.i.i;
        }
        return new C2198981Av7(sentence, iIntValue, i, c2198641AuZ.LJIIJJI, z2);
    }
}
