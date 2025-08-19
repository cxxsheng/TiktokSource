package com.ss.android.ugc.aweme.template.text;

import X.C0XNL;
import X.C770860U5p;
import X.InterfaceC1360600lOx;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class TextLayerInputLayout extends KeyBoardLayout {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13016m;
    public Layer n;
    public Animator o;
    public Function2<? super Layer, ? super String, Unit> p;
    public final float q;
    public final Lazy r;
    public InterfaceC1360600lOx s;

    public int getLayoutRes() {
        return R.layout.__res_0x7f0d36f6;
    }

    public InterfaceC1360600lOx getInputLayoutListener() {
        return this.s;
    }

    public Layer getMInputLayer() {
        return this.n;
    }

    public Function2<Layer, String, Unit> getMResultUnit() {
        return this.p;
    }

    public Animator getMTextLayerAnimator() {
        return this.o;
    }

    public float getMTextLayerInputBottomSpaceHeight() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJIIJJI() {
        InterfaceC1360600lOx inputLayoutListener = getInputLayoutListener();
        if (inputLayoutListener != null) {
            inputLayoutListener.LIZJ(getMInputLayer());
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public IBinder getEditTextWindowToken() {
        return getMEditText().getWindowToken();
    }

    public AppCompatEditText getMEditText() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AppCompatEditText) value;
    }

    public FrameLayout getMFlInputMainContainer() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public ImageView getMInputCompleteIcon() {
        Object value = this.f13016m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public LinearLayout getMLlInputContainer() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public TextWatcher getMTextWatcher() {
        return (TextWatcher) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LIZIZ() {
        int length = 0;
        getMFlInputMainContainer().setVisibility(0);
        getMLlInputContainer().setTranslationY(getMTextLayerInputBottomSpaceHeight());
        AppCompatEditText mEditText = getMEditText();
        Layer mInputLayer = getMInputLayer();
        if (mInputLayer != null) {
            mEditText.setText(C770860U5p.LIZ(mInputLayer));
            Editable text = mEditText.getText();
            if (text != null) {
                length = text.length();
            }
            mEditText.setSelection(length);
            mEditText.addTextChangedListener(getMTextWatcher());
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJIIJ() {
        Layer mInputLayer;
        String string;
        Function2<Layer, String, Unit> mResultUnit = getMResultUnit();
        if (mResultUnit != null && (mInputLayer = getMInputLayer()) != null) {
            Editable text = getMEditText().getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            mResultUnit.invoke(mInputLayer, string);
        }
        InterfaceC1360600lOx inputLayoutListener = getInputLayoutListener();
        if (inputLayoutListener != null) {
            inputLayoutListener.LIZLLL(getMInputLayer());
        }
        setMResultUnit(null);
        setMInputLayer(null);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LIZ() {
        getMEditText().clearFocus();
        if (getMInputLayer() != null) {
            getMEditText().removeTextChangedListener(getMTextWatcher());
            Animator mTextLayerAnimator = getMTextLayerAnimator();
            if (mTextLayerAnimator != null) {
                mTextLayerAnimator.end();
            }
            if (getMLlInputContainer().getTranslationY() == getMTextLayerInputBottomSpaceHeight()) {
                getMFlInputMainContainer().setVisibility(8);
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMLlInputContainer(), (Property<LinearLayout, Float>) View.TRANSLATION_Y, getMLlInputContainer().getTranslationY(), getMTextLayerInputBottomSpaceHeight());
            objectAnimatorOfFloat.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lPf
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setMTextLayerAnimator(null);
                    this.a.getMFlInputMainContainer().setVisibility(8);
                }
            });
            objectAnimatorOfFloat.start();
            setMTextLayerAnimator(objectAnimatorOfFloat);
        }
    }

    public void setInputLayoutListener(InterfaceC1360600lOx interfaceC1360600lOx) {
        this.s = interfaceC1360600lOx;
    }

    public void setMInputLayer(Layer layer) {
        this.n = layer;
    }

    public void setMResultUnit(Function2<? super Layer, ? super String, Unit> function2) {
        this.p = function2;
    }

    public void setMTextLayerAnimator(Animator animator) {
        this.o = animator;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.tex.TextLayerInputLayout", "com_ss_android_ugc_aweme_template_text_TextLayerInputLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJI(int i) {
        if (getMInputLayer() == null) {
            return;
        }
        Animator mTextLayerAnimator = getMTextLayerAnimator();
        if (mTextLayerAnimator != null) {
            mTextLayerAnimator.end();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMLlInputContainer(), (Property<LinearLayout, Float>) View.TRANSLATION_Y, getMLlInputContainer().getTranslationY(), getMTextLayerInputBottomSpaceHeight() - i);
        objectAnimatorOfFloat.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lPg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setMTextLayerAnimator(null);
            }
        });
        objectAnimatorOfFloat.start();
        setMTextLayerAnimator(objectAnimatorOfFloat);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLayerInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 758));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 761));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 759));
        this.f13016m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 760));
        this.q = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aaa);
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 762));
        LayoutInflater.from(context).inflate(getLayoutRes(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMFlInputMainContainer(), new ACListenerS40S0100000_2(this, 4198));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMInputCompleteIcon(), new ACListenerS66S0100000_29(this, 50));
    }
}
