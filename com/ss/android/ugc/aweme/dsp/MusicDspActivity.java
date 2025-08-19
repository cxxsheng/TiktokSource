package com.ss.android.ugc.aweme.dsp;

import X.AbstractActivityC2192071Ajy;
import X.AbstractC2194381Anh;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1307604xL;
import X.C14R6;
import X.C2189191AfK;
import X.C2189451Afk;
import X.C2190161Agt;
import X.C2191101AiP;
import X.C2191221Aib;
import X.C2191281Aih;
import X.C2191341Ain;
import X.C2191521Aj5;
import X.C2191621AjF;
import X.C2194401Anj;
import X.C2194581Ao1;
import X.C287660B9d;
import X.InterfaceC2189231AfO;
import X.InterfaceC2191421Aiv;
import X.InterfaceC2192081Ajz;
import X.InterfaceC2192231AkE;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS57S0200000_46;
import Y.AObjectS146S0100000_6;
import Y.AObjectS182S0100000_46;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.MusicDspActivity;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.mainpage.MDMainPlayerFragment;
import com.ss.android.ugc.aweme.dsp.tabs.MDTopTabView;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicDspActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz, InterfaceC2191421Aiv {
    public final C2191221Aib g = new C2191221Aib(false);
    public C2190161Agt h;
    public C2189191AfK i;
    public ViewPager j;
    public MDTopTabView k;
    public MinibarView l;

    /* renamed from: m, reason: collision with root package name */
    public C287660B9d f9567m;
    public boolean n;

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean a4() {
        return true;
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        return this.g;
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        MDPageKey mDPageKey = (MDPageKey) getIntent().getParcelableExtra("KEY_PAGE_KEY_INFO");
        if (mDPageKey == null) {
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(hashCode(), "my_music");
            getIntent().putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
            return mDPageKeyLIZ;
        }
        return mDPageKey;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        MobParam mobParam;
        MDPageKey mDPageKey = this.b;
        Intrinsics.checkNotNull(mDPageKey);
        PageContext pageContext = new PageContext(mDPageKey, "my_music");
        DspParam dspParam = this.d;
        PageParam pageParam = null;
        if (dspParam != null) {
            mobParam = dspParam.getMobParam();
        } else {
            mobParam = null;
        }
        pageContext.c = mobParam;
        DspParam dspParam2 = this.d;
        if (dspParam2 != null) {
            pageParam = dspParam2.getPageParam();
        }
        pageContext.d = pageParam;
        return pageContext;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        ArrayList arrayList;
        if (!this.n) {
            this.g.LJ();
        }
        ViewPager viewPager = this.j;
        if (viewPager != null) {
            viewPager.clearOnPageChangeListeners();
        }
        C2191521Aj5.LIZIZ = 0L;
        C2191521Aj5.LIZJ = 0L;
        C2191521Aj5.LIZLLL = false;
        C2189191AfK c2189191AfK = this.i;
        if (c2189191AfK != null) {
            c2189191AfK.LIZIZ = null;
        }
        ImmersionBar.with(this).destroy();
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        if ((list instanceof ArrayList) && (arrayList = (ArrayList) list) != null) {
            arrayList.clear();
        }
        MusicPlaylistSongChangeDispatcher.LIZ = null;
        super.onDestroy();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.MusicDspActivity", "com_ss_android_ugc_aweme_dsp_MusicDspActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.MusicDspActivity", "com_ss_android_ugc_aweme_dsp_MusicDspActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        PageParam pageParam;
        MDPageKey pageKey;
        C2191221Aib c2191221AibLIZLLL;
        C2194401Anj c2194401AnjLIZIZ;
        PageParam pageParam2;
        DspParam dspParam = this.d;
        if (dspParam != null && (pageParam2 = dspParam.getPageParam()) != null && pageParam2.getToMeTabWhenExit()) {
            Keva.getRepo("repo_music_info").storeBoolean(AccountProxyService.userService().getCurSecUserId(), false);
            SmartRouter.buildRoute(this, "snssdk1128://user/homepage").open();
        }
        C2191221Aib c2191221Aib = this.g;
        MusicLoggerUtil.LJJLIIIJL(c2191221Aib.LIZ, c2191221Aib.LIZIZ);
        this.g.LJ();
        this.n = true;
        DspParam dspParam2 = this.d;
        if (dspParam2 != null && (pageParam = dspParam2.getPageParam()) != null && (pageKey = pageParam.getPageKey()) != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(pageKey)) != null && (c2194401AnjLIZIZ = c2191221AibLIZLLL.LIZIZ()) != null) {
            if (c2194401AnjLIZIZ.LJIJJLI()) {
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                String str = c2194401AnjLIZIZ.a;
                serviceCenter.getClass();
                IAudioLoggerEventService iAudioLoggerEventService = (IAudioLoggerEventService) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str);
                if (iAudioLoggerEventService != null) {
                    iAudioLoggerEventService.LJ();
                }
            }
            InterfaceC2192231AkE interfaceC2192231AkELJFF = c2194401AnjLIZIZ.LJFF();
            if (interfaceC2192231AkELJFF != null) {
                interfaceC2192231AkELJFF.LJJJJLI();
            }
            PageContext pageContext = c2194401AnjLIZIZ.b;
            if (pageContext != null) {
                MobParam mobParam = pageContext.j;
                if (mobParam != null) {
                    pageContext.a = mobParam.getPageName();
                    pageContext.c = mobParam;
                }
                pageContext.j = null;
            }
            c2194401AnjLIZIZ.LJJIIJZLJL(null);
            c2194401AnjLIZIZ.LJJIJIIJIL(false);
            c2194401AnjLIZIZ.LJJIJIIJIL(true);
        }
        super.finish();
        C2189191AfK c2189191AfK = this.i;
        if (c2189191AfK != null) {
            c2189191AfK.finish();
        }
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            C2191621AjF.LJ(mDPageKey);
        }
    }

    @Override // X.InterfaceC2191421Aiv
    public final void LJJLIIJ(TabInfo tabInfo) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        C2190161Agt c2190161Agt = this.h;
        if (c2190161Agt != null && (backgroundPlayableGuideLogicCenter = c2190161Agt.h) != null) {
            backgroundPlayableGuideLogicCenter.LJFF(tabInfo);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV;
        AbstractC2194381Anh abstractC2194381AnhAl1;
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if ((fragment instanceof MDMainPlayerFragment) && (mDPlayerBaseViewModelNV = ((MDBasePlayerFragment) fragment).NV()) != null && (abstractC2194381AnhAl1 = mDPlayerBaseViewModelNV.al1()) != null) {
                abstractC2194381AnhAl1.addMusicQueueListener(mDPlayerBaseViewModelNV);
            }
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        MDPageKey pageKey;
        MutableLiveData<DspPlaylist> mutableLiveData;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        MutableLiveData<Unit> mutableLiveData2;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter2;
        MutableLiveData<BackgroundPlayableGuideLogicCenter.GuideStatus> mutableLiveData3;
        MinibarLogicCenter minibarLogicCenter;
        C2191101AiP c2191101AiP;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C2189451Afk c2189451AfkLIZJ;
        PageParam pageParam;
        String name = MusicDspActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23cc);
        C2191341Ain.LIZ = SystemClock.uptimeMillis();
        C2191341Ain.LIZIZ = 0L;
        C2191341Ain.LIZJ = 0L;
        C2191221Aib c2191221Aib = this.g;
        PageContext pageContext = this.c;
        DspParam dspParam = this.d;
        MinibarView minibarView = null;
        if (dspParam != null && (pageParam = dspParam.getPageParam()) != null) {
            pageKey = pageParam.getPageKey();
        } else {
            pageKey = null;
        }
        c2191221Aib.LIZ.LJIL(pageContext);
        c2191221Aib.LIZIZ.LJIL(pageContext);
        c2191221Aib.LIZLLL.LJIL(pageContext);
        c2191221Aib.LIZJ(pageKey);
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null && (c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey)) != null) {
            c2189451AfkLIZJ.LJ = getIntent().getStringExtra("KEY_SEC_USER_ID");
        }
        C2189191AfK c2189191AfK = new C2189191AfK();
        this.i = c2189191AfK;
        c2189191AfK.LIZ(getIntent(), new InterfaceC2189231AfO() { // from class: X.1AfG
            @Override // X.InterfaceC2189231AfO
            public final void LIZ(DspPlaylist playlist, boolean z) {
                PageParam pageParam2;
                Intrinsics.checkNotNullParameter(playlist, "playlist");
                MusicDspActivity musicDspActivity = this.LIZ;
                musicDspActivity.getClass();
                CollectViewModel collectViewModel = (CollectViewModel) ViewModelProviders.of(musicDspActivity).get(CollectViewModel.class);
                collectViewModel.getClass();
                collectViewModel.e = playlist;
                DspParam dspParam2 = this.LIZ.d;
                if (dspParam2 == null || (pageParam2 = dspParam2.getPageParam()) == null || pageParam2.getPageKey() == null) {
                    this.LIZ.g.LIZIZ.LJJIIZI(playlist, z);
                    this.LIZ.g.LIZIZ.LJJI(playlist.LJIIIZ(), true);
                }
            }
        });
        C2190161Agt c2190161Agt = (C2190161Agt) ViewModelProviders.of(this).get(C2190161Agt.class);
        C2191281Aih c2191281Aih = TabInfo.Companion;
        String stringExtra = getIntent().getStringExtra("KEY_TAB_NAME");
        if (stringExtra == null) {
            stringExtra = TabInfo.DSP_GUESS_LIKE.getHybridPageType();
        }
        c2191281Aih.getClass();
        TabInfo tabInfoLIZ = C2191281Aih.LIZ(stringExtra);
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        String stringExtra2 = getIntent().getStringExtra("KEY_SEC_USER_ID");
        if (stringExtra2 == null) {
            stringExtra2 = curSecUserId;
        }
        c2190161Agt.Yk1(this.b, tabInfoLIZ, Intrinsics.areEqual(stringExtra2, curSecUserId), false);
        this.h = c2190161Agt;
        this.j = (ViewPager) findViewById(R.id._39m_res_0x7f0ac3f9);
        MDTopTabView mDTopTabView = (MDTopTabView) findViewById(R.id._00__res_0x7f0aafc3);
        this.k = mDTopTabView;
        if (mDTopTabView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mDTopTabView, R.id.back_btn)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1923));
        }
        MDTopTabView mDTopTabView2 = this.k;
        if (mDTopTabView2 != null) {
            ViewGroup.LayoutParams layoutParams = mDTopTabView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = StatusBarUtils.getStatusBarHeight(this);
        }
        MinibarView minibarView2 = (MinibarView) findViewById(R.id.thz);
        if (minibarView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minibarView2, new ACListenerS57S0200000_46(this, minibarView2, 5));
            minibarView2.setPlayButtonClickListener(new ACListenerS43S0100000_6(this, 457));
            minibarView2.setPlayListClickListener(new ACListenerS43S0100000_6(this, 458));
            minibarView = minibarView2;
        }
        this.l = minibarView;
        ViewPager viewPager = this.j;
        if (viewPager != null) {
            viewPager.setOverScrollMode(2);
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1AiZ
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    C2190161Agt c2190161Agt2;
                    C2191101AiP c2191101AiP2;
                    if (i != 2 && (c2190161Agt2 = this.a.h) != null && (c2191101AiP2 = c2190161Agt2.e) != null) {
                        c2191101AiP2.l = i;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C2191101AiP c2191101AiP2;
                    C2190161Agt c2190161Agt2 = this.a.h;
                    if (c2190161Agt2 != null) {
                        Iterator<C2191121AiR> it = c2190161Agt2.c.iterator();
                        while (it.hasNext()) {
                            it.next().LIZJ(i);
                        }
                    }
                    C2190161Agt c2190161Agt3 = this.a.h;
                    if (c2190161Agt3 != null && (c2191101AiP2 = c2190161Agt3.e) != null && i == c2191101AiP2.LIZ()) {
                        MDTopTabView mDTopTabView3 = this.a.k;
                        if (mDTopTabView3 != null) {
                            mDTopTabView3.setBottomLineVisibility(8);
                        }
                        MDTopTabView mDTopTabView4 = this.a.k;
                        if (mDTopTabView4 != null) {
                            mDTopTabView4.LIZ(true);
                        }
                        ImmersionBar immersionBarWith = ImmersionBar.with(this.a);
                        immersionBarWith.statusBarColor(R.color.transparent);
                        immersionBarWith.autoStatusBarDarkModeEnable(true);
                        immersionBarWith.init();
                        return;
                    }
                    MDTopTabView mDTopTabView5 = this.a.k;
                    if (mDTopTabView5 != null) {
                        mDTopTabView5.setBottomLineVisibility(0);
                    }
                    MDTopTabView mDTopTabView6 = this.a.k;
                    if (mDTopTabView6 != null) {
                        mDTopTabView6.LIZ(TiktokSkinHelper.isNightMode());
                    }
                    ImmersionBar immersionBarWith2 = ImmersionBar.with(this.a);
                    immersionBarWith2.statusBarColor(R.color.BGPrimary);
                    immersionBarWith2.autoStatusBarDarkModeEnable(true);
                    immersionBarWith2.init();
                }
            });
            viewPager.setOffscreenPageLimit(2);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            C287660B9d c287660B9d = new C287660B9d(supportFragmentManager);
            this.f9567m = c287660B9d;
            viewPager.setAdapter(c287660B9d);
        }
        C2190161Agt c2190161Agt2 = this.h;
        if (c2190161Agt2 != null && (c2191101AiP = c2190161Agt2.e) != null) {
            c2191101AiP.e.observe(this, new AObjectS182S0100000_46(this, 66));
            c2191101AiP.f.observe(this, new AObjectS146S0100000_6(this, 119));
            c2191101AiP.g.observe(this, new AObjectS182S0100000_46(this, 69));
            c2191101AiP.i.observe(this, new AObjectS182S0100000_46(this, 71));
            c2191101AiP.j.observe(this, new AObjectS182S0100000_46(this, 73));
            c2191101AiP.h.observe(this, new AObjectS182S0100000_46(this, 75));
        }
        C2190161Agt c2190161Agt3 = this.h;
        if (c2190161Agt3 != null && (minibarLogicCenter = c2190161Agt3.g) != null) {
            minibarLogicCenter.e.observe(this, new AObjectS182S0100000_46(this, 76));
            minibarLogicCenter.g.observe(this, new AObjectS182S0100000_46(this, 77));
            minibarLogicCenter.f.observe(this, new AObjectS182S0100000_46(this, 78));
            minibarLogicCenter.h.observe(this, new AObjectS182S0100000_46(this, 109));
        }
        C2190161Agt c2190161Agt4 = this.h;
        if (c2190161Agt4 != null && (backgroundPlayableGuideLogicCenter2 = c2190161Agt4.h) != null && (mutableLiveData3 = backgroundPlayableGuideLogicCenter2.d) != null) {
            mutableLiveData3.observe(this, new AObjectS182S0100000_46(this, 110));
        }
        C2190161Agt c2190161Agt5 = this.h;
        if (c2190161Agt5 != null && (backgroundPlayableGuideLogicCenter = c2190161Agt5.h) != null && (mutableLiveData2 = backgroundPlayableGuideLogicCenter.e) != null) {
            mutableLiveData2.observe(this, new C1307604xL(new ALambdaS930S0100000_46(this, 189)));
        }
        C2190161Agt c2190161Agt6 = this.h;
        if (c2190161Agt6 != null && (mutableLiveData = c2190161Agt6.i) != null) {
            mutableLiveData.observe(this, new AObjectS182S0100000_46(this, 111));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicDspActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
