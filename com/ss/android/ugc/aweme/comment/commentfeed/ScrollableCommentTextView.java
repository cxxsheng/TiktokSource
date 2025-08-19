package com.ss.android.ugc.aweme.comment.commentfeed;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.InterfaceC834770Wi8;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.view.CommentTextView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ScrollableCommentTextView extends CommentTextView {
    public float A;
    public final Lazy B;
    public boolean v;
    public float w;
    public final Lazy x;
    public InterfaceC834770Wi8 y;
    public boolean z;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView
    public final boolean skipHook() {
        return true;
    }

    public final boolean getLastLineFadeEnable() {
        return this.z;
    }

    private final int[] getLastLineFadeColors() {
        return (int[]) this.B.getValue();
    }

    private final int getScaledTouchSlop() {
        return ((Number) this.x.getValue()).intValue();
    }

    public final void setIsCanScroll(boolean z) {
        setCanScroll(z);
    }

    public final void setLastLineFadeEnable(boolean z) {
        this.z = z;
    }

    public final void setOnScrollListener(InterfaceC834770Wi8 interfaceC834770Wi8) {
        this.y = interfaceC834770Wi8;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            LJJI(this, onClickListener);
        } else {
            LJJI(this, new ACListenerS16S0200000_2(this, onClickListener, 374));
        }
    }

    @Override // com.ss.android.ugc.aweme.view.CommentTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.z && canScrollVertically(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this))) {
            float measuredHeight = getMeasuredHeight();
            if (this.A != measuredHeight) {
                this.A = measuredHeight;
            }
            this.A += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            float lineHeight = getLineHeight();
            float f = this.A;
            getPaint().setShader(new LinearGradient(0.0f, f, 0.0f, 0.0f, getLastLineFadeColors(), new float[]{0.0f, lineHeight / f, 1.0f}, Shader.TileMode.CLAMP));
        } else {
            getPaint().setShader(null);
        }
        super.onDraw(canvas);
    }

    @Override // com.ss.android.ugc.aweme.view.CommentTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC834770Wi8 interfaceC834770Wi8;
        ViewParent parent;
        boolean z = false;
        if (motionEvent != null) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (this.k) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3 && (parent = getParent()) != null) {
                                parent.requestDisallowInterceptTouchEvent(false);
                            }
                        } else {
                            if (!this.v) {
                                if (Math.abs(motionEvent.getY() - this.w) >= getScaledTouchSlop()) {
                                    z = true;
                                }
                                this.v = z;
                                if (z && (interfaceC834770Wi8 = this.y) != null) {
                                    interfaceC834770Wi8.onScrollStart();
                                }
                            }
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    } else {
                        ViewParent parent3 = getParent();
                        if (parent3 != null) {
                            parent3.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                } else {
                    this.w = motionEvent.getY();
                    this.v = false;
                    ViewParent parent4 = getParent();
                    if (parent4 != null) {
                        parent4.requestDisallowInterceptTouchEvent(true);
                    }
                }
                z = true;
            } else {
                this.v = false;
                z = zOnTouchEvent;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com49.ScrollableCommentTextView", "com_ss_android_ugc_aweme_comment_commentfeed_ScrollableCommentTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ScrollableCommentTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 283));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 282));
    }

    public static void LJJI(CommentTextView commentTextView, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(commentTextView, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(commentTextView, onClickListener);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }
}
