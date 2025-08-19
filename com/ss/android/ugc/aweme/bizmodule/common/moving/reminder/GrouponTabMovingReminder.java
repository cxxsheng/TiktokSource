package com.ss.android.ugc.aweme.bizmodule.common.moving.reminder;

import O.O;
import X.C1000370c1w;
import X.C1002590c5W;
import X.C1003610c7A;
import X.C1003980c7l;
import X.C1004810c96;
import X.C1009520cGh;
import X.C2401111IsM;
import X.C547560LSt;
import X.C828940WWz;
import X.C972830bJW;
import X.C975750bOE;
import X.C976390bPG;
import X.C980850bWS;
import X.C989070bji;
import X.C989900bl3;
import X.C998980bzh;
import X.C998990bzi;
import X.C999000bzj;
import X.C999310c0E;
import X.InterfaceC1659530tB6;
import X.InterfaceC823860WDl;
import X.InterfaceC999150bzy;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.fence.MovingGuideFrequency;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS136S0110000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class GrouponTabMovingReminder implements InterfaceC823860WDl {
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static final Keva LJIIIZ = C1002590c5W.LIZJ(NearbyPageType.TAB_NEARBY, "groupon_tab_moving_reminder");
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public final FragmentActivity LIZ;
    public final InterfaceC1659530tB6 LIZIZ;
    public final NearbySkylightDiamondPresenterV2 LIZJ;
    public final InterfaceC999150bzy LIZLLL;
    public boolean LJ;
    public MaskedFullscreenDialogFragment LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC823860WDl
    public final void onHide() {
        LJIIJ = false;
        EventBusWrapper.unregister(this);
    }

    public final long LJ() {
        return ((Number) this.LJI.getValue()).longValue();
    }

    public final void LJI() {
        if (LJII || LJIIJ) {
            LJIIIIZZ(null, new ALambdaS854S0100000_23(this, 266));
        }
    }

    public static void LIZJ() {
        GuideTypeModel guideTypeModelNearbyDiamondOfflineGuide;
        String strLIZIZ;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ != null && (guideTypeModelNearbyDiamondOfflineGuide = nearbyPageConfigLIZ.nearbyDiamondOfflineGuide()) != null) {
            boolean z = NearbyEnterStatusHelper.LIZLLL;
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(NearbyPageType.TAB_GROUP_BUY);
            if (nearbyEnterStatusHelperLIZ != null) {
                strLIZIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZIZ();
            } else {
                strLIZIZ = null;
            }
            LIZLLL(guideTypeModelNearbyDiamondOfflineGuide.getSchema(), strLIZIZ);
            LIZLLL(guideTypeModelNearbyDiamondOfflineGuide.getBannerSchema(), strLIZIZ);
        }
    }

    public static void LJIIJ() {
        String strCurrentSelectTab;
        ITopTabAbility topTabAbility;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null || (strCurrentSelectTab = topTabAbility2.currentSelectTab(true)) == null) {
            strCurrentSelectTab = "";
        }
        String strLIZIZ = C1004810c96.LIZIZ(NearbyPageType.TAB_NEARBY);
        if (Intrinsics.areEqual(strCurrentSelectTab, strLIZIZ) && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            topTabAbility.scrollToShowTabWhenItHide(strLIZIZ);
        }
    }

    public final boolean LJFF() {
        C999310c0E c999310c0E;
        MutableLiveData<NearbySettingResponse> mutableLiveData;
        NearbySettingResponse value;
        C980850bWS c980850bWS;
        Integer numLIZIZ;
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = this.LIZJ;
        if (nearbySkylightDiamondPresenterV2 == null || (c999310c0E = nearbySkylightDiamondPresenterV2.LJIIL) == null || (mutableLiveData = c999310c0E.f) == null || (value = mutableLiveData.getValue()) == null || (c980850bWS = value.diamondControlInfo) == null || (numLIZIZ = c980850bWS.LIZIZ()) == null || numLIZIZ.intValue() != 4) {
            return false;
        }
        return true;
    }

    public static void LJIIL() {
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        ITopTabAbility topTabAbility;
        int tabPosition;
        int tabPosition2;
        GuideTypeModel guideTypeModelNearbyFirstGuide2;
        String tittle;
        Object objCreateFailure;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(NearbyPageType.TAB_NEARBY);
        String strLIZIZ = null;
        if (nearbyPageConfigLIZ != null) {
            guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ.nearbyFirstGuide();
        } else {
            guideTypeModelNearbyFirstGuide = null;
        }
        if (LJII && guideTypeModelNearbyFirstGuide != null && guideTypeModelNearbyFirstGuide.getGuideType() == 5) {
            boolean z = NearbyEnterStatusHelper.LIZLLL;
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(NearbyPageType.TAB_GROUP_BUY);
            if (nearbyEnterStatusHelperLIZ != null) {
                strLIZIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZIZ();
            }
            String schema = guideTypeModelNearbyFirstGuide.getSchema();
            if (schema != null && C1009520cGh.LIZ(schema)) {
                try {
                    String queryParameter = Uri.parse(schema).getQueryParameter("enter_method");
                    if (C1009520cGh.LIZ(queryParameter) && Intrinsics.areEqual(queryParameter, strLIZIZ)) {
                        LJIIIZ.storeBoolean("key_enter_groupon_by_guide", true);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.mov2.rem1.gro7", "hjubgu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    CrashlyticsWrapper.log(4, "GrouponMovingReminder", O.C("parse fail for ", thM1869exceptionOrNullimpl.getMessage()));
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        if (C998980bzh.LIZIZ() || LJIIIZ.getBoolean("key_first_enter_groupon_tab_has_shown", false)) {
            return;
        }
        final String strLIZIZ2 = C1004810c96.LIZIZ(NearbyPageType.TAB_NEARBY);
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null && topTabAbility2.getTabView(strLIZIZ2) != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null && topTabAbility.getTabView("homepage_groupon") != null) {
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                tabPosition = topTabAbility3.getTabPosition("homepage_groupon");
            } else {
                tabPosition = 0;
            }
            ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
            if (topTabAbility4 != null) {
                tabPosition2 = topTabAbility4.getTabPosition(strLIZIZ2);
            } else {
                tabPosition2 = 0;
            }
            if (tabPosition < tabPosition2) {
                return;
            }
            C1000370c1w c1000370c1w = C1000370c1w.LIZLLL;
            NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
            if (!c1000370c1w.LIZLLL(nearbyPageType) && !C989900bl3.LJIILJJIL(nearbyPageType) && !C1003980c7l.LJIIL(nearbyPageType)) {
                C976390bPG c976390bPG2 = NearbyPageConfig.Companion;
                NearbyPageConfig nearbyPageConfigLIZ2 = C976390bPG.LIZ(nearbyPageType);
                if (nearbyPageConfigLIZ2 == null || (guideTypeModelNearbyFirstGuide2 = nearbyPageConfigLIZ2.nearbyFirstGuide()) == null || guideTypeModelNearbyFirstGuide2.getGuideType() != 4 || (tittle = guideTypeModelNearbyFirstGuide2.getTittle()) == null || tittle.length() == 0) {
                    return;
                }
                final String str = String.format(tittle, Arrays.copyOf(new Object[]{NearbyUtils.LIZ()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                ThreadUtils.LIZJ(0L, new Runnable() { // from class: X.0bzr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                        if (mPFHomeTabBubbleAbility != null) {
                            C1022180cb7 c1022180cb7 = new C1022180cb7(strLIZIZ2, str, 5);
                            c1022180cb7.LIZJ = 5;
                            c1022180cb7.LIZIZ = "nearby_move_guide_bubble";
                            c1022180cb7.LJIIJ = true;
                            mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.0bzl
                                @Override // X.InterfaceC1005100c9Z
                                public final void onFail(String failMessage) {
                                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void LIZ() {
                                    HashSet<Integer> hashSet = C998990bzi.LIZ;
                                    C1002310c54.LIZLLL("fresh_life_guide_click", new JSONObject());
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onShow() {
                                    GrouponTabMovingReminder.LJIIIZ.storeBoolean("key_first_enter_groupon_tab_has_shown", true);
                                    HashSet<Integer> hashSet = C998990bzi.LIZ;
                                    C1002310c54.LIZLLL("fresh_life_guide_show", new JSONObject());
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onDismiss() {
                                    String strCurrentSelectTab;
                                    ITopTabAbility topTabAbility5;
                                    ITopTabAbility topTabAbility6 = EzHomePage.getTopTabAbility();
                                    if (topTabAbility6 == null || (strCurrentSelectTab = topTabAbility6.currentSelectTab(true)) == null) {
                                        strCurrentSelectTab = "";
                                    }
                                    if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_groupon") && (topTabAbility5 = EzHomePage.getTopTabAbility()) != null) {
                                        topTabAbility5.scrollToShowTabWhenItHide("homepage_groupon");
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    public final void LJII(boolean z) {
        if (LJII || LJIIJ) {
            LJIIIIZZ(null, new ALambdaS136S0110000_23(this, z, 1));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void multiTabScroll(OnMainTabStripScrollListener.TouchScrollState scrollState) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        if (scrollState == OnMainTabStripScrollListener.TouchScrollState.TOUCH_SCROLL && !this.LJ && LJII) {
            LJIIIIZZ(null, new ALambdaS854S0100000_23(this, 261));
        }
    }

    public final void LJIIIZ(GuideTypeModel guideTypeModel) {
        MovingGuideFrequency frequency;
        String impressionType;
        String objectType;
        String objectIndex;
        if (guideTypeModel != null && (frequency = guideTypeModel.getFrequency()) != null && (impressionType = frequency.getImpressionType()) != null && impressionType.length() != 0 && (objectType = frequency.getObjectType()) != null && objectType.length() != 0 && (objectIndex = frequency.getObjectIndex()) != null && objectIndex.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("impression_type", frequency.getImpressionType());
                jSONObject.put("object_type", frequency.getObjectType());
                jSONObject.put("object_index", frequency.getObjectIndex());
                MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
                FragmentActivity fragmentActivity = this.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                MsgUploadManager.LIZ(msgUploadManager, fragmentActivity, 7, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("allow_not_login", 1)), 8);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.mov2.rem1.gro7", "rimp2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJIIIIZZ(Integer num, Function0<Unit> function0) {
        this.LJ = true;
        try {
            MaskedFullscreenDialogFragment maskedFullscreenDialogFragment = this.LJFF;
            if (maskedFullscreenDialogFragment != null) {
                maskedFullscreenDialogFragment.hideGuide(function0, num);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.mov2.rem1.gro7", "pac1uptgro1tab", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void LIZLLL(String str, String str2) {
        Object objCreateFailure;
        if (C1009520cGh.LIZ(str) && str != null) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("enter_method");
                if (C1009520cGh.LIZ(queryParameter) && Intrinsics.areEqual(queryParameter, str2)) {
                    LJIIIIZZ = true;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.mov2.rem1.gro7", "chandseenfoffgui2enmeteq", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.log(4, "GrouponMovingReminder", O.C("parse fail for ", thM1869exceptionOrNullimpl.getMessage()));
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @Override // X.InterfaceC823860WDl
    public final void LIZ(GuideTypeModel guideModel, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(guideModel, "guideModel");
        if (guideModel.getGuideType() == 5) {
            str = "first";
        } else {
            str = "offline_remind";
        }
        if (LJFF()) {
            str2 = "channel_offline_banner_click";
        } else {
            str2 = "homepage_life_guidance_click";
        }
        switch (i) {
            case 1:
                LJIIIIZZ(Integer.valueOf(i), new ALambdaS548S0200000_23(this, guideModel, 22));
                C998990bzi.LIZJ(3, str, str2);
                break;
            case 2:
                if (guideModel.getGuideType() == 5) {
                    LJIIIIZZ(Integer.valueOf(i), new ALambdaS548S0200000_23(this, guideModel, 22));
                    C998990bzi.LIZJ(4, str, str2);
                    break;
                }
                break;
            case 3:
                LJIIIIZZ(null, new ALambdaS854S0100000_23(this, 262));
                C998990bzi.LIZJ(5, str, str2);
                break;
            case 4:
                LJIIIIZZ(Integer.valueOf(i), new ALambdaS548S0200000_23(this, guideModel, 22));
                C998990bzi.LIZJ(1, str, str2);
                break;
            case 5:
                if (guideModel.getGuideType() != 5) {
                    LJIIIIZZ(null, new ALambdaS854S0100000_23(this, 264));
                }
                C998990bzi.LIZJ(2, str, str2);
                break;
            case 6:
            case 7:
                LJIIIIZZ(null, new ALambdaS854S0100000_23(this, 265));
                break;
            case 8:
                LJIIIIZZ(null, new ALambdaS854S0100000_23(this, 263));
                C998990bzi.LIZJ(6, str, str2);
                break;
        }
    }

    @Override // X.InterfaceC823860WDl
    public final void LIZIZ(GuideTypeModel guideModel, C999000bzj c999000bzj) {
        Pair pair;
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(guideModel, "guideModel");
        C2401111IsM.LIZIZ.LJJJLIIL(LJ(), true, false);
        InterfaceC999150bzy interfaceC999150bzy = this.LIZLLL;
        if (interfaceC999150bzy != null) {
            interfaceC999150bzy.onShow();
        }
        if (guideModel.getGuideType() == 5) {
            pair = TuplesKt.to("first", 5);
        } else {
            pair = TuplesKt.to("offline_remind", 6);
        }
        String str2 = (String) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (LJFF()) {
            str = "channel_offline_banner_show";
        } else {
            str = "homepage_life_guidance_show";
        }
        C998990bzi.LIZLLL(str2, str);
        C998990bzi.LJ(true, iIntValue, c999000bzj);
        Keva keva = LJIIIZ;
        keva.storeBoolean(C998980bzh.LIZJ(guideModel, true), true);
        LJIIIZ(guideModel);
        ThreadUtils.LIZJ(C547560LSt.LIZIZ(5, guideModel.getFirstShowTime()) * 1000, new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder$onShow$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GrouponTabMovingReminder grouponTabMovingReminder = this.a;
                ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(grouponTabMovingReminder, 267);
                boolean z = GrouponTabMovingReminder.LJII;
                grouponTabMovingReminder.LJIIIIZZ(null, aLambdaS854S0100000_23);
            }
        });
        MovingGuideFrequency frequency = guideModel.getFrequency();
        if (frequency != null) {
            numValueOf = Integer.valueOf(frequency.getDayRange());
        } else {
            numValueOf = null;
        }
        C1003610c7A.LIZIZ(keva, "key_dylite_first_guide_frequency", C547560LSt.LIZIZ(7, numValueOf), false);
        EventBusWrapper.register(this);
        if (iIntValue == 6) {
            C972830bJW<NearbyDiamondCacheManager> c972830bJW = NearbyDiamondCacheManager.LJ;
            NearbyDiamondCacheManager nearbyDiamondCacheManagerLIZ = C989070bji.LIZ(NearbyPageType.TAB_NEARBY);
            if (nearbyDiamondCacheManagerLIZ != null) {
                nearbyDiamondCacheManagerLIZ.LJ(CacheScene.REMINDER_GUIDE, CacheScene.FULL);
            }
        }
    }

    public final synchronized void LJIIJJI(View view, GuideTypeModel guideTypeModel, C999000bzj c999000bzj) {
        int i;
        View viewLJFF;
        String strCanShow;
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            return;
        }
        MaskedFullscreenDialogFragment maskedFullscreenDialogFragment = this.LJFF;
        if (maskedFullscreenDialogFragment != null && maskedFullscreenDialogFragment.isGuideModelSame(guideTypeModel)) {
            MaskedFullscreenDialogFragment maskedFullscreenDialogFragment2 = this.LJFF;
            if (maskedFullscreenDialogFragment2 != null) {
                FragmentManager supportFragmentManager = this.LIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                maskedFullscreenDialogFragment2.showGuide(supportFragmentManager);
            }
            return;
        }
        if (guideTypeModel.getGuideType() == 5) {
            i = 5;
        } else {
            i = 6;
        }
        InterfaceC999150bzy interfaceC999150bzy = this.LIZLLL;
        C999310c0E c999310c0E = null;
        if (interfaceC999150bzy != null && (strCanShow = interfaceC999150bzy.canShow()) != null && strCanShow.length() != 0) {
            HashSet<Integer> hashSet = C998990bzi.LIZ;
            c999000bzj.LJII = strCanShow;
            C998990bzi.LJ(false, i, c999000bzj);
            return;
        }
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = this.LIZJ;
        if (nearbySkylightDiamondPresenterV2 != null && (viewLJFF = nearbySkylightDiamondPresenterV2.LJFF(guideTypeModel)) != null) {
            LJIIJ = true;
            C828940WWz c828940WWz = MaskedFullscreenDialogFragment.Companion;
            NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV22 = this.LIZJ;
            if (nearbySkylightDiamondPresenterV22 != null) {
                c999310c0E = nearbySkylightDiamondPresenterV22.LJIIL;
            }
            c828940WWz.getClass();
            MaskedFullscreenDialogFragment maskedFullscreenDialogFragmentLIZ = C828940WWz.LIZ(view, viewLJFF, this, guideTypeModel, c999000bzj, c999310c0E);
            if (i == 6) {
                maskedFullscreenDialogFragmentLIZ.setHighlightContentUseScreenshot(true);
                maskedFullscreenDialogFragmentLIZ.setShowSingleCloseButton(true);
            }
            this.LJFF = maskedFullscreenDialogFragmentLIZ;
            FragmentManager supportFragmentManager2 = this.LIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            maskedFullscreenDialogFragmentLIZ.showGuide(supportFragmentManager2);
            if (i == 5) {
                LJII = true;
            }
            ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.0bzx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z = GrouponTabMovingReminder.LJII;
                    GrouponTabMovingReminder.LJIIJ = false;
                }
            });
        }
    }

    public GrouponTabMovingReminder(FragmentActivity activity, InterfaceC1659530tB6 interfaceC1659530tB6, NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2, InterfaceC999150bzy interfaceC999150bzy) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = interfaceC1659530tB6;
        this.LIZJ = nearbySkylightDiamondPresenterV2;
        this.LIZLLL = interfaceC999150bzy;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(195));
    }
}
