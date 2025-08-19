package com.ss.android.ugc.aweme.specact.feedtab;

import O.O;
import X.AbstractC21647719h2;
import X.C1106230emg;
import X.C1157360g79;
import X.C1B2O;
import X.C1FO4;
import X.C1FO8;
import X.C2310031FNm;
import X.C2310041FNn;
import X.C2310061FNp;
import X.C2310121FNv;
import X.C2310141FNx;
import X.C565630M0g;
import X.C602102Gi;
import X.C987603mp;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2309411FLc;
import Y.AObserverS276S0100000_50;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ConcaveScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.CampaignShakeServiceImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment;
import com.ss.android.ugc.aweme.specact.utils.ActivityChangeMonitor;
import com.ss.android.ugc.aweme.specact.xtab.container.CampaignContainerType;
import com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper;
import com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.utils.MemoryMonitorManager;
import com.ss.android.ugc.campaign.utils.ThreadPoolUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class FeedTabCampaignFragment extends C1B2O implements InterfaceC202384140t, C1FO4, InterfaceC2309411FLc, LazyFragmentPagerAdapter.Laziable {
    public static boolean R = true;
    public final Lazy A;
    public final Lazy B;
    public boolean C;
    public final AtomicBoolean D;
    public final Lazy E;
    public final Lazy F;
    public InterfaceC202449143g G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12735J;
    public View K;
    public C2310121FNv L;
    public boolean M;
    public C2310061FNp N;

    /* renamed from: O, reason: collision with root package name */
    public AbstractC21647719h2 f12736O;
    public final C2310031FNm P;
    public final C2310041FNn Q;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12737m;
    public final String n;
    public final C987603mp o;
    public final String p;
    public int q;
    public String r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public FeedTabCampaignHelper f12738t;
    public JSONObject u;
    public final Lazy v;
    public final boolean w;
    public long x;
    public String y;
    public final int z;

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/specact/feedtab/FeedTabCampaignFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedTabCampaignFragment";
    }

    @Override // X.C1FO4
    public final C2310061FNp J8() {
        return this.N;
    }

    @Override // X.C1FO4
    public final String Kk() {
        return this.r;
    }

    @Override // X.C1FO4
    public final String getCurrentTabName() {
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        XP0();
        return "live";
    }

    public final boolean CV() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        CampaignLogger.INSTANCE.i("FeedTabCampaignFragment", "onPause");
        this.f12735J = false;
        EV();
    }

    public final int XP0() {
        String str = this.f12737m;
        switch (str.hashCode()) {
            case 242001906:
                if (!str.equals("homepage_activity2")) {
                    return -1;
                }
                return 61;
            case 242001907:
                if (!str.equals("homepage_activity3")) {
                    return -1;
                }
                return 62;
            case 561995840:
                if (!str.equals("homepage_activity")) {
                    return -1;
                }
                return 51;
            default:
                return -1;
        }
    }

    public final int BV() throws Resources.NotFoundException {
        int iRoundToInt;
        int iLIZ;
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int iLIZ2 = C1106230emg.LIZ(statusBarHeight, appContextManager.getApplicationContext());
        Context applicationContext = appContextManager.getApplicationContext();
        int iMax = C1106230emg.LIZ;
        if (iMax <= 0) {
            if (ConcaveScreenUtils.isOVConcaveScreen(applicationContext)) {
                iLIZ = 27;
            } else if (ConcaveScreenUtils.isHWConcaveScreen(applicationContext)) {
                iLIZ = C1106230emg.LIZ(ConcaveScreenUtils.getHWConcaveScreenHeight(applicationContext), appContextManager.getApplicationContext());
            } else {
                iLIZ = iLIZ2;
            }
            C1106230emg.LIZ = iLIZ;
            iMax = Math.max(iLIZ2, iLIZ);
        }
        Context applicationContext2 = appContextManager.getApplicationContext();
        if (applicationContext2 == null) {
            iRoundToInt = 0;
        } else {
            if (C1106230emg.LIZIZ < 0.0f) {
                C1106230emg.LIZIZ = applicationContext2.getResources().getDisplayMetrics().density;
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt((iMax * C1106230emg.LIZIZ) + 0.5f);
        }
        return iRoundToInt + appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
    }

    public final boolean FV() {
        Object settingsByKey;
        ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
        JSONObject jSONObject = null;
        if (settingsService != null) {
            settingsByKey = settingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.activity_tab_gecko_version");
        } else {
            settingsByKey = null;
        }
        if (settingsByKey instanceof JSONObject) {
            jSONObject = (JSONObject) settingsByKey;
        }
        if (!Intrinsics.areEqual(String.valueOf(jSONObject), String.valueOf(this.u))) {
            this.u = jSONObject;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug setting=");
            sb.append(jSONObject);
            campaignLogger.d("FeedTabHotReload", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        super.onDestroy();
        CampaignLogger.INSTANCE.i("FeedTabCampaignFragment", "onDestroy ");
        C2310121FNv c2310121FNv = this.L;
        if (c2310121FNv != null) {
            c2310121FNv.onDestroy();
        }
        this.L = null;
        ActivityChangeMonitor activityChangeMonitor = (ActivityChangeMonitor) this.A.getValue();
        if (activityChangeMonitor != null) {
            activityChangeMonitor.LIZIZ.clear();
            RouteMonitor.LJJJJLL().LJIJI(activityChangeMonitor.LIZJ);
            Disposable disposable = activityChangeMonitor.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        if (this.M && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageDestroy(this.l, null);
        }
        C987603mp c987603mp = this.o;
        if (c987603mp != null) {
            EventCenter.unregisterJsEventSubscriber("campaign.updateTopTabBarColor", c987603mp);
        }
        C2310031FNm geckoUpdateListener = this.P;
        C2310041FNn updateSettingFinishListener = this.Q;
        Intrinsics.checkNotNullParameter(geckoUpdateListener, "geckoUpdateListener");
        Intrinsics.checkNotNullParameter(updateSettingFinishListener, "updateSettingFinishListener");
        GeckoGlobalManager.unregisterGeckoUpdateListener(geckoUpdateListener);
        ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
        if (settingsService != null) {
            settingsService.unRegisterUpdateSettingFinishHandlerWithKey(ILuckyDogCommonSettingsService.Channel.STATIC, updateSettingFinishListener);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (R) {
            MemoryMonitorManager memoryMonitorManager = MemoryMonitorManager.INSTANCE;
            memoryMonitorManager.getClass();
            if (MemoryMonitorManager.LJFF() && MemoryMonitorManager.LIZLLL > 0) {
                int i = MemoryMonitorManager.LJII.LIZ;
                if (i != 0) {
                    if (i == 1) {
                        memoryMonitorManager.LIZJ(true);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delay ");
                    sb.append(MemoryMonitorManager.LJII.LIZIZ);
                    sb.append(" to record feed tab endtime memory");
                    ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb));
                    MemoryMonitorManager.LJI = ((ScheduledThreadPoolExecutor) ThreadPoolUtils.LIZ.getValue()).schedule(new Runnable() { // from class: X.1FNt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MemoryMonitorManager memoryMonitorManager2 = MemoryMonitorManager.INSTANCE;
                            int i2 = MemoryMonitorManager.LIZLLL;
                            memoryMonitorManager2.getClass();
                            MemoryMonitorManager.LJII(i2, MemoryMonitorManager.LJ(), "feed_tab");
                        }
                    }, MemoryMonitorManager.LJII.LIZIZ * 1000, TimeUnit.MILLISECONDS);
                }
            }
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onResume isUserVisibleSwitchOn=");
        sb2.append(CV());
        sb2.append(" userVisibleHint=");
        sb2.append(getUserVisibleHint());
        campaignLogger.i("FeedTabCampaignFragment", StringBuilderCache.release(sb2));
        this.f12735J = true;
        if (CV() && !getUserVisibleHint()) {
            return;
        }
        EV();
    }

    public final void EV() {
        boolean z;
        boolean z2;
        String str;
        BulletContainerView bulletContainerViewLJIIZILJ;
        AtomicBoolean atomicBooleanLIZIZ;
        String redirectSchema;
        AtomicBoolean atomicBooleanLIZIZ2;
        C2310121FNv c2310121FNv;
        BulletContainerView bulletContainerViewLJIIZILJ2;
        String redirectSchema2;
        if (this.I && this.f12735J) {
            z = true;
        } else {
            z = false;
        }
        if (this.H != z || R) {
            if (!z && !R) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.H = z2;
            if (z2) {
                str = "true";
            } else {
                str = "false";
            }
            Npth.addTag("ug_activity_showing", str);
            if (this.H) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshPageShowState. actID:");
                sb.append(this.p);
                sb.append(" onPageShow");
                campaignLogger.d("FeedTabCampaignFragment", StringBuilderCache.release(sb));
                C2310121FNv c2310121FNv2 = this.L;
                if (c2310121FNv2 != null) {
                    c2310121FNv2.LJIILLIIL();
                }
                if (this.M) {
                    if (this.w) {
                        redirectSchema2 = C1157360g79.LIZ().getRedirectSchema(this.l);
                    } else {
                        redirectSchema2 = this.l;
                    }
                    ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class);
                    if (iLuckyDogContainerLifeCycleListener != null) {
                        iLuckyDogContainerLifeCycleListener.onPageShow(redirectSchema2, null);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPageShow originSchema:");
                    sb2.append(this.l);
                    sb2.append(",redirectSchema:");
                    sb2.append(redirectSchema2);
                    campaignLogger.d("FeedTabCampaignFragment", StringBuilderCache.release(sb2));
                }
                C2310121FNv c2310121FNv3 = this.L;
                if (c2310121FNv3 != null && (atomicBooleanLIZIZ2 = c2310121FNv3.LIZIZ()) != null && !atomicBooleanLIZIZ2.getAndSet(true) && (c2310121FNv = this.L) != null && (bulletContainerViewLJIIZILJ2 = c2310121FNv.LJIIZILJ()) != null) {
                    bulletContainerViewLJIIZILJ2.onOpen();
                }
            } else {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("refreshPageShowState. actID:");
                sb3.append(this.p);
                sb3.append(" onPageHide");
                campaignLogger2.d("FeedTabCampaignFragment", StringBuilderCache.release(sb3));
                C2310121FNv c2310121FNv4 = this.L;
                if (c2310121FNv4 != null) {
                    c2310121FNv4.LJIIJJI();
                }
                if (this.M) {
                    if (this.w) {
                        redirectSchema = C1157360g79.LIZ().getRedirectSchema(this.l);
                    } else {
                        redirectSchema = this.l;
                    }
                    ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener2 = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class);
                    if (iLuckyDogContainerLifeCycleListener2 != null) {
                        iLuckyDogContainerLifeCycleListener2.onPageHide(redirectSchema, null);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onPageHide originSchema:");
                    sb4.append(this.l);
                    sb4.append(",redirectSchema:");
                    sb4.append(redirectSchema);
                    campaignLogger2.d("FeedTabCampaignFragment", StringBuilderCache.release(sb4));
                }
                C2310121FNv c2310121FNv5 = this.L;
                if (c2310121FNv5 != null && (atomicBooleanLIZIZ = c2310121FNv5.LIZIZ()) != null) {
                    atomicBooleanLIZIZ.set(false);
                }
                C2310121FNv c2310121FNv6 = this.L;
                if (c2310121FNv6 != null && (bulletContainerViewLJIIZILJ = c2310121FNv6.LJIIZILJ()) != null) {
                    bulletContainerViewLJIIZILJ.onClose();
                }
            }
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL != null) {
                iLuckyDogServiceProviderLJIILJJIL.LIZLLL(this.H);
            }
            R = false;
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.G = interfaceC202449143g;
    }

    @Override // X.C1FO4
    public final void Zw(final boolean z) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FNj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLongValue;
                if (this.a.D.compareAndSet(true, false)) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("actID = ");
                    sb.append(this.a.p);
                    sb.append(" notifyRefreshFinish. success=");
                    sb.append(z);
                    campaignLogger.d("FeedTabCampaignFragment", StringBuilderCache.release(sb));
                    FeedTabCampaignFragment feedTabCampaignFragment = this.a;
                    if (feedTabCampaignFragment.C) {
                        feedTabCampaignFragment.C = false;
                        InterfaceC202449143g interfaceC202449143g = feedTabCampaignFragment.G;
                        if (interfaceC202449143g != null) {
                            interfaceC202449143g.onRefreshFinish();
                        }
                    }
                    ThreadUtils.LIZ((Runnable) this.a.F.getValue());
                    Task.delay(200L).continueWithTask((Continuation<Void, Task<TContinuationResult>>) new Continuation() { // from class: X.0LjG
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            EventBusWrapper.post(new C20222813xn());
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                } else {
                    CampaignLogger.INSTANCE.w("FeedTabCampaignFragment", "notifyRefreshFinish. page is not refreshing");
                    C1BUW.LIZIZ.LIZLLL(ActivityTopicTabServiceImpl.LJJIII().LJJIFFI(this.a.f12737m));
                }
                FeedTabCampaignFragment feedTabCampaignFragment2 = this.a;
                String currentChannel = feedTabCampaignFragment2.y;
                Intrinsics.checkNotNullParameter(currentChannel, "currentChannel");
                Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("luckycat_gecko_root_dir", "5732db7721bbec6f51a3dde6714837a2", currentChannel);
                if (latestChannelVersion != null) {
                    jLongValue = latestChannelVersion.longValue();
                } else {
                    jLongValue = 0;
                }
                feedTabCampaignFragment2.x = jLongValue;
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyRefresh finish gecko=");
                sb2.append(this.a.x);
                campaignLogger2.d("FeedTabHotReload", StringBuilderCache.release(sb2));
            }
        });
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C2310121FNv c2310121FNv = this.L;
        if (c2310121FNv != null) {
            c2310121FNv.onConfigurationChanged(newConfig);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageStop: isTriggeredByNav:");
        sb.append(z);
        campaignLogger.i("FeedTabCampaignFragment", StringBuilderCache.release(sb));
        C2310121FNv c2310121FNv = this.L;
        if (c2310121FNv != null) {
            c2310121FNv.LIZ();
        }
        this.I = false;
        EV();
        CampaignShakeServiceImpl.LJ().LIZJ();
    }

    @Override // X.InterfaceC2309411FLc
    public final void k1(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主架构更新schema ");
        sb.append(schema);
        campaignLogger.d("FeedTabCampaignFragment", StringBuilderCache.release(sb));
        this.l = schema;
        C2310121FNv c2310121FNv = this.L;
        if (c2310121FNv != null) {
            c2310121FNv.k1(schema);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1FNp] */
    @Override // X.C1FO4
    public final void U4(Uri uri) {
        T t2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                String queryParameter = uri.getQueryParameter("top_bar_color");
                if (queryParameter != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(queryParameter);
                    this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                callResult.value = t2;
            }
            callScope.getCallResult();
            String queryParameter2 = uri.getQueryParameter("main_scroll_view");
            if (queryParameter2 != null) {
                this.r = queryParameter2;
            }
            String queryParameter3 = uri.getQueryParameter("sliding_gradient_height");
            if (queryParameter3 != null && queryParameter3.length() > 0) {
                this.s = RangesKt___RangesKt.coerceAtLeast(1, Integer.parseInt(queryParameter3));
            }
            if (this.N == null) {
                this.N = new C1FO8() { // from class: X.1FNp
                    @Override // X.C1FO8
                    public final void LIZ(int i, int i2) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onScrollChanged() called with: scrollX = [");
                        sb2.append(i);
                        sb2.append("], scrollY = [");
                        sb2.append(i2);
                        sb2.append(']');
                        campaignLogger.v("FeedTabCampaignFragment", StringBuilderCache.release(sb2));
                        int colorWithAlpha = ColorUtil.getColorWithAlpha(i2 / r1.s, this.LIZ.q);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onScrollChanged(). setTopBar color as ");
                        sb3.append(Integer.toHexString(colorWithAlpha));
                        campaignLogger.v("FeedTabCampaignFragment", StringBuilderCache.release(sb3));
                        View view = this.LIZ.K;
                        if (view != null) {
                            view.setBackgroundColor(colorWithAlpha);
                        }
                    }
                };
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.fee46.fee69", "atopbarcolhan", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageResume: isTriggeredByNav:");
        sb.append(z);
        sb.append(" isUserVisibleSwitchOn=");
        sb.append(CV());
        sb.append(" userVisibleHint=");
        sb.append(getUserVisibleHint());
        campaignLogger.i("FeedTabCampaignFragment", StringBuilderCache.release(sb));
        this.I = true;
        if (CV() && !getUserVisibleHint()) {
            return;
        }
        EV();
        CampaignShakeServiceImpl.LJ().LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    @Override // X.C1FO4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void YA(java.lang.String r9) throws java.io.UnsupportedEncodingException {
        /*
            r8 = this;
            android.net.Uri r1 = android.net.Uri.parse(r9)
            java.lang.String r0 = "channel"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L2e
            int r1 = r0.length()
            if (r1 <= 0) goto L2e
        L12:
            r8.y = r0
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "currentChannel="
            r1.append(r0)
            java.lang.String r0 = r8.y
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FeedTabHotReload"
            r2.i(r0, r1)
            return
        L2e:
            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader r2 = com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader.INSTANCE
            java.lang.String r1 = "BDUG_BID"
            java.lang.String r0 = "default_bid"
            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService r0 = r2.with(r1, r0)
            com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel r0 = r0.parseChannelBundle(r9)
            if (r0 == 0) goto L4b
            java.lang.String r0 = r0.getChannel()
            if (r0 == 0) goto L4b
            int r1 = r0.length()
            if (r1 <= 0) goto L4b
            goto L12
        L4b:
            java.lang.String r0 = "UTF-8"
            java.lang.String r2 = java.net.URLDecoder.decode(r9, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r3 = "//"
            r4 = 0
            r6 = 6
            r7 = 0
            r5 = r4
            int r1 = kotlin.text.StringsKt.indexOf$default(r2, r3, r4, r5, r6, r7)
            if (r1 <= 0) goto L8b
            int r0 = r2.length()
            if (r1 >= r0) goto L8b
            int r0 = r1 + 1
            java.lang.String r2 = r2.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r0 = "/"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r4 = 0
            r5 = r4
            java.util.List r2 = kotlin.text.StringsKt.split$default(r2, r3, r4, r5, r6, r7)
            int r1 = r2.size()
            r0 = 7
            if (r1 <= r0) goto L8b
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L12
        L8b:
            java.lang.String r0 = ""
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment.YA(java.lang.String):void");
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        boolean z2;
        if (!this.D.compareAndSet(false, true)) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRefresh. is refreshing! isTriggeredByNav=");
            sb.append(z);
            campaignLogger.w("FeedTabCampaignFragment", StringBuilderCache.release(sb));
            return false;
        }
        if (z && !this.C) {
            this.C = true;
            InterfaceC202449143g interfaceC202449143g = this.G;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onRefreshStartManually();
            }
        }
        ThreadUtils.LIZJ(((Number) this.E.getValue()).longValue(), (Runnable) this.F.getValue());
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryRefresh START, actID:");
        sb2.append(this.p);
        sb2.append(", isTriggeredByNav=");
        sb2.append(z);
        campaignLogger2.d("FeedTabCampaignFragment", StringBuilderCache.release(sb2));
        C2310121FNv c2310121FNv = this.L;
        if (c2310121FNv != null && c2310121FNv.LJIILIIL(false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("actID:");
            sb3.append(this.p);
            sb3.append(" tryRefresh SUCCESS");
            campaignLogger2.d("FeedTabCampaignFragment", StringBuilderCache.release(sb3));
            return true;
        }
        ThreadUtils.LIZ((Runnable) this.F.getValue());
        this.D.set(false);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("actID:");
        sb4.append(this.p);
        sb4.append(" tryRefresh FAILED");
        campaignLogger2.d("FeedTabCampaignFragment", StringBuilderCache.release(sb4));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String title;
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        MemoryMonitorManager memoryMonitorManager = MemoryMonitorManager.INSTANCE;
        String schema = this.l;
        memoryMonitorManager.getClass();
        Intrinsics.checkNotNullParameter(schema, "schema");
        boolean z = false;
        if (MemoryMonitorManager.LJFF() && MemoryMonitorManager.LJI(schema)) {
            ALog.d("MemoryMonitorManager", "record feed tab memory");
            if (MemoryMonitorManager.LIZLLL != 0) {
                MemoryMonitorManager.LIZIZ(false);
            }
            MemoryMonitorManager.LJIIIIZZ(schema);
        }
        super.onCreate(bundle);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("FeedTabCampaignFragment", "onCreate: ");
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            int i = this.z;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            iLuckyDogServiceProviderLJIILJJIL.LIZIZ(C1106230emg.LIZ(i, appContextManager.getApplicationContext()), C1106230emg.LIZ(BV(), appContextManager.getApplicationContext()), 0);
        }
        ActivityChangeMonitor activityChangeMonitor = (ActivityChangeMonitor) this.A.getValue();
        if (activityChangeMonitor != null) {
            Object listener = this.B.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            synchronized (activityChangeMonitor.LIZIZ) {
                if (!activityChangeMonitor.LIZIZ.contains(listener)) {
                    activityChangeMonitor.LIZIZ.add(listener);
                }
            }
        }
        if (SettingsManager.getInstance().getIntValue("ug_container_memory_reclamation_switch_in_feed_tab", 1) == 1) {
            z = true;
        }
        this.M = z;
        if (z && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageCreated(this.l, null);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
            String strLJIIIIZZ = iActivityTopicTabServiceLJJIII.LJIIIIZZ(this.f12737m);
            ActivityTabBarConfig activityTabBarConfigLJII = iActivityTopicTabServiceLJJIII.LJII(this.f12737m);
            if (activityTabBarConfigLJII == null || (title = activityTabBarConfigLJII.getTitle()) == null) {
                title = "";
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLJIIIIZZ) && StringUtilsKt.isNonNullOrEmpty(title)) {
                arguments.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "homepage_event");
                arguments.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_ACTIVITY_ID", strLJIIIIZZ);
                arguments.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_ACTIVITY_TAB_NAME", title);
                arguments.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_ACTIVITY_TAB_TYPE", "homepage_activity");
            }
        }
        C987603mp c987603mp = this.o;
        if (c987603mp != null) {
            EventCenter.registerJsEventSubscriber("campaign.updateTopTabBarColor", c987603mp);
            campaignLogger.i("FeedTabCampaignFragment", "success add event observer");
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            this.f12736O = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.Cl1(this, new AObserverS276S0100000_50(this, 3));
            }
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C2310121FNv flowerBulletCampaignView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("FeedTabCampaignFragment", "onCreateView: ");
        if (getContext() == null) {
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        if (getActivity() == null) {
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        C2310121FNv c2310121FNv = this.L;
        if (c2310121FNv != null) {
            c2310121FNv.onDestroy();
        }
        String strLIZ = this.l;
        String containerType = this.n;
        String tabId = this.f12737m;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(containerType, CampaignContainerType.TYPE_FLOWER.getType())) {
            if (strLIZ != null) {
                strLIZ = C602102Gi.LIZ(strLIZ);
            }
            flowerBulletCampaignView = new FlowerBulletCampaignView(strLIZ, this, tabId);
        } else if (Intrinsics.areEqual(containerType, CampaignContainerType.TYPE_ANNIE.getType())) {
            flowerBulletCampaignView = new C2310141FNx(strLIZ, this);
        } else {
            if (strLIZ != null) {
                strLIZ = C602102Gi.LIZ(strLIZ);
            }
            flowerBulletCampaignView = new FlowerBulletCampaignView(strLIZ, this, tabId);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        FeedTabCampaignHelper feedTabCampaignHelper = this.f12738t;
        if (feedTabCampaignHelper != null) {
            flowerBulletCampaignView.LJII(feedTabCampaignHelper);
        }
        Context context2 = frameLayout.getContext();
        Intrinsics.checkNotNull(context2);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        View viewLJIILL = flowerBulletCampaignView.LJIILL(activity, context2);
        if (viewLJIILL != null) {
            frameLayout.addView(viewLJIILL);
        }
        campaignLogger.d("FeedTabHotReload", "registerTabReloadListener");
        FV();
        C2310031FNm geckoUpdateListener = this.P;
        C2310041FNn updateSettingFinishListener = this.Q;
        Intrinsics.checkNotNullParameter(geckoUpdateListener, "geckoUpdateListener");
        Intrinsics.checkNotNullParameter(updateSettingFinishListener, "updateSettingFinishListener");
        GeckoGlobalManager.registerGeckoUpdateListener(geckoUpdateListener);
        ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
        if (settingsService != null) {
            settingsService.registerUpdateSettingFinishHandler(ILuckyDogCommonSettingsService.Channel.STATIC, updateSettingFinishListener);
        }
        this.L = flowerBulletCampaignView;
        Context context3 = frameLayout.getContext();
        Intrinsics.checkNotNull(context3);
        View view = new View(context3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, BV());
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        this.K = view;
        frameLayout.addView(view);
        return frameLayout;
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.1FNm] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.1FNn] */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.03mp] */
    public FeedTabCampaignFragment(String schema, String mTabId, String containerType) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mTabId, "mTabId");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.l = schema;
        this.f12737m = mTabId;
        this.n = containerType;
        this.p = "";
        this.r = "";
        this.s = 150;
        this.v = LazyKt__LazyJVMKt.lazy((FeedTabCampaignFragment$isUserVisibleSwitchOn$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment$isUserVisibleSwitchOn$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (SettingsManager.getInstance().getIntValue("feed_tab_user_visible_switch", 1) != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("campaign_container_state_change_redirect_schema", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.ex.fra22", "enausred1sc", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.w = booleanValue;
        this.y = "";
        try {
            Uri uri = Uri.parse(this.l);
            String queryParameter = uri.getQueryParameter("ug_activity_id");
            this.p = queryParameter != null ? queryParameter : "";
            Intrinsics.checkNotNull(uri);
            U4(uri);
            this.o = new JsEventSubscriber() { // from class: X.03mp
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    String strAsString;
                    XDynamic xDynamic;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null && (xDynamic = params.get("color")) != null) {
                        strAsString = xDynamic.asString();
                    } else {
                        strAsString = null;
                    }
                    CampaignLogger.INSTANCE.i("FeedTabCampaignFragment", O.C("receive update top bar color event, color is ", strAsString));
                    if (strAsString != null && strAsString.length() != 0) {
                        try {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strAsString);
                            View view = this.a.K;
                            if (view != null) {
                                view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                            this.a.q = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.fee46.FeedTabCampaignFragment$2", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                            CampaignLogger.INSTANCE.e("FeedTabCampaignFragment", "error when parse color");
                        }
                    }
                }
            };
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.fee46.fee69", "<i", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("FeedTabCampaignFragment", "exception when parse schema: " + e + " ,schema error " + this.l);
        }
        if (Intrinsics.areEqual(CampaignContainerType.TYPE_ANNIE.getType(), this.n)) {
            FeedTabCampaignHelper feedTabCampaignHelper = new FeedTabCampaignHelper(getContext(), this.l, this.n, XP0(), this.f12737m);
            this.f12738t = feedTabCampaignHelper;
            feedTabCampaignHelper.LJIILIIL();
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("FeedTabCampaignFragment", "Init. actId=" + this.p + ", schema=" + this.l);
        campaignLogger.i("FeedTabCampaignFragment", "Init. scrollViewName=" + this.r + ", slidingGradientHeight=" + this.s + ", topBarColor=" + this.q);
        this.z = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(648));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 207));
        this.D = new AtomicBoolean(false);
        this.E = LazyKt__LazyJVMKt.lazy((FeedTabCampaignFragment$pageRefreshTimeoutMills$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment$pageRefreshTimeoutMills$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                int intValue = 8;
                try {
                    intValue = SettingsManager.getInstance().getIntValue("xtab_campaign_page_refresh_timeout", 8);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.xt.set1.xta6", "gtim2sec8", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "XTabCampaignPage_Frag", "getTimeoutMills -> error. " + e2.getStackTrace());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                return Long.valueOf(timeUnit.toMillis(intValue));
            }
        });
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 208));
        this.P = new GeckoUpdateListener() { // from class: X.1FNm
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                Intrinsics.checkNotNullParameter(updatePackage, "updatePackage");
                if (Intrinsics.areEqual(updatePackage.getChannel(), this.LIZ.y)) {
                    CampaignLogger.INSTANCE.d("FeedTabHotReload", "on gecko update");
                    FeedTabCampaignFragment feedTabCampaignFragment = this.LIZ;
                    C2310011FNk.LIZIZ(feedTabCampaignFragment.L, feedTabCampaignFragment.u, feedTabCampaignFragment.y, feedTabCampaignFragment.x, feedTabCampaignFragment.H, Long.valueOf(j));
                }
            }
        };
        this.Q = new IUpdateSettingFinishListener() { // from class: X.1FNn
            @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener
            public final void onUpdateSettingFinish(ILuckyDogCommonSettingsService.Channel channel, boolean z) {
                if (this.LIZ.FV()) {
                    CampaignLogger.INSTANCE.d("FeedTabHotReload", "on static settings update");
                    FeedTabCampaignFragment feedTabCampaignFragment = this.LIZ;
                    C2310011FNk.LIZIZ(feedTabCampaignFragment.L, feedTabCampaignFragment.u, feedTabCampaignFragment.y, feedTabCampaignFragment.x, feedTabCampaignFragment.H, null);
                }
            }
        };
    }
}
