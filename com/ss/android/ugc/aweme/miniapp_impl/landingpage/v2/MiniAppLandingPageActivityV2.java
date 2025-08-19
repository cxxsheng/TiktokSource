package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C20231413zB;
import X.C3153014a;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS154S0100000_16;
import Y.AObjectS177S0100000_40;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.lynx.react.bridge.DynamicFromMap;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpMiniAppLandingPageAB;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.a;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS117S0400000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageActivityV2 extends AmeSSActivity {
    public TextView A;
    public LinearLayout B;
    public GradientDrawable C;
    public GradientDrawable D;
    public RecyclerView E;
    public UIList F;
    public int G;
    public int H;
    public final ArrayList<View> H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final TransmitHandler f11251J;
    public final b K;
    public int L;
    public final ArrayList<String> L0;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f11252O;
    public final HomePageLandingParam P;
    public List<MiniAppOrderInfo> P0;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final ArrayList<View> V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public volatile boolean f11253X;

    /* renamed from: Y, reason: collision with root package name */
    public long f11254Y;
    public String Z;
    public h0 a;
    public j1 b;
    public final String b1;
    public j1 c;
    public BulletCardView d;
    public View e;
    public LandingPageNestedScrollView f;
    public LinearLayout g;
    public final Lazy g1;
    public RelativeLayout h;
    public LinearLayout i;
    public LandingPageNativeNestedScrollView j;
    public ImageView k;
    public RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f11255m;
    public ImmersionBar n;
    public TabLayout o;
    public LinearLayout p;
    public final Lazy p1;
    public LinearLayout q;
    public HeightWrapContentViewPager r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f11256t;
    public TextView u;
    public long u1;
    public TextView v;
    public RelativeLayout w;
    public ViewPager x;
    public LinearLayout y;
    public LinearLayout z;

    public static final class a {
    }

    /* loaded from: classes23.dex */
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 a;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public final String getUserId() {
        return (String) this.g1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        QmiHandler.removeCallbacks2(this.f11251J, this.K);
        BulletCardView bulletCardView = this.d;
        if (bulletCardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxView");
            bulletCardView = null;
        }
        bulletCardView.onEnterBackground();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* loaded from: classes9.dex */
    public static final class c implements Runnable {
        public CallbackRunnable _d_p;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!MiniAppLandingPageActivityV2.this.f11253X) {
                MiniAppLandingPageActivityV2.this.f11253X = true;
                int i = MiniAppLandingPageActivityV2.this.L;
                long jCurrentTimeMillis = System.currentTimeMillis() - MiniAppLandingPageActivityV2.this.u1;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C20231413zB.LJJIIZI("mp_landing_page_native_fmp", mapBuilder);
            }
        }
    }

    public final void X3() {
        if (this.H == 1 && this.G == 1) {
            j1 j1Var = this.b;
            HeightWrapContentViewPager heightWrapContentViewPager = null;
            if (j1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
                j1Var = null;
            }
            if (j1Var.h.size() == 0) {
                j1 j1Var2 = this.c;
                if (j1Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
                    j1Var2 = null;
                }
                if (j1Var2.h.size() > 0) {
                    HeightWrapContentViewPager heightWrapContentViewPager2 = this.r;
                    if (heightWrapContentViewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
                    } else {
                        heightWrapContentViewPager = heightWrapContentViewPager2;
                    }
                    heightWrapContentViewPager.setCurrentItem(1, false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        String userId = getUserId();
        int i = this.L;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (C3153014a.LIZ()) {
            BdpPool.execute(new MiniAppLandingPageUtil$reportLandingPageCallBack$1(userId, i));
        }
        C20231413zB.LJJIIJZLJL(this.L, System.currentTimeMillis() - this.f11254Y, this.P);
        ImmersionBar immersionBar = this.n;
        if (immersionBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("immersionBar");
            immersionBar = null;
        }
        immersionBar.destroy();
        C20231413zB.LIZ = "";
        C20231413zB.LIZIZ = "";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        BulletCardView bulletCardView = this.d;
        if (bulletCardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxView");
            bulletCardView = null;
        }
        bulletCardView.onEnterForeground();
        MiniAppLandingPageUtil.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.v2.min47", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.v2.min47", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final class b implements Runnable {
        public CallbackRunnable _d_p;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            int count;
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = MiniAppLandingPageActivityV2.this;
            miniAppLandingPageActivityV2.I++;
            ViewPager viewPager = miniAppLandingPageActivityV2.x;
            ViewPager viewPager2 = null;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
                viewPager = null;
            }
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                count = adapter.getCount();
            } else {
                count = 0;
            }
            ViewPager viewPager3 = MiniAppLandingPageActivityV2.this.x;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
                viewPager3 = null;
            }
            if (viewPager3.getVisibility() == 0 && count > 0) {
                ViewPager viewPager4 = MiniAppLandingPageActivityV2.this.x;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
                } else {
                    viewPager2 = viewPager4;
                }
                viewPager2.setCurrentItem(MiniAppLandingPageActivityV2.this.I % count, true);
            }
        }
    }

    public MiniAppLandingPageActivityV2() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MiniAppLandingPageActivityV2_<init>_handler");
        this.f11251J = transmitHandler;
        this.K = new b();
        this.f11252O = "";
        this.P = new HomePageLandingParam();
        this.V = true;
        this.Z = "";
        this.H0 = new ArrayList<>();
        this.L0 = new ArrayList<>();
        this.P0 = CollectionsKt__CollectionsKt.emptyList();
        this.V0 = new ArrayList<>();
        this.b1 = BdpMiniAppLandingPageAB.INSTANCE.getSchema();
        this.g1 = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(696));
        this.p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(639));
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        h0 h0Var = this.a;
        ViewPager viewPager = null;
        if (h0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var = null;
        }
        int count = 0;
        h0Var.Yk1(false);
        ViewPager viewPager2 = this.x;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
            viewPager2 = null;
        }
        PagerAdapter adapter = viewPager2.getAdapter();
        if (adapter != null) {
            count = adapter.getCount();
        }
        ViewPager viewPager3 = this.x;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
        } else {
            viewPager = viewPager3;
        }
        if (viewPager.getVisibility() == 0 && count > 0) {
            this.f11251J.postDelayed(this.K, PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void onPostFmp(View view) {
        if (!this.f11253X && view != null) {
            TimonTransmit.android_view_View_post(view, new c());
        }
    }

    public final void Z3(boolean z) {
        JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(new HashMap());
        javaOnlyMapFrom.put("miniapp_scroll", Boolean.valueOf(z));
        DynamicFromMap dynamicFromMap = new DynamicFromMap(javaOnlyMapFrom, "miniapp_scroll");
        UIList uIList = this.F;
        if (uIList != null) {
            uIList.setTouchScroll(dynamicFromMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            this.S = true;
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.S = true;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        int i;
        String name = MiniAppLandingPageActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.u1 = System.currentTimeMillis();
        overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d011d);
        try {
            String stringExtra = getIntent().getStringExtra("enter_from");
            if (stringExtra != null) {
                i = Integer.parseInt(stringExtra);
            } else {
                i = 0;
            }
            objCreateFailure = Integer.valueOf(i);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.v2.min47", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        this.L = ((Number) objCreateFailure).intValue();
        this.M = getIntent().getStringExtra("sub_micro_app_id");
        this.N = getIntent().getStringExtra("distribute_extra");
        String stringExtra2 = getIntent().getStringExtra("log_extra");
        String str = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f11252O = stringExtra2;
        try {
            String stringExtra3 = getIntent().getStringExtra("homepage_param_dict");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            objCreateFailure2 = new JSONObject(stringExtra3);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.v2.min47", "inhom1pagpar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
        HomePageLandingParam homePageLandingParam = this.P;
        String strOptString = jSONObject2.optString("homepage_enter_from");
        if (strOptString == null) {
            strOptString = "";
        }
        homePageLandingParam.setHomepageEnterFrom(strOptString);
        HomePageLandingParam homePageLandingParam2 = this.P;
        String strOptString2 = jSONObject2.optString("homepage_enter_method");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        homePageLandingParam2.setHomepageEnterMethod(strOptString2);
        HomePageLandingParam homePageLandingParam3 = this.P;
        String strOptString3 = jSONObject2.optString("homepage_entrance_status");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        homePageLandingParam3.setHomepageEntranceStatus(strOptString3);
        HomePageLandingParam homePageLandingParam4 = this.P;
        String strOptString4 = jSONObject2.optString("homepage_group_id");
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        homePageLandingParam4.setHomepageGroupId(strOptString4);
        HomePageLandingParam homePageLandingParam5 = this.P;
        String strOptString5 = jSONObject2.optString("homepage_biz_id");
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        homePageLandingParam5.setHomepageBizId(strOptString5);
        HomePageLandingParam homePageLandingParam6 = this.P;
        String strOptString6 = jSONObject2.optString("homepage_component_id");
        if (strOptString6 == null) {
            strOptString6 = "";
        }
        homePageLandingParam6.setHomepageComponentId(strOptString6);
        HomePageLandingParam homePageLandingParam7 = this.P;
        String strOptString7 = jSONObject2.optString("sidebar_card_recommend");
        if (strOptString7 == null) {
            strOptString7 = "";
        }
        homePageLandingParam7.setHomepageRightRecommend(strOptString7);
        this.Q = BdpMiniAppLandingPageAB.INSTANCE.getDisableConfigForEnterFrom(String.valueOf(this.L));
        this.R = CJPayKotlinExtensionsKt.dp2px(this, r1.getLynxHeightConfigForEnterFrom(String.valueOf(this.L)));
        String stringExtra4 = getIntent().getStringExtra("sub_source");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.Z = stringExtra4;
        C20231413zB.LJIIIIZZ(stringExtra4, this.N);
        h0 h0Var = (h0) ViewModelProviders.of(this).get(h0.class);
        h0Var.i = this.L;
        String str2 = this.M;
        if (str2 == null) {
            str2 = "";
        }
        h0Var.j = str2;
        h0Var.k = this.Q;
        String str3 = this.N;
        if (str3 != null) {
            str = str3;
        }
        h0Var.l = str;
        this.a = h0Var;
        this.b = new j1(this, this.L, MiniAppType.RECENT_USED, this.P, new e(this), new f(this));
        this.c = new j1(this, this.L, MiniAppType.COLLECTED, this.P, new g(this), new h(this));
        View viewFindViewById = findViewById(R.id.qba);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (BulletCardView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f = (LandingPageNestedScrollView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.q_u_res_0x7f0a7299);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.g = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.q_s_res_0x7f0a726f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.e = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.q_t_res_0x7f0a7298);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.h = (RelativeLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.bxe);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.i = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.ryp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.j = (LandingPageNativeNestedScrollView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id._0tf_res_0x7f0aae86);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.o = (TabLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.q_o_res_0x7f0a7293);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.p = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.q_x_res_0x7f0a7274);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.q = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.r = (HeightWrapContentViewPager) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.bj8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.k = (ImageView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.w5a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.l = (RelativeLayout) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.w8e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.f11255m = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.f5d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.B = (LinearLayout) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id._3vi_res_0x7f0ac1c2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.w = (RelativeLayout) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.q_y_res_0x7f0a729d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.z = (LinearLayout) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.q_z_res_0x7f0a729e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.A = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id._3xx_res_0x7f0ac221);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.x = (ViewPager) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id._3vu_res_0x7f0ac1ce);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.y = (LinearLayout) viewFindViewById20;
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f08475d);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0613af));
        this.C = gradientDrawable;
        Drawable drawable2 = getResources().getDrawable(R.drawable.__res_0x7f08475d);
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2;
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0613ab));
        this.D = gradientDrawable2;
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        this.n = immersionBarWith;
        immersionBarWith.init();
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBar");
            view = null;
        }
        view.getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        int screenHeight = UIUtils.getScreenHeight(this);
        RelativeLayout relativeLayout = this.h;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            relativeLayout = null;
        }
        int i2 = screenHeight - relativeLayout.getLayoutParams().height;
        int i3 = this.R;
        if (i3 > 0 && i3 < i2) {
            BulletCardView bulletCardView = this.d;
            if (bulletCardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                bulletCardView = null;
            }
            bulletCardView.getLayoutParams().height = this.R;
            LinearLayout linearLayout = this.i;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgContainer");
                linearLayout = null;
            }
            linearLayout.setMinimumHeight(i2 - CJPayKotlinExtensionsKt.dp2px(this, 12.0f));
        } else {
            BulletCardView bulletCardView2 = this.d;
            if (bulletCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                bulletCardView2 = null;
            }
            bulletCardView2.getLayoutParams().height = i2;
        }
        ImageView imageView = this.k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backButton");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3145));
        RelativeLayout relativeLayout2 = this.l;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            relativeLayout2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, new ACListenerS53S0100000_16(this, 86));
        h0 h0Var2 = this.a;
        if (h0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var2 = null;
        }
        h0Var2.e.observe(this, new AObjectS154S0100000_16(this, 5));
        C20231413zB.LJIIJJI(this.L, "search");
        Drawable drawable3 = getResources().getDrawable(R.drawable.__res_0x7f084749);
        Drawable drawable4 = getResources().getDrawable(R.drawable.__res_0x7f08474a);
        Drawable drawable5 = getResources().getDrawable(R.drawable.__res_0x7f084762);
        LandingPageNestedScrollView landingPageNestedScrollView = this.f;
        if (landingPageNestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            landingPageNestedScrollView = null;
        }
        landingPageNestedScrollView.setOnScrollChangeListener(new v(this, drawable3, drawable5, drawable4));
        LandingPageNativeNestedScrollView landingPageNativeNestedScrollView = this.j;
        if (landingPageNativeNestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeScrollView");
            landingPageNativeNestedScrollView = null;
        }
        landingPageNativeNestedScrollView.setOnDispatchTouchEventListener(new w(this));
        LandingPageNestedScrollView landingPageNestedScrollView2 = this.f;
        if (landingPageNestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            landingPageNestedScrollView2 = null;
        }
        landingPageNestedScrollView2.setOnLynxScrollChangeListener(new x(this));
        int i4 = Build.VERSION.SDK_INT;
        if (i4 == 24 || i4 == 25) {
            LandingPageNestedScrollView landingPageNestedScrollView3 = this.f;
            if (landingPageNestedScrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                landingPageNestedScrollView3 = null;
            }
            TimonTransmit.android_view_View_post(landingPageNestedScrollView3, new y(this));
        }
        h0 h0Var3 = this.a;
        if (h0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var3 = null;
        }
        h0Var3.d.observe(this, new AObjectS177S0100000_40(this, 67));
        Drawable drawable6 = getResources().getDrawable(R.drawable.__res_0x7f084757);
        Drawable drawable7 = getResources().getDrawable(R.drawable.__res_0x7f084756);
        if (C3153014a.LIZ()) {
            findViewById(R.id._3vq_res_0x7f0ac1ca).setVisibility(0);
            ViewPager viewPager = this.x;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
                viewPager = null;
            }
            viewPager.getLayoutParams().height = CJPayKotlinExtensionsKt.dp2px(this, 98.0f);
            ViewPager viewPager2 = this.x;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
                viewPager2 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(CJPayKotlinExtensionsKt.dp2px(this, 16.0f), CJPayKotlinExtensionsKt.dp2px(this, 16.0f), CJPayKotlinExtensionsKt.dp2px(this, 16.0f), 0);
        }
        ViewPager viewPager3 = this.x;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(new c0(this));
        ViewPager viewPager4 = this.x;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
            viewPager4 = null;
        }
        viewPager4.setAdapter(new d0(this));
        h0 h0Var4 = this.a;
        if (h0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var4 = null;
        }
        h0Var4.c.observe(this, new g0(this, drawable6, drawable7));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        HeightWrapContentViewPager heightWrapContentViewPager = this.r;
        if (heightWrapContentViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d44a6, heightWrapContentViewPager, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ho5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.u = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedEmptyTextView");
            textView = null;
        }
        textView.setText(getResources().getString(R.string.__res_0x7f115bc4));
        RecyclerView recyclerView = this.s;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.addItemDecoration(new com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.d(this));
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppRecyclerView");
            recyclerView3 = null;
        }
        j1 j1Var = this.b;
        if (j1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            j1Var = null;
        }
        recyclerView3.setAdapter(j1Var);
        HeightWrapContentViewPager heightWrapContentViewPager2 = this.r;
        if (heightWrapContentViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager2 = null;
        }
        heightWrapContentViewPager2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.H0.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.L0.add("最近使用");
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this);
        HeightWrapContentViewPager heightWrapContentViewPager3 = this.r;
        if (heightWrapContentViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d44a6, heightWrapContentViewPager3, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f11256t = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.ho5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.v = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        RecyclerView recyclerView4 = this.f11256t;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new GridLayoutManager(this, 4));
        RecyclerView recyclerView5 = this.f11256t;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppRecyclerView");
            recyclerView5 = null;
        }
        recyclerView5.addItemDecoration(new com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.d(this));
        RecyclerView recyclerView6 = this.f11256t;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppRecyclerView");
            recyclerView6 = null;
        }
        j1 j1Var2 = this.c;
        if (j1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
            j1Var2 = null;
        }
        recyclerView6.setAdapter(j1Var2);
        HeightWrapContentViewPager heightWrapContentViewPager4 = this.r;
        if (heightWrapContentViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager4 = null;
        }
        heightWrapContentViewPager4.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        this.H0.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        this.L0.add("我的收藏");
        TabLayout tabLayout = this.o;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitTabLayout");
            tabLayout = null;
        }
        tabLayout.addOnTabSelectedListener(new p(this));
        HeightWrapContentViewPager heightWrapContentViewPager5 = this.r;
        if (heightWrapContentViewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager5 = null;
        }
        heightWrapContentViewPager5.addOnPageChangeListener(new q(this));
        HeightWrapContentViewPager heightWrapContentViewPager6 = this.r;
        if (heightWrapContentViewPager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager6 = null;
        }
        heightWrapContentViewPager6.setAdapter(new r(this));
        TabLayout tabLayout2 = this.o;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitTabLayout");
            tabLayout2 = null;
        }
        HeightWrapContentViewPager heightWrapContentViewPager7 = this.r;
        if (heightWrapContentViewPager7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager7 = null;
        }
        tabLayout2.setupWithViewPager(heightWrapContentViewPager7);
        LinearLayout linearLayout2 = this.q;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitMoreBtnView");
            linearLayout2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS53S0100000_16(this, 88));
        h0 h0Var5 = this.a;
        if (h0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var5 = null;
        }
        h0Var5.a.observe(this, new AObjectS177S0100000_40(this, 69));
        h0 h0Var6 = this.a;
        if (h0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var6 = null;
        }
        h0Var6.b.observe(this, new AObjectS177S0100000_40(this, 70));
        h0 h0Var7 = this.a;
        if (h0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var7 = null;
        }
        h0Var7.Yk1(true);
        if ((this.Q & DisableConfig.LynxView.getValue()) != 0) {
            BulletCardView bulletCardView3 = this.d;
            if (bulletCardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                bulletCardView3 = null;
            }
            bulletCardView3.setVisibility(8);
        } else {
            BulletCardView bulletCardView4 = this.d;
            if (bulletCardView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                bulletCardView4 = null;
            }
            try {
                objCreateFailure3 = Uri.parse(this.b1);
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.min.lan1.v2.min47", "inlyv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            Uri uri = (Uri) objCreateFailure3;
            if (uri != null) {
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerProvider(LynxInitDataWrapper.class, new m(this));
                bulletCardView4.loadUri(uri, null, null, contextProviderFactory, new n(this));
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MiniAppLandingPageActivityV2_initGuideView");
        transmitHandler.postDelayed(new l(this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        h0 h0Var8 = this.a;
        if (h0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var8 = null;
        }
        h0Var8.f.observe(this, new AObjectS177S0100000_40(this, 68));
        this.f11254Y = System.currentTimeMillis();
        C20231413zB.LJJIIJ(this.L, 2, this.P);
        int i5 = this.L;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", C20231413zB.LIZJ(i5));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landpage_show", mapBuilder);
        String userId = getUserId();
        int i6 = this.L;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (C3153014a.LIZ()) {
            BdpPool.execute(new MiniAppLandingPageUtil$reportLandingPageCallBack$1(userId, i6));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MiniAppLandingPageActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(boolean z, boolean z2) {
        TextView textView = null;
        if (z2) {
            if (z) {
                RecyclerView recyclerView = this.s;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppRecyclerView");
                    recyclerView = null;
                }
                recyclerView.setVisibility(0);
                TextView textView2 = this.u;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recentUsedEmptyTextView");
                } else {
                    textView = textView2;
                }
                textView.setVisibility(8);
                return;
            }
            RecyclerView recyclerView2 = this.f11256t;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppRecyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(0);
            TextView textView3 = this.v;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedEmptyTextView");
            } else {
                textView = textView3;
            }
            textView.setVisibility(8);
            return;
        }
        if (z) {
            RecyclerView recyclerView3 = this.s;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
            TextView textView4 = this.u;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedEmptyTextView");
            } else {
                textView = textView4;
            }
            textView.setVisibility(0);
            return;
        }
        RecyclerView recyclerView4 = this.f11256t;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setVisibility(8);
        TextView textView5 = this.v;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedEmptyTextView");
        } else {
            textView = textView5;
        }
        textView.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c4(com.google.android.material.tabs.TabLayout.Tab r4, boolean r5) {
        /*
            r3 = this;
            r2 = 0
            if (r4 == 0) goto L74
            android.view.View r0 = r4.getCustomView()
            if (r0 != 0) goto L71
            if (r4 == 0) goto L74
            r0 = 2131566127(0x7f0d1e2f, float:1.8757787E38)
            r4.setCustomView(r0)
        L11:
            android.view.View r1 = r4.getCustomView()
            if (r1 == 0) goto L20
            r0 = 2131398066(0x7f0a8db2, float:1.8416919E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
        L20:
            int r1 = r4.getPosition()
            if (r1 < 0) goto L3b
        L26:
            java.util.ArrayList<java.lang.String> r0 = r3.L0
            int r0 = r0.size()
            if (r1 >= r0) goto L3b
            if (r2 == 0) goto L3b
            java.util.ArrayList<java.lang.String> r0 = r3.L0
            java.lang.Object r0 = r0.get(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2.setText(r0)
        L3b:
            if (r5 == 0) goto L5b
            if (r2 == 0) goto L5a
            r0 = 1099431936(0x41880000, float:17.0)
            r2.setTextSize(r0)
            android.content.res.Resources r1 = r3.getResources()
            r0 = 2131104676(0x7f0613a4, float:1.7821853E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setTextColor(r0)
            r0 = 1
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r0)
            r2.setTypeface(r0)
        L5a:
            return
        L5b:
            if (r2 == 0) goto L5a
            r0 = 1097859072(0x41700000, float:15.0)
            r2.setTextSize(r0)
            android.content.res.Resources r1 = r3.getResources()
            r0 = 2131104677(0x7f0613a5, float:1.7821855E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setTextColor(r0)
            return
        L71:
            if (r4 == 0) goto L74
            goto L11
        L74:
            r1 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2.c4(com.google.android.material.tabs.TabLayout$Tab, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.jvm.internal.ALambdaS871S0100000_40] */
    public final void a4(View view, LandingPageMiniAppInfo landingPageMiniAppInfo, MiniAppType miniAppType) throws NumberFormatException {
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxPopover.Builder builder = new DuxPopover.Builder(this);
        int i = 0;
        builder.setUseDefaultView(false);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06139b));
        builder.LJJIIJZLJL = true;
        builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
        a.C0321a c0321a = new a.C0321a(this);
        if (landingPageMiniAppInfo.isCollected()) {
            c0321a.LIZ("取消收藏", new ALambdaS117S0400000_40(this, (MiniAppLandingPageActivityV2) landingPageMiniAppInfo, (LandingPageMiniAppInfo) miniAppType, (MiniAppType) objectRef, (Ref.ObjectRef<Function0<Unit>>) 1));
        } else {
            c0321a.LIZ("收藏", new ALambdaS117S0400000_40(this, (MiniAppLandingPageActivityV2) landingPageMiniAppInfo, (LandingPageMiniAppInfo) objectRef, (Ref.ObjectRef<Function0<Unit>>) miniAppType, (MiniAppType) 2));
        }
        MiniAppType miniAppType2 = MiniAppType.RECENT_USED;
        if (miniAppType == miniAppType2) {
            c0321a.LIZ("删除", new ALambdaS117S0400000_40(this, (MiniAppLandingPageActivityV2) landingPageMiniAppInfo, (LandingPageMiniAppInfo) objectRef, (Ref.ObjectRef<Function0<Unit>>) miniAppType, (MiniAppType) 3));
        }
        com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.a aVarLIZIZ = c0321a.LIZIZ();
        aVarLIZIZ.setElevation(100.0f);
        builder.setView(aVarLIZIZ);
        builder.LJFF = true;
        builder.LIZJ(CJPayKotlinExtensionsKt.dp2px(this, 114.0f));
        DuxPopover duxPopoverBuild = builder.build();
        objectRef.element = new ALambdaS871S0100000_40(duxPopoverBuild, 186);
        PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, view, 48, true, 0.0f, 0, CJPayKotlinExtensionsKt.dp2px(this, -3.0f), false);
        int i2 = this.L;
        if (miniAppType == miniAppType2) {
            str = "recently_use";
        } else {
            str = "collect_use";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", C20231413zB.LIZJ(i2));
        eventMapBuilderNewBuilder.appendParam("module_name", str);
        eventMapBuilderNewBuilder.appendParam("mp_id", landingPageMiniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", landingPageMiniAppInfo.getAppName());
        String index = landingPageMiniAppInfo.getIndex();
        if (index != null) {
            i = Integer.parseInt(index);
        }
        eventMapBuilderNewBuilder.appendParam("position", i + 1);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landingpage_press", mapBuilder);
    }
}
