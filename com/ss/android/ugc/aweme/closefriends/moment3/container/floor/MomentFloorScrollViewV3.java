package com.ss.android.ugc.aweme.closefriends.moment3.container.floor;

import X.C0XNL;
import X.C1474405j9;
import X.C409920FvX;
import X.C563650Lwu;
import X.InterfaceC1404310mXS;
import X.InterfaceC1404330mXU;
import X.InterfaceC1404340mXV;
import X.InterfaceC1404360mXX;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentFloorScrollViewV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MomentFloorScrollViewV3 extends ScrollView {
    public boolean a;
    public float b;
    public int c;
    public View d;
    public View e;
    public View f;
    public View g;
    public final Scroller h;
    public int i;
    public int j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1404340mXV f8927m;
    public final VelocityTracker n;
    public final float o;
    public final int p;
    public int q;
    public int r;
    public InterfaceC1404330mXU s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1404310mXS f8928t;
    public final AtomicBoolean u;

    private final View getMomentIndicatorView() {
        return this.g;
    }

    public final int getMCurrentPage() {
        return this.q;
    }

    public final float getMFirstMomentScale() {
        return this.b;
    }

    public final int getMaxScrollY() {
        return this.i;
    }

    private final boolean getMScrollable() {
        InterfaceC1404340mXV interfaceC1404340mXV = this.f8927m;
        if (interfaceC1404340mXV != null) {
            return interfaceC1404340mXV.LIZIZ();
        }
        return true;
    }

    public final void LIZLLL() {
        setMScrollState(2);
        LIZJ(this.i);
    }

    public final void LJ() {
        setMScrollState(2);
        LIZJ(0);
    }

    public final float getMomentIndicatorViewAlpha() {
        View momentIndicatorView = getMomentIndicatorView();
        if (momentIndicatorView != null) {
            return momentIndicatorView.getAlpha();
        }
        return 0.0f;
    }

    public final void LIZIZ() {
        int i;
        InterfaceC1404330mXU interfaceC1404330mXU;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= this.i / 2) {
            i = -1;
        } else {
            i = 0;
        }
        if (this.q != i) {
            this.q = i;
            InterfaceC1404330mXU interfaceC1404330mXU2 = this.s;
            if (interfaceC1404330mXU2 != null) {
                interfaceC1404330mXU2.onPageSelected(i);
                return;
            }
            return;
        }
        if (this.s == null || !this.u.compareAndSet(true, false) || (interfaceC1404330mXU = this.s) == null) {
            return;
        }
        interfaceC1404330mXU.onPageSelected(i);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void computeScroll() {
        if (!getMScrollable()) {
            return;
        }
        super.computeScroll();
        if (this.h.computeScrollOffset()) {
            scrollTo(this.h.getCurrX(), this.h.getCurrY());
            postInvalidate();
        } else {
            if (this.r != 2) {
                return;
            }
            setMScrollState(0);
            LIZIZ();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        super.onFinishInflate();
        if (this.d == null) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_o_res_0x7f0a5fb4);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null) {
                momentComponentService.LIZIZ();
            }
        }
        if (this.e == null) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.od2);
        }
        if (this.f == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.od3);
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            C1474405j9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, brandService.getString("密友{social_brand}，按钮", BrandService.LIZIZ));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.od3);
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1580));
            }
        }
        if (this.g == null) {
            FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
            if (familiarFeedService.getFamiliar24StoryService().LJIL()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2gy_res_0x7f0ab91f);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m63);
            }
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (!familiarFeedService.getFamiliar24StoryService().LJIL() && (view = this.g) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1581));
            }
            C563650Lwu.LIZ(this.g, UnitUtils.dp2px(24.0d), UnitUtils.dp2px(24.0d), UnitUtils.dp2px(14.0d), UnitUtils.dp2px(14.0d));
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    public final void setMFirstMomentScale(float f) {
        this.b = f;
    }

    public final void setFloorContentInfoProvider(InterfaceC1404310mXS provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f8928t = provider;
    }

    public final void setOnPageChangeListener(InterfaceC1404330mXU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.s = listener;
    }

    public final void setScrollEnableListener(InterfaceC1404340mXV listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8927m = listener;
    }

    private final void setMScrollState(int i) {
        this.r = i;
        InterfaceC1404330mXU interfaceC1404330mXU = this.s;
        if (interfaceC1404330mXU != null) {
            interfaceC1404330mXU.onScrollStateChanged(i);
        }
    }

    public final void LIZJ(int i) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        this.h.startScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        postInvalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setMomentIndicatorViewAlpha(float f) {
        View momentIndicatorView = getMomentIndicatorView();
        if (momentIndicatorView != null) {
            momentIndicatorView.setAlpha(f);
        }
    }

    public final void setMomentIndicatorViewVisible(boolean z) {
        int i;
        View momentIndicatorView = getMomentIndicatorView();
        if (momentIndicatorView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            momentIndicatorView.setVisibility(i);
        }
    }

    public final float LJFF(float f) {
        return TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        InterfaceC1404340mXV interfaceC1404340mXV;
        boolean z = false;
        if (getMScrollable() && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                int y = (int) (motionEvent.getY() + 0.5f);
                this.k = y;
                this.j = y;
            } else if (numValueOf.intValue() == 2 && ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < this.i && Math.abs(((int) (motionEvent.getY() + 0.5f)) - this.j) >= this.l) || ((interfaceC1404340mXV = this.f8927m) != null && !interfaceC1404340mXV.LIZ(new C409920FvX(Integer.valueOf(getWidth()), motionEvent.getX(), motionEvent.getY())) && ((int) (motionEvent.getY() + 0.5f)) - this.j >= this.l))) {
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.con.floor.MomentFloorScrollViewV3", "com_ss_android_ugc_aweme_closefriends_moment3_container_floor_MomentFloorScrollViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean z;
        boolean z2 = false;
        z2 = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        if (getMScrollable()) {
            this.n.addMovement(motionEvent);
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    setMScrollState(1);
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.k = y;
                    this.j = y;
                } else if (numValueOf != null) {
                    if (numValueOf.intValue() == 2) {
                        int y2 = (int) (motionEvent.getY() + 0.5f);
                        int i4 = y2 - this.k;
                        if (Math.abs(i4) > 0) {
                            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - i4;
                            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < 0) {
                                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
                            } else {
                                int i5 = this.i;
                                if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > i5) {
                                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = i5;
                                }
                            }
                            scrollTo(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                            this.k = y2;
                            if (i4 < 0) {
                            }
                        }
                    } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                        setMScrollState(2);
                        this.n.computeCurrentVelocity(1000, this.p * 1.0f);
                        float yVelocity = this.n.getYVelocity();
                        if (Math.abs(yVelocity) >= this.o) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.n.clear();
                        if (z) {
                            if (yVelocity < 0.0f) {
                                i = this.i;
                            }
                            LIZJ(i);
                        } else if (this.k >= this.j) {
                            double dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                            int i6 = this.i;
                            if (dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > i6 * 0.5d) {
                                i2 = i6;
                            }
                            LIZJ(i2);
                        } else {
                            double dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                            int i7 = this.i;
                            if (dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 > i7 * 0.5d) {
                                i3 = i7;
                            }
                            LIZJ(i3);
                        }
                    }
                }
                z2 = true;
            } else {
                z2 = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.con.floor.MomentFloorScrollViewV3", "com_ss_android_ugc_aweme_closefriends_moment3_container_floor_MomentFloorScrollViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFloorScrollViewV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 1.0f;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        this.h = new Scroller(getContext());
        this.l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.n = VelocityTracker.obtain();
        this.o = LJFF(400.0f);
        this.p = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.q = -1;
        setOverScrollMode(2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0mXR
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                MomentFloorScrollViewV3 momentFloorScrollViewV3;
                InterfaceC1404330mXU interfaceC1404330mXU;
                InterfaceC1404340mXV interfaceC1404340mXV = this.a.f8927m;
                if (interfaceC1404340mXV != null && interfaceC1404340mXV.LIZ(null)) {
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.a);
                    MomentFloorScrollViewV3 momentFloorScrollViewV32 = this.a;
                    if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < momentFloorScrollViewV32.i) {
                        InterfaceC1404330mXU interfaceC1404330mXU2 = momentFloorScrollViewV32.s;
                        if (interfaceC1404330mXU2 != null) {
                            interfaceC1404330mXU2.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(momentFloorScrollViewV32));
                        }
                    } else if (momentFloorScrollViewV32.c != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(momentFloorScrollViewV32) && (interfaceC1404330mXU = (momentFloorScrollViewV3 = this.a).s) != null) {
                        interfaceC1404330mXU.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(momentFloorScrollViewV3));
                    }
                } else {
                    MomentFloorScrollViewV3 momentFloorScrollViewV33 = this.a;
                    InterfaceC1404330mXU interfaceC1404330mXU3 = momentFloorScrollViewV33.s;
                    if (interfaceC1404330mXU3 != null) {
                        interfaceC1404330mXU3.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(momentFloorScrollViewV33));
                    }
                }
                MomentFloorScrollViewV3 momentFloorScrollViewV34 = this.a;
                momentFloorScrollViewV34.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(momentFloorScrollViewV34);
            }
        });
        this.u = new AtomicBoolean(true);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        View view2;
        ViewGroup.LayoutParams layoutParams2;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraMobService nowCameraMobService;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onMeasure(i, i2);
        View view3 = this.d;
        if ((view3 == null || (layoutParams4 = view3.getLayoutParams()) == null || layoutParams4.height != getMeasuredHeight()) && (view = this.d) != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = getMeasuredHeight();
        }
        View view4 = this.e;
        if ((view4 == null || (layoutParams3 = view4.getLayoutParams()) == null || layoutParams3.height != getMeasuredHeight()) && (view2 = this.e) != null && (layoutParams2 = view2.getLayoutParams()) != null) {
            layoutParams2.height = getMeasuredHeight();
        }
        LIZ(false, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMeasure after scrollY ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        CrashlyticsWrapper.log("MomentFeedScrollViewV3", StringBuilderCache.release(sb));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (nowCameraMobService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowCameraMobService()) != null) {
            nowCameraMobService.mobSocialScrollViewOnMeasure(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        int iLIZJ;
        float f;
        float fLJFF;
        float fLJFF2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Float fLIZ;
        InterfaceC1404310mXS interfaceC1404310mXS = this.f8928t;
        if (interfaceC1404310mXS != null) {
            iLIZJ = interfaceC1404310mXS.LIZJ();
        } else {
            iLIZJ = 0;
        }
        InterfaceC1404310mXS interfaceC1404310mXS2 = this.f8928t;
        if (interfaceC1404310mXS2 != null && (fLIZ = interfaceC1404310mXS2.LIZ()) != null) {
            fLJFF = fLIZ.floatValue();
        } else {
            if (MomentUtilsInnerKt.LJIIIIZZ()) {
                f = 83.0f;
            } else {
                f = 72.0f;
            }
            fLJFF = LJFF(f);
        }
        InterfaceC1404310mXS interfaceC1404310mXS3 = this.f8928t;
        if (interfaceC1404310mXS3 != null) {
            fLJFF2 = interfaceC1404310mXS3.LIZIZ();
        } else {
            fLJFF2 = 0.0f;
        }
        float fLJFF3 = LJFF(25.0f);
        if (fLJFF < fLJFF3 + fLJFF2 + LJFF(14.0f)) {
            fLJFF2 = LJFF(10.0f);
        }
        int measuredHeight = getMeasuredHeight() - ((int) ((iLIZJ + fLJFF2) + 0.5f));
        this.i = measuredHeight;
        InterfaceC1404330mXU interfaceC1404330mXU = this.s;
        if (interfaceC1404330mXU != null) {
            interfaceC1404330mXU.LIZIZ(measuredHeight);
        }
        View view = this.e;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (marginLayoutParams.topMargin != this.i) {
                marginLayoutParams.topMargin = this.i;
            } else {
                return;
            }
        }
        int measuredHeight2 = getMeasuredHeight() - ((int) ((fLJFF3 + fLJFF2) + 0.5f));
        View momentIndicatorView = getMomentIndicatorView();
        if (momentIndicatorView != null) {
            layoutParams4 = momentIndicatorView.getLayoutParams();
        }
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams3.topMargin = measuredHeight2;
        }
        if (z2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                int measuredHeight3 = getMeasuredHeight() + this.i;
                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                if (layoutParams5 != null) {
                    layoutParams5.height = measuredHeight3;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight3, 1073741824));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + measuredHeight3);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()) != null) {
                layoutParams2.height = getMeasuredHeight() + this.i;
            }
        }
        if (z && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int i = this.i;
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != i) {
                this.q = 0;
                setScrollY(i);
                scrollTo(0, this.i);
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0mXT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MomentFloorScrollViewV3 momentFloorScrollViewV3 = this.a;
                        momentFloorScrollViewV3.scrollTo(0, momentFloorScrollViewV3.i);
                    }
                }, 100L);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i3 > 0 && i4 > 0) {
            if (i3 != i || i4 != i2) {
                measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                layout(getLeft(), getTop(), getLeft() + i, getTop() + i2);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
                    setScrollY(this.i);
                }
            }
        }
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onlayout before scrollY ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        CrashlyticsWrapper.log("MomentFeedScrollViewV3", StringBuilderCache.release(sb));
        super.onLayout(z, i, i2, i3, i4);
        if (CloseFriendsSettings.LIZ().getBugfixShowFirstBigPicture()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLayout: ");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            StringBuilderCache.release(sb2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.layout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTop() + getMeasuredHeight() + this.i);
            }
        }
        if (this.a) {
            setScrollY(this.i);
            this.a = false;
        }
        LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onlayout after scrollY ");
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        CrashlyticsWrapper.log("MomentFeedScrollViewV3", StringBuilderCache.release(sb3));
    }
}
