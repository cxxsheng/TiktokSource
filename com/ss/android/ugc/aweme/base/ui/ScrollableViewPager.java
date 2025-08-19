package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import X.C1069280dp5;
import X.C14HE;
import X.C19BR;
import X.C19WV;
import X.C1BTA;
import X.C21632219eX;
import X.C920003bv;
import X.InterfaceC1226320huN;
import X.InterfaceC21538819Ax;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.MainPageScrollEnableLoggerSetting;
import defpackage.v2;
import dmt.viewpager.DmtRtlViewPager;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes40.dex */
public class ScrollableViewPager extends DmtRtlViewPager {
    public static final /* synthetic */ int E4 = 0;
    public int A4;
    public int B4;
    public int C4;
    public int D4;
    public int V3;
    public Long b4;
    public int k4;
    public int l4;
    public C19WV m4;
    public boolean n4;
    public boolean o4;
    public boolean p4;
    public String q4;
    public boolean r4;
    public boolean s4;
    public float t4;
    public float u4;
    public InterfaceC1226320huN v4;
    public boolean w4;
    public C19BR x4;
    public final ArrayList<C19BR> y4;
    public InterfaceC21538819Ax z4;

    public void LJJJJJL() {
        this.A4 = -1;
    }

    public void LJJJJZ(MotionEvent motionEvent) {
    }

    public boolean getBlockCanScroll() {
        return this.w4;
    }

    public boolean getEnablePaging() {
        return this.r4;
    }

    public int getItemCount() {
        PagerAdapter adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        return adapter.getCount();
    }

    public void setEnableDispatchTouchEventCheck(boolean z) {
        this.s4 = z;
    }

    public void setOnFlingEndListener(InterfaceC1226320huN interfaceC1226320huN) {
        this.v4 = interfaceC1226320huN;
    }

    public final void LJJJJZI(String str) {
        boolean z = this.n4;
        ScrollLogScene scrollLogScene = ScrollLogScene.OTHER;
        if (z) {
            if (this.m4 == null) {
                this.m4 = EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
            }
            C19WV c19wv = this.m4;
            if (c19wv != null) {
                c19wv.eJ(str, scrollLogScene);
            }
        }
    }

    public void setBlockCanScroll(boolean z) {
        this.w4 = z;
        C21632219eX c21632219eX = C21632219eX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollableViewPager.setBlockCanScroll ");
        sb.append(z);
        c21632219eX.logD(StringBuilderCache.release(sb));
    }

    public final void LJJJJLI(Context context) {
        this.V3 = UnitUtils.dp2px(8.0d);
        setDefaultGutterSize(0);
        if (context != null && context.getResources() != null && context.getResources().getConfiguration() != null) {
            this.k4 = context.getResources().getConfiguration().screenHeightDp;
            this.l4 = context.getResources().getConfiguration().screenWidthDp;
        }
    }

    public final boolean LJJJJLL(MotionEvent motionEvent) {
        if (this.D4 <= 0) {
            int height = getHeight();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = getContext();
            c14he.getClass();
            this.D4 = height - UnitUtils.dp2px(C14HE.LJIIJ(context) + 28);
        }
        if (this.D4 < motionEvent.getRawY()) {
            return true;
        }
        return false;
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        LJJJJJL();
        if (configuration.screenHeightDp != this.k4 || configuration.screenWidthDp != this.l4) {
            ScreenUtils.initScreenSize(getContext());
        }
        this.k4 = configuration.screenHeightDp;
        this.l4 = configuration.screenWidthDp;
    }

