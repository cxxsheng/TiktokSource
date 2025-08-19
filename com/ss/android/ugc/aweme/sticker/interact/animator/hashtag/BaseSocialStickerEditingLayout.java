package com.ss.android.ugc.aweme.sticker.interact.animator.hashtag;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C01HL;
import X.C0T36;
import X.C0XNL;
import X.C703150RbK;
import X.InterfaceC743060Syb;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use MentionStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "MentionStickerEditComponent", imports = {}))
/* loaded from: classes11.dex */
public abstract class BaseSocialStickerEditingLayout<T> extends FrameLayout {
    public StyleTextView a;
    public FrameLayout b;
    public BaseSocialStickerInputView<T> c;
    public C01HL d;
    public C01HL e;
    public Animator f;
    public PointF g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public final Lazy l;

    public void LIZIZ(ViewGroup viewGroup) {
    }

    public final InterfaceC743060Syb<T> getMEditingListener() {
        return null;
    }

    public final void setMEditingListener(InterfaceC743060Syb<T> interfaceC743060Syb) {
    }

    public void setSearchListMarginBottom(int i) {
    }

    public void setSearchListViewVisibility(int i) {
    }

    public final C01HL getClickSrcAnimatorInfo() {
        return this.d;
    }

    public final PointF getDeltaPointF() {
        return this.g;
    }

    public final C01HL getEditDstAnimatorInfo() {
        return this.e;
    }

    public final int getMEditState() {
        return this.j;
    }

    public final BaseSocialStickerInputView<T> getMInputView() {
        return this.c;
    }

    public final boolean getMIsDismissing() {
        return this.i;
    }

    public final boolean getMIsEditing() {
        return this.h;
    }

    public final int getMKeyboardHeight() {
        return this.k;
    }

    public final Animator getModifyAnimator() {
        return this.f;
    }

    public final Typeface getCustomTypeface() {
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String typefaceName = getTypefaceName();
        c0t36LJIIIIZZ.getClass();
        return C0T36.LJIIJJI(typefaceName);
    }

    public String getCustomTypefaceName() {
        return getResources().getString(R.string.__res_0x7f1120ca);
    }

    public final StyleTextView getMCompleteView() {
        StyleTextView styleTextView = this.a;
        if (styleTextView != null) {
            return styleTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCompleteView");
        return null;
    }

    public final FrameLayout getMInputTextContainer() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mInputTextContainer");
        return null;
    }

    public final String getTypefaceName() {
        return (String) this.l.getValue();
    }

    public final void LIZ() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZJ = C703150RbK.LIZJ(context);
        if (activityLIZJ != null && inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZJ.getWindow()).getWindowToken(), 0);
        }
    }

    public final void setMEditState(int i) {
        this.j = i;
    }

    public final void setMInputView(BaseSocialStickerInputView<T> baseSocialStickerInputView) {
        this.c = baseSocialStickerInputView;
    }

    public final void setMIsDismissing(boolean z) {
        this.i = z;
    }

    public final void setMIsEditing(boolean z) {
        this.h = z;
    }

    public final void setMKeyboardHeight(int i) {
        this.k = i;
    }

    public final void setModifyAnimator(Animator animator) {
        this.f = animator;
    }

    public final void setClickSrcAnimatorInfo(C01HL c01hl) {
        Intrinsics.checkNotNullParameter(c01hl, "<set-?>");
        this.d = c01hl;
    }

    public final void setDeltaPointF(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        this.g = pointF;
    }

    public final void setEditDstAnimatorInfo(C01HL c01hl) {
        Intrinsics.checkNotNullParameter(c01hl, "<set-?>");
        this.e = c01hl;
    }

    public final void setMCompleteView(StyleTextView styleTextView) {
        Intrinsics.checkNotNullParameter(styleTextView, "<set-?>");
        this.a = styleTextView;
    }

    public final void setMInputTextContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.b = frameLayout;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseSocialStickerEditingLayout(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.BaseSocialStickerEditingLayout", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_BaseSocialStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZJ(Context context) {
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060183));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d20fd, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2kc_res_0x7f0ab9ac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMCompleteView((StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i7k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setMInputTextContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        LIZIZ(getMInputTextContainer());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC693200R0x(this) { // from class: X.0U22
            public final /* synthetic */ BaseSocialStickerEditingLayout<Object> d;

            {
                this.d = this;
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                this.d.LIZ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCompleteView(), new AbstractViewOnClickListenerC693200R0x(this) { // from class: X.0U23
            public final /* synthetic */ BaseSocialStickerEditingLayout<Object> d;

            {
                this.d = this;
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                this.d.LIZ();
            }
        });
        setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSocialStickerEditingLayout(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C01HL(0);
        this.e = new C01HL(0);
        this.g = new PointF(0.0f, 0.0f);
        this.j = 0;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18((BaseSocialStickerEditingLayout) this, 327));
        LIZJ(context);
    }
}
