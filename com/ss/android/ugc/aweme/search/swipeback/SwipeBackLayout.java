package com.ss.android.ugc.aweme.search.swipeback;

import X.C0XNL;
import X.InterfaceC1200720hF5;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SwipeBackLayout extends FrameLayout {
    public final Context a;
    public float b;
    public final SearchViewDragHelper c;
    public float d;
    public float e;
    public FragmentActivity f;
    public View g;
    public Fragment h;
    public Fragment i;
    public Drawable j;
    public Drawable k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public int f12146m;
    public boolean n;
    public int o;
    public float p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12147t;
    public float u;
    public float v;
    public float w;
    public final List<InterfaceC1200720hF5> x;

    public final View getCapturedContentView() {
        return this.g;
    }

    public final float getDownX() {
        return this.v;
    }

    public final float getDownY() {
        return this.w;
    }

    public final boolean getEnableGesture() {
        return this.n;
    }

    public final int getRealState() {
        return this.c.getViewDragState();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (!this.r) {
            super.requestLayout();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EdgeLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EdgeLevel[] $VALUES;
        public static final EdgeLevel MAX;
        public static final EdgeLevel MED;
        public static final EdgeLevel MIN;

        public static EnumEntries<EdgeLevel> getEntries() {
            return $ENTRIES;
        }

        public static EdgeLevel[] values() {
            return (EdgeLevel[]) $VALUES.clone();
        }

        static {
            EdgeLevel edgeLevel = new EdgeLevel("MAX", 0);
            MAX = edgeLevel;
            EdgeLevel edgeLevel2 = new EdgeLevel("MIN", 1);
            MIN = edgeLevel2;
            EdgeLevel edgeLevel3 = new EdgeLevel("MED", 2);
            MED = edgeLevel3;
            EdgeLevel[] edgeLevelArr = {edgeLevel, edgeLevel2, edgeLevel3};
            $VALUES = edgeLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(edgeLevelArr);
        }

        public static EdgeLevel valueOf(String str) {
            return (EdgeLevel) Enum.valueOf(EdgeLevel.class, str);
        }

        public EdgeLevel(String str, int i) {
        }
    }

    public final void LIZIZ() {
        View view;
        Fragment fragment = this.i;
        if (fragment != null && (view = fragment.getView()) != null) {
            view.setX(0.0f);
        }
        Iterator it = ((ArrayList) this.x).iterator();
        while (it.hasNext()) {
            ((InterfaceC1200720hF5) it.next()).onDragStateChange(3);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        View view;
        float f = 1 - this.d;
        this.e = f;
        if (f >= 0.0f) {
            if (this.c.continueSettling(true)) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            Fragment fragment = this.i;
            if (fragment != null && (view = fragment.getView()) != null) {
                if (this.q) {
                    view.setX(0.0f);
                    return;
                }
                if (this.c.getCapturedView() != null) {
                    int left = (int) ((r0.getLeft() - getWidth()) * this.p * this.e);
                    if (left > 0) {
                        left = 0;
                    }
                    view.setX(left);
                }
            }
        }
    }

    private final void setContentView(View view) {
        this.g = view;
    }

    public final void setEnableGesture(boolean z) {
        this.n = z;
    }

    public final void setParallaxOffset(float f) {
        this.p = f;
    }

    public final void setPreFragment(Fragment fragment) {
        this.i = fragment;
    }

    public final void setSwipeAlpha(float f) {
        this.u = f;
    }

    public final void setEdgeLevel(int i) {
        LIZJ(i, null);
    }

    public final void setEdgeLevel(EdgeLevel edgeLevel) {
        LIZJ(-1, edgeLevel);
    }

    public final void setEdgeOrientation(int i) {
        this.f12146m = i;
        this.c.setEdgeTrackingEnabled(i);
        if (i != 2 && i != 3) {
            return;
        }
        this.k = getResources().getDrawable(R.drawable.__res_0x7f0858b3);
        invalidate();
    }

    public final void setScrollThresHold(float f) {
        if (f < 1.0f && f > 0.0f) {
            this.b = f;
        } else {
            "Threshold value should be between 0 and 1.0".toString();
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeBackLayout(Context mContext) {
        float gestureSlideThreshold;
        super(mContext, null, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        if (SearchBackGestureOptimize.LIZLLL()) {
            gestureSlideThreshold = SearchBackGestureOptimize.LIZJ().getGestureSlideThreshold();
        } else {
            gestureSlideThreshold = 0.4f;
        }
        this.b = gestureSlideThreshold;
        this.l = new Rect();
        this.p = 0.33f;
        this.u = 0.5f;
        this.x = new ArrayList();
        SearchViewDragHelper searchViewDragHelperCreate = SearchViewDragHelper.create(this, new ViewDragHelper.Callback() { // from class: X.0hF4
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                SwipeBackLayout swipeBackLayout = this.LIZ;
                if (swipeBackLayout.h != null) {
                    return 1;
                }
                KeyEventDispatcher.Component component = swipeBackLayout.f;
                if (component instanceof InterfaceC1178560gfL) {
                    Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.swipeback.ISwipeBackActivity");
                    if (((InterfaceC1178560gfL) component).swipeBackPriority()) {
                        return 1;
                    }
                    return 0;
                }
                return 0;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                Fragment fragment;
                View view;
                super.onViewDragStateChanged(i);
                if (i == 0 && (fragment = this.LIZ.i) != null && (view = fragment.getView()) != null) {
                    view.setX(0.0f);
                }
                Iterator it = ((ArrayList) this.LIZ.x).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1200720hF5) it.next()).onDragStateChange(i);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onEdgeTouched(int i, int i2) {
                super.onEdgeTouched(i, i2);
                SwipeBackLayout swipeBackLayout = this.LIZ;
                if ((swipeBackLayout.f12146m & i) != 0) {
                    swipeBackLayout.o = i;
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                FragmentManager fragmentManager;
                List<Fragment> fragments;
                Intrinsics.checkNotNullParameter(child, "child");
                SwipeBackLayout swipeBackLayout = this.LIZ;
                boolean zIsEdgeTouched = swipeBackLayout.c.isEdgeTouched(swipeBackLayout.f12146m, i);
                if (this.LIZ.c.getViewDragState() == 2) {
                    return false;
                }
                if (zIsEdgeTouched) {
                    if (this.LIZ.c.isEdgeTouched(1, i)) {
                        this.LIZ.o = 1;
                    } else if (this.LIZ.c.isEdgeTouched(2, i)) {
                        this.LIZ.o = 2;
                    }
                    Iterator it = ((ArrayList) this.LIZ.x).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1200720hF5) it.next()).onEdgeTouch(this.LIZ.o);
                    }
                    SwipeBackLayout swipeBackLayout2 = this.LIZ;
                    Fragment fragment = swipeBackLayout2.i;
                    if (fragment == null) {
                        Fragment fragment2 = swipeBackLayout2.h;
                        if (fragment2 != null && (fragmentManager = fragment2.getFragmentManager()) != null && (fragments = fragmentManager.getFragments()) != null && fragments.size() > 1) {
                            int iIndexOf = fragments.indexOf(this.LIZ.h) - 1;
                            while (true) {
                                if (-1 < iIndexOf) {
                                    Fragment fragment3 = fragments.get(iIndexOf);
                                    if (fragment3 != null && fragment3.getView() != null) {
                                        View view = fragment3.getView();
                                        Intrinsics.checkNotNull(view);
                                        view.setVisibility(0);
                                        this.LIZ.i = fragment3;
                                        break;
                                    }
                                    iIndexOf--;
                                } else {
                                    break;
                                }
                            }
                        }
                    } else {
                        Intrinsics.checkNotNull(fragment);
                        View view2 = fragment.getView();
                        if (view2 != null && view2.getVisibility() != 0) {
                            view2.setVisibility(0);
                            return zIsEdgeTouched;
                        }
                    }
                }
                return zIsEdgeTouched;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                int width = child.getWidth();
                int i3 = this.LIZ.o;
                if ((i3 & 1) != 0) {
                    return Math.min(Math.max(i, 0), width);
                }
                if ((i3 & 2) == 0) {
                    return 0;
                }
                return Math.max(Math.min(i, 0), -width);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r7, float r8, float r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "releasedChild"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    int r3 = r7.getWidth()
                    com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r4 = r6.LIZ
                    int r5 = r4.o
                    r0 = r5 & 1
                    r1 = 0
                    r2 = 0
                    if (r0 == 0) goto L2e
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    if (r0 > 0) goto L23
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    if (r0 != 0) goto L42
                    float r1 = r4.d
                    float r0 = r4.b
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L42
                L23:
                    com.ss.android.ugc.aweme.search.swipeback.SearchViewDragHelper r0 = r4.c
                    r0.settleCapturedViewAt(r3, r2)
                    com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r0 = r6.LIZ
                    r0.invalidate()
                    return
                L2e:
                    r0 = r5 & 2
                    if (r0 == 0) goto L42
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    if (r0 < 0) goto L40
                    if (r0 != 0) goto L42
                    float r1 = r4.d
                    float r0 = r4.b
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L42
                L40:
                    int r3 = -r3
                    goto L23
                L42:
                    r3 = 0
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1200710hF4.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onViewPositionChanged(changedView, i, i2, i3, i4);
                SwipeBackLayout swipeBackLayout = this.LIZ;
                int i5 = swipeBackLayout.o;
                if ((i5 & 1) != 0) {
                    if (swipeBackLayout.getCapturedContentView() != null) {
                        SwipeBackLayout swipeBackLayout2 = this.LIZ;
                        if (swipeBackLayout2.j != null) {
                            Intrinsics.checkNotNull(swipeBackLayout2.getCapturedContentView());
                            swipeBackLayout2.d = Math.abs(i / r0.getWidth());
                        }
                    }
                } else if ((i5 & 2) != 0 && swipeBackLayout.getCapturedContentView() != null) {
                    SwipeBackLayout swipeBackLayout3 = this.LIZ;
                    if (swipeBackLayout3.k != null) {
                        Intrinsics.checkNotNull(swipeBackLayout3.getCapturedContentView());
                        swipeBackLayout3.d = Math.abs(i / r0.getWidth());
                    }
                }
                SwipeBackLayout swipeBackLayout4 = this.LIZ;
                swipeBackLayout4.d = Math.min(Math.max(swipeBackLayout4.d, 0.0f), 1.0f);
                SwipeBackLayout swipeBackLayout5 = this.LIZ;
                swipeBackLayout5.s = i;
                swipeBackLayout5.f12147t = i2;
                swipeBackLayout5.invalidate();
                if (this.LIZ.c.getViewDragState() == 1) {
                    SwipeBackLayout swipeBackLayout6 = this.LIZ;
                    float f = swipeBackLayout6.d;
                    if (f < 1.0f && f > 0.0f) {
                        Iterator it = ((ArrayList) swipeBackLayout6.x).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1200720hF5) it.next()).onDragScrolled(this.LIZ.d);
                        }
                    }
                }
                SwipeBackLayout swipeBackLayout7 = this.LIZ;
                if (swipeBackLayout7.d >= 1.0f) {
                    Fragment fragment = swipeBackLayout7.h;
                    if (fragment != null) {
                        if (swipeBackLayout7.q) {
                            return;
                        }
                        Intrinsics.checkNotNull(fragment);
                        if (!fragment.isDetached()) {
                            this.LIZ.LIZIZ();
                            return;
                        }
                        return;
                    }
                    FragmentActivity fragmentActivity = swipeBackLayout7.f;
                    if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
                        swipeBackLayout7.LIZIZ();
                        fragmentActivity.finish();
                        fragmentActivity.overridePendingTransition(0, 0);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(searchViewDragHelperCreate, "create(...)");
        this.c = searchViewDragHelperCreate;
        searchViewDragHelperCreate.setCanScrollCheck(1);
        this.j = getResources().getDrawable(R.drawable.__res_0x7f0858b2);
        invalidate();
        setEdgeOrientation(1);
    }

    public final void LIZ(FragmentActivity fragmentActivity) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        this.f = fragmentActivity;
        if (fragmentActivity != null) {
            TypedArray typedArrayObtainStyledAttributes = fragmentActivity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundResource(resourceId);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                viewGroup.addView(this, 0);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.n) {
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            try {
                this.c.processTouchEvent(event);
                zOnTouchEvent = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.swipeback.SwipeBackLayout", "com_ss_android_ugc_aweme_search_swipeback_SwipeBackLayout__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.swipeback.SwipeBackLayout", "com_ss_android_ugc_aweme_search_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zShouldInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.n) {
            zShouldInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } else if (SearchBackGestureOptimize.LIZLLL() && SearchBackGestureOptimize.LIZJ().getGestureHorizontalAngle() > 0) {
            int action = ev.getAction();
            if (action != 0) {
                if (action == 2) {
                    double dAbs = Math.abs(Math.toDegrees(Math.atan2(ev.getRawY() - this.w, ev.getRawX() - this.v)));
                    int gestureHorizontalAngle = SearchBackGestureOptimize.LIZJ().getGestureHorizontalAngle();
                    if ((dAbs < 0.0d || dAbs > gestureHorizontalAngle / 2) && (dAbs > 180.0d || dAbs < 180 - (gestureHorizontalAngle / 2))) {
                        zShouldInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                    }
                }
            } else {
                this.v = ev.getRawX();
                this.w = ev.getRawY();
            }
            zShouldInterceptTouchEvent = this.c.shouldInterceptTouchEvent(ev);
        } else {
            try {
                zShouldInterceptTouchEvent = this.c.shouldInterceptTouchEvent(ev);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.swipeback.SwipeBackLayout", "com_ss_android_ugc_aweme_search_swipeback_SwipeBackLayout__onInterceptTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                zShouldInterceptTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zShouldInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.swipeback.SwipeBackLayout", "com_ss_android_ugc_aweme_search_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i, EdgeLevel edgeLevel) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.a.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            if (i >= 0) {
                this.c.setEdgeSize(i);
                return;
            }
            if (edgeLevel == EdgeLevel.MAX) {
                this.c.setEdgeSize(displayMetrics.widthPixels);
            } else if (edgeLevel == EdgeLevel.MED) {
                this.c.setEdgeSize(displayMetrics.widthPixels / 2);
            } else {
                this.c.setEdgeSize((int) ((20 * displayMetrics.density) + 0.5f));
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.swipeback.SwipeBackLayout", "validateEdgeLevel", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.swipeback.SwipeBackLayout", "validateEdgeLevel", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        boolean z;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.g) {
            z = true;
        } else {
            z = false;
        }
        boolean zDrawChild = super.drawChild(canvas, child, j);
        if (z && this.e > 0.0f && this.c.getViewDragState() != 0) {
            Rect rect = this.l;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(child, rect);
            int i = this.o;
            if ((i & 1) != 0) {
                Drawable drawable2 = this.j;
                if (drawable2 != null) {
                    drawable2.setBounds(rect.left - drawable2.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
                    drawable2.setAlpha((int) (this.e * 255));
                    drawable2.draw(canvas);
                }
            } else if ((i & 2) != 0 && (drawable = this.k) != null) {
                int i2 = rect.right;
                drawable.setBounds(i2, rect.top, drawable.getIntrinsicWidth() + i2, rect.bottom);
                drawable.setAlpha((int) (this.e * 255));
                drawable.draw(canvas);
            }
            int i3 = ((int) ((153 * this.e) * this.u)) << 24;
            int i4 = this.o;
            if ((i4 & 1) != 0) {
                canvas.clipRect(0, 0, child.getLeft(), getHeight());
            } else if ((i4 & 2) != 0) {
                canvas.clipRect(child.getRight(), 0, getRight(), getHeight());
            }
            canvas.drawColor(i3);
        }
        return zDrawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = true;
        View view = this.g;
        if (view != null) {
            int i5 = this.s;
            view.layout(i5, this.f12147t, view.getMeasuredWidth() + i5, this.f12147t + view.getMeasuredHeight());
        }
        this.r = false;
    }
}
