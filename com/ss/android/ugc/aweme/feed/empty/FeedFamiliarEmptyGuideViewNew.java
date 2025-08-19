package com.ss.android.ugc.aweme.feed.empty;

import X.C0FGY;
import X.C0XMA;
import X.C0XNL;
import X.C104P;
import X.C104Q;
import X.C1072340du1;
import X.C1102804Cx;
import X.C14HE;
import X.C19330710dC;
import X.C19333010dZ;
import X.C19333310dc;
import X.C19343610fH;
import X.C19363210iR;
import X.C19391710n2;
import X.C920003bv;
import X.InterfaceC1025050cfk;
import X.InterfaceC19329010cv;
import X.InterfaceC19333710dg;
import X.InterfaceC19333810dh;
import X.InterfaceC194797112y;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.contact.ui.BigContactGuideViewNew;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class FeedFamiliarEmptyGuideViewNew extends LinearLayout implements IColorChangeListener, InterfaceC19333810dh, InterfaceC194797112y, InterfaceC1025050cfk {
    public final C19333310dc a;
    public final Fragment b;
    public final String c;
    public final String d;
    public final boolean e;
    public final View f;
    public NestedScrollView g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9879m;
    public boolean n;
    public DmtDefaultView o;
    public Integer p;
    public final Lazy q;
    public final RecyclerView r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9880t;
    public final Lazy u;
    public final C19333010dZ v;

    @Override // X.InterfaceC1025050cfk
    public final void LIZ() {
        LJIIIZ();
    }

    @Override // X.InterfaceC194797112y, X.InterfaceC1025050cfk
    public boolean getEmptyGuideViewType() {
        return this.n;
    }

    @Override // X.InterfaceC194797112y, X.InterfaceC1025050cfk
    public boolean getIsShowEmptyGuideView() {
        return this.l;
    }

    private final C0FGY getEmptyAdapter() {
        return (C0FGY) this.u.getValue();
    }

    @Override // X.InterfaceC1025050cfk
    public final void LIZJ() {
        InterfaceC19329010cv recUserListModule = getRecUserListModule();
        if (recUserListModule != null) {
            recUserListModule.LJIIIZ();
        }
    }

    public final View getHeaderView() {
        return (View) this.q.getValue();
    }

    public final int getNewRecommendCount() {
        return FamiliarTabService.INSTANCE.getRecommendDotHelper().LIZJ();
    }

    public final C104P getRecUserConfig() {
        return (C104P) this.s.getValue();
    }

    public final InterfaceC19329010cv getRecUserListModule() {
        return (InterfaceC19329010cv) this.f9880t.getValue();
    }

    @Override // X.InterfaceC194797112y
    public final boolean LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (this.r.getChildCount() == 0 || ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.r, 0)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() == 0)) {
            return true;
        }
        return false;
    }

    public final int LIZLLL() {
        if (this.e) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060bcb);
    }

    public final void LJI() {
        LJIIIIZZ();
        Integer num = this.p;
        if (num != null && num.intValue() == 0) {
            setVisibilityReal(0);
        }
        this.p = null;
    }

    @Override // X.InterfaceC19333810dh
    public final void LLJL() {
        InterfaceC19333810dh interfaceC19333810dh;
        KeyEvent.Callback callback = this.f;
        if ((callback instanceof InterfaceC19333810dh) && (interfaceC19333810dh = (InterfaceC19333810dh) callback) != null) {
            interfaceC19333810dh.LLJL();
        }
        LJIIIIZZ();
    }

    @Override // X.InterfaceC19333810dh
    public final void w0() {
        InterfaceC19333810dh interfaceC19333810dh;
        KeyEvent.Callback callback = this.f;
        if ((callback instanceof InterfaceC19333810dh) && (interfaceC19333810dh = (InterfaceC19333810dh) callback) != null) {
            interfaceC19333810dh.w0();
        }
        LJIIIIZZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r5 = this;
            X.10cv r0 = r5.getRecUserListModule()
            r4 = 1
            if (r0 == 0) goto L1b
            boolean r3 = r0.isDataEmpty()
            if (r3 == 0) goto L1d
        Ld:
            boolean r0 = r5.n
            if (r0 == 0) goto L1d
            androidx.recyclerview.widget.RecyclerView r1 = r5.r
            X.0FGY r0 = r5.getEmptyAdapter()
            r1.setAdapter(r0)
            return
        L1b:
            r3 = 1
            goto Ld
        L1d:
            r2 = 0
            r1 = 8
            if (r3 == 0) goto L31
            androidx.recyclerview.widget.RecyclerView r0 = r5.r
            r0.setVisibility(r1)
            androidx.core.widget.NestedScrollView r0 = r5.g
            if (r0 == 0) goto L2e
            r0.setVisibility(r2)
        L2e:
            r5.n = r2
            return
        L31:
            androidx.core.widget.NestedScrollView r0 = r5.g
            if (r0 == 0) goto L38
            r0.setVisibility(r1)
        L38:
            androidx.recyclerview.widget.RecyclerView r1 = r5.r
            java.lang.Integer r0 = r5.p
            if (r0 == 0) goto L46
            int r0 = r0.intValue()
            if (r0 == 0) goto L46
            r2 = 8
        L46:
            r1.setVisibility(r2)
            r5.n = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew.LJIIIIZZ():void");
    }

    public final void LJIIIZ() {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        if (!AccountProxyService.userService().isLogin()) {
            LJII(false);
            DmtDefaultView dmtDefaultView = this.o;
            if (dmtDefaultView != null) {
                layoutParams = dmtDefaultView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = C1102804Cx.LIZ(getContext(), 460.0f);
            marginLayoutParams.topMargin = C14HE.LJIIJJI();
            DmtDefaultView dmtDefaultView2 = this.o;
            if (dmtDefaultView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView2, marginLayoutParams);
            }
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840be));
            builder.title(R.string.__res_0x7f11635d);
            builder.desc(R.string.__res_0x7f112de8);
            builder.button(ButtonStyle.SOLID, R.string.__res_0x7f115f2f, new ACListenerS42S0100000_4(this, 261));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultView dmtDefaultView3 = this.o;
            if (dmtDefaultView3 != null) {
                dmtDefaultView3.setStatus(dmtDefaultStatusBuild);
            }
            DmtDefaultView dmtDefaultView4 = this.o;
            if (dmtDefaultView4 != null) {
                dmtDefaultView4.LIZJ(Boolean.TRUE);
            }
            this.r.setVisibility(8);
            setVisibilityReal(0);
            return;
        }
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            LJII(true);
            this.k = true;
            this.h = false;
            InterfaceC19329010cv recUserListModule = getRecUserListModule();
            if (recUserListModule != null) {
                recUserListModule.reset();
            }
            InterfaceC19329010cv recUserListModule2 = getRecUserListModule();
            if (recUserListModule2 != null) {
                recUserListModule2.LJIIJJI(false);
            }
            LJI();
            return;
        }
        LJII(true);
        if (!this.h && (num = this.p) != null && num.intValue() == 0) {
            this.i = false;
            InterfaceC19329010cv recUserListModule3 = getRecUserListModule();
            if (recUserListModule3 != null) {
                recUserListModule3.LJIIIIZZ(this.v, false, false);
                return;
            } else {
                LJI();
                return;
            }
        }
        this.h = true;
        LJI();
    }

    private final void setVisibilityReal(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.l = true;
        }
    }

    @Override // X.InterfaceC1025050cfk
    public void setIsForeground(boolean z) {
        if (z && !this.j && this.k != (!ComplianceServiceProvider.businessService().isPersonalRecommendOn())) {
            LJIIIZ();
        }
        this.j = z;
    }

    public final void LJFF(boolean z) {
        String str;
        if (this.f9879m) {
            this.f9879m = false;
            if (this.a.LIZLLL) {
                str = "enter_friends_list_empty";
            } else {
                str = "enter_homepage_familiar_empty";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", getEmptyGuideViewType() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("contains_follow_card_list", z ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew", "com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew", "mobEmptyGuideViewShow", "(Ljava/lang/String;Z)V", "0");
        }
    }

    public final void LJII(boolean z) {
        int i;
        int i2;
        DmtDefaultView dmtDefaultView = this.o;
        int i3 = 8;
        if (dmtDefaultView != null) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            dmtDefaultView.setVisibility(i2);
        }
        NestedScrollView nestedScrollView = this.g;
        if (nestedScrollView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            nestedScrollView.setVisibility(i);
        }
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            if (z) {
                i3 = 0;
            }
            recyclerView.setVisibility(i3);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        if (FamiliarTabService.INSTANCE.baseService().LLIILZL() && !this.e) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
        } else {
            if (this.e) {
                return;
            }
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06015b));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.emp.FeedFamiliarEmptyGuideViewNew", "com_ss_android_ugc_aweme_feed_empty_FeedFamiliarEmptyGuideViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.p = Integer.valueOf(i);
        if (i == 0) {
            if (this.k != (!ComplianceServiceProvider.businessService().isPersonalRecommendOn())) {
                LJIIIZ();
                return;
            } else if (!this.h) {
                LJIIIZ();
                return;
            }
        }
        setVisibilityReal(i);
        LJIIIIZZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.10dZ] */
    public FeedFamiliarEmptyGuideViewNew(Context context, C19333310dc guideParam) {
        View viewLJ;
        int iLIZIZ;
        int i;
        RecUserAdapter recUserAdapterAdapter;
        float f;
        FragmentActivity activity;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guideParam, "guideParam");
        this.a = guideParam;
        Fragment fragment = guideParam.LIZ;
        this.b = fragment;
        this.c = guideParam.LIZIZ;
        this.d = guideParam.LIZJ;
        boolean z = guideParam.LIZLLL;
        this.e = z;
        this.f9879m = true;
        this.q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS563S0200000_38(this, context, 37));
        RecyclerView recyclerView = new RecyclerView(context);
        this.r = recyclerView;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 238));
        this.f9880t = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(context, this, 38));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 236));
        recyclerView.setVisibility(8);
        if (z) {
            viewLJ = LJ(context, guideParam.LIZJ, false);
            viewLJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004));
        } else {
            viewLJ = LJ(context, guideParam.LIZJ, false);
            viewLJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060bcb));
        }
        this.f = viewLJ;
        NestedScrollView nestedScrollView = this.g;
        if (nestedScrollView != null) {
            nestedScrollView.setVisibility(8);
        }
        setOrientation(1);
        if (z) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004));
        } else {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060bcb));
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(dmtDefaultView.getContext(), 350.0f));
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, layoutParams);
        this.o = dmtDefaultView;
        addView(dmtDefaultView);
        NestedScrollView nestedScrollView2 = new NestedScrollView(getContext());
        nestedScrollView2.setVerticalScrollBarEnabled(false);
        if (!z) {
            iLIZIZ = HomepageCommonService.LJII().LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        nestedScrollView2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, iLIZIZ);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(viewLJ, new ViewGroup.LayoutParams(-1, -2));
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (z) {
            i = 0;
        } else {
            i = 2;
        }
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 335);
        C0XMA c0xma = new C0XMA();
        aLambdaS922S0100000_38.invoke(c0xma);
        View viewLJIILL = c19391710n2.LJIILL(context2, null, 0, i, c0xma, false);
        viewLJIILL.setBackgroundColor(LIZLLL());
        C1072340du1.LJ(viewLJIILL, (int) UIUtils.dip2Px(viewLJIILL.getContext(), 32.0f));
        linearLayout.addView(viewLJIILL, new ViewGroup.LayoutParams(-1, -2));
        nestedScrollView2.addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        nestedScrollView2.setBackgroundColor(LIZLLL());
        this.g = nestedScrollView2;
        addView(nestedScrollView2, new ViewGroup.LayoutParams(-1, -2));
        recyclerView.setBackgroundColor(LIZLLL());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext(), 1));
        addView(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        recyclerView.setId(R.id.rou);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew.initView()");
        ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (!z) {
            if (FamiliarTabService.INSTANCE.baseService().LLJ()) {
                f = 88.0f;
            } else {
                f = 44.0f;
            }
            marginLayoutParams.topMargin = (int) (UIUtils.dip2Px(getContext(), f) + StatusBarUtil.getStatusBarHeight());
            Context context3 = getContext();
            int i2 = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            c14he.getClass();
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context3, C14HE.LJIIIZ(activity));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getHeaderView(), new ViewGroup.LayoutParams(-1, -2));
        if (getRecUserListModule() != null) {
            InterfaceC19329010cv recUserListModule = getRecUserListModule();
            if (recUserListModule != null && (recUserAdapterAdapter = recUserListModule.adapter()) != null) {
                recyclerView.setAdapter(new ConcatAdapter(ConcatAdapter.Config.LIZIZ, getEmptyAdapter(), recUserAdapterAdapter));
            }
        } else {
            recyclerView.setAdapter(getEmptyAdapter());
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            itemAnimator.setAddDuration(c19363210iR.LJIIJ());
            itemAnimator.setRemoveDuration(c19363210iR.LJIIJ());
        }
        this.v = new C104Q() { // from class: X.10dZ
            @Override // X.C104Q
            public final void LIZIZ() {
                InterfaceC19329010cv recUserListModule2 = this.LIZ.getRecUserListModule();
                if (recUserListModule2 != null) {
                    recUserListModule2.LJIIJJI(true);
                }
            }

            @Override // X.C104Q
            public final void LIZ(Throwable throwable) throws JSONException {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.LJI();
                C1025210cg0.LIZIZ(null, false);
                this.LIZ.LJFF(false);
            }

            @Override // X.C104Q
            public final void LIZJ(boolean z2) throws JSONException {
                InterfaceC19329010cv recUserListModule2 = this.LIZ.getRecUserListModule();
                if (recUserListModule2 != null) {
                    recUserListModule2.LJIIJJI(!z2);
                }
                FeedFamiliarEmptyGuideViewNew feedFamiliarEmptyGuideViewNew = this.LIZ;
                feedFamiliarEmptyGuideViewNew.h = true;
                feedFamiliarEmptyGuideViewNew.LJI();
                this.LIZ.LJFF(!z2);
                FeedFamiliarEmptyGuideViewNew feedFamiliarEmptyGuideViewNew2 = this.LIZ;
                if (!feedFamiliarEmptyGuideViewNew2.i) {
                    feedFamiliarEmptyGuideViewNew2.i = true;
                    C1025210cg0.LIZIZ(Boolean.valueOf(z2), true);
                    FamiliarTabService.INSTANCE.getRecommendDotHelper().LIZIZ(0, "");
                    C19345510fa.LIZIZ.LIZJ(2, this.LIZ.c, z2);
                }
            }
        };
    }

    public final View LJ(Context context, String enterFrom, boolean z) {
        int i;
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C19330710dC c19330710dC = new C19330710dC(enterFrom);
        FrameLayout frameLayout = new FrameLayout(context);
        InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
        int i2 = 0;
        if (this.e) {
            i = 0;
        } else {
            i = 2;
        }
        BigContactGuideViewNew bigContactGuideViewNewLJI = interfaceC19333710dgLIZ.LJI(context, c19330710dC, i);
        bigContactGuideViewNewLJI.getClass();
        if (!z) {
            i2 = 8;
        }
        bigContactGuideViewNewLJI.setFindFriendVisibility(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        if (!z && !this.e) {
            if (FamiliarTabService.INSTANCE.baseService().LLJ()) {
                f = 64.0f;
            } else {
                f = 44.0f;
            }
            marginLayoutParams.topMargin = (int) (UIUtils.dip2Px(context, f) + StatusBarUtil.getStatusBarHeight());
        }
        frameLayout.addView(bigContactGuideViewNewLJI, marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bigContactGuideViewNewLJI, new View.OnClickListener() { // from class: X.04j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1219004j3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1219004j3 viewOnClickListenerC1219004j3, View view) {
                String simpleName;
                viewOnClickListenerC1219004j3.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1219004j3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.emp.FeedFamiliarEmptyGuideViewNew$createFriendsTabDarkContactGuide$2$1", "com_ss_android_ugc_aweme_feed_empty_FeedFamiliarEmptyGuideViewNew$createFriendsTabDarkContactGuide$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return frameLayout;
    }
}
