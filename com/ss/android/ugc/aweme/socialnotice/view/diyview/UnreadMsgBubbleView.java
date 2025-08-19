package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.UnreadMsgBubbleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class UnreadMsgBubbleView extends ConstraintLayout {
    public final DuxTextView a;
    public final float b;

    public final void D1(NewNoticePopupEventManager.ActionType reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (ViewExtensionsKt.isVisibile(this)) {
            NewNoticePopupEventManager.LIZ(reason);
            animate().alpha(0.0f).setDuration(200L).setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcx
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.32f;
                    pointF.y = 0.94f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.6f;
                    pointF2.y = 1.0f;
                }
            }).setListener(new AnimatorListenerAdapter() { // from class: X.0QTx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UnreadMsgBubbleView unreadMsgBubbleView = this.a;
                    unreadMsgBubbleView.setTranslationY(DuxUnitExtensionKt.dp2px(unreadMsgBubbleView.b));
                    UnreadMsgBubbleView unreadMsgBubbleView2 = this.a;
                    if (unreadMsgBubbleView2 != null) {
                        unreadMsgBubbleView2.setVisibility(8);
                    }
                }
            }).start();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.UnreadMsgBubbleView", "com_ss_android_ugc_aweme_socialnotice_view_diyview_UnreadMsgBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(NewNoticePopupEventManager.ActionType reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!ViewExtensionsKt.isVisibile(this)) {
            NewNoticePopupEventManager.LIZ(reason);
            setVisibility(0);
            setAlpha(1.0f);
            float translationY = getTranslationY();
            float f = this.b;
            if (translationY != f) {
                setTranslationY(f);
            }
            animate().translationY(0.0f).setDuration(250L).setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcy
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.32f;
                    pointF.y = 0.94f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.6f;
                    pointF2.y = 1.0f;
                }
            }).setListener(null).start();
        }
    }

    public final void H1(int i) {
        Integer numValueOf;
        int iIntValue;
        try {
            numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_new_message_tips_count", 99));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.exp12.not69", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf = 99;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            String string = getContext().getString(R.string.__res_0x7f110bbd);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            if (i >= iIntValue) {
                i = iIntValue;
            }
            objArr[0] = Integer.valueOf(i);
            String str = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            duxTextView.setText(str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnreadMsgBubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadMsgBubbleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = TypedValue.applyDimension(1, -66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d04f5, this, true), R.id.r93);
    }
}
