package com.bytedance.android.shopping.anchorv4.leftpan;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.customview.widget.ViewDragHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideLayout;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideView;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LeftPanGuideLayout extends FrameLayout {
    public ViewDragHelper a;
    public LeftPanGuideView b;
    public String c;
    public AnchorV4VM d;
    public RecyclerView e;
    public View f;

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        ViewDragHelper viewDragHelper = this.a;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewDragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.continueSettling(true)) {
            invalidate();
        }
    }

    private final View getHeadView() {
        List<View> children;
        View view = this.f;
        if (view != null) {
            return view;
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null && (children = ViewKt.getChildren(recyclerView)) != null) {
            for (View view2 : children) {
                if (view2 instanceof AnchorV4HeadView) {
                    this.f = view2;
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.View");
                    return view2;
                }
            }
        }
        return this.f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        for (View view : ViewKt.getChildren(this)) {
            if (view.getId() == R.id.oo5) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideView");
                this.b = (LeftPanGuideView) view;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent != null) {
            ViewDragHelper viewDragHelper = this.a;
            if (viewDragHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewDragHelper");
                viewDragHelper = null;
            }
            zOnInterceptTouchEvent = viewDragHelper.shouldInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.lef.lef4", "com_bytedance_android_shopping_anchorv4_leftpan_LeftPanGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View headView = getHeadView();
        boolean zOnTouchEvent = true;
        boolean z = false;
        if (headView != null && motionEvent != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(headView, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int measuredWidth = headView.getMeasuredWidth() + i;
            int measuredHeight = headView.getMeasuredHeight() + i2;
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            if ((i != 0 || i2 != 0) && i2 <= rawY && rawY <= measuredHeight && rawX >= i && rawX <= measuredWidth) {
                z = true;
            }
        }
        if (z) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            ViewDragHelper viewDragHelper = this.a;
            ViewDragHelper viewDragHelper2 = null;
            if (viewDragHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewDragHelper");
                viewDragHelper = null;
            }
            if (viewDragHelper.isEdgeTouched(2) && motionEvent != null) {
                try {
                    ViewDragHelper viewDragHelper3 = this.a;
                    if (viewDragHelper3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewDragHelper");
                    } else {
                        viewDragHelper2 = viewDragHelper3;
                    }
                    viewDragHelper2.processTouchEvent(motionEvent);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.lef.lef4", "com_bytedance_android_shopping_anchorv4_leftpan_LeftPanGuideLayout__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(th);
                }
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.lef.lef4", "com_bytedance_android_shopping_anchorv4_leftpan_LeftPanGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftPanGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "";
        TypedValue.applyDimension(1, 200.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(this, 0.5f, new ViewDragHelper.Callback() { // from class: X.0D5V
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                super.onViewDragStateChanged(i);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean onEdgeLock(int i) {
                return super.onEdgeLock(i);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onEdgeTouched(int i, int i2) {
                super.onEdgeTouched(i, i2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Intrinsics.checkNotNullParameter(child, "child");
                return Intrinsics.areEqual(child, this.LIZ.b);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onEdgeDragStarted(int i, int i2) {
                LeftPanGuideLayout leftPanGuideLayout = this.LIZ;
                LeftPanGuideView leftPanGuideView = leftPanGuideLayout.b;
                if (leftPanGuideView != null) {
                    ViewDragHelper viewDragHelper = leftPanGuideLayout.a;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewDragHelper");
                        viewDragHelper = null;
                    }
                    viewDragHelper.captureChildView(leftPanGuideView, i2);
                }
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = this.LIZ.d;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null) {
                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_location", "full_screen"));
                    anchorV4TrackerImplLIZIZ.LIZ("show_store_entrance", true, "", false, null);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                LeftPanGuideView leftPanGuideView = this.LIZ.b;
                if (leftPanGuideView != null) {
                    return leftPanGuideView.getTop();
                }
                return 0;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                int width;
                Intrinsics.checkNotNullParameter(child, "child");
                if (i < this.LIZ.getWidth() - UIUtils.dip2Px(this.LIZ.getContext(), 34.0f)) {
                    LeftPanGuideView leftPanGuideView = this.LIZ.b;
                    if (leftPanGuideView != null) {
                        leftPanGuideView.b.setRotation(180.0f);
                    }
                } else {
                    LeftPanGuideView leftPanGuideView2 = this.LIZ.b;
                    if (leftPanGuideView2 != null) {
                        leftPanGuideView2.b.setRotation(0.0f);
                    }
                }
                int width2 = this.LIZ.getWidth();
                LeftPanGuideView leftPanGuideView3 = this.LIZ.b;
                if (leftPanGuideView3 != null) {
                    width = leftPanGuideView3.getWidth();
                } else {
                    width = 0;
                }
                return Math.max(width2 - (width / 3), i);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                LeftPanGuideLayout leftPanGuideLayout = this.LIZ;
                if (leftPanGuideLayout.b != null && r0.getLeft() < leftPanGuideLayout.getWidth() - UIUtils.dip2Px(leftPanGuideLayout.getContext(), 34.0f)) {
                    ECRouterService.INSTANCE.openSchema(leftPanGuideLayout.getContext(), leftPanGuideLayout.c);
                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM = leftPanGuideLayout.d;
                    c326810Ckm.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                    if (anchorV4TrackerImplLIZIZ != null) {
                        anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_location", "full_screen"));
                        anchorV4TrackerImplLIZIZ.LIZ("click_store_entrance", true, "", false, null);
                    }
                }
                ViewDragHelper viewDragHelper = this.LIZ.a;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewDragHelper");
                    viewDragHelper = null;
                }
                viewDragHelper.settleCapturedViewAt(this.LIZ.getWidth(), releasedChild.getTop());
                this.LIZ.invalidate();
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewDragHelperCreate, "create(...)");
        this.a = viewDragHelperCreate;
        viewDragHelperCreate.setEdgeTrackingEnabled(2);
    }
}
