package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.AbstractC1083370eBo;
import X.C0XNL;
import X.C1083280eBf;
import X.C1083290eBg;
import X.C1083300eBh;
import X.C1083320eBj;
import X.C509260JrN;
import Y.ACListenerS37S0200000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ArrowAtRightLayout extends IMContactLayout {
    public final LongPressDialogConfig n;

    public final LongPressDialogConfig getConfig() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.ArrowAtRightLayout", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_ArrowAtRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactLayout, X.InterfaceC1092660eQn
    public final void LIZ(AbstractC1083370eBo item) {
        ValueAnimator valueAnimator;
        LiveData<Boolean> liveDataLJIIIIZZ;
        float f;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof C1083300eBh) {
            C1083300eBh c1083300eBh = (C1083300eBh) item;
            setMOptionAction(c1083300eBh.b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS37S0200000_24(item, this, 40));
            if (c1083300eBh.c) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            setAlpha(f);
            AbsRecallableMessageButton mMessageButton = getMMessageButton();
            if (mMessageButton != null) {
                mMessageButton.setVisibility(8);
            }
            View mArrow = getMArrow();
            if (mArrow != null) {
                mArrow.setVisibility(0);
            }
            getMDescLayout().LIZLLL(c1083300eBh.a);
            return;
        }
        if (item instanceof C1083280eBf) {
            C1083280eBf c1083280eBf = (C1083280eBf) item;
            setMOptionAction(c1083280eBf.b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS37S0200000_24(item, this, 41));
            View mButtonArea = getMButtonArea();
            if (mButtonArea != null) {
                mButtonArea.setVisibility(8);
            }
            AbsRecallableMessageButton mMessageButton2 = getMMessageButton();
            if (mMessageButton2 != null) {
                mMessageButton2.setVisibility(8);
            }
            View mArrow2 = getMArrow();
            if (mArrow2 != null) {
                mArrow2.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_t_res_0x7f0a852c).setVisibility(8);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0X7H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.bottomMargin = C0X2B.LIZIZ(this.a.getContext(), 8.0f);
                        }
                    } else {
                        marginLayoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                }
            });
            getMDescLayout().LIZLLL(c1083280eBf.a);
            return;
        }
        if (item instanceof C1083320eBj) {
            setMOptionAction(((C1083320eBj) item).a);
            View mButtonArea2 = getMButtonArea();
            if (mButtonArea2 != null) {
                mButtonArea2.setVisibility(8);
            }
            AbsRecallableMessageButton mMessageButton3 = getMMessageButton();
            if (mMessageButton3 != null) {
                mMessageButton3.setVisibility(8);
            }
            View mArrow3 = getMArrow();
            if (mArrow3 != null) {
                mArrow3.setVisibility(8);
            }
            if (!Intrinsics.areEqual(this.n.LJJI(), Boolean.TRUE)) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0X7I
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.bottomMargin = C0X2B.LIZIZ(this.a.getContext(), 8.0f);
                            }
                        } else {
                            marginLayoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                    }
                });
            }
            IMContactDescItemLayout mDescLayout = getMDescLayout();
            RemoteImageView remoteImageView = mDescLayout.c;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            TextView textView = mDescLayout.a;
            if (textView != null) {
                textView.setText(UGFileUtilsKt.getContext().getResources().getString(R.string.__res_0x7f111af6));
            }
            TextView textView2 = mDescLayout.e;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            CircleProgressView circleProgressView = mDescLayout.n;
            if (circleProgressView != null) {
                circleProgressView.setVisibility(0);
            }
            if (mDescLayout.o == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.95f);
                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat.setDuration(400L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(mDescLayout, 27));
                mDescLayout.o = valueAnimatorOfFloat;
            }
            ValueAnimator valueAnimator2 = mDescLayout.o;
            if ((valueAnimator2 == null || !valueAnimator2.isRunning()) && (valueAnimator = mDescLayout.o) != null) {
                valueAnimator.start();
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner == null || (liveDataLJIIIIZZ = this.n.LJIIIIZZ()) == null) {
                return;
            }
            liveDataLJIIIIZZ.observe(lifecycleOwner, new C509260JrN(new ALambdaS908S0100000_24(this, 496)));
            return;
        }
        if (!(item instanceof C1083290eBg)) {
            return;
        }
        C1083290eBg c1083290eBg = (C1083290eBg) item;
        setMOptionAction(c1083290eBg.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS37S0200000_24(item, this, 42));
        View mButtonArea3 = getMButtonArea();
        if (mButtonArea3 != null) {
            mButtonArea3.setVisibility(8);
        }
        AbsRecallableMessageButton mMessageButton4 = getMMessageButton();
        if (mMessageButton4 != null) {
            mMessageButton4.setVisibility(8);
        }
        View mArrow4 = getMArrow();
        if (mArrow4 != null) {
            mArrow4.setVisibility(8);
        }
        if (!Intrinsics.areEqual(this.n.LJJI(), Boolean.TRUE)) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0X7I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.bottomMargin = C0X2B.LIZIZ(this.a.getContext(), 8.0f);
                        }
                    } else {
                        marginLayoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                }
            });
        }
        getMDescLayout().LIZLLL(c1083290eBg.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowAtRightLayout(Context context, LongPressDialogConfig config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.n = config;
    }
}
