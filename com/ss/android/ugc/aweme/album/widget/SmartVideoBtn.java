package com.ss.android.ugc.aweme.album.widget;

import X.C0XNL;
import X.C676380QYf;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SmartVideoBtn extends LinearLayout {
    public Map<Integer, View> a;
    public final Lazy b;
    public final LinkedList<Runnable> c;
    public Function0<Unit> d;
    public boolean e;
    public Function1<? super Boolean, Unit> f;

    private final C676380QYf getSmartVideoEntranceKeva() {
        return (C676380QYf) this.b.getValue();
    }

    public final void LJFF() {
        if (!this.e) {
            this.c.add(new Runnable() { // from class: X.0QOG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF();
                }
            });
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f080d64);
        ((ImageView) LIZ(R.id.ymf)).setImageResource(R.drawable.__res_0x7f08343b);
        ((TextView) LIZ(R.id.ymh)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
    }

    public final void LIZLLL() {
        if (!this.e) {
            this.c.add(new Runnable() { // from class: X.0QOE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL();
                }
            });
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f080d66);
        ((TextView) LIZ(R.id.ymh)).setTextColor(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f06055d));
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.ymf).getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.width = (int) UIUtils.dip2Px(getContext(), 18.0f);
        layoutParams.height = (int) UIUtils.dip2Px(getContext(), 18.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.ymf), layoutParams);
        ((ImageView) LIZ(R.id.ymf)).setImageResource(R.drawable.__res_0x7f080c68);
    }

    public final void LJ() {
        if (!this.e) {
            this.c.add(new Runnable() { // from class: X.0Bpa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            });
            return;
        }
        if (isEnabled() && !getSmartVideoEntranceKeva().LIZ.getBoolean("smart_video_btn_flash", false)) {
            getSmartVideoEntranceKeva().LIZ.storeBoolean("smart_video_btn_flash", true);
            ((LottieAnimationView) LIZ(R.id.ymg)).removeAllAnimatorListeners();
            ((LottieAnimationView) LIZ(R.id.ymg)).setImageAssetsFolder("images/");
            ((LottieAnimationView) LIZ(R.id.ymg)).setAnimation("smart_video_btn_flash.json");
            ((LottieAnimationView) LIZ(R.id.ymg)).setRepeatCount(1);
            ((LottieAnimationView) LIZ(R.id.ymg)).playAnimation();
        }
    }

    public final void setEnableChangeCallBack(Function1<? super Boolean, Unit> enableCallback) {
        Intrinsics.checkNotNullParameter(enableCallback, "enableCallback");
        this.f = enableCallback;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.setEnabled(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (isInEditMode()) {
            super.setVisibility(i);
            return;
        }
        if (i == 0) {
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
            this.d = null;
        }
        super.setVisibility(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.sma90", "com_ss_android_ugc_aweme_album_widget_SmartVideoBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSmartVideoBtnEnable(final boolean z) {
        if (!this.e) {
            this.c.add(new Runnable() { // from class: X.0QOF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setSmartVideoBtnEnable(z);
                }
            });
            return;
        }
        setEnabled(z);
        LIZ(R.id.ymf).setEnabled(z);
        ((TextView) LIZ(R.id.ymh)).setEnabled(z);
    }

    public final void LIZIZ(final boolean z) {
        if (!this.e) {
            this.c.add(new Runnable() { // from class: X.0QOf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(z);
                }
            });
            return;
        }
        if (z) {
            setBackgroundResource(R.drawable.__res_0x7f080d67);
            ((ImageView) LIZ(R.id.ymf)).setImageResource(R.drawable.__res_0x7f080c6b);
            ((TextView) LIZ(R.id.ymh)).setTextColor(getResources().getColorStateList(R.color.__res_0x7f06055d));
        } else {
            setBackgroundResource(R.drawable.__res_0x7f080d63);
            ((ImageView) LIZ(R.id.ymf)).setImageResource(R.drawable.__res_0x7f080c6a);
            ((TextView) LIZ(R.id.ymh)).setTextColor(getResources().getColorStateList(R.color.__res_0x7f06055e));
        }
    }

    public final void LIZJ(AttributeSet attributeSet) throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3549, this, true);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040acb});
                if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
                    LJFF();
                } else {
                    setBackgroundResource(R.drawable.__res_0x7f080d63);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.sma90", "inv", "java/lang/Exception", ProfileManager.VERSION);
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            setOrientation(0);
            setGravity(17);
            ((TextView) LIZ(R.id.ymh)).setText(getContext().getString(R.string.__res_0x7f112231));
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartVideoBtn(Context context, final AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(143));
        LinkedList<Runnable> linkedList = new LinkedList<>();
        this.c = linkedList;
        if (getVisibility() != 0) {
            linkedList.addFirst(new Runnable() { // from class: X.0QYe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.LIZJ(attributeSet);
                }
            });
            this.d = new ALambdaS847S0100000_16(this, 244);
        } else {
            this.e = true;
            LIZJ(attributeSet);
        }
        setVisibility(getVisibility());
    }
}
