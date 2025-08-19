package com.ss.android.ugc.aweme.profile.subtab;

import X.C0XNL;
import X.C10OU;
import X.C10RV;
import X.C1214150hak;
import X.C1323980kRt;
import X.InterfaceC1323950kRq;
import X.InterfaceC1323990kRu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.experiment.ProfileSubTabScrollViewExceptionSetting;
import defpackage.v2;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ProfileSubTabScrollView extends LinearLayout implements InterfaceC1323950kRq, NestedScrollingParent3, InterfaceC1323990kRu, GestureDetector.OnGestureListener {
    public int a;
    public final Lazy b;
    public final C1323980kRt c;
    public C10RV d;
    public final Lazy e;
    public int f;
    public final Lazy g;
    public int h;
    public boolean i;
    public C10OU j;

    public boolean LIZIZ() {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return i == 2;
    }

    public final int getBottomHeight() {
        return this.h;
    }

    public final C10OU getScrollCallback() {
        return this.j;
    }

    public final C10RV getSubTabScrollViewProvider() {
        return this.d;
    }

    @Override // X.InterfaceC1323950kRq
    public final boolean isTop() {
        return !this.i;
    }

    private final GestureDetectorCompat getMDetector() {
        return (GestureDetectorCompat) this.b.getValue();
    }

    private final NestedScrollingParentHelper getMScrollableHelper() {
        return (NestedScrollingParentHelper) this.g.getValue();
    }

    private final View getTopView() {
        return (View) this.e.getValue();
    }

    public final void setBottomHeight(int i) {
        this.h = i;
    }

    public final void setOverTop(boolean z) {
        this.i = z;
    }

    public final void setScrollCallback(C10OU c10ou) {
        this.j = c10ou;
    }

    public final void setSubTabScrollViewProvider(C10RV c10rv) {
        this.d = c10rv;
    }

    private final void setUpOverTopFlag(View view) {
        View viewLIZ;
        if (LIZIZ()) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
                this.i = true;
                return;
            }
            C10RV c10rv = this.d;
            if (c10rv != null && (viewLIZ = c10rv.LIZ()) != null) {
                setSubFragmentOnTopFlag(viewLIZ);
                return;
            } else {
                this.i = false;
                return;
            }
        }
        setUpOverTopFlagOld(view);
    }

    public final void setSubFragmentOnTopFlag(View subScrollView) {
        Intrinsics.checkNotNullParameter(subScrollView, "subScrollView");
        if ((subScrollView instanceof ScrollView) || (subScrollView instanceof RecyclerView) || (subScrollView instanceof AdapterView) || (subScrollView instanceof InterfaceC1323950kRq)) {
            this.c.LIZ = subScrollView;
            this.i = !r0.LIZIZ();
        }
    }

    private final void setUpOverTopFlagOld(View view) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
            this.i = true;
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.push(view);
        while (true) {
            if (!linkedList.isEmpty()) {
                View view2 = (View) linkedList.poll();
                if (view2 != null && ((view2 instanceof ScrollView) || (view2 instanceof RecyclerView) || (view2 instanceof AdapterView) || (view2 instanceof InterfaceC1323950kRq))) {
                    C1323980kRt c1323980kRt = this.c;
                    c1323980kRt.LIZ = view2;
                    if (!c1323980kRt.LIZIZ()) {
                        this.i = true;
                        C10OU c10ou = this.j;
                        if (c10ou != null) {
                            c10ou.C9();
                            return;
                        }
                        return;
                    }
                }
                if (view2 instanceof FixedRatioFrameLayout) {
                    this.i = false;
                    return;
                } else if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        linkedList.addLast(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    }
                }
            } else {
                this.i = false;
                return;
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getMDetector().onTouchEvent(event)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.pro146", "com_ss_android_ugc_aweme_profile_subtab_ProfileSubTabScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileSubTabScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        getMScrollableHelper().onStopNestedScroll(target, i);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Exception {
        try {
            super.onMeasure(i, i2);
            int childCount = getChildCount();
            int measuredHeight = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                measureChildWithMargins(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3), i, 0, i2, 0);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getVisibility() == 0) {
                    measuredHeight += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getMeasuredHeight() + C1214150hak.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3)) + C1214150hak.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3));
                }
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.pro146", "omea", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = ProfileSubTabScrollViewExceptionSetting.LIZ;
            if (((Boolean) ProfileSubTabScrollViewExceptionSetting.LIZ.getValue()).booleanValue()) {
                EnsureManager.ensureNotReachHere(e, "ProfileSubTabScrollView_onMeasure");
                return;
            }
            throw e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSubTabScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(context, this, 83));
        this.c = new C1323980kRt();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 595));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 594));
    }

    @Override // X.InterfaceC1323990kRu
    public final void LIZ(int i, int i2, int i3) {
        View viewLIZ;
        C10RV c10rv = this.d;
        if (c10rv != null && (viewLIZ = c10rv.LIZ()) != null) {
            if (viewLIZ instanceof RecyclerView) {
                ((RecyclerView) viewLIZ).fling(0, i);
                return;
            }
            if (viewLIZ instanceof ListView) {
                ((AbsListView) viewLIZ).fling(i);
                return;
            }
            if (viewLIZ instanceof ScrollView) {
                ((ScrollView) viewLIZ).fling(i);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown type scroll view In CollectTab: ");
            sb.append(viewLIZ);
            CrashlyticsWrapper.catchException(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        View topView;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        setUpOverTopFlag(child);
        View topView2 = getTopView();
        int height = 0;
        if (topView2 != null && topView2.getVisibility() == 0 && (topView = getTopView()) != null) {
            height = topView.getHeight();
        }
        this.f = height;
        getMScrollableHelper().onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (f2 >= 0.0f || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0) {
            return false;
        }
        int i = (int) f2;
        if (i < 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i <= 0) {
                i = -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            }
        } else {
            i = 0;
        }
        scrollBy(0, i);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    @Override // androidx.core.view.NestedScrollingParent2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedPreScroll(android.view.View r6, int r7, int r8, int[] r9, int r10) {
        /*
            r5 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "consumed"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 2
            int[] r4 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r5, r4)
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.view.ViewParent r1 = r5.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View r1 = (android.view.View) r1
            r1.getGlobalVisibleRect(r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.experiment.ProfileSubTabScrollViewScrollFixSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 1
            if (r0 == 0) goto L3e
            int r1 = r2.left
            android.content.Context r0 = r5.getContext()
            int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            if (r1 >= r0) goto L4d
        L3e:
            r1 = r4[r3]
            int r0 = r5.getHeight()
            int r1 = r1 + r0
            int r0 = r5.h
            int r1 = r1 + r0
            int r0 = r2.bottom
            int r1 = r1 - r0
            r5.a = r1
        L4d:
            int r1 = r5.a
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            r2 = 0
            if (r0 < 0) goto L7e
            if (r0 >= r1) goto L7e
            boolean r0 = r5.LIZIZ()
            if (r0 != 0) goto L7e
            if (r8 <= 0) goto L82
            int r1 = r5.a
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            if (r0 < 0) goto L82
            if (r0 >= r1) goto L82
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            int r0 = r0 + r8
            int r1 = r5.a
            if (r0 <= r1) goto L79
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            int r8 = r1 - r0
        L79:
            r9[r3] = r8
            r5.scrollBy(r2, r8)
        L7e:
            r5.setUpOverTopFlag(r6)
            return
        L82:
            r8 = 0
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView.onNestedPreScroll(android.view.View, int, int, int[], int):void");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i4 < 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i4 <= 0) {
                i4 = -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            }
        } else {
            i4 = 0;
        }
        consumed[1] = i4;
        scrollBy(0, i4);
        setUpOverTopFlag(target);
    }
}
