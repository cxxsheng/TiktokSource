package com.ss.android.ugc.aweme.profile.panda.root;

import X.AbstractC21647719h2;
import X.C00D9;
import X.C01AV;
import X.C08CP;
import X.C08CQ;
import X.C08RA;
import X.C0VMG;
import X.C1019100cW9;
import X.C1062803yx;
import X.C10QY;
import X.C10RX;
import X.C10TV;
import X.C10TZ;
import X.C10UV;
import X.C10VF;
import X.C10VI;
import X.C10W6;
import X.C1351500lAH;
import X.C1351520lAJ;
import X.C1352600lC3;
import X.C1358910lME;
import X.C192374107t;
import X.C19289910Ry;
import X.C19291110Sk;
import X.C19295410Ub;
import X.C19295710Ue;
import X.C19296310Uk;
import X.C19348710g6;
import X.C19400110oO;
import X.C19512111Fk;
import X.C2263841DcR;
import X.C2387021IPp;
import X.C2387041IPr;
import X.C511350Juk;
import X.C556160Lkp;
import X.C565630M0g;
import X.C854920XYx;
import X.C945810abw;
import X.InterfaceC1323930kRo;
import X.InterfaceC1323960kRr;
import X.InterfaceC19331810dN;
import X.InterfaceC2262951Db0;
import X.InterfaceC931290aEW;
import Y.ACListenerS59S0100000_22;
import Y.AObjectS175S0100000_38;
import Y.AObjectS91S0200000_38;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.widget.WidgetManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.HeadContainerLayout;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.experiment.ProfileWaterMarkSettings;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.profile.guide.ToutiaoUserProfileSyncDialogCheckApi;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaAdHalfWebPageContainer;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea;
import com.ss.android.ugc.aweme.profile.panda.PandaVideoCover;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.panda.utils.ProfileScreenShotListener;
import com.ss.android.ugc.aweme.profile.settings.ProfilePostDetailPageScrollFix;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.widget.LocateAwemeInListBtn;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public abstract class PandaBaseRoot extends C10TV implements ViewPager.OnPageChangeListener, View.OnClickListener, InterfaceC1323930kRo, ByteXGenericLifecycleObserver {
    public View d;
    public int g;
    public boolean h;
    public boolean j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f11835m;
    public User n;
    public int o;
    public int p;
    public int q;
    public int r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public C19296310Uk f11836t;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 581));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 582));
    public long i = -1;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 585));

    @Override // X.C10TV
    public void LJJIIZI() {
    }

    @Override // X.C10TV
    public boolean LJJLIIIJ() {
        return true;
    }

    public abstract ViewPager LJJZZIII();

    public abstract int LJLI();

    public abstract void LJLIL(boolean z);

    public abstract void LJLJI(float f, int i, int i2);

    public abstract void LJLJJLL();

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        View view = this.d;
        if (view == null) {
            return new View(LJJIJIIJI());
        }
        return view;
    }

    public final C10UV LJJZ() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C10UV) value;
    }

    public final ProfileTabManager LJL() {
        return (ProfileTabManager) this.f.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        ProfileScreenShotListener profileScreenShotListener = (ProfileScreenShotListener) this.k.getValue();
        if (profileScreenShotListener != null) {
            profileScreenShotListener.LIZLLL();
        }
    }

    public final void LJJLJLI() {
        LJJZ().setMinY((int) (-UIUtils.dip2Px(LJJIJIIJI(), 300.0f)));
    }

    public final void LJJLJ() {
        PandaVideoCover pandaVideoCover = (PandaVideoCover) LJJIJ(PandaVideoCover.class);
        if (pandaVideoCover != null && (pandaVideoCover.j || pandaVideoCover.k)) {
            this.f11836t = pandaVideoCover.g;
        }
        C10UV c10uvLJJZ = LJJZ();
        C19296310Uk c19296310Uk = this.f11836t;
        if (!(c19296310Uk instanceof InterfaceC1323960kRr)) {
            c19296310Uk = null;
        }
        c10uvLJJZ.setMotionEventConsumer(c19296310Uk);
        LJJZ().Yk(this.f11836t);
    }

    public final View LJLIIL() {
        if (LJJJLIIL()) {
            PandaMoles pandaMoles = (PandaMoles) LJJIJ(C854920XYx.class);
            if (pandaMoles == null) {
                return null;
            }
            return pandaMoles.LJLIIL();
        }
        PandaMoles pandaMoles2 = (PandaMoles) LJJIJ(PandaUserMoles.class);
        if (pandaMoles2 == null) {
            return null;
        }
        return pandaMoles2.LJLIIL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        ProfileScreenShotListener profileScreenShotListener = (ProfileScreenShotListener) this.k.getValue();
        if (profileScreenShotListener != null) {
            profileScreenShotListener.LIZJ("unRegister");
            PoiServiceImpl.LLJJJJLIIL().LJJIJ(profileScreenShotListener);
            Function0<Unit> function0 = profileScreenShotListener.b;
            if (function0 != null) {
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).removeUserAgreePrivacyCallback(function0);
                profileScreenShotListener.b = null;
            }
        }
        if (!(LJJIJIIJI() instanceof IMainActivity)) {
            LJJJLIIL();
            EventBusWrapper.post(new C10RX());
        }
    }

    public PandaBaseRoot() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.o = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
        this.p = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
        this.q = UIUtils.px2dip(appContextManager.getApplicationContext(), this.o);
        this.r = UIUtils.px2dip(appContextManager.getApplicationContext(), this.p);
    }

    public final EventMapBuilder LJLIIIL() {
        String str;
        String str2;
        String string;
        String string2;
        if (!this.j) {
            return null;
        }
        String str3 = "";
        if (LJJJLIIL()) {
            Bundle arguments = LJJJIL().getArguments();
            if (arguments != null && (string2 = arguments.getString("enter_from")) != null) {
                str3 = string2;
            } else {
                Bundle arguments2 = LJJJIL().getArguments();
                if (arguments2 != null && (string = arguments2.getString("from", "")) != null) {
                    str3 = string;
                }
            }
            str = "personal_homepage";
        } else {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null && (str2 = c19348710g6LJJJJLL.LJI) != null) {
                str3 = str2;
            }
            str = "others_homepage";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        return eventMapBuilderNewBuilder;
    }

    @Override // X.C10TV
    public void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.n = user;
        this.h = C10W6.LJJI(user);
        this.l = C10W6.LJIIZILJ(user);
        if (!Intrinsics.areEqual(C1352600lC3.LIZ(LJJJIL()).a.getValue(), Boolean.TRUE)) {
            LJJLJLI();
        }
    }

    public final void LJLJL(Configuration configuration) {
        if (LJJIJIIJI() == null) {
            return;
        }
        if (configuration != null) {
            this.q = configuration.screenWidthDp;
            this.r = configuration.screenHeightDp;
            this.o = (int) UIUtils.dip2Px(LJJIJIIJI(), this.q);
            this.p = (int) UIUtils.dip2Px(LJJIJIIJI(), this.r);
            return;
        }
        this.o = UIUtils.getScreenWidth(LJJIJIIJI());
        this.p = UIUtils.getScreenHeight(LJJIJIIJI());
        this.q = UIUtils.px2dip(LJJIJIIJI(), this.o);
        this.r = UIUtils.px2dip(LJJIJIIJI(), this.o);
    }

    @Subscribe
    public void onNeedScrollToTop(C10QY event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.n != null && AccountProxyService.userService().isLogin() && C10W6.LJIL(this.n)) {
            z = true;
        } else {
            z = false;
        }
        if (z == event.LIZ) {
            Lazy lazy = ProfilePostDetailPageScrollFix.LIZ;
            if (((Boolean) ProfilePostDetailPageScrollFix.LIZ.getValue()).booleanValue() && !event.LIZIZ) {
                C10UV c10uvLJJZ = LJJZ();
                c10uvLJJZ.setMaxScrollHeight(UserPublishActiveness.INVALID_VALUE);
                c10uvLJJZ.scrollTo(0, c10uvLJJZ.getMaxY());
                return;
            }
            LJJZ().LJJIIJZLJL(event.LIZIZ);
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        DmtTabLayout dmtTabLayout;
        int bottom;
        int height;
        View viewLJJJJZ;
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            dmtTabLayout = pandaTabLayout.e;
        } else {
            dmtTabLayout = null;
        }
        C10TV c10tvLJJIJ = LJJIJ(C19295410Ub.class);
        int height2 = 0;
        if (c10tvLJJIJ != null && (viewLJJJJZ = c10tvLJJIJ.LJJJJZ()) != null) {
            bottom = viewLJJJJZ.getBottom();
        } else {
            bottom = 0;
        }
        float fDip2Px = UIUtils.dip2Px(LJJIJIIJI(), 170.0f);
        float fMax = Math.max(0.0f, i - fDip2Px);
        if (dmtTabLayout != null) {
            height = dmtTabLayout.getHeight();
        } else {
            height = 0;
        }
        int i3 = bottom - height;
        View viewLJLIIL = LJLIIL();
        if (viewLJLIIL != null) {
            height2 = viewLJLIIL.getHeight();
        }
        LJJIZ().e.b.setValue(new C19289910Ry(i, i2, Math.min(1.0f, fMax / (((i3 - height2) - UIUtils.getStatusBarHeight(LJJIJIIJI())) - fDip2Px))));
    }

    /* JADX WARN: Type inference failed for: r1v44, types: [X.10UW] */
    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        final DmtTabLayout dmtTabLayout;
        PandaMyRoot pandaMyRoot;
        int maxY;
        PandaMyRoot pandaMyRoot2;
        int i;
        C1062803yx c1062803yx;
        C2387041IPr c2387041IPr;
        C2387041IPr c2387041IPr2;
        C10VI c10vi;
        C1062803yx c1062803yx2;
        MutableLiveData<Boolean> mutableLiveDataUl1;
        MutableLiveData<Boolean> mutableLiveDataTl1;
        MutableLiveData<C10VF> mutableLiveData;
        View view;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJII = PandaViewUtils.LJII(activity, LJLI(), LJJJLIIL());
        if (viewLJII != null) {
            this.d = viewLJII;
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.pqv);
            if (viewGroup2 != null) {
                if (ProfileNestedScrollOptExp.LIZ()) {
                    C2387021IPp c2387021IPp = new C2387021IPp(activity, null);
                    c2387021IPp.setImportantForAccessibility(2);
                    view = c2387021IPp;
                } else {
                    DampScrollableLayout dampScrollableLayout = new DampScrollableLayout(activity);
                    dampScrollableLayout.setOrientation(1);
                    dampScrollableLayout.setTabsMarginTop(0);
                    dampScrollableLayout.setImportantForAccessibility(2);
                    view = dampScrollableLayout;
                }
                view.setId(R.id.scroll_layout);
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot.initView()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, -1));
                viewGroup2.addView(view);
            }
            LJL().LJIIL = LJJZ();
            LJJLIIIIJ(C19291110Sk.class, activity, null);
            View viewLJJJJZ = LJJLIIIIJ(C19295410Ub.class, activity, null).LJJJJZ();
            if (viewLJJJJZ != null) {
                this.s = viewLJJJJZ;
                LJJLIIIIJ(C19295710Ue.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJZ(), R.id.uww));
                LJLJL(LJJJIL().getResources().getConfiguration());
                LJJLIIIJILLIZJL(this);
                LJJLIIJ(new AObjectS175S0100000_38(this, 144));
                LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 145));
                FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI != null) {
                    AbstractC21647719h2.w.getClass();
                    C565630M0g.LIZ(fragmentActivityLJJIJIIJI).ql1(LJJJIL(), new Observer() { // from class: X.10RW
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!Intrinsics.areEqual(it, "USER")) {
                                IPadProfileMobService.LIZ.getInstance().LIZ();
                            }
                        }
                    });
                }
                LJJZ().setOnScrollListener(this);
                this.g = StatusBarUtils.getStatusBarHeight(activity);
                PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
                if (pandaTabLayout != null) {
                    dmtTabLayout = pandaTabLayout.e;
                } else {
                    dmtTabLayout = null;
                }
                LJJJJZ().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10UX
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View v, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        int measuredHeight;
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.a.LJJJJZ().removeOnLayoutChangeListener(this);
                        if (dmtTabLayout != null) {
                            C10UV c10uvLJJZ = this.a.LJJZ();
                            PandaBaseRoot pandaBaseRoot = this.a;
                            int i10 = pandaBaseRoot.g;
                            View viewLJLIIL = pandaBaseRoot.LJLIIL();
                            if (viewLJLIIL != null) {
                                measuredHeight = viewLJLIIL.getMeasuredHeight();
                            } else {
                                measuredHeight = 0;
                            }
                            c10uvLJJZ.setTabsMarginTop(i10 + measuredHeight + dmtTabLayout.getMeasuredHeight());
                        }
                    }
                });
                if (C00D9.LIZ) {
                    LJJLIIIIJ(C1351520lAJ.class, activity, null);
                }
                LJJLIIIIJ(C1358910lME.class, activity, null);
                if (C01AV.LIZ) {
                    LJJLIIIIJ(C2263841DcR.class, activity, null);
                }
                boolean z = this instanceof PandaMyRoot;
                if (z) {
                    pandaMyRoot = (PandaMyRoot) this;
                } else {
                    pandaMyRoot = null;
                }
                if (pandaMyRoot != null) {
                    pandaMyRoot.A = (PandaProfileMyPager) pandaMyRoot.LJJLIIIIJ(PandaProfileMyPager.class, activity, null);
                    ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pandaMyRoot.LJJJJZ(), R.id._0rb_res_0x7f0aae1f);
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                    pandaMyRoot.LJJLIIIIJ(C854920XYx.class, activity, viewGroup3);
                    if (!C19400110oO.LIZ() && ((C0VMG) AccountProxyService.bindService()).LJIIIIZZ() && !AccountProxyService.userService().isTTAvatarSyncOn()) {
                        C1019100cW9 c1019100cW9 = ToutiaoUserProfileSyncDialogCheckApi.LIZ;
                        FragmentManager childFragmentManager = pandaMyRoot.LJJJIL().getChildFragmentManager();
                        c1019100cW9.getClass();
                        C1019100cW9.LIZ(childFragmentManager);
                    }
                    View viewLJJJJZ2 = pandaMyRoot.LJJJJZ();
                    Intrinsics.checkNotNull(viewLJJJJZ2, "null cannot be cast to non-null type android.view.ViewGroup");
                    pandaMyRoot.x = new MyProfileGuideWidget((ViewGroup) viewLJJJJZ2);
                    WidgetManager widgetManagerOf = WidgetManager.Companion.of(pandaMyRoot.LJJJIL(), pandaMyRoot.LJJJJZ());
                    MyProfileGuideWidget myProfileGuideWidget = pandaMyRoot.x;
                    Intrinsics.checkNotNull(myProfileGuideWidget);
                    widgetManagerOf.load(myProfileGuideWidget);
                    PandaEventViewModel pandaEventViewModel = (PandaEventViewModel) pandaMyRoot.w.getValue();
                    if (pandaEventViewModel != null && (mutableLiveData = pandaEventViewModel.c) != null) {
                        mutableLiveData.observe(activity, new AObjectS91S0200000_38(activity, pandaMyRoot, 3));
                    }
                }
                if ((this instanceof C10VI) && (c10vi = (C10VI) this) != null) {
                    c10vi.C = (PandaProfileUserPager) c10vi.LJJLIIIIJ(PandaProfileUserPager.class, activity, null);
                    ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10vi.LJJJJZ(), R.id._32__res_0x7f0ac2fa);
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(0);
                    }
                    c10vi.LJJLIIIIJ(PandaUserMoles.class, activity, viewGroup4);
                    c10vi.D = (PandaUserBottomArea) c10vi.LJJLIIIIJ(PandaUserBottomArea.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10vi.LJJJJZ(), R.id._30c_res_0x7f0ac285));
                    if (c10vi.LJJZ() != null && (c10vi.LJJJIL() instanceof UserPandaFragment)) {
                        PandaUserBottomArea pandaUserBottomArea = c10vi.D;
                        if (pandaUserBottomArea == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPandaUserBottomArea");
                            pandaUserBottomArea = null;
                        }
                        final C10UV dampScrollableLayout2 = c10vi.LJJZ();
                        Intrinsics.checkNotNull(dampScrollableLayout2);
                        BasePandaFragment basePandaFragmentLJJJIL = c10vi.LJJJIL();
                        Intrinsics.checkNotNull(basePandaFragmentLJJJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment");
                        final UserPandaFragment userProfile = (UserPandaFragment) basePandaFragmentLJJJIL;
                        pandaUserBottomArea.getClass();
                        Intrinsics.checkNotNullParameter(dampScrollableLayout2, "dampScrollableLayout");
                        Intrinsics.checkNotNullParameter(userProfile, "userProfile");
                        final LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = pandaUserBottomArea.LJJLJ();
                        pandaUserBottomArea.h = new InterfaceC931290aEW(locateAwemeInListBtnLJJLJ, dampScrollableLayout2, userProfile) { // from class: X.10UW
                            public final LocateAwemeInListBtn LIZ;
                            public final C10UV LIZIZ;
                            public final UserPandaFragment LIZJ;

                            @Override // X.InterfaceC931290aEW
                            public final void A8() {
                                LocateAwemeInListBtn locateAwemeInListBtn = this.LIZ;
                                if (locateAwemeInListBtn != null) {
                                    locateAwemeInListBtn.LIZIZ(true);
                                }
                            }

                            @Override // X.InterfaceC931290aEW
                            public final boolean x8() {
                                LocateAwemeInListBtn locateAwemeInListBtn = this.LIZ;
                                if (locateAwemeInListBtn == null || locateAwemeInListBtn.getVisibility() != 0) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.InterfaceC931290aEW
                            public final void startLoading() {
                                LocateAwemeInListBtn locateAwemeInListBtn = this.LIZ;
                                if (locateAwemeInListBtn != null) {
                                    locateAwemeInListBtn.c.setVisibility(8);
                                    locateAwemeInListBtn.d.setVisibility(0);
                                    locateAwemeInListBtn.d.startAnimation(locateAwemeInListBtn.e);
                                }
                            }

                            @Override // X.InterfaceC931290aEW
                            public final void C8() {
                                LocateAwemeInListBtn locateAwemeInListBtn = this.LIZ;
                                if (locateAwemeInListBtn != null) {
                                    locateAwemeInListBtn.c.setVisibility(0);
                                    locateAwemeInListBtn.d.setVisibility(8);
                                    locateAwemeInListBtn.e.cancel();
                                    locateAwemeInListBtn.d.clearAnimation();
                                    locateAwemeInListBtn.clearAnimation();
                                }
                                LocateAwemeInListBtn locateAwemeInListBtn2 = this.LIZ;
                                if (locateAwemeInListBtn2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(locateAwemeInListBtn2, null);
                                }
                                LocateAwemeInListBtn locateAwemeInListBtn3 = this.LIZ;
                                if (locateAwemeInListBtn3 != null) {
                                    locateAwemeInListBtn3.LIZIZ(false);
                                }
                            }

                            @Override // X.InterfaceC931290aEW
                            public final void B8(ACListenerS59S0100000_22 aCListenerS59S0100000_22) {
                                LocateAwemeInListBtn locateAwemeInListBtn = this.LIZ;
                                if (locateAwemeInListBtn != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(locateAwemeInListBtn, aCListenerS59S0100000_22);
                                }
                            }

                            @Override // X.InterfaceC931290aEW
                            public final void LIZ(int i2) {
                                LocateAwemeInListBtn locateAwemeInListBtn = this.LIZ;
                                if (locateAwemeInListBtn != null) {
                                    locateAwemeInListBtn.LIZ(i2, false);
                                }
                            }

                            @Override // X.InterfaceC931290aEW
                            public final void z8(boolean z2) {
                                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                UserPandaFragment userPandaFragment = this.LIZJ;
                                Intrinsics.checkNotNull(userPandaFragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                c788130Up6.getClass();
                                InterfaceC19292010St interfaceC19292010St = (InterfaceC19292010St) C788130Up6.LJFF(InterfaceC19292010St.class, userPandaFragment);
                                if (interfaceC19292010St != null) {
                                    interfaceC19292010St.y4(14, z2);
                                }
                            }

                            @Override // X.InterfaceC931290aEW
                            public final void y8(boolean z2) {
                                C10UV c10uv = this.LIZIZ;
                                if (c10uv != null && c10uv.ay()) {
                                    C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                    UserPandaFragment userPandaFragment = this.LIZJ;
                                    Intrinsics.checkNotNull(userPandaFragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                    c788130Up6.getClass();
                                    InterfaceC19292010St interfaceC19292010St = (InterfaceC19292010St) C788130Up6.LJFF(InterfaceC19292010St.class, userPandaFragment);
                                    if (interfaceC19292010St != null) {
                                        interfaceC19292010St.gC(14, z2);
                                    }
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(userProfile, "userProfile");
                                this.LIZ = locateAwemeInListBtnLJJLJ;
                                this.LIZIZ = dampScrollableLayout2;
                                this.LIZJ = userProfile;
                            }
                        };
                        C10TV.LJJIIJ(pandaUserBottomArea, InterfaceC2262951Db0.class, pandaUserBottomArea);
                    }
                    c10vi.B = (PandaAdHalfWebPageContainer) c10vi.LJJLIIIIJ(PandaAdHalfWebPageContainer.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10vi.LJJJJZ(), R.id.zr));
                    ProfileMoreItemViewModel.Companion companion = ProfileMoreItemViewModel.Companion;
                    BasePandaFragment basePandaFragmentLJJJIL2 = c10vi.LJJJIL();
                    companion.getClass();
                    ProfileMoreItemViewModel profileMoreItemViewModelLIZ = ProfileMoreItemViewModel.Companion.LIZ(basePandaFragmentLJJJIL2);
                    c10vi.w = profileMoreItemViewModelLIZ;
                    if (profileMoreItemViewModelLIZ != null && (mutableLiveDataTl1 = profileMoreItemViewModelLIZ.tl1()) != null) {
                        BasePandaFragment basePandaFragmentLJJJIL3 = c10vi.LJJJIL();
                        Intrinsics.checkNotNull(basePandaFragmentLJJJIL3);
                        mutableLiveDataTl1.observe(basePandaFragmentLJJJIL3, new AObjectS175S0100000_38(c10vi, 146));
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel = c10vi.w;
                    if (profileMoreItemViewModel != null && (mutableLiveDataUl1 = profileMoreItemViewModel.ul1()) != null) {
                        mutableLiveDataUl1.observe(c10vi.LJJJIL(), new C511350Juk(new ALambdaS922S0100000_38(c10vi, 714)));
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel2 = c10vi.w;
                    BasePandaFragment fragment = c10vi.LJJJIL();
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    String strLIZ = C945810abw.LIZ(fragment);
                    if (strLIZ != null && profileMoreItemViewModel2 != null) {
                        profileMoreItemViewModel2.Ol1(strLIZ);
                    }
                    BasePandaFragment basePandaFragmentLJJJIL4 = c10vi.LJJJIL();
                    if (basePandaFragmentLJJJIL4 != null) {
                        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS897S0100000_13((LifecycleOwner) basePandaFragmentLJJJIL4, 608));
                        IUserService iUserService = C556160Lkp.LIZ;
                        iUserService.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(c10vi, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                        iUserService.LJJIZ(c08cqLIZ, new AObjectS175S0100000_38(c10vi, 148));
                        iUserService.LJ(c08cqLIZ, new AObjectS175S0100000_38(c10vi, 149));
                        iUserService.LJJIL(c08cqLIZ, new AObjectS175S0100000_38(c10vi, 150));
                        iUserService.LJIIJ(c08cqLIZ, new AObjectS175S0100000_38(c10vi, 151));
                    }
                    PandaProfileUserPager pandaProfileUserPager = c10vi.C;
                    if (pandaProfileUserPager != null && (c1062803yx2 = pandaProfileUserPager.g) != null) {
                        c1062803yx2.addOnPageChangeListener(c10vi);
                    }
                }
                if (ProfileNestedScrollOptExp.LIZ()) {
                    Object objLJJZ = LJJZ();
                    if ((objLJJZ instanceof C2387021IPp) && (c2387041IPr2 = (C2387041IPr) objLJJZ) != null) {
                        HeadContainerLayout headContainerLayout = c2387041IPr2.getNestedScrollPanel().LIZIZ;
                        View view2 = this.s;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPandaHeaderView");
                            view2 = null;
                        }
                        headContainerLayout.addView(view2);
                        c2387041IPr2.getNestedScrollPanel().LIZJ.addView(LJJZZIII());
                    }
                } else {
                    C10UV c10uvLJJZ = LJJZ();
                    View view3 = this.s;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaHeaderView");
                        view3 = null;
                    }
                    c10uvLJJZ.addView(view3, 0);
                    LJJZ().addView(LJJZZIII(), 1);
                }
                LJJZ().setChildViewPager(LJJZZIII());
                boolean zLJJJLIIL = LJJJLIIL();
                int i2 = R.color.BGPrimary;
                if (!zLJJJLIIL) {
                    ConstraintLayout constraintLayout = new ConstraintLayout(activity);
                    constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary));
                    ProfileDarkBgExp.LIZ(constraintLayout);
                    ViewUtils.LJ(constraintLayout);
                    LJJLIIIIJ(PandaProfilePagerInfo.class, activity, constraintLayout);
                    if (ProfileNestedScrollOptExp.LIZ()) {
                        Object objLJJZ2 = LJJZ();
                        if ((objLJJZ2 instanceof C2387021IPp) && (c2387041IPr = (C2387041IPr) objLJJZ2) != null) {
                            c2387041IPr.getNestedScrollPanel().LIZJ.addView(constraintLayout);
                        }
                    } else {
                        LJJZ().addView(constraintLayout, 2, new LinearLayout.LayoutParams(-1, -2));
                    }
                }
                C10TZ c10tzLJJIZ = LJJIZ();
                MutableLiveData<C19289910Ry> mutableLiveData2 = c10tzLJJIZ.e.b;
                PandaBaseRoot pandaBaseRootLJI = c10tzLJJIZ.LJI();
                if (pandaBaseRootLJI != null) {
                    maxY = pandaBaseRootLJI.LJJZ().getMaxY();
                } else {
                    maxY = 0;
                }
                mutableLiveData2.setValue(new C19289910Ry(0, maxY, 0.0f));
                View viewLJJJJZ3 = LJJJJZ();
                Intrinsics.checkNotNull(viewLJJJJZ3, "null cannot be cast to non-null type android.view.ViewGroup");
                LJJLIIIIJ(PandaVideoCover.class, activity, (ViewGroup) viewLJJJJZ3);
                if (((Boolean) ProfileWaterMarkSettings.LIZ.getValue()).booleanValue()) {
                    View viewLJJJJZ4 = LJJJJZ();
                    Intrinsics.checkNotNull(viewLJJJJZ4, "null cannot be cast to non-null type android.view.ViewGroup");
                    LJJLIIIIJ(C1351500lAH.class, activity, (ViewGroup) viewLJJJJZ4);
                }
                Bundle bundleLJJIJIIJIL = LJJIJIIJIL();
                if (bundleLJJIJIIJIL != null) {
                    this.f11835m = bundleLJJIJIIJIL.getInt("indicator_scroll_maxx", 0);
                }
                if (z && (pandaMyRoot2 = (PandaMyRoot) this) != null) {
                    pandaMyRoot2.n = AccountProxyService.userService().getCurUser();
                    PandaProfileMyPager pandaProfileMyPager = pandaMyRoot2.A;
                    if (pandaProfileMyPager != null && (c1062803yx = pandaProfileMyPager.i) != null) {
                        c1062803yx.addOnPageChangeListener(pandaMyRoot2);
                    }
                    Bundle bundleLJJIJIIJIL2 = pandaMyRoot2.LJJIJIIJIL();
                    if (bundleLJJIJIIJIL2 != null) {
                        i = bundleLJJIJIIJIL2.getInt("profile_cur_pos", 0);
                    } else {
                        i = 0;
                    }
                    pandaMyRoot2.onPageSelected(i);
                    pandaMyRoot2.LJLLI();
                    UserProfileTaskManager userProfileTaskManager = UserProfileTaskManager.LIZ;
                    User curUser = AccountProxyService.userService().getCurUser();
                    boolean z2 = UserProfileTaskManager.LJFF;
                    UserProfileTaskManager userProfileTaskManager2 = UserProfileTaskManager.LIZ;
                    if ((!z2 && curUser.nicknameUpdateReminder()) || curUser.avatarUpdateReminder() || !UserProfileTaskManager.LJIIJJI()) {
                        Intrinsics.checkNotNull(curUser);
                        if (!StringUtilsKt.isNonNullOrEmpty(curUser.getCustomVerify()) && !StringUtilsKt.isNonNullOrEmpty(curUser.getEnterpriseVerifyReason()) && curUser.getVerificationType() != 2 && !C192374107t.LIZJ(curUser) && userProfileTaskManager2.LIZ()) {
                            pandaMyRoot2.v.getValue().getClass();
                            InterfaceC19331810dN userProfileTaskManager3 = C19512111Fk.LIZIZ.getUserProfileTaskManager();
                            if (userProfileTaskManager3 != null) {
                                userProfileTaskManager3.LIZIZ();
                            }
                            Keva keva = UserProfileTaskManager.LIZIZ;
                            UserProfileTaskManager.LIZJ = keva.getInt(C08RA.LIZ("limit_show_task_times"), 0);
                            UserProfileTaskManager.LIZLLL = keva.getInt(C08RA.LIZ("cur_task_show_times"), 0);
                            UserProfileTaskManager.LJFF = true;
                        }
                    }
                }
                if (!LJJJLIIL()) {
                    if (ProfileDarkBgExp.LIZIZ) {
                        i2 = R.color.__res_0x7f060004;
                    }
                    final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, i2);
                    final int iDp2px = DuxUnitExtensionKt.dp2px(210);
                    final int iDp2px2 = DuxUnitExtensionKt.dp2px(210);
                    Drawable drawable = new Drawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iDp2px, iDp2px2) { // from class: X.0WnY
                        public final Paint LIZ;
                        public final Interpolator LIZIZ;
                        public int LIZJ;
                        public int LIZLLL;
                        public int LJ;
                        public int LJFF;
                        public int LJI;

                        @Override // android.graphics.drawable.Drawable
                        public final int getOpacity() {
                            return -3;
                        }

                        @Override // android.graphics.drawable.Drawable
                        public final void setColorFilter(ColorFilter colorFilter) {
                        }

                        @Override // android.graphics.drawable.Drawable
                        public final void setAlpha(int i3) {
                            if (i3 != this.LJI) {
                                this.LJI = i3;
                                this.LIZ.setColor(ColorUtils.compositeColors((i3 << 24) | (16777215 & this.LJ), this.LJFF));
                                invalidateSelf();
                            }
                        }

                        @Override // android.graphics.drawable.Drawable
                        public final void draw(Canvas canvas) {
                            if (this.LIZJ > canvas.getHeight()) {
                                return;
                            }
                            int i3 = this.LIZJ;
                            while (true) {
                                int i4 = this.LIZLLL;
                                if (i4 == this.LIZJ || i3 >= Math.min(i4, canvas.getHeight())) {
                                    break;
                                }
                                Interpolator interpolator = this.LIZIZ;
                                int i5 = this.LIZJ;
                                this.LIZ.setAlpha((int) (interpolator.getInterpolation((i3 - i5) / (this.LIZLLL - i5)) * 255.0f));
                                i3++;
                                canvas.drawLine(0.0f, i3, canvas.getWidth(), i3, this.LIZ);
                            }
                            int height = canvas.getHeight();
                            int i6 = this.LIZLLL;
                            if (height <= i6) {
                                return;
                            }
                            canvas.drawRect(0.0f, i6, canvas.getWidth(), canvas.getHeight(), this.LIZ);
                        }

                        {
                            Paint paint = new Paint();
                            this.LIZ = paint;
                            this.LIZIZ = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
                            this.LJI = 255;
                            this.LJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            this.LJFF = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            this.LIZJ = Math.min(iDp2px, iDp2px2);
                            this.LIZLLL = Math.max(iDp2px, iDp2px2);
                            paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                            invalidateSelf();
                        }
                    };
                    View view4 = this.d;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                        view4 = null;
                    }
                    view4.setBackground(drawable);
                }
                View view5 = this.d;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                    return null;
                }
                return view5;
            }
            throw new RuntimeException("header view cl_head_root_v3 not found");
        }
        throw new RuntimeException("PandaBaseRoot inflateLayout failed");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (f != 0.0f && LJJIJIIJI() != null && this.f11835m == 0) {
            this.f11835m = ScreenUtils.getScreenWidth(LJJIJIIJI()) / 3;
        }
    }
}
