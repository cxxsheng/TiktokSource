package com.ss.android.ugc.aweme.hubble.dynamic.doublelist;

import X.C1217130hfY;
import X.C1231270i2M;
import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HubbleDoubleListForLynx extends FrameLayout implements NestedScrollingChild3, NestedScrollingParent3, View.OnAttachStateChangeListener {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10435m = 0;
    public boolean a;
    public final FragmentContainerView b;
    public final C1231270i2M c;
    public Runnable d;
    public final int e;
    public NestedScrollingParentHelper f;
    public NestedScrollingChildHelper g;
    public boolean h;
    public int i;
    public float j;
    public final int[] k;
    public final int[] l;

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final Runnable getAttachRunnable() {
        return this.d;
    }

    public final C1231270i2M getFragment() {
        return this.c;
    }

    public final FragmentContainerView getFragmentContainerView() {
        return this.b;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return getScrollingParentHelper().getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().isNestedScrollingEnabled();
    }

    private final NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.g == null) {
            this.g = new NestedScrollingChildHelper(this);
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.g;
        Intrinsics.checkNotNull(nestedScrollingChildHelper);
        return nestedScrollingChildHelper;
    }

    private final NestedScrollingParentHelper getScrollingParentHelper() {
        if (this.f == null) {
            this.f = new NestedScrollingParentHelper(this);
        }
        NestedScrollingParentHelper nestedScrollingParentHelper = this.f;
        Intrinsics.checkNotNull(nestedScrollingParentHelper);
        return nestedScrollingParentHelper;
    }

    private final FragmentManager getSupportFragmentManager() {
        Object objCreateFailure;
        try {
            objCreateFailure = FragmentManager.findFragment(this).getChildFragmentManager();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hub1.dy.doublelist.HubbleDoubleListForLynx", "getSupportFragmentManager", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        FragmentManager fragmentManager = (FragmentManager) objCreateFailure;
        if (fragmentManager == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FragmentManager supportFragmentManager = C1217130hfY.LIZ(context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return supportFragmentManager;
        }
        return fragmentManager;
    }

    public final void setAttachRunnable(Runnable runnable) {
        this.d = runnable;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().hasNestedScrollingParent(i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(this.d);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        getScrollingChildHelper().stopNestedScroll(i);
    }

    public final void LIZ(Runnable runnable) {
        if (this.a) {
            return;
        }
        if (!isAttachedToWindow()) {
            this.d = runnable;
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(this.b.getId(), this.c, (String) null);
        if (runnable != null) {
            fragmentTransactionBeginTransaction.runOnCommit(runnable);
        }
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS857S0100000_26(this, 341));
        this.a = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubbleDoubleListForLynx(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(fragmentContainerView, "com.ss.android.ugc.aweme.hubble.dynamic.doublelist.HubbleDoubleListForLynx.<init>()");
        this.b = fragmentContainerView;
        this.c = new C1231270i2M();
        setNestedScrollingEnabled(true);
        addView(fragmentContainerView, new FrameLayout.LayoutParams(-1, -1));
        addOnAttachStateChangeListener(this);
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.i = -1;
        this.k = new int[2];
        this.l = new int[2];
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r5 = r7.getAction()
            r4 = 2
            r2 = 0
            if (r5 == 0) goto L5b
            r1 = -1
            r3 = 1
            if (r5 == r3) goto L53
            if (r5 == r4) goto L23
            r0 = 3
            if (r5 == r0) goto L53
        L16:
            boolean r2 = r6.h
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L8c
            boolean r5 = r0.booleanValue()
            goto L6d
        L23:
            int r0 = r6.i
            if (r0 == r1) goto L18
            int r0 = r7.findPointerIndex(r0)
            float r2 = r7.getY(r0)
            float r0 = r6.j
            float r0 = r2 - r0
            float r1 = java.lang.Math.abs(r0)
            int r0 = r6.e
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L16
            int r0 = r6.getNestedScrollAxes()
            r4 = r4 & r0
            if (r4 != 0) goto L16
            r6.h = r3
            r6.j = r2
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L16
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L16
        L53:
            r6.i = r1
            r6.h = r2
            r6.stopNestedScroll()
            goto L16
        L5b:
            float r0 = r7.getY()
            r6.j = r0
            int r0 = r7.getPointerId(r2)
            r6.i = r0
            r6.h = r2
            r6.startNestedScroll(r4, r2)
            goto L16
        L6d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L7f
            return r5
        L7f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.hub1.dy.doublelist.HubbleDoubleListForLynx"
            java.lang.String r0 = "com_ss_android_ugc_aweme_hubble_dynamic_doublelist_HubbleDoubleListForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8b:
            return r5
        L8c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hubble.dynamic.doublelist.HubbleDoubleListForLynx.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hubble.dynamic.doublelist.HubbleDoubleListForLynx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        getScrollingParentHelper().onStopNestedScroll(target, i);
        stopNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().startNestedScroll(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        getScrollingParentHelper().onNestedScrollAccepted(child, target, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        dispatchNestedPreScroll(i, i2, consumed, null, i3);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, null, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, iArr, i5, consumed);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, null, i5, consumed);
    }
}
