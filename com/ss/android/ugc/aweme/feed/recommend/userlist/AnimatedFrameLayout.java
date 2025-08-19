package com.ss.android.ugc.aweme.feed.recommend.userlist;

import X.AnonymousClass0404;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class AnimatedFrameLayout extends FrameLayout {
    public AnonymousClass0404 a;

    @Override // android.view.View
    public final void onFinishInflate() {
        ViewTreeObserver viewTreeObserver;
        super.onFinishInflate();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnonymousClass0404 anonymousClass0404 = new AnonymousClass0404(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        anonymousClass0404.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            ViewTreeObserver viewTreeObserver2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getViewTreeObserver();
            if (viewTreeObserver2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, anonymousClass0404.h);
            }
            View view = anonymousClass0404.a;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, anonymousClass0404.h);
            }
        }
        this.a = anonymousClass0404;
        addView(anonymousClass0404, new FrameLayout.LayoutParams(-1, -2));
    }

    public final void setEnableAnim(boolean z) {
        AnonymousClass0404 anonymousClass0404 = this.a;
        if (anonymousClass0404 != null) {
            anonymousClass0404.g = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.userlist.AnimatedFrameLayout", "com_ss_android_ugc_aweme_feed_recommend_userlist_AnimatedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getHeight() == 0) {
            super.onMeasure(i, i2);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        super.onMeasure(i, i2);
        ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - marginLayoutParams.getMarginStart()) - marginLayoutParams.getMarginEnd(), 1073741824), View.MeasureSpec.makeMeasureSpec((Math.max(((int) (ScreenUtils.getScreenHeight(getContext()) * 0.7f)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - getPaddingTop()) - getPaddingBottom(), Integer.MIN_VALUE));
    }
}
