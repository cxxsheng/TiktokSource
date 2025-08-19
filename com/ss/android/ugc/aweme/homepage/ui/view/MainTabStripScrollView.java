package com.ss.android.ugc.aweme.homepage.ui.view;

import X.AbstractC21647719h2;
import X.AbstractRunnableC2210391BWg;
import X.C0XNL;
import X.C1759090vlg;
import X.C1BTG;
import X.C1BV7;
import X.C1BWF;
import X.C1BWL;
import X.C1BWY;
import X.C1FJ4;
import X.C20517715Ae;
import X.C2209211BRs;
import X.C2272091Dpk;
import X.C565630M0g;
import X.InterfaceC1660210tCC;
import X.InterfaceC21636419fD;
import X.ViewTreeObserverOnGlobalLayoutListenerC2210371BWe;
import Y.AObserverS214S0300000_46;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.FirstLaunchPostCommitOpt;
import com.ss.android.ugc.aweme.experiment.HpPriorityToShowLatterTab;
import com.ss.android.ugc.aweme.experiment.HpTopTabAlignOffsetExp;
import com.ss.android.ugc.aweme.experiment.ReduceInvalidateOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTopActivityTabExposeOptExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTopMainTabRightTabExposeNumExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTopTabVisibilityThresholdExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixTopScrollViewHandlerExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpDragEndAdsorbToRightExp;
import com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerMargin;
import com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl.TopTabContainerMarginDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;
import com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener;
import com.ss.android.ugc.aweme.optimize.FirstLaunchPostCommitExecutor;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MainTabStripScrollView extends HorizontalScrollView implements InterfaceC1660210tCC, InterfaceC21636419fD, ViewTreeObserver.OnGlobalLayoutListener {
    public final TransmitHandler A;
    public int B;
    public boolean C;
    public final Lazy D;
    public final Lazy E;
    public boolean F;
    public final Lazy G;
    public float a;
    public int b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public FlippableViewPager g;
    public List<? extends View> h;
    public int i;
    public int j;
    public View k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f10403m;
    public OnMainTabStripScrollListener n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f10404t;
    public MainTitleBar u;
    public final Function1<Integer, Unit> v;
    public final C1759090vlg w;
    public int x;
    public int y;
    public float z;

    @Override // X.InterfaceC1660210tCC
    public String getListenerId() {
        return "MainTabStripScrollView";
    }

    private final int getRightAlignX() {
        return this.i + this.p;
    }

    private final Runnable getMSelectRunnable() {
        return (Runnable) this.G.getValue();
    }

    public final AbstractRunnableC2210391BWg getCheckScrollReasonRunnable() {
        return (AbstractRunnableC2210391BWg) this.E.getValue();
    }

    public final Runnable getMScrollRunnable() {
        return (Runnable) this.D.getValue();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Lazy lazy = FirstLaunchPostCommitExecutor.LIZ;
        final ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 817);
        if (FirstLaunchPostCommitExecutor.LIZIZ && ((Number) FirstLaunchPostCommitOpt.LIZ.getValue()).intValue() == 1) {
            Choreographer choreographer = (Choreographer) FirstLaunchPostCommitExecutor.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(choreographer, "<get-choreographer>(...)");
            C2272091Dpk.LIZIZ(choreographer, new Runnable() { // from class: X.0JbI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS877S0100000_46.invoke();
                }
            });
            return;
        }
        aLambdaS877S0100000_46.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        int size;
        View view;
        int i;
        View view2;
        List<? extends View> list;
        int size2;
        View view3;
        OnMainTabStripScrollListener onMainTabStripScrollListener;
        float f = 0.75f;
        float f2 = 0.9f;
        boolean z = true;
        if (HpDragEndAdsorbToRightExp.LIZ()) {
            if (this.q > 0 && (list = this.h) != null && (size2 = list.size()) > 0) {
                int i2 = this.j;
                if (i2 < 0 || i2 >= size2) {
                    this.j = size2 - 1;
                }
                List<? extends View> list2 = this.h;
                if (list2 != null && (view3 = (View) CollectionsKt___CollectionsKt.getOrNull(list2, this.j)) != null) {
                    float scrollX = (getScrollX() + this.q) - view3.getLeft();
                    if (!HpDragEndAdsorbToRightExp.LIZ()) {
                        if (!HpPriorityToShowLatterTab.LIZIZ()) {
                            f = 0.33333334f;
                        }
                        f2 = f;
                    }
                    if (scrollX > f2 * view3.getWidth()) {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (boolValueOf != null && (onMainTabStripScrollListener = this.n) != null) {
                        onMainTabStripScrollListener.LIZ(boolValueOf.booleanValue());
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ALog.i("MainTabStripScrollView", "checkMainTabStripScrollListener called");
        List<? extends View> list3 = this.h;
        if (list3 != null && (size = list3.size()) > 0) {
            int i3 = this.j;
            if (i3 < 0 || i3 >= size) {
                this.j = size - 1;
            }
            List<? extends View> list4 = this.h;
            if (list4 != null && (view = list4.get(this.j)) != 0) {
                Object parent = getParent();
                int right = getRight();
                if (right > 0 && right != this.x) {
                    this.x = right;
                }
                if (this.x <= 0) {
                    ALog.i("MainTabStripScrollView", "checkMainTabStripScrollListener mMaxScrollViewRight lt zero.");
                    return;
                }
                if (PadCommonServiceImpl.LIZJ().isPad()) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    int[] iArr2 = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr2);
                    int i4 = iArr[0] - iArr2[0];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adjustMaxScrollViewRightIfMagicWindow xOffSet=");
                    sb.append(i4);
                    ALog.i("MainTabStripScrollView", StringBuilderCache.release(sb));
                    this.x = getRight() + i4;
                }
                if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    i = ((RelativeLayout.LayoutParams) layoutParams).leftMargin;
                } else {
                    i = 0;
                }
                int[] iArr3 = new int[2];
                if (view instanceof C1BWL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(((C1BWL) view).getContentView(), iArr3);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr3);
                }
                int[] iArr4 = new int[2];
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr4);
                }
                int paddingLeft = (iArr3[0] - iArr4[0]) + view.getPaddingLeft() + i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkMainTabStripScrollListener lastTabViewStartX=");
                sb2.append(paddingLeft);
                sb2.append(", mMaxScrollViewRight=");
                sb2.append(this.x);
                ALog.i("MainTabStripScrollView", StringBuilderCache.release(sb2));
                float f3 = this.x - paddingLeft;
                if (!HpDragEndAdsorbToRightExp.LIZ()) {
                    if (!HpPriorityToShowLatterTab.LIZIZ()) {
                        f = 0.33333334f;
                    }
                    f2 = f;
                }
                if (f3 > f2 * view.getWidth()) {
                    z = false;
                }
                OnMainTabStripScrollListener onMainTabStripScrollListener2 = this.n;
                if (onMainTabStripScrollListener2 != null) {
                    onMainTabStripScrollListener2.LIZ(z);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkMainTabStripScrollListener onLastTabFullyGone=");
                sb3.append(z);
                ALog.i("MainTabStripScrollView", StringBuilderCache.release(sb3));
            }
        }
    }

    public final void setHalfScreenWidth(int i) {
        this.b = i;
    }

    public final void setOnMainTabStripScrollListener(OnMainTabStripScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    public final void setLeftSpace(int i) {
        if (i != this.i) {
            this.i = i;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1BWh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainTabStripScrollView mainTabStripScrollView = this.a;
                    mainTabStripScrollView.x = mainTabStripScrollView.getRight();
                }
            });
        }
    }

    public static Integer LJI(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        if (width <= 0 && (((layoutParams = view.getLayoutParams()) == null || (width = layoutParams.width) <= 0) && (width = view.getMeasuredWidth()) <= 0)) {
            return null;
        }
        return Integer.valueOf(width);
    }

    public final MainTitleBar LIZLLL(View view) {
        MainTitleBar mainTitleBar = this.u;
        if (mainTitleBar != null) {
            return mainTitleBar;
        }
        if (view instanceof MainTitleBar) {
            MainTitleBar mainTitleBar2 = (MainTitleBar) view;
            this.u = mainTitleBar2;
            return mainTitleBar2;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return LIZLLL((View) parent);
        }
        return null;
    }

    public final int LJ(int i) {
        List<? extends View> list;
        if (i >= this.j && (list = this.h) != null) {
            int size = list.size();
            Lazy lazy = HomeTopMainTabRightTabExposeNumExp.LIZ;
            if (i >= size - ((Number) lazy.getValue()).intValue()) {
                return size - 1;
            }
            return ((Number) lazy.getValue()).intValue() + i;
        }
        return i;
    }

    public final String LJIIIZ(int i) {
        KeyEvent.Callback callback;
        C1BWY c1bwy;
        List<? extends View> list = this.h;
        if (list == null) {
            return null;
        }
        Intrinsics.checkNotNull(list);
        if (i >= list.size()) {
            return null;
        }
        List<? extends View> list2 = this.h;
        if (list2 != null) {
            callback = (View) list2.get(i);
        } else {
            callback = null;
        }
        if (!(callback instanceof C1BWY) || (c1bwy = (C1BWY) callback) == null) {
            return null;
        }
        return c1bwy.getCurrentTabId();
    }

    public final boolean LJIIJ(int i) {
        ITopTabAbility topTabAbility;
        Map<String, Float> tabVisiblePercentage;
        Float f;
        String strLJIIIZ = LJIIIZ(i);
        if (strLJIIIZ == null || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (tabVisiblePercentage = topTabAbility.getTabVisiblePercentage()) == null || (f = tabVisiblePercentage.get(strLJIIIZ)) == null || f.floatValue() < ((Number) HomeTopTabVisibilityThresholdExp.LIZ.getValue()).floatValue()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.f++;
        if (ev.getAction() == 0) {
            this.a = ev.getRawX();
        }
        if (ev.getAction() == 1 && ev.getRawX() - this.a > 30.0f) {
            ThreadUtils.LIZJ(50L, getMSelectRunnable());
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected() called with: position = ");
        sb.append(i);
        c1btg.LIZLLL("MainTabStripScrollView", StringBuilderCache.release(sb));
        if (!this.F) {
            String strLJIIIZ = LJIIIZ(i);
            ThreadUtils.LIZ(getMSelectRunnable());
            OnMainTabStripScrollListener onMainTabStripScrollListener = this.n;
            if (onMainTabStripScrollListener != null) {
                onMainTabStripScrollListener.onTabSelected(strLJIIIZ);
            }
            this.F = true;
        }
    }

    public final int LJIIIIZZ(int i) {
        View view;
        View view2;
        int iIntValue;
        if (HpPriorityToShowLatterTab.LIZIZ()) {
            return LJII(i, false);
        }
        List<? extends View> list = this.h;
        if (list == null || (view = list.get(LJ(i))) == null) {
            return 0;
        }
        int left = (int) (view.getLeft() + this.i + (view.getWidth() / 2.0f) + 0.5f);
        Object parent = getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (LJI(view2) != null) {
            iIntValue = (int) ((r0.intValue() / 2.0f) + 0.5f);
        } else {
            iIntValue = this.b;
        }
        return left - iIntValue;
    }

    public final void LJIILL(int i) {
        List<View> listEmptyList;
        int iLIZ;
        int iLIZJ;
        C1BV7 c1bv7LIZIZ = C1BWF.LIZIZ();
        if (c1bv7LIZIZ != null) {
            c1bv7LIZIZ.LJJLJ();
        }
        C1BV7 c1bv7LIZIZ2 = C1BWF.LIZIZ();
        if (c1bv7LIZIZ2 == null || (listEmptyList = c1bv7LIZIZ2.LJJLJLI()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ITopTabContainerMargin iTopTabContainerMarginLIZIZ = TopTabContainerMarginDefaultImpl.LIZIZ();
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.W3()) {
            C20517715Ae.LIZ.getClass();
            iLIZ = C20517715Ae.LIZ();
        } else {
            listEmptyList.size();
            iLIZ = iTopTabContainerMarginLIZIZ.LIZ();
        }
        if (c1fj4.W3()) {
            C20517715Ae.LIZ.getClass();
            iLIZJ = C20517715Ae.LIZIZ();
        } else {
            listEmptyList.size();
            iLIZJ = iTopTabContainerMarginLIZIZ.LIZJ();
        }
        this.q = (i - iLIZ) - iLIZJ;
        LIZIZ();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged() called with: state = ");
        sb.append(i);
        c1btg.LIZLLL("MainTabStripScrollView", StringBuilderCache.release(sb));
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && !this.c && !HpPriorityToShowLatterTab.LIZIZ()) {
                    LJIIL(this.e, true);
                    return;
                }
                return;
            }
            this.c = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.d >= 600 && !HpPriorityToShowLatterTab.LIZIZ()) {
                LJIIL(this.e, true);
            }
            this.d = jCurrentTimeMillis;
            OnMainTabStripScrollListener onMainTabStripScrollListener = this.n;
            if (onMainTabStripScrollListener == null) {
                return;
            }
            onMainTabStripScrollListener.LIZIZ();
            return;
        }
        this.y = -1;
        this.z = -1.0f;
        this.c = false;
        if (HpPriorityToShowLatterTab.LIZIZ()) {
            return;
        }
        LJIIL(this.e, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ(int i) {
        int size;
        List<? extends View> list;
        View view;
        List<? extends View> list2;
        View view2;
        int width;
        List<? extends View> list3 = this.h;
        if (list3 == null || (size = list3.size()) <= 0 || i >= size || (list = this.h) == null || (view = (View) CollectionsKt___CollectionsKt.getOrNull(list, i)) == 0 || (list2 = this.h) == null || (view2 = (View) CollectionsKt___CollectionsKt.getOrNull(list2, size - 1)) == 0 || (width = getWidth()) <= 0) {
            return false;
        }
        int[] iArr = new int[2];
        if (view instanceof C1BWL) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(((C1BWL) view).getContentView(), iArr);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        int[] iArr2 = new int[2];
        if (view2 instanceof C1BWL) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(((C1BWL) view2).getContentView(), iArr2);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
        }
        int width2 = ((iArr2[0] - iArr[0]) + view2.getWidth()) - width;
        if (width2 > 0 && (view.getWidth() - width2) / view.getWidth() < ((Number) HomeTopTabVisibilityThresholdExp.LIZ.getValue()).floatValue()) {
            return false;
        }
        return true;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 2) {
                OnMainTabStripScrollListener onMainTabStripScrollListener = this.n;
                if (onMainTabStripScrollListener != null) {
                    onMainTabStripScrollListener.LIZIZ();
                }
                OnMainTabStripScrollListener onMainTabStripScrollListener2 = this.n;
                if (onMainTabStripScrollListener2 != null) {
                    onMainTabStripScrollListener2.LIZJ(OnMainTabStripScrollListener.TouchScrollState.TOUCH_SCROLL);
                }
                AbstractRunnableC2210391BWg checkScrollReasonRunnable = getCheckScrollReasonRunnable();
                OnMainTabStripScrollListener.ScrollReason scrollReason = OnMainTabStripScrollListener.ScrollReason.DRAG_SLIDE;
                checkScrollReasonRunnable.getClass();
                Intrinsics.checkNotNullParameter(scrollReason, "<set-?>");
                checkScrollReasonRunnable.a = scrollReason;
                QmiHandler.removeCallbacks2(this.A, getMScrollRunnable());
            } else if (numValueOf.intValue() == 1) {
                this.A.post(getMScrollRunnable());
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.MainTabStripScrollView", "com_ss_android_ugc_aweme_homepage_ui_view_MainTabStripScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static String LJFF(FragmentActivity fragmentActivity, AbstractC21647719h2 abstractC21647719h2) {
        String currentPagerName = abstractC21647719h2.getCurrentPagerName();
        if (Intrinsics.areEqual(currentPagerName, "page_feed")) {
            return C2209211BRs.LIZ(fragmentActivity).d.LIZJ("page_feed");
        }
        return currentPagerName;
    }

    public final void LJIIL(int i, boolean z) {
        List<? extends View> list = this.h;
        if (list != null && i >= 0) {
            Intrinsics.checkNotNull(list);
            if (i < list.size()) {
                if (HomeTopActivityTabExposeOptExp.LIZ() && !z && this.f <= 1) {
                    return;
                }
                if (HpPriorityToShowLatterTab.LIZIZ()) {
                    smoothScrollBy(0, 0);
                    smoothScrollBy(0, 0);
                }
                int iLJIIIIZZ = LJIIIIZZ(i);
                scrollTo(iLJIIIIZZ, 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scrollToTabFinal position=");
                sb.append(i);
                sb.append(" newScrollX=");
                sb.append(iLJIIIIZZ);
                sb.append(" leftSpace=");
                sb.append(this.i);
                ALog.i("MainTabStripScrollView", StringBuilderCache.release(sb));
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    topTabAbility.updateIndicatorPosition(false);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabStripScrollView(Context context, AttributeSet attributeSet) {
        TransmitHandler transmitHandler;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = (int) ((ScreenUtils.getScreenWidth(getContext()) / 2.0f) + 0.5f);
        this.j = -1;
        this.o = true;
        this.v = new ALambdaS930S0100000_46(this, 493);
        this.w = new C1759090vlg(0);
        this.y = -1;
        this.z = -1.0f;
        if (((Boolean) HpBugFixTopScrollViewHandlerExp.LIZ.getValue()).booleanValue()) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "MainTabStripScrollView_<init>");
            transmitHandler = transmitHandler2;
        } else {
            TransmitHandler transmitHandler3 = new TransmitHandler();
            QmiHandler.setName2(transmitHandler3, "MainTabStripScrollView_<init>");
            transmitHandler = transmitHandler3;
        }
        this.A = transmitHandler;
        this.B = UserPublishActiveness.INVALID_VALUE;
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 815));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 814));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 816));
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJII(int i, boolean z) {
        View view;
        int iLIZ;
        int size;
        C1BWL c1bwl;
        View contentView;
        View view2;
        int iLIZ2;
        int i2;
        int size2;
        C1BWL c1bwl2;
        View contentView2;
        int horizontalFadingEdgeLength = 0;
        if (HpDragEndAdsorbToRightExp.LIZ()) {
            if (!z) {
                i = LJ(i);
            }
            List<? extends View> list = this.h;
            if (list == null || (view2 = (View) CollectionsKt___CollectionsKt.getOrNull(list, i)) == 0) {
                return 0;
            }
            if (!(view2 instanceof C1BWL) || (c1bwl2 = (C1BWL) view2) == null || (contentView2 = c1bwl2.getContentView()) == null || (iLIZ2 = ViewExtKt.LIZ(contentView2)) < 0) {
                iLIZ2 = 0;
            }
            if (((Boolean) HpTopTabAlignOffsetExp.LIZ.getValue()).booleanValue()) {
                List<? extends View> list2 = this.h;
                if (list2 != null) {
                    size2 = list2.size();
                } else {
                    size2 = 0;
                }
                if (i < size2 - 1) {
                    horizontalFadingEdgeLength = (-iLIZ2) + getHorizontalFadingEdgeLength();
                }
            }
            int right = view2.getRight();
            int i3 = this.i;
            int i4 = right + i3 + horizontalFadingEdgeLength;
            if (i >= this.j) {
                i2 = this.q;
            } else {
                i2 = this.q - this.l;
            }
            return i4 - (i3 + i2);
        }
        if (!z) {
            i = LJ(i);
        }
        List<? extends View> list3 = this.h;
        if (list3 == null || (view = (View) CollectionsKt___CollectionsKt.getOrNull(list3, i)) == 0) {
            return 0;
        }
        if (!(view instanceof C1BWL) || (c1bwl = (C1BWL) view) == null || (contentView = c1bwl.getContentView()) == null || (iLIZ = ViewExtKt.LIZ(contentView)) < 0) {
            iLIZ = 0;
        }
        if (((Boolean) HpTopTabAlignOffsetExp.LIZ.getValue()).booleanValue()) {
            List<? extends View> list4 = this.h;
            if (list4 != null) {
                size = list4.size();
            } else {
                size = 0;
            }
            if (i < size - 1) {
                horizontalFadingEdgeLength = (-iLIZ) + getHorizontalFadingEdgeLength();
            }
        }
        return ((view.getRight() + this.i) + horizontalFadingEdgeLength) - getRightAlignX();
    }

    public final void LJIIJJI(float f, int i) {
        boolean z;
        int iLJIIIIZZ;
        int iLJIIIIZZ2;
        float f2;
        List<? extends View> list = this.h;
        if (list != null && !list.isEmpty()) {
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (HpPriorityToShowLatterTab.LIZIZ()) {
                    if (this.z != -1.0f && this.y != -1) {
                        LJIIL(i, true);
                        return;
                    } else {
                        LJIILJJIL(i, true);
                        return;
                    }
                }
                LJIIL(i, true);
                return;
            }
            if (this.z != -1.0f && this.y != -1) {
                int i2 = i + 1;
                List<? extends View> list2 = this.h;
                Intrinsics.checkNotNull(list2);
                if (i2 >= list2.size()) {
                    i2--;
                }
                List<? extends View> list3 = this.h;
                Intrinsics.checkNotNull(list3);
                if (i >= list3.size()) {
                    return;
                }
                List<? extends View> list4 = this.h;
                Intrinsics.checkNotNull(list4);
                if (i2 >= list4.size()) {
                    return;
                }
                int i3 = this.y;
                if (i > i3 || (i == i3 && f > this.z)) {
                    iLJIIIIZZ = LJIIIIZZ(i2);
                    iLJIIIIZZ2 = LJIIIIZZ(i);
                    f2 = f;
                } else {
                    iLJIIIIZZ = LJIIIIZZ(i);
                    iLJIIIIZZ2 = LJIIIIZZ(i2);
                    f2 = 1.0f - f;
                }
                int i4 = (int) (((iLJIIIIZZ - iLJIIIIZZ2) * f2) + iLJIIIIZZ2);
                if (f != 0.0f) {
                    scrollTo(i4, 0);
                }
                this.z = f;
                this.y = i;
                return;
            }
            this.z = f;
            this.y = i;
        }
    }

    public final void LJIILJJIL(int i, boolean z) {
        View view;
        int i2;
        List<? extends View> list = this.h;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (i < list.size()) {
                if (HomeTopActivityTabExposeOptExp.LIZ() && !z && this.f <= 1) {
                    return;
                }
                if (!this.o) {
                    LJIIL(i, z);
                    return;
                }
                Object parent = getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                Integer numLJI = LJI(view);
                if (numLJI != null) {
                    int iIntValue = numLJI.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smoothScrollToTabFinal getScreenWidth: ");
                    sb.append(iIntValue);
                    ALog.i("MainTabStripScrollView", StringBuilderCache.release(sb));
                    i2 = (int) ((iIntValue / 2.0f) + 0.5f);
                } else {
                    i2 = this.b;
                }
                int iLJIIIIZZ = LJIIIIZZ(i);
                if (((Number) ReduceInvalidateOpt.LIZ.getValue()).intValue() != 1 || Math.max(0, Math.min(iLJIIIIZZ, Math.max(0, getRight() - getWidth()))) - getScrollX() != 0) {
                    smoothScrollTo(iLJIIIIZZ, 0);
                }
                ALog.i("MainTabStripScrollView", "smoothScrollToTabFinal mRealHalfScreenWidth=" + i2 + ", mHalfScreenWidth=" + this.b + ", position=" + i + " newScrollX=" + iLJIIIIZZ + " leftSpace=" + this.i);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        AbstractRunnableC2210391BWg checkScrollReasonRunnable = getCheckScrollReasonRunnable();
        Boolean bool = checkScrollReasonRunnable.c;
        if (bool == null) {
            checkScrollReasonRunnable.c = Boolean.FALSE;
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            checkScrollReasonRunnable.c = Boolean.TRUE;
        }
        if (HomeTopActivityTabExposeOptExp.LIZ()) {
            return;
        }
        if (f >= 0.0f && f < 1.0f) {
            this.e = i;
            LJIIJJI(f, i);
            return;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrolled position: ");
        sb.append(i);
        sb.append(", positionOffset: ");
        sb.append(f);
        sb.append(", positionOffsetPixels: ");
        sb.append(i2);
        sb.append(", abort handle tab scroll.");
        c1btg.LIZ("MainTabStripScrollView", StringBuilderCache.release(sb));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.r != i) {
            this.r = i;
            if (HpPriorityToShowLatterTab.LIZIZ() && (view = this.k) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2210371BWe(this, view));
            }
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        LIZIZ();
        if (HpDragEndAdsorbToRightExp.LIZ()) {
            QmiHandler.removeCallbacks2(this.A, getCheckScrollReasonRunnable());
            this.A.postDelayed(getCheckScrollReasonRunnable(), 1000L);
        }
    }

    @Override // X.InterfaceC21636419fD
    public final void LIZ(float f, int i, int i2, int i3) {
        if (!HomeTopActivityTabExposeOptExp.LIZ()) {
            return;
        }
        if (f >= 0.0f && f < 1.0f) {
            this.e = i;
            LIZJ(i);
            if (i3 == 2) {
                if (!LJIIJ(i)) {
                    LJIIJJI(f, i);
                    return;
                }
                return;
            } else {
                if (i3 != 1) {
                    LJIIJJI(f, i);
                }
                this.f++;
                return;
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrolled position: ");
        sb.append(i);
        sb.append(", positionOffset: ");
        sb.append(f);
        sb.append(", positionOffsetPixels: ");
        sb.append(i2);
        sb.append(", abort handle tab scroll.");
        c1btg.LIZ("MainTabStripScrollView", StringBuilderCache.release(sb));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.s = getScrollX();
        super.onLayout(z, i, i2, i3, i4);
    }

    public final void LJIILIIL(FlippableViewPager flippableViewPager, List<? extends View> list, int i, int i2, View anchorView, int i3) {
        int screenWidth;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.g = flippableViewPager;
        this.h = list;
        this.i = i;
        this.j = i2;
        this.k = anchorView;
        this.l = i3;
        int iCurrentTabPosition = 0;
        if (HpDragEndAdsorbToRightExp.LIZ()) {
            MainTitleBar mainTitleBarLIZLLL = LIZLLL(this);
            if (mainTitleBarLIZLLL != null) {
                Function1<Integer, Unit> observer = this.v;
                Intrinsics.checkNotNullParameter(observer, "observer");
                if (!mainTitleBarLIZLLL.f10401t.contains(observer)) {
                    mainTitleBarLIZLLL.f10401t.add(observer);
                }
            }
            if (this.q <= 0) {
                MainTitleBar mainTitleBarLIZLLL2 = LIZLLL(this);
                if (mainTitleBarLIZLLL2 == null || (screenWidth = mainTitleBarLIZLLL2.getWidth()) <= 0) {
                    screenWidth = ScreenUtils.getScreenWidth(getContext());
                }
                LJIILL(screenWidth);
            }
        }
        ALog.i("MainTabStripScrollView", "setupMainTabStrip called");
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("top_tab")) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BWf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainTabStripScrollView mainTabStripScrollView = this.a;
                    FlippableViewPager flippableViewPager2 = mainTabStripScrollView.g;
                    if (flippableViewPager2 != null) {
                        flippableViewPager2.LJJIJLIJ(mainTabStripScrollView);
                    }
                    MainTabStripScrollView mainTabStripScrollView2 = this.a;
                    FlippableViewPager flippableViewPager3 = mainTabStripScrollView2.g;
                    if (flippableViewPager3 != null) {
                        flippableViewPager3.LIZJ(mainTabStripScrollView2);
                    }
                }
            });
        } else {
            FlippableViewPager flippableViewPager2 = this.g;
            if (flippableViewPager2 != null) {
                flippableViewPager2.LJJIJLIJ(this);
            }
            FlippableViewPager flippableViewPager3 = this.g;
            if (flippableViewPager3 != null) {
                flippableViewPager3.LIZJ(this);
            }
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            iCurrentTabPosition = topTabAbility.currentTabPosition();
        }
        this.e = iCurrentTabPosition;
        FlippableViewPager flippableViewPager4 = this.g;
        if (flippableViewPager4 != null) {
            flippableViewPager4.setCustomOnScrollListener(this);
        }
        LIZIZ();
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            this.f10403m = LJFF(fragmentActivity, abstractC21647719h2LIZ);
            abstractC21647719h2LIZ.ul1(fragmentActivity, new AObserverS214S0300000_46(this, abstractC21647719h2LIZ, fragmentActivity, 1));
            abstractC21647719h2LIZ.ql1(fragmentActivity, new AObserverS214S0300000_46(this, abstractC21647719h2LIZ, fragmentActivity, 2));
        }
        if (HpPriorityToShowLatterTab.LIZIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(anchorView.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2210371BWe(this, anchorView));
        }
    }
}
