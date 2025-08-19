package com.bytedance.android.xr.business.chat.view;

import X.C0XNL;
import X.C1828590xZm;
import X.C1828600xZn;
import X.InterfaceC1812630xA2;
import X.InterfaceC1828560xZj;
import X.RunnableC1828570xZk;
import Y.ACListenerS42S0100000_4;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.chat.view.XrCoordinatorLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrCoordinatorLayout extends FrameLayout {
    public ImageView a;
    public ScrollView b;
    public LinearLayout c;
    public int d;
    public int e;
    public boolean f;
    public InterfaceC1812630xA2 g;
    public InterfaceC1828560xZj h;

    public final class ScrollView extends HorizontalScrollView {
        public boolean a;
        public View b;
        public View c;
        public int d;
        public int e;
        public float f;
        public int g;
        public boolean h;
        public float i;
        public final /* synthetic */ XrCoordinatorLayout j;

        public final boolean getHasTouch() {
            return this.a;
        }

        public final int getLeftContainerWidth() {
            return this.d;
        }

        public final float getMLastMotionX() {
            return this.i;
        }

        public final int getMTouchSlop() {
            return this.g;
        }

        public final boolean getOverstep() {
            return this.h;
        }

        public final int getRiginContainerX() {
            return this.e;
        }

        public final float getStartX() {
            return this.f;
        }

        public final View getLeftContainer() {
            View view = this.b;
            if (view != null) {
                return view;
            }
            Intrinsics.throwUninitializedPropertyAccessException("leftContainer");
            return null;
        }

        public final View getRightContainer() {
            View view = this.c;
            if (view != null) {
                return view;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rightContainer");
            return null;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            View childAt = getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) childAt;
            View childAt2 = viewGroup.getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
            setLeftContainer(childAt2);
            View childAt3 = viewGroup.getChildAt(1);
            Intrinsics.checkNotNullExpressionValue(childAt3, "getChildAt(...)");
            setRightContainer(childAt3);
            this.g = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            super.onAttachedToWindow();
        }

        public final void setHasTouch(boolean z) {
            this.a = z;
        }

        public final void setLeftContainerWidth(int i) {
            this.d = i;
        }

        public final void setMLastMotionX(float f) {
            this.i = f;
        }

        public final void setMTouchSlop(int i) {
            this.g = i;
        }

        public final void setOverstep(boolean z) {
            this.h = z;
        }

        public final void setRiginContainerX(int i) {
            this.e = i;
        }

        public final void setStartX(float f) {
            this.f = f;
        }

        @Override // android.widget.HorizontalScrollView
        public final void fling(int i) {
            super.fling((i / 3) * 2);
        }

        public final void setLeftContainer(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.b = view;
        }

        public final void setRightContainer(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.c = view;
        }

        @Override // android.widget.HorizontalScrollView, android.view.View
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
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrCoordinatorLayout$ScrollView", "com_bytedance_android_xr_business_chat_view_XrCoordinatorLayout$ScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public static void LIZ(ScrollView scrollView) {
            scrollView.h = true;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofInt(scrollView, "scrollX", scrollView.getScrollX(), 0), ObjectAnimator.ofFloat(scrollView.j.getBackButton(), "alpha", scrollView.j.getBackButton().getAlpha(), 0.0f), ObjectAnimator.ofFloat(scrollView.getLeftContainer(), "alpha", scrollView.getLeftContainer().getAlpha(), 1.0f));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1828600xZn(new ALambdaS920S0100000_36(scrollView.j, 3)));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1828590xZm(new ALambdaS920S0100000_36(scrollView.j, 4)));
            animatorSet.setDuration(200L);
            animatorSet.start();
        }

        public final void LIZIZ(long j) {
            this.h = true;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofInt(this, "scrollX", getScrollX(), this.e), ObjectAnimator.ofFloat(this.j.getBackButton(), "alpha", this.j.getBackButton().getAlpha(), 1.0f), ObjectAnimator.ofFloat(getLeftContainer(), "alpha", getLeftContainer().getAlpha(), 0.0f));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1828600xZn(new ALambdaS920S0100000_36(this.j, 5)));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1828590xZm(new ALambdaS920S0100000_36(this.j, 6)));
            animatorSet.setDuration(j);
            animatorSet.start();
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchTouchEvent(MotionEvent ev) {
            InterfaceC1828560xZj interfaceC1828560xZj;
            Intrinsics.checkNotNullParameter(ev, "ev");
            float x = ev.getX();
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            int action = ev.getAction();
            if (action == 0) {
                this.h = false;
                this.f = x;
                this.a = true;
            } else if (action == 1) {
                if (Math.abs(this.f - x) > this.g && getScrollX() < this.e) {
                    if (this.f < x && getScrollX() < (this.e / 6) * 5) {
                        LIZ(this);
                    } else {
                        LIZIZ(200L);
                    }
                }
                this.a = false;
            } else if (action == 2) {
                if (this.e - getScrollX() != 0 && (interfaceC1828560xZj = this.j.h) != null) {
                    interfaceC1828560xZj.LIZ(false);
                }
                if (Math.abs(this.i - x) < this.g) {
                    return zDispatchTouchEvent;
                }
                if (getScrollX() < this.e) {
                    float f = 1;
                    float scrollX = f - ((r1 - getScrollX()) / this.e);
                    this.j.getBackButton().setAlpha(scrollX);
                    getLeftContainer().setAlpha(f - scrollX);
                    InterfaceC1812630xA2 interfaceC1812630xA2 = this.j.g;
                    if (interfaceC1812630xA2 != null) {
                        interfaceC1812630xA2.LJJJJI(scrollX);
                    }
                }
            }
            this.i = x;
            return zDispatchTouchEvent;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScrollView(XrCoordinatorLayout xrCoordinatorLayout, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.j = xrCoordinatorLayout;
        }

        @Override // android.view.View
        public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            int i9;
            if (this.h) {
                return true;
            }
            boolean z2 = this.a;
            if (z2) {
                int i10 = this.e;
                if (i3 < i10 && i > 0 && i3 + i >= i10) {
                    LIZIZ(1L);
                    return true;
                }
            } else if (!z2 && ((i3 > (i9 = this.e) && i < 0 && i3 + i < i9) || (i3 < i9 && i > 0 && i3 + i > i9))) {
                this.h = true;
                LIZIZ(1L);
                this.j.getBackButton().setVisibility(0);
                return true;
            }
            return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
    }

    public final int getBackButtonWidth() {
        return this.e;
    }

    public final int getBackSrc() {
        return this.d;
    }

    public final boolean getHasInitBackButton() {
        return this.f;
    }

    public final ImageView getBackButton() {
        ImageView imageView = this.a;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backButton");
        return null;
    }

    public final LinearLayout getContainer() {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    public final ScrollView getScrollView() {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            return scrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ScrollView scrollView = getScrollView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 16;
        super.addView(scrollView, 0, layoutParams);
        ImageView backButton = getBackButton();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 16;
        super.addView(backButton, 1, layoutParams2);
    }

    public final void setBackButtonWidth(int i) {
        this.e = i;
    }

    public final void setBackSrc(int i) {
        this.d = i;
    }

    public final void setHasInitBackButton(boolean z) {
        this.f = z;
    }

    public final void setActionMoveCallBack(InterfaceC1828560xZj actionMoveCallback) {
        Intrinsics.checkNotNullParameter(actionMoveCallback, "actionMoveCallback");
        this.h = actionMoveCallback;
    }

    public final void setBackButton(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.a = imageView;
    }

    public final void setContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.c = linearLayout;
    }

    public final void setScrollCallback(InterfaceC1812630xA2 scrollCallback) {
        Intrinsics.checkNotNullParameter(scrollCallback, "scrollCallback");
        this.g = scrollCallback;
    }

    public final void setScrollView(ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "<set-?>");
        this.b = scrollView;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        getContainer().addView(view);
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrCoordinatorLayout", "com_bytedance_android_xr_business_chat_view_XrCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        getContainer().addView(view, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.d = R.drawable.__res_0x7f087577;
        setContainer(new LinearLayout(context));
        getContainer().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0xZo
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                XrCoordinatorLayout xrCoordinatorLayout = this.a;
                xrCoordinatorLayout.getClass();
                TimonTransmit.android_view_View_post(xrCoordinatorLayout, new RunnableC1828570xZk(xrCoordinatorLayout));
            }
        });
        setScrollView(new ScrollView(this, context));
        getScrollView().addView(getContainer());
        getScrollView().setScrollBarSize(0);
        setBackButton(new ImageView(context));
        getBackButton().setImageResource(this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBackButton(), new ACListenerS42S0100000_4(this, 54));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        getContainer().addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        getContainer().addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        getContainer().addView(view, i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TimonTransmit.android_view_View_post(this, new RunnableC1828570xZk(this));
        if (!this.f) {
            ImageView backButton = getBackButton();
            ViewGroup.LayoutParams layoutParams = getBackButton().getLayoutParams();
            layoutParams.width = (int) UIUtils.dip2Px(40.0f);
            layoutParams.height = (int) UIUtils.dip2Px(40.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(backButton, layoutParams);
            getBackButton().setAlpha(0.0f);
            int iDip2Px = (int) UIUtils.dip2Px(4.0f);
            getBackButton().setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0xZl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XrCoordinatorLayout xrCoordinatorLayout = this.a;
                    xrCoordinatorLayout.setBackButtonWidth(xrCoordinatorLayout.getBackButton().getWidth());
                    XrCoordinatorLayout xrCoordinatorLayout2 = this.a;
                    xrCoordinatorLayout2.getClass();
                    TimonTransmit.android_view_View_post(xrCoordinatorLayout2, new RunnableC1828570xZk(xrCoordinatorLayout2));
                    this.a.getBackButton().setVisibility(8);
                }
            });
            this.f = true;
        }
    }
}
