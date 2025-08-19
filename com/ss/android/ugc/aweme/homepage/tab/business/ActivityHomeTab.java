package com.ss.android.ugc.aweme.homepage.tab.business;

import O.O;
import X.AbstractC21647719h2;
import X.C0M1D;
import X.C1BKW;
import X.C1BKX;
import X.C1BNM;
import X.C1BQV;
import X.C1BS2;
import X.C1BTA;
import X.C1BTG;
import X.C1CYI;
import X.C1D5G;
import X.C1FJM;
import X.C1FL7;
import X.C1FL9;
import X.C1FLA;
import X.C1FLC;
import X.C1FLI;
import X.C1FLL;
import X.C2208691BPs;
import X.C2236461CYn;
import X.C2301631EwI;
import X.C2309301FKr;
import X.C2309311FKs;
import X.C2309351FKw;
import X.C2309381FKz;
import X.C409901bq;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC2209471BSs;
import X.InterfaceC2309271FKo;
import Y.ACallableS141S0200000_50;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabLabelUiRes;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabBubbleUpdateResult;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabLabelUpdateResult;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabUiResUpdateResult;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicBubbleTimeManager;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicLabelTimeManager;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicTitleTimeManager;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HotSwitchInActivityTabExp;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.business.ActivityHomeTab;
import com.ss.android.ugc.aweme.local_test.event.TestHomePageTabMobParams;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment;
import com.ss.android.ugc.aweme.specact.feedtab.FeedTabUgServiceImpl;
import com.ss.android.ugc.aweme.ug.feedTab.IFeedTabUgService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class ActivityHomeTab extends C1BQV implements C1FJM, C1FLA {
    public static final /* synthetic */ int x = 0;
    public volatile ActivityTopicLabelTimeManager c;
    public ActivityTopicBubbleTimeManager d;
    public ActivityTopicTitleTimeManager e;
    public C1FLI f;
    public ActivityTabLabelUiRes g;
    public ActivityTabBarConfig.ActivityTabBarUiRes h;
    public boolean i;
    public final IActivityTopicTabService j;
    public final C1FLL k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10373m;
    public String n;
    public Integer o;
    public Integer p;
    public final Map<String, Boolean> q;
    public final Map<String, Boolean> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10374t;
    public final Lazy u;
    public final C1FLC v;
    public Map<String, String> w;

    @Override // X.C1BQV, X.C1BN7
    public final Integer LIZIZ() {
        return null;
    }

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return 1;
    }

    @Override // X.C1FJM
    public final String LJJIJIIJIL(int i, String str) {
        return null;
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.C1FJM
    public final void j4() {
    }

    @Override // X.C1FJM
    public final String LJJIII() {
        String str = this.f10373m;
        if (str == null) {
            return "default";
        }
        return str;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIIZILJ() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FLN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLIIIJJI(null);
            }
        });
    }

    public final boolean LJJLI() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // X.C1FLA
    public final String getActivityId() {
        String str = this.l;
        if (str == null) {
            return this.j.LJIIIIZZ(tabId());
        }
        return str;
    }

    @Override // X.C1FLA
    public final String qa0() {
        String str = this.f10373m;
        if (str == null) {
            return this.j.LJIILL(tabId());
        }
        return str;
    }

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        String str = this.f10373m;
        if (str == null) {
            return this.j.LJIILL(tabId());
        }
        return str;
    }

    @Override // X.C1BQV
    public final void LJJJJZ() {
        super.LJJJJZ();
        if (!LJJLI()) {
            EventBusWrapper.register(this);
        }
        LuckyDogSettingsManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        int iLJIIJ;
        Integer num = this.o;
        if (num != null) {
            iLJIIJ = num.intValue();
        } else {
            iLJIIJ = this.j.LJIIJ(tabId());
        }
        if (iLJIIJ == 0) {
            return true;
        }
        if (iLJIIJ != 1) {
            return TiktokSkinHelper.isNightMode();
        }
        return false;
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean l3() {
        int iLJIJJLI;
        Integer num = this.p;
        if (num != null) {
            iLJIJJLI = num.intValue();
        } else {
            iLJIJJLI = this.j.LJIJJLI(tabId());
        }
        if (iLJIJJLI == 0) {
            return true;
        }
        if (iLJIJJLI != 1) {
            return TiktokSkinHelper.isNightMode();
        }
        return false;
    }

    public static boolean LJJLIIIJILLIZJL() {
        Object obj;
        Object topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof AppMonitor.IHomeActivity) {
            obj = (AppMonitor.IHomeActivity) topActivity;
        } else {
            obj = null;
        }
        if (obj == null || !(obj instanceof FragmentActivity)) {
            return false;
        }
        try {
            AbstractC21647719h2.w.getClass();
            return Intrinsics.areEqual("HOME", C565630M0g.LIZ((FragmentActivity) obj).j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.bu.act71", "ismaifrinfro", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        C1FLL c1fll;
        if (LJJLI() && (c1fll = this.k) != null) {
            c1fll.getFragment();
        }
        String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
        if (Intrinsics.areEqual(strLJJIFFI, "normal_activity")) {
            strLJJIFFI = "activity";
        } else if (Intrinsics.areEqual(strLJJIFFI, "normal_live_activity")) {
            strLJJIFFI = "live_activity";
        } else if (strLJJIFFI == null) {
            strLJJIFFI = "";
        }
        IFeedTabUgService iFeedTabUgServiceLIZLLL = FeedTabUgServiceImpl.LIZLLL();
        String strLIZ = this.n;
        if (strLIZ == null) {
            strLIZ = ActivityTopicTabServiceImpl.LJJIII().LIZ(tabId());
        }
        FeedTabCampaignFragment feedTabCampaignFragmentLIZIZ = iFeedTabUgServiceLIZLLL.LIZIZ(strLIZ, tabId(), strLJJIFFI);
        Intrinsics.checkNotNull(feedTabCampaignFragmentLIZIZ);
        return feedTabCampaignFragmentLIZIZ;
    }

    public final boolean LJJLIIIIJ() {
        int iU30;
        IMFPageAbility iMFPageAbility;
        int iGc1;
        if (!LJJLIIIJILLIZJL()) {
            return false;
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null) {
            iU30 = iMFViewPagerAbility.U30();
        } else {
            iU30 = -1;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityHomeTab] inTab: ");
        sb.append(iU30);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (iU30 >= 0 && (iMFPageAbility = ezHomePage.getIMFPageAbility()) != null && (iGc1 = iMFPageAbility.gc1(iU30, false)) >= 0) {
            C2208691BPs.LIZ.getClass();
            String strLIZJ = C2208691BPs.LIZJ(iGc1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ActivityHomeTab] inTab: ");
            sb2.append(iGc1);
            sb2.append(' ');
            sb2.append(strLIZJ);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
            return Intrinsics.areEqual(strLIZJ, tabId());
        }
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ == null) {
            return true;
        }
        AbstractC21647719h2.w.getClass();
        String strBl1 = C565630M0g.LIZ(fragmentActivityLJJIJLIJ).bl1();
        C2208691BPs.LIZ.getClass();
        return Intrinsics.areEqual(C2208691BPs.LIZLLL(strBl1), tabId());
    }

    public final void LJJLIIIJL() {
        String activityId;
        String strLIZJ;
        String strLIZ;
        Integer numValueOf;
        String activityId2;
        String strLIZJ2;
        Object objValueOf;
        ActivityTopicTabConfig activityTopicTabConfig;
        ActivityTopicTabConfig activityTopicTabConfig2;
        boolean z = this.f10374t;
        C1FLI c1fli = this.f;
        LJJLIIIJ();
        if (z) {
            C1BTG c1btg = C1BTG.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg.getClass();
                PLog.LJFF("ActivityTab", "onHotSwitch, stageChange");
            }
            String tabId = tabId();
            C1FLI c1fli2 = this.f;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
            String strLIZ2 = null;
            if (c1fli != null && (activityTopicTabConfig2 = c1fli.LJ) != null) {
                activityId = activityTopicTabConfig2.getActivityId();
            } else {
                activityId = null;
            }
            eventMapBuilderNewBuilder.appendParam("old_activity_id", activityId);
            if (c1fli != null) {
                strLIZJ = c1fli.LIZJ();
            } else {
                strLIZJ = null;
            }
            eventMapBuilderNewBuilder.appendParam("old_resource_id", strLIZJ);
            if (c1fli != null) {
                strLIZ = c1fli.LIZ();
            } else {
                strLIZ = null;
            }
            eventMapBuilderNewBuilder.appendParam("old_cid", strLIZ);
            if (c1fli != null) {
                numValueOf = Integer.valueOf(c1fli.LIZLLL());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("old_version", numValueOf);
            if (c1fli2 != null && (activityTopicTabConfig = c1fli2.LJ) != null) {
                activityId2 = activityTopicTabConfig.getActivityId();
            } else {
                activityId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("new_activity_id", activityId2);
            if (c1fli2 != null) {
                strLIZJ2 = c1fli2.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("new_resource_id", strLIZJ2);
            if (c1fli2 != null) {
                strLIZ2 = c1fli2.LIZ();
            }
            eventMapBuilderNewBuilder.appendParam("new_cid", strLIZ2);
            if (c1fli2 != null) {
                objValueOf = Integer.valueOf(c1fli2.LIZLLL());
            } else {
                objValueOf = "";
            }
            eventMapBuilderNewBuilder.appendParam("new_version", objValueOf);
            LuckyActivityStageManager.INSTANCE.getClass();
            eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
            C409901bq.LIZ("hp_tab_activity_switch", eventMapBuilderNewBuilder.builder());
        }
        if (LJJLIIIJILLIZJL()) {
            LJJLIIIJJI(this.j.LJIILL(tabId()));
        }
    }

    public final void LJJLIIIJ() {
        C1FLI c1fli;
        C1FLI c1fliLIZIZ = this.j.LIZIZ(tabId());
        if (c1fliLIZIZ != null) {
            c1fli = new C1FLI(c1fliLIZIZ.LIZIZ(), c1fliLIZIZ.LIZJ(), c1fliLIZIZ.LIZ(), c1fliLIZIZ.LIZLLL(), c1fliLIZIZ.LJ);
        } else {
            c1fli = null;
        }
        this.f = c1fli;
        this.l = this.j.LJIIIIZZ(tabId());
        this.o = Integer.valueOf(this.j.LJIIJ(tabId()));
        this.p = Integer.valueOf(this.j.LJIJJLI(tabId()));
        this.h = null;
        this.g = null;
        if (LJJLI()) {
            C1FLL c1fll = this.k;
            if (c1fll != null) {
                c1fll.LIZIZ();
            }
        } else {
            ActivityTopicLabelTimeManager activityTopicLabelTimeManager = this.c;
            if (activityTopicLabelTimeManager != null) {
                activityTopicLabelTimeManager.LIZ();
            }
            ActivityTopicTitleTimeManager activityTopicTitleTimeManager = this.e;
            if (activityTopicTitleTimeManager != null) {
                activityTopicTitleTimeManager.LIZ();
            }
            ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager = this.d;
            if (activityTopicBubbleTimeManager != null) {
                activityTopicBubbleTimeManager.LIZ();
            }
            this.c = new ActivityTopicLabelTimeManager(tabId(), null);
            ActivityTopicLabelTimeManager activityTopicLabelTimeManager2 = this.c;
            Intrinsics.checkNotNull(activityTopicLabelTimeManager2);
            activityTopicLabelTimeManager2.LIZIZ();
            ActivityTopicTitleTimeManager activityTopicTitleTimeManager2 = new ActivityTopicTitleTimeManager(tabId(), null);
            this.e = activityTopicTitleTimeManager2;
            Intrinsics.checkNotNull(activityTopicTitleTimeManager2);
            activityTopicTitleTimeManager2.LIZIZ();
            String strTabId = tabId();
            String str = this.l;
            if (str == null) {
                str = "";
            }
            ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager2 = new ActivityTopicBubbleTimeManager(strTabId, str, null);
            this.d = activityTopicBubbleTimeManager2;
            Intrinsics.checkNotNull(activityTopicBubbleTimeManager2);
            activityTopicBubbleTimeManager2.LIZIZ();
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1(tabId());
        }
        this.n = ActivityTopicTabServiceImpl.LJJIII().LIZ(tabId());
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: ");
        sb.append(this.n);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg.getClass();
            PLog.LJFF("ActivityTab", strRelease);
        }
        this.j.LJIJI(tabId());
        this.s = false;
        this.f10374t = false;
    }

    @Override // X.C1FLA
    public final void Fa1(C1CYI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onUpdateActivityTopicTabConfigEvent(event);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        C1FLL c1fll;
        boolean zLJJLIIIIJ = LJJLIIIIJ();
        if (LJJLI() && (c1fll = this.k) != null) {
            c1fll.LJJLIIIJL();
        }
        if ((this.s || this.f10374t) && !zLJJLIIIIJ) {
            LJJLIIIJL();
        }
    }

    @Subscribe
    public final void testHomePageTabMobParams(TestHomePageTabMobParams event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getTabId(), tabId())) {
            this.w = event.getExtraMobParams();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FLC] */
    public ActivityHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
        this.j = iActivityTopicTabServiceLJJIII;
        this.k = iActivityTopicTabServiceLJJIII.LIZJ(tabId());
        this.q = new LinkedHashMap();
        this.r = new LinkedHashMap();
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(197));
        this.v = new InterfaceC2209471BSs() { // from class: X.1FLC
            public final void LIZ(String str, String str2, boolean z, boolean z2) {
                ActivityHomeTab activityHomeTab = this.a;
                if ((activityHomeTab.s || activityHomeTab.f10374t) && !activityHomeTab.LJJLIIIIJ()) {
                    this.a.LJJLIIIJL();
                }
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            C0M1D.LIZ(fragmentActivityLJJIJLIJ).Wh(this.v);
        }
        if (!LJJLI()) {
            EventBusWrapper.unregister(this);
            return;
        }
        C1FLL c1fll = this.k;
        if (c1fll == null) {
            return;
        }
        c1fll.LIZ();
    }

    @Subscribe
    public final void onUpdateActivityTopicTabConfigEvent(C1CYI c1cyi) {
        String str;
        String strTabId = tabId();
        if (c1cyi != null) {
            str = c1cyi.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(strTabId, str)) {
            return;
        }
        boolean zLJJLIIIIJ = LJJLIIIIJ();
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateActivityTopicTabConfigEvent: ");
        sb.append(zLJJLIIIIJ);
        sb.append(' ');
        sb.append(c1cyi);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        this.f10374t = true;
        if (!zLJJLIIIIJ) {
            this.f10374t = true;
            LJJLIIIJL();
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        C1BTG c1btg = C1BTG.LIZIZ;
        c1btg.LIZLLL("ActivityTab", "onTabCreated");
        Object obj = this.a.LIZIZ;
        if (obj != null && (obj instanceof LifecycleOwner)) {
            C1FL9 c1fl9 = C1FLA.l2;
            String strTabId = tabId();
            c1fl9.getClass();
            String strLIZIZ = C1FL9.LIZIZ(strTabId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTabCreated bindAbility: ");
            sb.append(strLIZIZ);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZJ(C1FLA.class, this, strLIZIZ, (LifecycleOwner) obj);
        }
        if (!LJJLI()) {
            EventBusWrapper.register(this);
        }
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            C0M1D.LIZ(fragmentActivityLJJIJLIJ).x7(this.v);
        }
        LJJLIIIJ();
    }

    @Override // X.C1BQV
    public final void LJJJJJ(int i) {
        super.LJJJJJ(i);
        if (HotSwitchInActivityTabExp.LIZ()) {
            boolean zLJJLIIIIJ = LJJLIIIIJ();
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHotSwitchEnd: ");
            sb.append(zLJJLIIIIJ);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg.getClass();
                PLog.LJFF("ActivityTab", strRelease);
            }
            if (zLJJLIIIIJ) {
                this.s = true;
                return;
            } else {
                LJJLIIIJL();
                return;
            }
        }
        C1BTG c1btg2 = C1BTG.LIZIZ;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg2.getClass();
            PLog.LJFF("ActivityTab", "onHotSwitchEnd");
        }
        LJJLIIIJL();
    }

    @Subscribe
    public final void onOnActivityTopicTabBarEvent(C2309301FKr c2309301FKr) {
        String str;
        String strTabId = tabId();
        if (c2309301FKr != null) {
            str = c2309301FKr.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(strTabId, str)) {
            String strTabId2 = tabId();
            String strLJIIIIZZ = this.l;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            C2309351FKw.LIZLLL(strTabId2, strLJIIIIZZ, strLJJIFFI, ActivityTabUiResUpdateResult.TAB_ID_ERROR, c2309301FKr);
            return;
        }
        Task.call(new ACallableS141S0200000_50(c2309301FKr, this, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Subscribe
    public final void onOnActivityTopicTabBubbleEvent(C2309311FKs c2309311FKs) {
        String str;
        InterfaceC2309271FKo interfaceC2309271FKo;
        String strTabId = tabId();
        if (c2309311FKs != null) {
            str = c2309311FKs.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(strTabId, str)) {
            String strTabId2 = tabId();
            String strLJIIIIZZ = this.l;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult = ActivityTabBubbleUpdateResult.TAB_ID_ERROR;
            C2309351FKw.LIZIZ(strTabId2, strLJIIIIZZ, strLJJIFFI, activityTabBubbleUpdateResult, c2309311FKs);
            if (c2309311FKs != null && (interfaceC2309271FKo = c2309311FKs.LIZLLL) != null) {
                interfaceC2309271FKo.LIZ(activityTabBubbleUpdateResult);
                return;
            }
            return;
        }
        Task.call(new ACallableS141S0200000_50(this, c2309311FKs, 4), Task.UI_THREAD_EXECUTOR);
    }

    @Subscribe
    public final void onOnActivityTopicTabLabelEvent(C1FL7 c1fl7) {
        String str;
        String strTabId = tabId();
        if (c1fl7 != null) {
            str = c1fl7.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(strTabId, str)) {
            String strTabId2 = tabId();
            String strLJIIIIZZ = this.l;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            C2309351FKw.LIZJ(strTabId2, strLJIIIIZZ, strLJJIFFI, ActivityTabLabelUpdateResult.TAB_ID_ERROR, c1fl7);
            return;
        }
        Task.call(new ACallableS141S0200000_50(c1fl7, this, 5), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJJLIIIJJI(String str) {
        float fFloatValue;
        Map<String, Float> tabVisiblePercentage;
        Float f;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String tabId = tabId();
        if (str == null && (topTabAbility == null || (str = topTabAbility.getTitle(tabId())) == null)) {
            str = "";
        }
        String activityId = this.l;
        if (activityId == null) {
            activityId = this.j.LJIIIIZZ(tabId());
        }
        if (topTabAbility != null && (tabVisiblePercentage = topTabAbility.getTabVisiblePercentage()) != null && (f = tabVisiblePercentage.get(tabId())) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("tab_type", "homepage_activity");
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("show_percent", Float.valueOf(fFloatValue));
        LuckyActivityStageManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_event_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.activitytab.HomePageActivityMobHelper", "com.ss.android.ugc.aweme.activitytab.HomePageActivityMobHelper", "mobActivityEntranceShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;F)V", ProfileManager.VERSION);
    }

    @Override // X.C1FLA
    public final void QI0(C2309301FKr event) {
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult;
        Intrinsics.checkNotNullParameter(event, "event");
        C2301631EwI c2301631EwI = event.LIZIZ;
        if (c2301631EwI.LIZIZ.length() == 0) {
            activityTabUiResUpdateResult = ActivityTabUiResUpdateResult.TAB_NAME_EMPTY;
        } else {
            ActivityTabBarConfig.ActivityTabBarUiRes activityTabBarUiRes = c2301631EwI.LIZJ;
            if (activityTabBarUiRes != null) {
                int iIntValue = C2309381FKz.LJ(activityTabBarUiRes).getFirst().intValue();
                ActivityTabUiResUpdateResult[] activityTabUiResUpdateResultArrValues = ActivityTabUiResUpdateResult.values();
                int length = activityTabUiResUpdateResultArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        activityTabUiResUpdateResult = activityTabUiResUpdateResultArrValues[i];
                        if (activityTabUiResUpdateResult.getCode() == iIntValue) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        activityTabUiResUpdateResult = ActivityTabUiResUpdateResult.FAILED_UNKNOWN;
                        break;
                    }
                }
            } else {
                activityTabUiResUpdateResult = ActivityTabUiResUpdateResult.SUCCESS;
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateActivityTopicTabBar checkResult:");
        sb.append(activityTabUiResUpdateResult.getCode());
        sb.append(", ");
        sb.append(activityTabUiResUpdateResult.name());
        sb.append("\n event: ");
        sb.append(event);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (activityTabUiResUpdateResult != ActivityTabUiResUpdateResult.SUCCESS) {
            String strTabId = tabId();
            String strLJIIIIZZ = this.l;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            C2309351FKw.LIZLLL(strTabId, strLJIIIIZZ, strLJJIFFI, activityTabUiResUpdateResult, event);
            return;
        }
        onOnActivityTopicTabBarEvent(event);
    }

    @Override // X.C1FLA
    public final void Ue1(C1FL7 event) {
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult;
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityTabLabelUiRes activityTabLabelUiRes = event.LIZJ.LIZIZ;
        if (activityTabLabelUiRes == null) {
            activityTabLabelUpdateResult = ActivityTabLabelUpdateResult.SUCCESS;
        } else {
            int iIntValue = C2309381FKz.LIZ(activityTabLabelUiRes).getFirst().intValue();
            ActivityTabLabelUpdateResult[] activityTabLabelUpdateResultArrValues = ActivityTabLabelUpdateResult.values();
            int length = activityTabLabelUpdateResultArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    activityTabLabelUpdateResult = activityTabLabelUpdateResultArrValues[i];
                    if (activityTabLabelUpdateResult.getCode() == iIntValue) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    activityTabLabelUpdateResult = ActivityTabLabelUpdateResult.FAILED_UNKNOWN;
                    break;
                }
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateActivityTopicTabLabel checkResult:");
        sb.append(activityTabLabelUpdateResult.getCode());
        sb.append(", ");
        sb.append(activityTabLabelUpdateResult.name());
        sb.append("\n event: ");
        sb.append(event);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (activityTabLabelUpdateResult != ActivityTabLabelUpdateResult.SUCCESS) {
            String strTabId = tabId();
            String strLJIIIIZZ = this.l;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            C2309351FKw.LIZJ(strTabId, strLJIIIIZZ, strLJJIFFI, activityTabLabelUpdateResult, event);
            return;
        }
        onOnActivityTopicTabLabelEvent(event);
    }

    @Override // X.C1FLA
    public final void hS(C2309311FKs event) {
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult;
        Intrinsics.checkNotNullParameter(event, "event");
        int iIntValue = ((Number) C2309381FKz.LIZIZ(event.LIZIZ.LIZIZ).getFirst()).intValue();
        ActivityTabBubbleUpdateResult[] activityTabBubbleUpdateResultArrValues = ActivityTabBubbleUpdateResult.values();
        int length = activityTabBubbleUpdateResultArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                activityTabBubbleUpdateResult = activityTabBubbleUpdateResultArrValues[i];
                if (activityTabBubbleUpdateResult.getCode() == iIntValue) {
                    break;
                } else {
                    i++;
                }
            } else {
                activityTabBubbleUpdateResult = ActivityTabBubbleUpdateResult.FAILED_UNKNOWN;
                break;
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateActivityTopicTabBubble checkResult:");
        sb.append(activityTabBubbleUpdateResult.getCode());
        sb.append(", ");
        sb.append(activityTabBubbleUpdateResult.name());
        sb.append("\n event: ");
        sb.append(event);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (activityTabBubbleUpdateResult != ActivityTabBubbleUpdateResult.SUCCESS) {
            String strTabId = tabId();
            String strLJIIIIZZ = this.l;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            C2309351FKw.LIZIZ(strTabId, strLJIIIIZZ, strLJJIFFI, activityTabBubbleUpdateResult, event);
            InterfaceC2309271FKo interfaceC2309271FKo = event.LIZLLL;
            if (interfaceC2309271FKo != null) {
                interfaceC2309271FKo.LIZ(activityTabBubbleUpdateResult);
            }
        }
        onOnActivityTopicTabBubbleEvent(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0156  */
    @Override // X.C1BQV, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.business.ActivityHomeTab.LJIILL(android.os.Bundle):void");
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return C1BKX.LIZ(event, publicMobParams);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(O.C("enter_", this.a.LJ, "_tab"), (Map<String, String>) params, "com.ss.android.ugc.aweme.homepage.tab.business.ActivityHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.ActivityHomeTab", "onEnterMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public final void LJJLIIIJLJLI(boolean z, C1FL7 c1fl7) {
        ActivityTabLabelUiRes activityTabLabelUiRes;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNotice isOnlyHide:");
        sb.append(z);
        sb.append(" \n event: ");
        sb.append(c1fl7);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        C2236461CYn c2236461CYn = c1fl7.LIZJ;
        if (!c2236461CYn.LIZ) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.hideRedPointOrBadge(tabId(), 0, false);
            }
            if (!z && (activityTabLabelUiRes = this.g) != null) {
                IActivityTopicTabService iActivityTopicTabService = this.j;
                String strLJIIIIZZ = this.l;
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = iActivityTopicTabService.LJIIIIZZ(tabId());
                }
                iActivityTopicTabService.LJJ(activityTabLabelUiRes.getStartTime(), strLJIIIIZZ);
            }
            this.g = null;
            return;
        }
        ActivityTabLabelUiRes activityTabLabelUiRes2 = c2236461CYn.LIZIZ;
        if (activityTabLabelUiRes2 == null) {
            c1btg.LIZ("ActivityTab", "showNotice: label null");
            String strTabId = tabId();
            String strLJIIIIZZ2 = this.l;
            if (strLJIIIIZZ2 == null) {
                strLJIIIIZZ2 = this.j.LJIIIIZZ(tabId());
            }
            String strLJJIFFI = C1BTA.LIZIZ.LJJIFFI(tabId());
            if (strLJJIFFI == null) {
                strLJJIFFI = "";
            }
            C2309351FKw.LIZJ(strTabId, strLJIIIIZZ2, strLJJIFFI, ActivityTabLabelUpdateResult.LABEL_RESOURCE_ERROR, c1fl7);
            return;
        }
        this.g = activityTabLabelUiRes2;
        if (this.b.LJIJ(false)) {
            c1btg.LIZLLL("ActivityTab", "showNotice: already in tab");
            ActivityTabLabelUiRes activityTabLabelUiRes3 = this.g;
            if (activityTabLabelUiRes3 != null) {
                IActivityTopicTabService iActivityTopicTabService2 = this.j;
                String strLJIIIIZZ3 = this.l;
                if (strLJIIIIZZ3 == null) {
                    strLJIIIIZZ3 = iActivityTopicTabService2.LJIIIIZZ(tabId());
                }
                iActivityTopicTabService2.LJJ(activityTabLabelUiRes3.getStartTime(), strLJIIIIZZ3);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(activityTabLabelUiRes2.getLabelText())) {
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                String strTabId2 = tabId();
                topTabAbility2.showBadgeText(strTabId2, activityTabLabelUiRes2.getLabelText(), strTabId2, activityTabLabelUiRes2.getId(), new ALambdaS272S0300000_50(c1fl7, activityTabLabelUiRes2, this, 11), null, null, null);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
        if (topTabAbility3 == null) {
            return;
        }
        String strTabId3 = tabId();
        topTabAbility3.showRedPoint(strTabId3, null, strTabId3, activityTabLabelUiRes2.getId(), new ALambdaS272S0300000_50(c1fl7, activityTabLabelUiRes2, this, 12), null, null, null);
    }

    @Override // X.InterfaceC2308071FFy
    public final void LJIIIZ(int i, Throwable th, String str, boolean z) throws JSONException {
        String message;
        if (i == 1 || i == 2) {
            this.q.put(LJJIII(), Boolean.valueOf(z));
        }
        if (str == null) {
            return;
        }
        if (this.r.containsKey(str)) {
            Object obj = ((LinkedHashMap) this.r).get(str);
            Intrinsics.checkNotNull(obj);
            if (((Boolean) obj).booleanValue()) {
                return;
            }
        }
        int i2 = !z ? 1 : 0;
        String str2 = this.f10373m;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String activityId = this.l;
        if (activityId == null) {
            activityId = this.j.LJIIIIZZ(tabId());
        }
        if (th != null && (message = th.getMessage()) != null) {
            str3 = message;
        }
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("tab_type", str2);
        eventJsonBuilderNewBuilder.addValuePair("tab_name", "homepage_activity");
        eventJsonBuilderNewBuilder.addValuePair("activity_id", activityId);
        eventJsonBuilderNewBuilder.addValuePair("lottie_url", str);
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str3);
        HashMap<String, Object> hasMap = eventJsonBuilderNewBuilder.getHasMap();
        LuckyActivityStageManager.INSTANCE.getClass();
        hasMap.putAll(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        ApmAgent.monitorStatusAndEvent("new_homepage_load_lottie", i2, eventJsonBuilderNewBuilder.build(), null, null);
        this.r.put(str, Boolean.TRUE);
    }
}
