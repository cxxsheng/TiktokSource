package com.ss.android.ugc.aweme.teen.albumfeed.ui.activity;

import X.AbstractC1304120jvr;
import X.C09EX;
import X.C0WDN;
import X.C1218400hhb;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1295300jhd;
import X.C1303860jvR;
import X.C1305840jyd;
import X.C1306990k0U;
import X.C1308400k2l;
import X.InterfaceC1304000jvf;
import X.InterfaceC1306000jyt;
import X.InterfaceC1308480k2t;
import Y.AObjectS165S0100000_28;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.activity.TeenAlbumFeedActivity;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.panel.TeenAlbumFeedPanel;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.LandscapeEpisodeChoosePanelHelper;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity;
import com.ss.android.ugc.aweme.teen.base.ui.NoScrollDmtRtlViewPager;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.account.TeenProfileServiceImpl;
import com.ss.android.ugc.aweme.teen.profile.api.mob.TeenAuthorMobHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumFeedActivity extends TeenBaseComponentActivity {
    public NoScrollDmtRtlViewPager b;
    public C1306990k0U c;
    public String f;
    public boolean g;
    public final ArrayList<TeenAmeBaseFragment> d = new ArrayList<>();
    public HashMap<String, String> e = new HashMap<>();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 659));

    @Override // X.ActivityC1298470jmk
    public final void X3() {
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0WDN.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity
    public final SparseArray<InterfaceC1304000jvf> Y3() {
        SparseArray<InterfaceC1304000jvf> sparseArray = new SparseArray<>();
        ModelExtKt.LIZ(sparseArray, new C1218400hhb());
        return sparseArray;
    }

    public final TeenAlbumActivityVM a4() {
        return (TeenAlbumActivityVM) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Integer value = a4().j.getValue();
        if (value != null && value.intValue() == 1) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.hideBar(BarHide.FLAG_SHOW_BAR);
            immersionBarWith.init();
        } else {
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
            immersionBarWith2.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith2.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.alb12.ui.act.TeenAlbumFeedActivity", "com_ss_android_ugc_aweme_teen_albumfeed_ui_activity_TeenAlbumFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.alb12.ui.act.TeenAlbumFeedActivity", "com_ss_android_ugc_aweme_teen_albumfeed_ui_activity_TeenAlbumFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        TeenAlbumFeedFragment teenAlbumFeedFragment;
        TeenAlbumFeedPanel teenAlbumFeedPanel;
        Long lValueOf;
        Aweme aweme;
        InterfaceC1308480k2t interfaceC1308480k2t;
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager = this.b;
        if (noScrollDmtRtlViewPager != null && noScrollDmtRtlViewPager.getCurrentItem() == 1) {
            NoScrollDmtRtlViewPager noScrollDmtRtlViewPager2 = this.b;
            if (noScrollDmtRtlViewPager2 != null) {
                noScrollDmtRtlViewPager2.LJJJ(0, true);
                return;
            }
            return;
        }
        if (this.d.isEmpty()) {
            super.onBackPressed();
            return;
        }
        TeenAmeBaseFragment teenAmeBaseFragment = this.d.get(0);
        Long lValueOf2 = null;
        if (teenAmeBaseFragment instanceof TeenAlbumFeedFragment) {
            teenAlbumFeedFragment = (TeenAlbumFeedFragment) teenAmeBaseFragment;
            if (teenAlbumFeedFragment != null && teenAlbumFeedFragment.W) {
                LandscapeEpisodeChoosePanelHelper landscapeEpisodeChoosePanelHelper = teenAlbumFeedFragment.R;
                if (landscapeEpisodeChoosePanelHelper == null) {
                    return;
                }
                landscapeEpisodeChoosePanelHelper.LIZ();
                return;
            }
        } else {
            teenAlbumFeedFragment = null;
        }
        if (a4().c == null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 6) {
            if (teenAlbumFeedFragment != null) {
                teenAlbumFeedPanel = teenAlbumFeedFragment.Q;
            } else {
                teenAlbumFeedPanel = null;
            }
            if ((teenAlbumFeedPanel instanceof TeenAlbumFeedPanel) && teenAlbumFeedPanel != null) {
                AbstractC1304120jvr abstractC1304120jvrLLIIJI = teenAlbumFeedPanel.LLIIJI();
                if (abstractC1304120jvrLLIIJI != null) {
                    lValueOf = Long.valueOf(abstractC1304120jvrLLIIJI.LIZIZ());
                } else {
                    lValueOf = null;
                }
                InterfaceC1306000jyt interfaceC1306000jytLLIIIL = teenAlbumFeedPanel.LLIIIL();
                if (interfaceC1306000jytLLIIIL != null) {
                    aweme = interfaceC1306000jytLLIIIL.getAweme();
                } else {
                    aweme = null;
                }
                MobParams mobParams = teenAlbumFeedPanel.a;
                C1305840jyd c1305840jydLLIILZL = teenAlbumFeedPanel.LLIILZL();
                if (c1305840jydLLIILZL != null && (interfaceC1308480k2t = c1305840jydLLIILZL.a) != null) {
                    lValueOf2 = Long.valueOf(interfaceC1308480k2t.getCurPosition());
                }
                C09EX.LIZ("teen_landscape_quit", aweme, mobParams, ProfileManager.VERSION, "click", lValueOf, lValueOf2);
            }
            a4().l.setValue(Boolean.TRUE);
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 6) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
            super.onBackPressed();
            overridePendingTransition(0, 0);
            return;
        }
        super.onBackPressed();
    }

    public final void c4() throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        HashMap<String, String> map;
        int intExtra;
        int iHashCode;
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager = (NoScrollDmtRtlViewPager) findViewById(R.id.z61);
        this.b = noScrollDmtRtlViewPager;
        if (noScrollDmtRtlViewPager != null) {
            noScrollDmtRtlViewPager.setOffscreenPageLimit(2);
        }
        this.d.clear();
        ArrayList<TeenAmeBaseFragment> arrayList = this.d;
        Serializable serializableExtra = getIntent().getSerializableExtra("mob_map");
        Serializable serializable = null;
        if (!(serializableExtra instanceof HashMap) || (map = (HashMap) serializableExtra) == null) {
            map = new HashMap<>();
        }
        this.e = map;
        this.f = a4().a;
        TeenAlbumInfo value = a4().b.getValue();
        if (value != null) {
            HashMap<String, String> map2 = this.e;
            String albumId = value.getAlbumId();
            String str = "";
            if (albumId == null) {
                albumId = "";
            }
            map2.put("album_id", albumId);
            HashMap<String, String> map3 = this.e;
            String title = value.getTitle();
            if (title != null) {
                str = title;
            }
            map3.put("album_title", str);
        }
        String str2 = this.f;
        if ((str2 == null || ((iHashCode = str2.hashCode()) == -285180908 ? !str2.equals("sys_push_message") : !(iHashCode == 3277 ? str2.equals("h5") : !(iHashCode != 954925063 || !str2.equals("message"))))) && a4().c == null) {
            intExtra = getIntent().getIntExtra("show_panel", 0);
        } else {
            intExtra = 0;
        }
        String stringExtra = getIntent().getStringExtra("enter_quality_session_id");
        boolean booleanExtra = getIntent().getBooleanExtra("isFromBallSquare", false);
        Serializable serializableExtra2 = getIntent().getSerializableExtra("pass_through_mob_map");
        if (serializableExtra2 instanceof HashMap) {
            serializable = serializableExtra2;
        }
        TeenAlbumFeedFragment teenAlbumFeedFragment = new TeenAlbumFeedFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("enter_from", this.f);
        bundle.putInt("show_panel", intExtra);
        bundle.putString("enter_quality_session_id", stringExtra);
        bundle.putBoolean("isFromBallSquare", booleanExtra);
        bundle.putSerializable("pass_through_mob_map", serializable);
        bundle.putSerializable("mob_map", this.e);
        teenAlbumFeedFragment.setArguments(bundle);
        arrayList.add(teenAlbumFeedFragment);
        this.d.add(TeenProfileServiceImpl.LJIIJ().LJIIIIZZ().newInstance());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C1306990k0U c1306990k0U = new C1306990k0U(supportFragmentManager, this.d);
        this.c = c1306990k0U;
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager2 = this.b;
        if (noScrollDmtRtlViewPager2 != null) {
            noScrollDmtRtlViewPager2.setAdapter(c1306990k0U);
        }
        C1306990k0U c1306990k0U2 = this.c;
        if (c1306990k0U2 != null) {
            c1306990k0U2.notifyDataSetChanged();
        }
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager3 = this.b;
        if (noScrollDmtRtlViewPager3 != null) {
            noScrollDmtRtlViewPager3.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0jvb
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    ScrollSwitchViewModel.Companion.get(this.a).setPageScrollStateChanged(i);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    Aweme aweme;
                    if (i == 1 && C1304050jvk.LIZ()) {
                        Object awemeInfo = ScrollSwitchViewModel.Companion.get(this.a).getAwemeInfo();
                        if (awemeInfo instanceof Aweme) {
                            aweme = (Aweme) awemeInfo;
                        } else {
                            aweme = null;
                        }
                        TeenAuthorMobHelper teenAuthorMobHelper = TeenAuthorMobHelper.LIZ;
                        TeenAlbumFeedActivity teenAlbumFeedActivity = this.a;
                        String str3 = teenAlbumFeedActivity.f;
                        HashMap<String, String> map4 = teenAlbumFeedActivity.e;
                        teenAuthorMobHelper.getClass();
                        TeenAuthorMobHelper.LIZ(map4, aweme, str3, "slide_left");
                    }
                }
            });
        }
        ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(this);
        scrollSwitchViewModel.setMainPages(CollectionsKt__CollectionsKt.mutableListOf(new C1303860jvR(TeenAlbumFeedFragment.class, "teen_page_feed", 0, 1.0f), new C1303860jvR(TeenAlbumFeedFragment.class, "teen_page_profile", 2, 1.0f)));
        scrollSwitchViewModel.setDataStreamBridgeForCurrentPagerItem(new DataStreamBridge() { // from class: X.0jvj
            @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
            public final int getValue() {
                NoScrollDmtRtlViewPager noScrollDmtRtlViewPager4 = this.LIZ.b;
                if (noScrollDmtRtlViewPager4 != null) {
                    return noScrollDmtRtlViewPager4.getCurrentItem();
                }
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
            public final void setValue(int i) throws Resources.NotFoundException {
                NoScrollDmtRtlViewPager noScrollDmtRtlViewPager4 = this.LIZ.b;
                if (noScrollDmtRtlViewPager4 != null) {
                    noScrollDmtRtlViewPager4.setCurrentItem(i);
                }
            }

            @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
            public final void setValue(int i, boolean z) throws Resources.NotFoundException {
                NoScrollDmtRtlViewPager noScrollDmtRtlViewPager4 = this.LIZ.b;
                if (noScrollDmtRtlViewPager4 != null) {
                    noScrollDmtRtlViewPager4.LJJJ(i, z);
                }
            }
        });
        scrollSwitchViewModel.Zk1(this, new AObjectS165S0100000_28(this, 105));
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "teen_album", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp, "getRepoFromSp(...)");
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getBoolean("album_control_new_guide", true)) {
            C0WDN.LIZ = new ALambdaS912S0100000_28(this, 388);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.act.TeenAlbumFeedActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_activity_TeenAlbumFeedActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Z3(newConfig);
    }

    public final void d4(boolean z) {
        if (z) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith.init();
            a4().j.setValue(2);
            NoScrollDmtRtlViewPager noScrollDmtRtlViewPager = this.b;
            if (noScrollDmtRtlViewPager != null) {
                noScrollDmtRtlViewPager.setCurrentItem(0);
            }
            NoScrollDmtRtlViewPager noScrollDmtRtlViewPager2 = this.b;
            if (noScrollDmtRtlViewPager2 != null) {
                noScrollDmtRtlViewPager2.setCanScroll(false);
                return;
            }
            return;
        }
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
        immersionBarWith2.hideBar(BarHide.FLAG_SHOW_BAR);
        immersionBarWith2.init();
        a4().j.setValue(1);
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager3 = this.b;
        if (noScrollDmtRtlViewPager3 == null) {
            return;
        }
        noScrollDmtRtlViewPager3.setCanScroll(this.g);
    }

    public final void Z3(Configuration configuration) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Integer value;
        Integer value2;
        C1308400k2l.LIZ(this);
        if (C1295300jhd.LIZ()) {
            if (a4().c != null) {
                int i = configuration.orientation;
                Integer value3 = a4().j.getValue();
                if (value3 == null || i != value3.intValue()) {
                    if (configuration.orientation == 2) {
                        if (this.c == null) {
                            c4();
                        }
                        d4(true);
                    } else {
                        d4(false);
                    }
                }
            } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 13 && (value2 = a4().j.getValue()) != null && value2.intValue() == 2) {
                d4(false);
            } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 6 && (value = a4().j.getValue()) != null && value.intValue() == 1) {
                d4(true);
            }
            ScrollSwitchViewModel.Companion.get(this).setScreenOrientation(configuration.orientation);
            return;
        }
        if (configuration.orientation == a4().k) {
            return;
        }
        TeenAlbumActivityVM teenAlbumActivityVMA4 = a4();
        int i2 = configuration.orientation;
        teenAlbumActivityVMA4.k = i2;
        if (i2 == 1) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.hideBar(BarHide.FLAG_SHOW_BAR);
            immersionBarWith.init();
            a4().j.setValue(1);
            NoScrollDmtRtlViewPager noScrollDmtRtlViewPager = this.b;
            if (noScrollDmtRtlViewPager == null) {
                return;
            }
            noScrollDmtRtlViewPager.setCanScroll(this.g);
            return;
        }
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
        immersionBarWith2.hideBar(BarHide.FLAG_HIDE_BAR);
        immersionBarWith2.init();
        a4().j.setValue(2);
        if (this.c == null) {
            c4();
        }
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager2 = this.b;
        if (noScrollDmtRtlViewPager2 != null) {
            noScrollDmtRtlViewPager2.setCurrentItem(0);
        }
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager3 = this.b;
        if (noScrollDmtRtlViewPager3 == null) {
            return;
        }
        noScrollDmtRtlViewPager3.setCanScroll(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0201  */
    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r31) throws android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.albumfeed.ui.activity.TeenAlbumFeedActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenAlbumFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
