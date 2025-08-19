package com.ss.android.ugc.aweme.dsp;

import X.AbstractActivityC2192071Ajy;
import X.AbstractC2192671Akw;
import X.AbstractC2194381Anh;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1307704xM;
import X.C14R6;
import X.C19908312oA;
import X.C2188291Ads;
import X.C2189241AfP;
import X.C2189261AfR;
import X.C2189291AfU;
import X.C2189451Afk;
import X.C2190161Agt;
import X.C2191101AiP;
import X.C2191111AiQ;
import X.C2191221Aib;
import X.C2191281Aih;
import X.C2191341Ain;
import X.C2191521Aj5;
import X.C2191621AjF;
import X.C2192731Al2;
import X.C2192911AlK;
import X.C2194401Anj;
import X.C2194581Ao1;
import X.C2201991Azy;
import X.C287670B9e;
import X.InterfaceC2191431Aiw;
import X.InterfaceC2192081Ajz;
import X.InterfaceC2192231AkE;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS57S0200000_46;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS165S0100000_28;
import Y.AObjectS182S0100000_46;
import android.content.Intent;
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
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.tabs.MDTopTabView;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MiniLunaInteractParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.PlayerParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.base.ScrollControlViewPager;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.miniluna.util.VipQuitUtil;
import com.ss.android.ugc.aweme.miniluna.vip.view.VipBarView;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicLunaActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz, InterfaceC2191431Aiw {
    public final C2191221Aib g = new C2191221Aib(true);
    public C2190161Agt h;
    public ScrollControlViewPager i;
    public MDTopTabView j;
    public MinibarView k;
    public VipBarView l;

    /* renamed from: m, reason: collision with root package name */
    public C287670B9e f9568m;
    public boolean n;
    public Long o;

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean Y3() {
        return true;
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean a4() {
        return true;
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        return this.g;
    }

    @Override // X.AbstractActivityC2192071Ajy, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (j4()) {
            return;
        }
        super.onBackPressed();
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

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.MusicLunaActivity", "com_ss_android_ugc_aweme_dsp_MusicLunaActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.MusicLunaActivity", "com_ss_android_ugc_aweme_dsp_MusicLunaActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        MobParam mobParam;
        PageParam pageParam;
        DiversionEntranceParam diversionEntranceParam;
        MiniLunaInteractParams interactParams;
        MDPageKey mDPageKey = this.b;
        Intrinsics.checkNotNull(mDPageKey);
        PageContext pageContext = new PageContext(mDPageKey, "my_music");
        DspParam dspParam = this.d;
        AggregatedParams aggregatedParams = null;
        if (dspParam != null) {
            mobParam = dspParam.getMobParam();
        } else {
            mobParam = null;
        }
        pageContext.c = mobParam;
        DspParam dspParam2 = this.d;
        if (dspParam2 != null) {
            pageParam = dspParam2.getPageParam();
        } else {
            pageParam = null;
        }
        pageContext.d = pageParam;
        DspParam dspParam3 = this.d;
        if (dspParam3 != null) {
            diversionEntranceParam = dspParam3.getDiversionEntranceParam();
        } else {
            diversionEntranceParam = null;
        }
        pageContext.e = diversionEntranceParam;
        DspParam dspParam4 = this.d;
        if (dspParam4 != null) {
            interactParams = dspParam4.getInteractParams();
        } else {
            interactParams = null;
        }
        pageContext.h = interactParams;
        DspParam dspParam5 = this.d;
        if (dspParam5 != null) {
            aggregatedParams = dspParam5.getAggregatedParams();
        }
        pageContext.i = aggregatedParams;
        return pageContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (r2 == r1.getType()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j4() {
        /*
            r6 = this;
            boolean r0 = r6.Z3()
            r5 = 1
            if (r0 == 0) goto L8
            return r5
        L8:
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r6.c
            r4 = 0
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.external.MiniLunaInteractParams r0 = r0.h
            if (r0 == 0) goto L61
            java.lang.Integer r0 = r0.getExitPopupType()
            if (r0 == 0) goto L61
            int r2 = r0.intValue()
            X.0Vfc r0 = com.ss.android.ugc.aweme.external.ExitPopupType.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.external.ExitPopupType r1 = com.ss.android.ugc.aweme.external.ExitPopupType.POPUP_TYPE_LUNA_FAVOURITE
            int r0 = r1.getType()
            if (r2 == r0) goto L30
            com.ss.android.ugc.aweme.external.ExitPopupType r1 = com.ss.android.ugc.aweme.external.ExitPopupType.POPUP_TYPE_LISTEN_LATER
            int r0 = r1.getType()
            if (r2 != r0) goto L61
        L30:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.String r3 = "key_has_show_exit_popup"
            java.lang.Object r0 = com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils.LIZLLL(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L43
            return r4
        L43:
            boolean r0 = r6.isFinishing()
            if (r0 == 0) goto L4a
            return r4
        L4a:
            com.ss.android.ugc.aweme.dsp.guide.MiniLunaExitGuideDialog r2 = new com.ss.android.ugc.aweme.dsp.guide.MiniLunaExitGuideDialog
            r2.<init>(r6, r1)
            Y.ADListenerS725S0100000_46 r1 = new Y.ADListenerS725S0100000_46
            r0 = 3
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils.LJI(r0, r3)
            return r5
        L61:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.MusicLunaActivity.j4():boolean");
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        ArrayList arrayList;
        C2189261AfR.LIZIZ.LIZ = null;
        if (!this.n) {
            this.g.LJ();
        }
        ScrollControlViewPager scrollControlViewPager = this.i;
        if (scrollControlViewPager != null) {
            scrollControlViewPager.clearOnPageChangeListeners();
        }
        C2191521Aj5.LIZIZ = 0L;
        C2191521Aj5.LIZJ = 0L;
        C2191521Aj5.LIZLLL = false;
        ImmersionBar.with(this).destroy();
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        if ((list instanceof ArrayList) && (arrayList = (ArrayList) list) != null) {
            arrayList.clear();
        }
        MusicPlaylistSongChangeDispatcher.LIZ = null;
        MiniLunaDiversionPopupCenter.LIZ.getClass();
        DuxPopupNotice duxPopupNotice = MiniLunaDiversionPopupCenter.LIZJ;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        MiniLunaDiversionPopupCenter.LIZJ = null;
        super.onDestroy();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        PageParam pageParam;
        MDPageKey pageKey;
        C2191221Aib c2191221AibLIZLLL;
        C2194401Anj c2194401AnjLIZIZ;
        Object second;
        String hybridPageType;
        MiniLunaSceneName miniLunaSceneName;
        C2191101AiP c2191101AiP;
        TabInfo tabInfoLJ;
        PageParam pageParam2;
        DspParam dspParam = this.d;
        if (dspParam != null && (pageParam2 = dspParam.getPageParam()) != null && pageParam2.getToMeTabWhenExit()) {
            Keva.getRepo("repo_music_info").storeBoolean(AccountProxyService.userService().getCurSecUserId(), false);
            SmartRouter.buildRoute(this, "snssdk1128://user/homepage").open();
        }
        Pair pair = new Pair(this.o, C2189261AfR.LIZIZ.LIZ());
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            C19908312oA c19908312oA = (C19908312oA) second;
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) first).longValue();
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.c, DspType.MINI);
            C2190161Agt c2190161Agt = this.h;
            if (c2190161Agt != null && (c2191101AiP = c2190161Agt.e) != null && (tabInfoLJ = c2191101AiP.LJ()) != null) {
                hybridPageType = tabInfoLJ.getHybridPageType();
            } else {
                hybridPageType = null;
            }
            if (Intrinsics.areEqual(hybridPageType, TabInfo.DSP_GUESS_LIKE.getHybridPageType())) {
                MiniLunaSceneName.Companion.getClass();
                miniLunaSceneName = MiniLunaSceneName.TRACK_RECOMMEND;
            } else {
                MiniLunaSceneName.Companion.getClass();
                miniLunaSceneName = MiniLunaSceneName.LIBRARY;
            }
            miniLunaCommonParamsLIZ.LIZIZ = miniLunaSceneName;
            MiniLunaLoggerUtil.LJIIZILJ(jCurrentTimeMillis, c19908312oA, miniLunaCommonParamsLIZ);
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
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            C2191621AjF.LJ(mDPageKey);
        }
        VipBarView vipBarView = this.l;
        if (vipBarView != null) {
            vipBarView.setOnShowListener(null);
            VipQuitUtil value = VipQuitUtil.d.getValue();
            value.getClass();
            value.a.remove(vipBarView);
        }
    }

    @Override // X.InterfaceC2191431Aiw
    public final void LJJLIIJ(TabInfo tabInfo) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        C2190161Agt c2190161Agt = this.h;
        if (c2190161Agt != null && (backgroundPlayableGuideLogicCenter = c2190161Agt.h) != null) {
            backgroundPlayableGuideLogicCenter.LJFF(tabInfo);
        }
    }

    public final TabInfo c4(List<C2191111AiQ> list) {
        int currentItem;
        ScrollControlViewPager scrollControlViewPager = this.i;
        if (scrollControlViewPager != null && (currentItem = scrollControlViewPager.getCurrentItem()) > 0 && currentItem < list.size()) {
            return list.get(currentItem).LIZ;
        }
        return TabInfo.DSP_GUESS_LIKE;
    }

    public final String d4(DspPlaylist dspPlaylist) {
        SongListPlaylist songListPlaylist;
        String str;
        if (Intrinsics.areEqual(dspPlaylist.LJIIJJI().LIZ, C2189241AfP.LJI.LIZ)) {
            if ((dspPlaylist instanceof SongListPlaylist) && (songListPlaylist = (SongListPlaylist) dspPlaylist) != null && (str = songListPlaylist.LJIILL) != null && str.length() > 0) {
                return str;
            }
        } else {
            String strLIZ = C2188291Ads.LIZ(this, dspPlaylist.LJIIJJI(), "");
            if (strLIZ != null) {
                return strLIZ;
            }
        }
        return "";
    }

    public final void h4(boolean z) {
        if (z) {
            ScrollControlViewPager scrollControlViewPager = this.i;
            if (scrollControlViewPager != null) {
                scrollControlViewPager.setEnableScroll(false);
            }
            MDTopTabView mDTopTabView = this.j;
            if (mDTopTabView != null) {
                mDTopTabView.setVisibility(4);
                return;
            }
            return;
        }
        ScrollControlViewPager scrollControlViewPager2 = this.i;
        if (scrollControlViewPager2 != null) {
            scrollControlViewPager2.setEnableScroll(true);
        }
        MDTopTabView mDTopTabView2 = this.j;
        if (mDTopTabView2 == null) {
            return;
        }
        mDTopTabView2.setVisibility(0);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        AbstractC2192671Akw abstractC2192671AkwNV;
        AbstractC2194381Anh abstractC2194381AnhAl1;
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if ((fragment instanceof MDLunaMainPlayerFragment) && (abstractC2192671AkwNV = ((MDLunaBasePlayerFragment) fragment).NV()) != null && (abstractC2194381AnhAl1 = abstractC2192671AkwNV.al1()) != null) {
                abstractC2194381AnhAl1.addMusicQueueListener(abstractC2192671AkwNV);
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
        PageParam pageParam;
        PlayerParam playerParam;
        final String subPlayerProxyNamespace;
        PlayerParam playerParam2;
        final String mainPlayerProxyNamespace;
        String name = MusicLunaActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23cc);
        C2191341Ain.LIZ = SystemClock.uptimeMillis();
        C2191341Ain.LIZIZ = 0L;
        C2191341Ain.LIZJ = 0L;
        this.o = Long.valueOf(System.currentTimeMillis());
        DspParam dspParam = this.d;
        if (dspParam != null && (playerParam2 = dspParam.getPlayerParam()) != null && (mainPlayerProxyNamespace = playerParam2.getMainPlayerProxyNamespace()) != null) {
            C2191221Aib c2191221Aib = this.g;
            c2191221Aib.getClass();
            c2191221Aib.LIZ = new C2192911AlK(mainPlayerProxyNamespace) { // from class: X.1Aii
                @Override // X.AbstractC2194381Anh
                public final void LJIJI() {
                }

                @Override // X.AbstractC2194381Anh
                public final void LJJ() {
                }

                @Override // X.AbstractC2194381Anh
                public final void LJIL(PageContext pageContext) {
                    this.b = pageContext;
                    LJJIJIIJIL(true);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(mainPlayerProxyNamespace);
                    Intrinsics.checkNotNullParameter(mainPlayerProxyNamespace, "namespace");
                }
            };
        }
        DspParam dspParam2 = this.d;
        if (dspParam2 != null && (playerParam = dspParam2.getPlayerParam()) != null && (subPlayerProxyNamespace = playerParam.getSubPlayerProxyNamespace()) != null) {
            C2191221Aib c2191221Aib2 = this.g;
            c2191221Aib2.getClass();
            c2191221Aib2.LIZIZ = new C2192731Al2(subPlayerProxyNamespace) { // from class: X.1Aij
                @Override // X.C2192731Al2, X.AbstractC2194381Anh
                public final void LJIJI() {
                }

                @Override // X.AbstractC2194381Anh
                public final void LJJ() {
                }

                @Override // X.AbstractC2194381Anh
                public final void LJIL(PageContext pageContext) {
                    this.b = pageContext;
                    LJJIJIIJIL(true);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(subPlayerProxyNamespace);
                    Intrinsics.checkNotNullParameter(subPlayerProxyNamespace, "namespace");
                }
            };
        }
        C2191221Aib c2191221Aib3 = this.g;
        PageContext pageContext = this.c;
        DspParam dspParam3 = this.d;
        VipBarView vipBarView = null;
        if (dspParam3 != null && (pageParam = dspParam3.getPageParam()) != null) {
            pageKey = pageParam.getPageKey();
        } else {
            pageKey = null;
        }
        c2191221Aib3.LIZ.LJIL(pageContext);
        c2191221Aib3.LIZIZ.LJIL(pageContext);
        c2191221Aib3.LIZLLL.LJIL(pageContext);
        c2191221Aib3.LIZJ(pageKey);
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            C2189451Afk c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey);
            c2189451AfkLIZJ.LIZLLL = getIntent().getStringExtra("KEY_USER_ID");
            c2189451AfkLIZJ.LJ = getIntent().getStringExtra("KEY_SEC_USER_ID");
        }
        C2201991Azy.LIZJ().LJIIIZ("music_mini_luna_first_enter", false);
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
        c2190161Agt.Yk1(this.b, tabInfoLIZ, Intrinsics.areEqual(stringExtra2, curSecUserId), true);
        this.h = c2190161Agt;
        this.i = (ScrollControlViewPager) findViewById(R.id._39m_res_0x7f0ac3f9);
        MDTopTabView mDTopTabView = (MDTopTabView) findViewById(R.id._00__res_0x7f0aafc3);
        this.j = mDTopTabView;
        if (mDTopTabView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mDTopTabView, R.id.back_btn)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1906));
        }
        MDTopTabView mDTopTabView2 = this.j;
        if (mDTopTabView2 != null) {
            ViewGroup.LayoutParams layoutParams = mDTopTabView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = StatusBarUtils.getStatusBarHeight(this);
        }
        MinibarView minibarView = (MinibarView) findViewById(R.id.thz);
        if (minibarView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minibarView, new ACListenerS57S0200000_46(this, minibarView, 2));
            minibarView.setPlayButtonClickListener(new ACListenerS43S0100000_6(this, 444));
            minibarView.setGuideUseClickListener(new ACListenerS82S0100000_46(this, 23));
            minibarView.setPlayListClickListener(new ACListenerS43S0100000_6(this, 456));
            minibarView.showPlayList(false);
        } else {
            minibarView = null;
        }
        this.k = minibarView;
        ScrollControlViewPager scrollControlViewPager = this.i;
        if (scrollControlViewPager != null) {
            scrollControlViewPager.setOverScrollMode(2);
            scrollControlViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1AiY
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
                        MDTopTabView mDTopTabView3 = this.a.j;
                        if (mDTopTabView3 != null) {
                            mDTopTabView3.setBottomLineVisibility(8);
                        }
                        MDTopTabView mDTopTabView4 = this.a.j;
                        if (mDTopTabView4 != null) {
                            mDTopTabView4.LIZ(true);
                        }
                        ImmersionBar immersionBarWith = ImmersionBar.with(this.a);
                        immersionBarWith.statusBarColor(R.color.transparent);
                        immersionBarWith.autoStatusBarDarkModeEnable(true);
                        immersionBarWith.init();
                        VipBarView vipBarView2 = this.a.l;
                        if (vipBarView2 != null) {
                            vipBarView2.LIZIZ(true);
                            return;
                        }
                        return;
                    }
                    MDTopTabView mDTopTabView5 = this.a.j;
                    if (mDTopTabView5 != null) {
                        mDTopTabView5.setBottomLineVisibility(0);
                    }
                    MDTopTabView mDTopTabView6 = this.a.j;
                    if (mDTopTabView6 != null) {
                        mDTopTabView6.LIZ(TiktokSkinHelper.isNightMode());
                    }
                    ImmersionBar immersionBarWith2 = ImmersionBar.with(this.a);
                    immersionBarWith2.statusBarColor(R.color.BGPrimary);
                    immersionBarWith2.autoStatusBarDarkModeEnable(true);
                    immersionBarWith2.init();
                    VipBarView vipBarView3 = this.a.l;
                    if (vipBarView3 == null) {
                        return;
                    }
                    vipBarView3.LIZIZ(false);
                }
            });
            scrollControlViewPager.setOffscreenPageLimit(2);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            C287670B9e c287670B9e = new C287670B9e(supportFragmentManager);
            this.f9568m = c287670B9e;
            scrollControlViewPager.setAdapter(c287670B9e);
        }
        VipBarView vipBarView2 = (VipBarView) findViewById(R.id._02b_res_0x7f0aafef);
        if (vipBarView2 != null) {
            VipQuitUtil value = VipQuitUtil.d.getValue();
            value.getClass();
            value.a.add(vipBarView2);
            vipBarView2.LIZ(value.c);
            vipBarView = vipBarView2;
        }
        this.l = vipBarView;
        C2190161Agt c2190161Agt2 = this.h;
        if (c2190161Agt2 != null && (c2191101AiP = c2190161Agt2.e) != null) {
            c2191101AiP.e.observe(this, new AObjectS182S0100000_46(this, 41));
            c2191101AiP.f.observe(this, new AObjectS165S0100000_28(this, 39));
            c2191101AiP.g.observe(this, new AObjectS182S0100000_46(this, 61));
            c2191101AiP.i.observe(this, new AObjectS182S0100000_46(this, 62));
            c2191101AiP.j.observe(this, new AObjectS182S0100000_46(this, 63));
            c2191101AiP.h.observe(this, new AObjectS182S0100000_46(this, 64));
        }
        C2190161Agt c2190161Agt3 = this.h;
        if (c2190161Agt3 != null && (minibarLogicCenter = c2190161Agt3.g) != null) {
            minibarLogicCenter.e.observe(this, new AObjectS182S0100000_46(this, 65));
            minibarLogicCenter.g.observe(this, new AObjectS182S0100000_46(this, 67));
            minibarLogicCenter.f.observe(this, new AObjectS182S0100000_46(this, 68));
            minibarLogicCenter.h.observe(this, new AObjectS182S0100000_46(this, 70));
        }
        C2190161Agt c2190161Agt4 = this.h;
        if (c2190161Agt4 != null && (backgroundPlayableGuideLogicCenter2 = c2190161Agt4.h) != null && (mutableLiveData3 = backgroundPlayableGuideLogicCenter2.d) != null) {
            mutableLiveData3.observe(this, new AObjectS182S0100000_46(this, 72));
        }
        C2190161Agt c2190161Agt5 = this.h;
        if (c2190161Agt5 != null && (backgroundPlayableGuideLogicCenter = c2190161Agt5.h) != null && (mutableLiveData2 = backgroundPlayableGuideLogicCenter.e) != null) {
            mutableLiveData2.observe(this, new C1307704xM(new ALambdaS912S0100000_28(this, 96)));
        }
        C2190161Agt c2190161Agt6 = this.h;
        if (c2190161Agt6 != null && (mutableLiveData = c2190161Agt6.i) != null) {
            mutableLiveData.observe(this, new AObjectS182S0100000_46(this, 74));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicLunaActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        MDPageKey mDPageKey;
        C2191221Aib c2191221AibLIZLLL;
        AbstractC2194381Anh abstractC2194381Anh;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("MusicLunaActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 101 && i2 == -1 && intent != null && intent.getBooleanExtra("intent_key_is_playing", false) && (mDPageKey = this.b) != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null && (abstractC2194381Anh = c2191221AibLIZLLL.LJFF) != null) {
            abstractC2194381Anh.LJJIIJZLJL(null);
        }
        SceneContextTracker.pop(zPush);
    }
}
