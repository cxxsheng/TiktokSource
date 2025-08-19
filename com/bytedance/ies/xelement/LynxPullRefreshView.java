package com.bytedance.ies.xelement;

import X.C1EZB;
import X.C1EZI;
import X.C1EZV;
import X.C1EZX;
import X.C1EZY;
import X.C1EZZ;
import X.C2285961ESx;
import X.C2285971ESy;
import X.InterfaceC2285931ESu;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.Scroller;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.LynxPullRefreshView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.smartrefresh.layout.constant.RefreshState;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.swiper.ViewPager;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxDetailEvent;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxPullRefreshView extends UIGroup<C1EZB> {
    public static final C1EZX Companion = new Object() { // from class: X.1EZX
    };
    public boolean mDetectScrollChild;
    public boolean mEnableLoadMore;
    public boolean mEnableRefresh;
    public boolean mLastHasMoreData;
    public boolean mManualRefresh;
    public int mSettingFlag;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean canHaveFlattenChild() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    public final boolean enableCompatNestedScroll() {
        if ((this.mSettingFlag & 1) != 0) {
            return true;
        }
        return false;
    }

    @LynxProp(defaultBoolean = false, name = "detect-scrollchild")
    public final void setDetectScrollChild(boolean z) {
        this.mDetectScrollChild = z;
    }

    @LynxProp(defaultInt = 0, name = "setting-flag")
    public final void setSetingsFlag(int i) {
        this.mSettingFlag = i;
    }

    @LynxProp(defaultBoolean = true, name = "enable-auto-loadmore")
    public final void setEnableAutoLoadMore(boolean z) {
        ((C1EZB) this.mView).K = z;
    }

    public LynxPullRefreshView(LynxContext lynxContext) {
        super(lynxContext);
        this.mEnableRefresh = true;
        this.mEnableLoadMore = true;
        this.mLastHasMoreData = true;
        this.mManualRefresh = true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        return new FrameLayout.LayoutParams(-1, -2);
    }

    @LynxProp(defaultBoolean = true, name = "enable-loadmore")
    public final void setEnableLoadMore(boolean z) {
        this.mEnableLoadMore = z;
        C1EZB c1ezb = (C1EZB) this.mView;
        if (c1ezb != null) {
            c1ezb.U = true;
            c1ezb.B = z;
        }
    }

    @LynxProp(defaultBoolean = true, name = "enable-refresh")
    public final void setEnableRefresh(boolean z) {
        this.mEnableRefresh = z;
        C1EZB c1ezb = (C1EZB) this.mView;
        if (c1ezb != null) {
            c1ezb.A = z;
        }
    }

    @LynxUIMethod
    public void autoStartRefresh(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mManualRefresh = false;
        C1EZB c1ezb = (C1EZB) this.mView;
        if (c1ezb.C2 == RefreshState.None && c1ezb.LJIIJJI(c1ezb.A)) {
            C1EZI c1ezi = new C1EZI(c1ezb);
            c1ezb.setViceState(RefreshState.Refreshing);
            c1ezi.run();
        }
    }

    @LynxUIMethod
    public void finishRefresh(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1EZB c1ezb = (C1EZB) this.mView;
        c1ezb.getClass();
        c1ezb.LJIIIZ(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - c1ezb.H2))), 300) << 16, Boolean.FALSE, true);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeChild: ");
        sb.append(child);
        sb.append(" -> ");
        sb.append(this);
        LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb));
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1EZB createView(final Context context) {
        if (context == null) {
            return null;
        }
        boolean z = true;
        this.mEnableRefresh = true;
        this.mEnableLoadMore = true;
        C1EZB c1ezb = new C1EZB(context) { // from class: X.1EZA
            @Override // X.C1EZB, android.view.View
            public final void computeScroll() {
                try {
                    super.computeScroll();
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxPullRefreshView$createView$1", "com8scr1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    Scroller scroller = this.w;
                    if (scroller != null) {
                        LLog.e("LynxPullRefreshView", "computeScroll: " + scroller.timePassed() + ',' + AnimationUtils.currentAnimationTimeMillis());
                    }
                }
            }

            @Override // X.C1EZB, android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                View view;
                super.onAttachedToWindow();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAttachedToWindow: ");
                sb.append(this);
                sb.append(" with content view ");
                C1EZ3 c1ez3 = this.u2;
                if (c1ez3 != null) {
                    view = c1ez3.a;
                } else {
                    view = null;
                }
                sb.append(view);
                LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb));
            }

            @Override // X.C1EZB
            public final boolean LJIJJ(float f) {
                boolean zLJIJJ = super.LJIJJ(f);
                Scroller scroller = this.w;
                if (scroller != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startFlingIfNeed: ");
                    sb.append(f);
                    sb.append(", ");
                    sb.append(scroller.timePassed());
                    sb.append(',');
                    sb.append(AnimationUtils.currentAnimationTimeMillis());
                    LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb));
                }
                return zLJIJJ;
            }

            @Override // X.C1EZB, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxPullRefreshView$createView$1", "com_bytedance_ies_xelement_LynxPullRefreshView$createView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.C1EZB
            public final InterfaceC2285931ESu LJIIZILJ(View contentView) {
                View view;
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setRefreshContent to SmartRefreshLayout: ");
                sb.append(contentView);
                sb.append(" -> ");
                sb.append(this);
                LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb));
                if (!this.mDetectScrollChild) {
                    super.LJIIZILJ(contentView);
                    return this;
                }
                C1EZ3 c1ez3 = this.u2;
                if (c1ez3 != null && (view = c1ez3.a) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove view from SmartRefreshLayout: ");
                    sb2.append(view);
                    LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
                }
                final LynxPullRefreshView lynxPullRefreshView = this;
                this.u2 = new C1EZ3(contentView) { // from class: X.1EZ9
                    @Override // X.C1EZ3, X.C1EZ6
                    public final boolean LIZIZ() {
                        View view2 = this.c;
                        if (view2 == null || !this.h) {
                            return false;
                        }
                        if (view2.getVisibility() == 0) {
                            float f = InterpolatorC2287501EYv.LIZIZ;
                            if (view2.canScrollVertically(1)) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // X.C1EZ3, X.C1EZ6
                    public final boolean LIZJ() {
                        View view2 = this.c;
                        if (view2 == null || !this.g) {
                            return false;
                        }
                        if (view2.getVisibility() == 0) {
                            float f = InterpolatorC2287501EYv.LIZIZ;
                            if (view2.canScrollVertically(-1)) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // X.C1EZ3, X.C1EZ6
                    public final void LIZ(MotionEvent motionEvent) {
                        if (this.a != null) {
                            Intrinsics.checkNotNull(motionEvent);
                            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                            pointF.offset(-this.a.getLeft(), -this.a.getTop());
                            this.c = null;
                            View mContentView = this.a;
                            Intrinsics.checkNotNullExpressionValue(mContentView, "mContentView");
                            LJIIIIZZ(mContentView, pointF);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("finish search, point = ");
                            sb3.append(pointF);
                            sb3.append(", scrollableView = ");
                            sb3.append(this.c);
                            sb3.append(", contentView = ");
                            sb3.append(this.a);
                            LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb3));
                            View view2 = this.c;
                            if (view2 == null) {
                                view2 = this.a;
                            }
                            this.c = view2;
                        }
                    }

                    public final void LJIIIIZZ(View view2, PointF pointF) {
                        boolean z2;
                        LynxPullRefreshView lynxPullRefreshView2 = lynxPullRefreshView;
                        PointF pointF2 = new PointF();
                        if (view2 instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view2;
                            int childCount = viewGroup.getChildCount();
                            while (true) {
                                z2 = false;
                                if (childCount <= 0) {
                                    break;
                                }
                                childCount--;
                                View childAt = viewGroup.getChildAt(childCount);
                                Intrinsics.checkNotNullExpressionValue(childAt, "it.getChildAt(i - 1)");
                                if (childAt.getVisibility() == 0) {
                                    pointF2.x = (pointF.x + view2.getScrollX()) - childAt.getLeft();
                                    pointF2.y = (pointF.y + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2)) - childAt.getTop();
                                    if (new RectF(0.0f, 0.0f, childAt.getWidth(), childAt.getHeight()).contains(pointF2.x, pointF2.y)) {
                                        LJIIIIZZ(childAt, pointF2);
                                    }
                                }
                            }
                            if (InterpolatorC2287501EYv.LIZLLL(view2) || (((view2 instanceof ViewPager) && ((ViewPager) view2).isVertical()) || (lynxPullRefreshView2.enableCompatNestedScroll() && (view2 instanceof NestedScrollView)))) {
                                z2 = true;
                            }
                            if (!(view2 instanceof androidx.viewpager.widget.ViewPager) && z2 && this.c == null) {
                                if (!(view2 instanceof HorizontalScrollView) || !lynxPullRefreshView2.enableCompatNestedScroll()) {
                                    this.c = view2;
                                }
                            }
                        }
                    }
                };
                addView(contentView, getChildCount(), new C2285981ESz(-1));
                if (this.V2) {
                    this.u2.LJI();
                    C1EZ3 c1ez32 = this.u2;
                    c1ez32.i.LIZJ = this.f4824O;
                    c1ez32.LJII(this.y2, null, null);
                }
                C1ET5 c1et5 = this.g2;
                if (c1et5 != null && c1et5.getSpinnerStyle().LIZ) {
                    bringChildToFront(this.g2.getView());
                }
                C1ET4 c1et4 = this.p2;
                if (c1et4 != null && c1et4.getSpinnerStyle().LIZ) {
                    bringChildToFront(this.p2.getView());
                }
                return this;
            }

            {
                new LinkedHashMap();
                new LinkedHashMap();
            }

            @Override // X.C1EZB, android.view.View
            public final void onMeasure(int i, int i2) {
                TraceEvent.beginSection("x-refresh-view.onMeasure");
                super.onMeasure(i, i2);
                TraceEvent.endSection("x-refresh-view.onMeasure");
            }

            @Override // X.C1EZB, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
                TraceEvent.beginSection("x-refresh-view.onLayout");
                super.onLayout(z2, i, i2, i3, i4);
                TraceEvent.endSection("x-refresh-view.onLayout");
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create SmartRefreshLayout: ");
        sb.append(this);
        sb.append(", ");
        sb.append(c1ezb);
        LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb));
        c1ezb.A = this.mEnableRefresh;
        boolean z2 = this.mEnableLoadMore;
        c1ezb.U = true;
        c1ezb.B = z2;
        c1ezb.H0 = new C1EZZ() { // from class: X.1EZT
            @Override // X.C1EZZ
            public final void LJIIJ(C1EZB c1ezb2) {
                LynxPullRefreshView.m445createView$lambda3$lambda1(this.a, c1ezb2);
            }
        };
        c1ezb.L0 = new C1EZY() { // from class: X.1EZU
            @Override // X.C1EZY
            public final void LJIIJJI(InterfaceC2285931ESu interfaceC2285931ESu) {
                LynxPullRefreshView.m446createView$lambda3$lambda2(this.a, interfaceC2285931ESu);
            }
        };
        if (!z2) {
            z = false;
        }
        c1ezb.B = z;
        c1ezb.P0 = new C1EZV() { // from class: X.1EZM
            @Override // X.C1EZP
            public final void LIZJ() {
            }

            @Override // X.C1EZP
            public final void LJIIL() {
            }

            @Override // X.C1EZP
            public final void LIZLLL() {
                EventEmitter eventEmitter;
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.a.getSign(), "headerreleased"));
                }
            }

            @Override // X.C1EZP
            public final void LJI() {
                EventEmitter eventEmitter;
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.a.getSign(), "footerreleased"));
                }
            }

            @Override // X.C1EZP
            public final void LJIJ(boolean z3, float f) {
                EventEmitter eventEmitter;
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "footeroffset");
                    lynxDetailEvent.addDetail("isDragging", Boolean.valueOf(z3));
                    lynxDetailEvent.addDetail("offsetPercent", Float.valueOf(f));
                    eventEmitter.sendCustomEvent(lynxDetailEvent);
                }
            }

            @Override // X.C1EZP
            public final void LJIILL(boolean z3, float f) {
                EventEmitter eventEmitter;
                EventEmitter eventEmitter2;
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter2 = lynxContext.getEventEmitter()) != null) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "headeroffset");
                    lynxDetailEvent.addDetail("isDragging", Boolean.valueOf(z3));
                    lynxDetailEvent.addDetail("offsetPercent", Float.valueOf(f));
                    eventEmitter2.sendCustomEvent(lynxDetailEvent);
                }
                LynxContext lynxContext2 = this.a.getLynxContext();
                if (lynxContext2 != null && (eventEmitter = lynxContext2.getEventEmitter()) != null) {
                    LynxDetailEvent lynxDetailEvent2 = new LynxDetailEvent(this.a.getSign(), "headershow");
                    lynxDetailEvent2.addDetail("isDragging", Boolean.valueOf(z3));
                    lynxDetailEvent2.addDetail("offsetPercent", Float.valueOf(f));
                    eventEmitter.sendCustomEvent(lynxDetailEvent2);
                }
            }
        };
        return c1ezb;
    }

    @LynxUIMethod
    public void finishLoadMore(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = params.getBoolean("has_more", true);
        if (z) {
            if (!this.mLastHasMoreData) {
                ((C1EZB) this.mView).LJIILLIIL(false);
            }
            C1EZB c1ezb = (C1EZB) this.mView;
            c1ezb.getClass();
            c1ezb.LJIIIIZZ(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - c1ezb.H2))), 300) << 16, false);
        } else {
            C1EZB c1ezb2 = (C1EZB) this.mView;
            c1ezb2.getClass();
            c1ezb2.LJIIIIZZ(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - c1ezb2.H2))), 300) << 16, true);
        }
        this.mLastHasMoreData = z;
    }

    /* renamed from: createView$lambda-3$lambda-1, reason: not valid java name */
    public static final void m445createView$lambda3$lambda1(LynxPullRefreshView this$0, InterfaceC2285931ESu it) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "startrefresh");
            lynxDetailEvent.addDetail("isManual", Boolean.valueOf(this$0.mManualRefresh));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        this$0.mManualRefresh = true;
    }

    /* renamed from: createView$lambda-3$lambda-2, reason: not valid java name */
    public static final void m446createView$lambda3$lambda2(LynxPullRefreshView this$0, InterfaceC2285931ESu it) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(new LynxCustomEvent(this$0.getSign(), "startloadmore"));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertChild: ");
        sb.append(child);
        sb.append(" -> ");
        sb.append(this);
        sb.append(" at ");
        sb.append(i);
        LLog.i("LynxPullRefreshView", StringBuilderCache.release(sb));
        onInsertChild(child, i);
        if (child instanceof LynxRefreshHeader) {
            LynxContext lynxContext = getLynxContext();
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.lynxContext");
            C2285971ESy c2285971ESy = new C2285971ESy(lynxContext);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2285971ESy, new FrameLayout.LayoutParams(-1, -2));
            View view = ((LynxUI) child).getView();
            Intrinsics.checkNotNullExpressionValue(view, "child.view");
            c2285971ESy.addView(view, new FrameLayout.LayoutParams(-1, -2));
            ((C1EZB) this.mView).LJIJI(c2285971ESy);
            return;
        }
        if (child instanceof LynxRefreshFooter) {
            LynxContext lynxContext2 = getLynxContext();
            Intrinsics.checkNotNullExpressionValue(lynxContext2, "this.lynxContext");
            C2285961ESx c2285961ESx = new C2285961ESx(lynxContext2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2285961ESx, new FrameLayout.LayoutParams(-1, -2));
            View view2 = ((LynxUI) child).getView();
            Intrinsics.checkNotNullExpressionValue(view2, "child.view");
            c2285961ESx.addView(view2, new FrameLayout.LayoutParams(-1, -2));
            ((C1EZB) this.mView).LJIJ(c2285961ESx);
            return;
        }
        if (child instanceof LynxUI) {
            ((C1EZB) this.mView).LJIIZILJ(((LynxUI) child).getView());
            return;
        }
        LynxError lynxError = new LynxError(229800, "x-refresh-view Only supports three types of children: x-refresh-header, x-refresh-footer and non-flatten child ui as the refresh content.", "", "error");
        LynxContext lynxContext3 = this.mContext;
        if (lynxContext3 == null) {
            return;
        }
        lynxContext3.handleLynxError(lynxError);
    }
}
