package com.ss.android.ugc.aweme.feed.empty;

import X.C0FGY;
import X.C0XNL;
import X.C104P;
import X.C104Q;
import X.C1102804Cx;
import X.C1318760kJT;
import X.C14HE;
import X.C19330710dC;
import X.C19332910dY;
import X.C19333110da;
import X.C19333310dc;
import X.C19333510de;
import X.C19333610df;
import X.C19343610fH;
import X.C19363210iR;
import X.C920003bv;
import X.InterfaceC1025050cfk;
import X.InterfaceC19329010cv;
import X.InterfaceC19333810dh;
import X.InterfaceC194797112y;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.contact.ui.BigContactGuideView;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.relation.RelationDowngradeSettings;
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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class FeedFamiliarEmptyGuideView extends LinearLayout implements IColorChangeListener, InterfaceC19333810dh, InterfaceC194797112y, InterfaceC1025050cfk {
    public final C19333310dc a;
    public final Fragment b;
    public final String c;
    public final String d;
    public final boolean e;
    public DmtDefaultView f;
    public View g;
    public final View h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9877m;
    public boolean n;
    public boolean o;
    public boolean p;
    public Integer q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f9878t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final C19333110da x;

    @Override // X.InterfaceC1025050cfk
    public final void LIZ() {
        LJII();
    }

    @Override // X.InterfaceC194797112y, X.InterfaceC1025050cfk
    public boolean getEmptyGuideViewType() {
        return this.p;
    }

    @Override // X.InterfaceC194797112y, X.InterfaceC1025050cfk
    public boolean getIsShowEmptyGuideView() {
        return this.n;
    }

    private final C0FGY getEmptyAdapter() {
        return (C0FGY) this.w.getValue();
    }

    private final C19332910dY getFeedEmptyDescHolder() {
        return (C19332910dY) this.s.getValue();
    }

    @Override // X.InterfaceC1025050cfk
    public final void LIZJ() {
        InterfaceC19329010cv recUserListModule = getRecUserListModule();
        if (recUserListModule != null) {
            recUserListModule.LJIIIZ();
        }
    }

    public final View getHeaderView() {
        return (View) this.r.getValue();
    }

    public final int getNewRecommendCount() {
        return FamiliarTabService.INSTANCE.getRecommendDotHelper().LIZJ();
    }

    public final C104P getRecUserConfig() {
        return (C104P) this.u.getValue();
    }

    public final InterfaceC19329010cv getRecUserListModule() {
        return (InterfaceC19329010cv) this.v.getValue();
    }

    @Override // X.InterfaceC194797112y
    public final boolean LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (this.f9878t.getChildCount() == 0 || ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.f9878t, 0)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() == 0)) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        LJI();
        Integer num = this.q;
        if (num != null && num.intValue() == 0) {
            setVisibilityReal(0);
        }
        this.q = null;
    }

    @Override // X.InterfaceC19333810dh
    public final void LLJL() {
        InterfaceC19333810dh interfaceC19333810dh;
        KeyEvent.Callback callback = this.h;
        if ((callback instanceof InterfaceC19333810dh) && (interfaceC19333810dh = (InterfaceC19333810dh) callback) != null) {
            interfaceC19333810dh.LLJL();
        }
        this.f9877m = false;
        LJI();
    }

    @Override // X.InterfaceC19333810dh
    public final void w0() {
        InterfaceC19333810dh interfaceC19333810dh;
        KeyEvent.Callback callback = this.h;
        if ((callback instanceof InterfaceC19333810dh) && (interfaceC19333810dh = (InterfaceC19333810dh) callback) != null) {
            interfaceC19333810dh.w0();
        }
        this.f9877m = true;
        LJI();
    }

    public final void LJI() {
        boolean zIsDataEmpty;
        InterfaceC19329010cv recUserListModule = getRecUserListModule();
        if (recUserListModule != null) {
            zIsDataEmpty = recUserListModule.isDataEmpty();
        } else {
            zIsDataEmpty = true;
        }
        int i = 0;
        if (!zIsDataEmpty && !this.f9877m) {
            View view = this.h;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = this.f9878t;
            Integer num = this.q;
            if (num != null && num.intValue() != 0) {
                i = 8;
            }
            recyclerView.setVisibility(i);
            this.p = true;
            return;
        }
        this.f9878t.setVisibility(8);
        View view2 = this.h;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.p = false;
    }

    public final void LJII() {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        if (!AccountProxyService.userService().isLogin()) {
            LJFF(false);
            DmtDefaultView dmtDefaultView = this.f;
            if (dmtDefaultView != null) {
                layoutParams = dmtDefaultView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = C1102804Cx.LIZ(getContext(), 460.0f);
            marginLayoutParams.topMargin = C14HE.LJIIJJI();
            DmtDefaultView dmtDefaultView2 = this.f;
            if (dmtDefaultView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView2, marginLayoutParams);
            }
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840be));
            builder.title(R.string.__res_0x7f11635d);
            builder.desc(R.string.__res_0x7f112de8);
            builder.button(ButtonStyle.SOLID, R.string.__res_0x7f115f2f, new ACListenerS42S0100000_4(this, 260));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultView dmtDefaultView3 = this.f;
            if (dmtDefaultView3 != null) {
                dmtDefaultView3.setStatus(dmtDefaultStatusBuild);
            }
            DmtDefaultView dmtDefaultView4 = this.f;
            if (dmtDefaultView4 != null) {
                dmtDefaultView4.LIZJ(Boolean.TRUE);
            }
            this.f9878t.setVisibility(0);
            setVisibilityReal(0);
            return;
        }
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            this.l = true;
            this.i = false;
            InterfaceC19329010cv recUserListModule = getRecUserListModule();
            if (recUserListModule != null) {
                recUserListModule.reset();
            }
            InterfaceC19329010cv recUserListModule2 = getRecUserListModule();
            if (recUserListModule2 != null) {
                recUserListModule2.LJIIJJI(false);
            }
            LJ();
            return;
        }
        LJFF(true);
        if (!this.i && (num = this.q) != null && num.intValue() == 0) {
            this.j = false;
            InterfaceC19329010cv recUserListModule3 = getRecUserListModule();
            if (recUserListModule3 != null) {
                recUserListModule3.LJIIIIZZ(this.x, false, false);
                return;
            } else {
                LJ();
                return;
            }
        }
        this.i = true;
        LJ();
    }

    @Override // X.InterfaceC1025050cfk
    public void setIsForeground(boolean z) {
        if (z && !this.k && this.l != (!ComplianceServiceProvider.businessService().isPersonalRecommendOn())) {
            LJII();
        }
        this.k = z;
    }

    private final void setVisibilityReal(int i) {
        String str;
        super.setVisibility(i);
        if (i == 0) {
            this.n = true;
            if (this.o) {
                this.o = false;
                if (this.a.LIZLLL) {
                    str = "enter_friends_list_empty";
                } else {
                    str = "enter_homepage_familiar_empty";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("type", getEmptyGuideViewType() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideView", "com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideView", "mobEmptyGuideViewShow", "(Ljava/lang/String;)V", "0");
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.emp.FeedFamiliarEmptyGuideView", "com_ss_android_ugc_aweme_feed_empty_FeedFamiliarEmptyGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.q = Integer.valueOf(i);
        if (i == 0) {
            if (this.l != (!ComplianceServiceProvider.businessService().isPersonalRecommendOn())) {
                LJII();
                return;
            } else if (!this.i) {
                LJII();
                return;
            }
        }
        setVisibilityReal(i);
        LJI();
    }

    public final void LJFF(boolean z) {
        int i;
        int i2;
        DmtDefaultView dmtDefaultView = this.f;
        if (dmtDefaultView != null) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            dmtDefaultView.setVisibility(i2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getHeaderView(), R.id.h9i);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        if (z) {
            C19332910dY feedEmptyDescHolder = getFeedEmptyDescHolder();
            if (feedEmptyDescHolder.a) {
                feedEmptyDescHolder.c.setVisibility(8);
                feedEmptyDescHolder.d.setVisibility(8);
            } else {
                feedEmptyDescHolder.c.setVisibility(0);
                feedEmptyDescHolder.d.setVisibility(0);
            }
            feedEmptyDescHolder.e.setVisibility(8);
            feedEmptyDescHolder.f.LIZJ();
            feedEmptyDescHolder.f.showLine();
            C1318760kJT c1318760kJT = feedEmptyDescHolder.g;
            if (c1318760kJT != null) {
                c1318760kJT.bl1("", "action_refresh_recommend_user");
            }
            feedEmptyDescHolder.getClass();
            feedEmptyDescHolder.e.setText(R.string.__res_0x7f1102b9);
            feedEmptyDescHolder.c.setText(R.string.__res_0x7f11630a);
            if (feedEmptyDescHolder.b) {
                feedEmptyDescHolder.c.setText(R.string.__res_0x7f112e46);
                feedEmptyDescHolder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedEmptyDescHolder.itemView.getContext(), R.color.TextPrimary));
                feedEmptyDescHolder.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedEmptyDescHolder.itemView.getContext(), R.color.__res_0x7f060198));
            }
        }
    }

    public static View LIZLLL(Context context, String enterFrom) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C19330710dC c19330710dC = new C19330710dC(enterFrom);
        FrameLayout frameLayout = new FrameLayout(context);
        BigContactGuideView bigContactGuideViewLJFF = C19343610fH.LIZIZ.LIZ().LJFF(context, c19330710dC);
        bigContactGuideViewLJFF.LJ();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        C19333510de c19333510de = (C19333510de) RelationDowngradeSettings.LIZ.getValue();
        if (c19333510de == null) {
            c19333510de = C19333510de.LJFF;
        }
        int iLIZJ = c19333510de.LIZJ();
        if (iLIZJ > 0) {
            iLJFF = UnitUtils.dp2px(iLIZJ);
        } else {
            int i = C14HE.LJIIL;
            C920003bv.LIZ.getClass();
            iLJFF = C14HE.LJFF(context);
        }
        marginLayoutParams.bottomMargin = iLJFF;
        marginLayoutParams.topMargin = UnitUtils.dp2px(44) + StatusBarUtil.getStatusBarHeight();
        frameLayout.addView(bigContactGuideViewLJFF, marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bigContactGuideViewLJFF, new View.OnClickListener() { // from class: X.04j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1218904j2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1218904j2 viewOnClickListenerC1218904j2, View view) {
                String simpleName;
                viewOnClickListenerC1218904j2.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1218904j2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.emp.FeedFamiliarEmptyGuideView$createFriendsTabDarkContactGuide$2$1", "com_ss_android_ugc_aweme_feed_empty_FeedFamiliarEmptyGuideView$createFriendsTabDarkContactGuide$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.10da] */
    public FeedFamiliarEmptyGuideView(Context context, C19333310dc guideParam) {
        View view;
        RecUserAdapter recUserAdapterAdapter;
        FragmentActivity activity;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guideParam, "guideParam");
        this.a = guideParam;
        Fragment fragment = guideParam.LIZ;
        this.b = fragment;
        String str = guideParam.LIZIZ;
        this.c = str;
        this.d = guideParam.LIZJ;
        boolean z = guideParam.LIZLLL;
        this.e = z;
        this.o = true;
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS563S0200000_38(context, this, 35));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 233));
        RecyclerView recyclerView = new RecyclerView(context);
        this.f9878t = recyclerView;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 235));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(context, this, 36));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 232));
        recyclerView.setVisibility(8);
        if (z) {
            C19333610df c19333610df = new C19333610df(context);
            c19333610df.LIZ(guideParam);
            view = c19333610df;
        } else if (FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            View viewLIZLLL = LIZLLL(context, str);
            viewLIZLLL.setBackgroundResource(R.drawable.__res_0x7f081e85);
            view = viewLIZLLL;
        } else {
            View viewLIZLLL2 = LIZLLL(context, guideParam.LIZJ);
            viewLIZLLL2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
            view = viewLIZLLL2;
        }
        this.h = view;
        view.setVisibility(8);
        setOrientation(1);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext(), 1));
        addView(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        recyclerView.setId(R.id.rou);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideView.initView()");
        addView(view, new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (!z) {
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 88.0f);
            Context context2 = getContext();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            c14he.getClass();
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context2, C14HE.LJIIIZ(activity));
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
        this.x = new C104Q() { // from class: X.10da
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
                this.LIZ.LJ();
                C1025210cg0.LIZIZ(null, false);
            }

            @Override // X.C104Q
            public final void LIZJ(boolean z2) throws JSONException {
                InterfaceC19329010cv recUserListModule2 = this.LIZ.getRecUserListModule();
                if (recUserListModule2 != null) {
                    recUserListModule2.LJIIJJI(!z2);
                }
                FeedFamiliarEmptyGuideView feedFamiliarEmptyGuideView = this.LIZ;
                feedFamiliarEmptyGuideView.i = true;
                feedFamiliarEmptyGuideView.LJ();
                FeedFamiliarEmptyGuideView feedFamiliarEmptyGuideView2 = this.LIZ;
                if (!feedFamiliarEmptyGuideView2.j) {
                    feedFamiliarEmptyGuideView2.j = true;
                    C1025210cg0.LIZIZ(Boolean.valueOf(z2), true);
                    FamiliarTabService.INSTANCE.getRecommendDotHelper().LIZIZ(0, "");
                    C19345510fa.LIZIZ.LIZJ(2, this.LIZ.c, z2);
                }
            }
        };
    }
}