    public ScrollableViewPager(Context context) {
        super(context);
        this.b4 = 0L;
        this.k4 = -1;
        this.l4 = -1;
        this.n4 = false;
        this.o4 = false;
        this.p4 = false;
        this.q4 = "";
        this.r4 = true;
        this.s4 = false;
        this.t4 = 0.0f;
        this.u4 = 0.0f;
        this.x4 = new C19BR() { // from class: X.19eY
            @Override // X.C19BR
            public final void onViewPagerTouchEvent(MotionEvent motionEvent) {
            }
        };
        this.y4 = new ArrayList<>();
        this.z4 = new InterfaceC21538819Ax() { // from class: X.0uG1
            @Override // X.InterfaceC21538819Ax
            public final boolean LIZ(int i, boolean z) {
                return true;
            }

            @Override // X.InterfaceC21538819Ax
            public final boolean LIZIZ(float f, float f2) {
                if (Math.abs(f) > this.LIZIZ.V3 && Math.abs(f) > Math.abs(f2)) {
                    return true;
                }
                return false;
            }
        };
        this.A4 = -1;
        this.B4 = -1;
        this.C4 = -1;
        this.D4 = -1;
        LJJJJLI(context);
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C21632219eX.LIZIZ.dispatchTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            this.o4 = false;
            this.p4 = false;
        }
        C19BR c19br = this.x4;
        if (c19br != null) {
            c19br.onViewPagerTouchEvent(motionEvent);
        }
        if (this.y4.size() > 0) {
            Iterator<C19BR> it = this.y4.iterator();
            while (it.hasNext()) {
                it.next().onViewPagerTouchEvent(motionEvent);
            }
        }
        if (this.r4 && this.s4) {
            if (motionEvent.getAction() == 0) {
                this.t4 = motionEvent.getX();
                this.u4 = motionEvent.getY();
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                LJJJJJ(motionEvent);
            }
        }
        LJJJJZ(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zLJJJJJ = LJJJJJ(motionEvent);
        boolean zOnTouchEvent = false;
        if ((this.r4 && zLJJJJJ) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.ScrollableViewPager", "com_ss_android_ugc_aweme_base_ui_ScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean LJJJJJ(MotionEvent motionEvent) {
        ITopTabAbility topTabAbility;
        int action = motionEvent.getAction() & 255;
        boolean z = true;
        if (action == 0) {
            this.t4 = motionEvent.getX();
            this.u4 = motionEvent.getY();
            return true;
        }
        float x = motionEvent.getX() - this.t4;
        float y = motionEvent.getY() - this.u4;
        if (Math.abs(x) < 1.0E-6f) {
            return true;
        }
        if (C1069280dp5.LIZ(getContext())) {
            x = -x;
        }
        boolean z2 = false;
        if (x > 0.0f) {
            if (getCurrentItem() <= 0 || !this.z4.LIZ(1, this.n4)) {
            }
            return z;
        }
        if (getCurrentItem() < getItemCount() - 1 && this.z4.LIZ(-1, this.n4)) {
            z2 = true;
        }
        if ((action == 1 || action == 3) && !z2 && this.v4 != null && ((topTabAbility = EzHomePage.getTopTabAbility()) == null || (!topTabAbility.currentShowTab(true).equals("homepage_square") && !C1BTA.LIZIZ.LJIILLIIL(topTabAbility.currentShowTab(true))))) {
            if (C21632219eX.LIZIZ.LIZIZ()) {
                if (this.b4.longValue() != motionEvent.getEventTime() && this.z4.LIZIZ(x, y)) {
                    this.v4.LIZ();
                    this.b4 = Long.valueOf(motionEvent.getEventTime());
                }
            } else if (this.z4.LIZIZ(x, y)) {
                this.v4.LIZ();
            }
        }
        z = z2;
        if (!z && x > 0.0f) {
            this.t4 = motionEvent.getX();
            return z;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.ScrollableViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public void LJJJJL(String str, boolean z) {
        this.r4 = z;
        this.p4 = false;
        this.q4 = str;
        if (MainPageScrollEnableLoggerSetting.enabled) {
            C21632219eX c21632219eX = C21632219eX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScrollableViewPager.enablePaging: ");
            sb.append(z);
            sb.append(";caller: ");
            sb.append(str);
            c21632219eX.logD(StringBuilderCache.release(sb));
        }
    }

    public ScrollableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b4 = 0L;
        this.k4 = -1;
        this.l4 = -1;
        this.n4 = false;
        this.o4 = false;
        this.p4 = false;
        this.q4 = "";
        this.r4 = true;
        this.s4 = false;
        this.t4 = 0.0f;
        this.u4 = 0.0f;
        this.x4 = new C19BR() { // from class: X.19eY
            @Override // X.C19BR
            public final void onViewPagerTouchEvent(MotionEvent motionEvent) {
            }
        };
        this.y4 = new ArrayList<>();
        this.z4 = new InterfaceC21538819Ax() { // from class: X.0uG1
            @Override // X.InterfaceC21538819Ax
            public final boolean LIZ(int i, boolean z) {
                return true;
            }

            @Override // X.InterfaceC21538819Ax
            public final boolean LIZIZ(float f, float f2) {
                if (Math.abs(f) > this.LIZIZ.V3 && Math.abs(f) > Math.abs(f2)) {
                    return true;
                }
                return false;
            }
        };
        this.A4 = -1;
        this.B4 = -1;
        this.C4 = -1;
        this.D4 = -1;
        LJJJJLI(context);
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        try {
            super.addFocusables(arrayList, i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.ScrollableViewPager", "afoc1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            ExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.D4 = -1;
        }
    }

    @Override // dmt.viewpager.DmtViewPager
    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (!this.w4 && ViewUtils.LJI(view) && super.canScroll(view, z, i, i2, i3)) {
            return true;
        }
        return false;
    }
}
