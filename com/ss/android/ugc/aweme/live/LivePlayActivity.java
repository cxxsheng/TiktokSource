package com.ss.android.ugc.aweme.live;

import O.O;
import X.ActivityC1302960jtz;
import X.BinderC280170Ark;
import X.C04K2;
import X.C04O0;
import X.C04O1;
import X.C04ZY;
import X.C063V;
import X.C063W;
import X.C06AB;
import X.C071K;
import X.C071L;
import X.C073F;
import X.C0N33;
import X.C0TS6;
import X.C0ZUU;
import X.C1005980cAz;
import X.C1089130eL6;
import X.C1131504Ny;
import X.C1220930hlg;
import X.C1228100hxF;
import X.C1228120hxH;
import X.C1271850j5o;
import X.C1289400jY7;
import X.C1301940jsL;
import X.C1314670kCs;
import X.C1320800kMl;
import X.C1409160mfH;
import X.C1546660qF3;
import X.C156R;
import X.C16EX;
import X.C1ENK;
import X.C1EWD;
import X.C215293197g;
import X.C2266791DhC;
import X.C2266951DhS;
import X.C2268051DjE;
import X.C276370Alc;
import X.C445490HSe;
import X.C624702Pa;
import X.C787810Uoa;
import X.C912940Zkv;
import X.C919490ZvU;
import X.C919510ZvW;
import X.C922000ZzX;
import X.C926750a7C;
import X.C927800a8t;
import X.C930890aDs;
import X.C937480aOV;
import X.C937580aOf;
import X.C939450aRg;
import X.C997103oM;
import X.InterfaceC1128604Mv;
import X.InterfaceC1489005lV;
import X.InterfaceC20520815Bj;
import X.InterfaceC278830Apa;
import X.InterfaceC282640Avj;
import X.InterfaceC714370RtQ;
import Y.ACListenerS59S0200000_48;
import Y.AConsumerS136S0100000_49;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.event.JumpFromOutsideLiveAdEvent;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.livesdk.impl.liveentrance.liveminimize.LiveMinimizeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import com.ss.android.ugc.aweme.live.experiments.LiveFrameLayoutOpt;
import com.ss.android.ugc.aweme.live.experiments.LiveRelativeLayoutOpt;
import com.ss.android.ugc.aweme.live.experiments.MallGulEnterFromMergeExp;
import com.ss.android.ugc.aweme.live.multitab.LiveRoomPagerAdapter;
import com.ss.android.ugc.aweme.live.multitab.MultiTabEmptyTipView;
import com.ss.android.ugc.aweme.live.multitab.MultiTabPageFragment;
import com.ss.android.ugc.aweme.live.multitab.tabview.InnerDrawTopTabView;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.multitask.LivePlayShadowActivity;
import com.ss.android.ugc.aweme.live.ui.LiveSimpleToast;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LivePlayActivity extends ActivityC1302960jtz implements InterfaceC20520815Bj, InterfaceC1489005lV, C1ENK, InterfaceC1128604Mv {
    public static long Q;
    public static final /* synthetic */ int R = 0;
    public Rect d;
    public Fragment f;
    public InterfaceC282640Avj g;
    public LiveRoomPagerAdapter h;
    public ViewPager2 i;
    public InnerDrawTopTabView j;
    public FrameLayout k;
    public MultiTabEmptyTipView l;
    public C939450aRg p;
    public LiveSimpleToast y;
    public FrameLayout z;
    public C1228120hxH e = new C1228120hxH();

    /* renamed from: m, reason: collision with root package name */
    public boolean f11015m = false;
    public String n = "";
    public final CompositeDisposable o = new CompositeDisposable();
    public ActivityResultListener q = null;
    public final List<InterfaceC714370RtQ> r = new LinkedList();
    public boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11016t = false;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public final InterfaceC278830Apa A = (InterfaceC278830Apa) C927800a8t.b.LIZ(LiveMinimizeService.class);
    public boolean B = false;
    public boolean C = false;
    public String D = "";
    public String E = "";
    public Bundle F = new Bundle();
    public Long G = 0L;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J, reason: collision with root package name */
    public C1220930hlg f11013J = null;
    public boolean K = false;
    public Bitmap L = null;
    public Long M = null;
    public final C1005980cAz N = new C1005980cAz();

    /* renamed from: O, reason: collision with root package name */
    public C04O0 f11014O = null;
    public final C2266791DhC P = new C073F() { // from class: X.1DhC
        @Override // X.C073F
        public final void LIZ(long j, String str) {
            if (this.LIZ.F != null && !TextUtils.isEmpty(str)) {
                long j2 = this.LIZ.F.getLong("live.intent.extra.ITEM_ID", 0L);
                if (Live.getService() != null && j2 > 0 && j2 == j && this.LIZ.F.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
                    this.LIZ.F.putString("live.intent.extra.VIDEO_MODEL", str);
                    Live.getService().getReplayPlayService().LIZ(j2, this.LIZ.F);
                    ILiveService service = Live.getService();
                    LivePlayActivity livePlayActivity = this.LIZ;
                    service.prepareReplayPlayer(str, livePlayActivity, livePlayActivity.F);
                }
            }
        }
    };

    @Override // X.C1ENK
    public final void LJJLIIIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C1ENK
    public final void y(String str) {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean enableUIRefreshMonitor() {
        if (this.C) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public final Window getWindow() {
        return super.getWindow();
    }

    @Override // X.InterfaceC1128604Mv
    public final void hideLoading() {
        C939450aRg c939450aRg = this.p;
        if (c939450aRg != null) {
            c939450aRg.LIZIZ();
        }
    }

    @Override // X.InterfaceC1128604Mv
    public final void z0() {
        C939450aRg c939450aRg = this.p;
        if (c939450aRg != null) {
            c939450aRg.LIZ();
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        AssetManager assetManagerLIZIZ = C1220930hlg.LIZIZ(this.f11013J);
        if (assetManagerLIZIZ != null) {
            return assetManagerLIZIZ;
        }
        return super.getAssets();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resourcesLIZLLL = C1220930hlg.LIZLLL(this.f11013J);
        if (resourcesLIZLLL != null) {
            return resourcesLIZLLL;
        }
        return super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme themeLJ = C1220930hlg.LJ(this.f11013J);
        if (themeLJ != null) {
            return themeLJ;
        }
        return super.getTheme();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        C1EWD.LIZJ(4, "LivePlayActivity_memory", "onLowMemory");
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C215293197g.LIZIZ.LJJJI().LJI();
        C787810Uoa.LIZ(hashCode());
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        M4();
        C215293197g.LIZIZ.LJJJI().LJFF();
        C787810Uoa.LIZIZ(hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (k4() != null) {
            k4().getRealAction().onUserLeaveHint();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean useImmerseMode() {
        if (C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            return false;
        }
        return true;
    }

    public final void v4() {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        Pair<Bitmap, Integer> bitmapV2;
        Long l = this.M;
        if (l != null && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(l.longValue(), false)) != null && (bitmapV2 = iLivePlayerClientCurPlayer.getBitmapV2()) != null) {
            this.L = bitmapV2.getFirst();
        }
    }

    public final void H4() {
        ViewPager2 viewPager2 = this.i;
        if (viewPager2 != null) {
            LiveRoomPagerAdapter liveRoomPagerAdapter = this.h;
            if (liveRoomPagerAdapter != null) {
                viewPager2.unregisterOnPageChangeCallback(liveRoomPagerAdapter.e);
                this.h = null;
            }
            this.i.setAdapter(null);
            this.i.setVisibility(8);
            this.i = null;
        }
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final String getEnterMethod() {
        if (getIntent() == null || GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params") == null || GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params").getBundle("live.intent.extra.ENTER_LIVE_EXTRA") == null) {
            return "";
        }
        return GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params").getBundle("live.intent.extra.ENTER_LIVE_EXTRA").getString("enter_method", "");
    }

    public final String j4() {
        if (getIntent() != null && GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params") != null && GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params").getBundle("live.intent.extra.ENTER_LIVE_EXTRA") != null) {
            return GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params").getBundle("live.intent.extra.ENTER_LIVE_EXTRA").getString("enter_from_merge");
        }
        return "";
    }

    public final InterfaceC282640Avj k4() {
        LiveRoomPagerAdapter liveRoomPagerAdapter;
        MultiTabPageFragment multiTabPageFragment;
        C926750a7C c926750a7C;
        C926750a7C c926750a7C2;
        InterfaceC282640Avj interfaceC282640Avj = this.g;
        if (interfaceC282640Avj == null) {
            if (!this.B || this.i == null || (liveRoomPagerAdapter = this.h) == null || (multiTabPageFragment = liveRoomPagerAdapter.d.c) == null || (c926750a7C = multiTabPageFragment.k) == null || c926750a7C.getCurrentFragment() == null || (c926750a7C2 = this.h.d.c.k) == null) {
                return null;
            }
            return c926750a7C2.getCurrentFragment();
        }
        return interfaceC282640Avj;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (!TextUtils.isEmpty(this.D) && !TextUtils.isEmpty(this.E) && TextUtils.equals("bottom_bar", this.E)) {
            this.G = Long.valueOf(SystemClock.elapsedRealtime());
        }
        EventBusWrapper.register(this);
        this.H = false;
        if (getIntent() != null) {
            this.I = IndependentTaskManager.LIZIZ(getIntent(), "onStart");
        }
    }

    public final void t4() {
        if (getIntent() != null) {
            long longExtra = getIntent().getLongExtra("current_room_id", 0L);
            boolean booleanExtra = getIntent().getBooleanExtra("has_page_slide", false);
            if (longExtra > 0 && booleanExtra) {
                LiveHostOuterService.LJ().LJJJJJ(longExtra);
            }
        }
    }

    public final void c4() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        C1314670kCs.LIZIZ(this);
        if (C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZLLL()) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024 | iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & (-1025));
    }

    public final boolean o4() {
        if (this.u) {
            return false;
        }
        List listAsList = Arrays.asList(((String) MallGulEnterFromMergeExp.LIZ.getValue()).split(Constants.ACCEPT_TIME_SEPARATOR_SP));
        if (TextUtils.isEmpty(this.D) || TextUtils.isEmpty(this.E) || !TextUtils.equals("h5", this.E) || listAsList.size() <= 0 || !listAsList.contains(this.D)) {
            return false;
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        MultiTabPageFragment multiTabPageFragment;
        Fragment fragment;
        C04ZY c04zy;
        if (SearchBackServiceImpl.LIZJ().LIZ(this)) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.f;
        if ((activityResultCaller instanceof C04ZY) && !((C04ZY) activityResultCaller).onBackPressed()) {
            super.onBackPressed();
        }
        LiveRoomPagerAdapter liveRoomPagerAdapter = this.h;
        if (liveRoomPagerAdapter != null && this.B && (multiTabPageFragment = liveRoomPagerAdapter.d.c) != null) {
            C926750a7C c926750a7C = multiTabPageFragment.k;
            if (c926750a7C == null || (((fragment = c926750a7C.j) != null && !fragment.isAdded()) || (c04zy = (C04ZY) c926750a7C.j) == null || !c04zy.onBackPressed())) {
                super.onBackPressed();
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (!TextUtils.isEmpty(this.D) && !TextUtils.isEmpty(this.E) && TextUtils.equals("bottom_bar", this.E) && this.G.longValue() > 0) {
            C1320800kMl.LIZ.LIZ(SystemClock.elapsedRealtime() - this.G.longValue(), this.D, BottomBarName.SHOW.getNameValue());
        }
        EventBusWrapper.unregister(this);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv24", "com_ss_android_ugc_aweme_live_LivePlayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void J4() {
        C919510ZvW c919510ZvW = C919510ZvW.LJFF;
        if (C919490ZvU.LIZ().LIZLLL() == 2 && this.i.getChildCount() > 0) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, 0) instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, 0);
                if (recyclerView.getLayoutManager() != null && this.h != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recyclerView child count:");
                    sb.append(recyclerView.getLayoutManager().getChildCount());
                    C1EWD.LIZJ(4, "LivePlayActivity", StringBuilderCache.release(sb));
                    int childCount = recyclerView.getLayoutManager().getChildCount();
                    int i = this.h.h;
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = recyclerView.getLayoutManager().getChildAt(i2);
                        if (childAt != null && recyclerView.getLayoutManager().getPosition(childAt) != i) {
                            arrayList.add(childAt);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        recyclerView.getLayoutManager().removeView((View) it.next());
                    }
                }
            }
        }
    }

    public final void M4() {
        boolean z;
        int iLIZ = C2268051DjE.LIZ();
        boolean z2 = true;
        if (iLIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        C071L c071l = C071K.LIZJ;
        c071l.LIZ().LIZJ(iLIZ, z);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        if (C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZ();
            if (C2268051DjE.LIZ() != 0) {
                z2 = false;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                if (z2) {
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                    Window window = getWindow();
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    getWindow().setStatusBarColor(0);
                } else {
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-1025));
                    Window window2 = getWindow();
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
                    getWindow().setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                }
                if ((this.f11016t || this.v) && !this.w && !this.x) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.transparent));
                    return;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstBGInverse));
                    return;
                }
            }
            return;
        }
        if (!C1546660qF3.LIZJ(this)) {
            LiveHostOuterService.LJ().LIZJ(this);
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
            return;
        }
        if ((this.f11016t || this.v) && !this.w && !this.x) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.transparent));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstBGInverse));
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        H4();
        C071K.LIZJ.LIZ().LIZIZ();
        String stringExtra = getIntent().getStringExtra("player_tag");
        if (stringExtra != null && TTLiveService.getLiveService() != null) {
            Live.getService().stopAndRecycleRoomPlayer(stringExtra);
        }
        if (Live.getService() != null) {
            Live.getService().getLiveGiftPlayControllerManager().release(hashCode());
            if (this.F != null) {
                Live.getService().unregisterPreRequestListener(Long.valueOf(this.F.getLong("live.intent.extra.ITEM_ID", 0L)));
            }
            if (this.F != null) {
                Live.getService().unregisterReplayPreRequestListener(Long.valueOf(this.F.getLong("live.intent.extra.ITEM_ID", 0L)));
            }
            Live.getService().releaseAllPreparedReplayPlayer(this);
            if (Live.getService().getReplayPlayService() != null && Live.getService().getReplayPlayService().LIZJ() != null) {
                Live.getService().getReplayPlayService().LIZJ().release();
            }
            if (Live.getService().getWidgetLiveService() != null) {
                Live.getService().getWidgetLiveService().clearWidgetCache();
            }
        }
        this.o.clear();
        if (this.f11016t) {
            EventBusWrapper.post(new C922000ZzX(true));
        }
        C787810Uoa.LJ(hashCode(), ConvertPageType.LIVE_PAGE);
        try {
            if (SettingsManager.getInstance().getBooleanValue("live_ImmersionBar_memory_leak_fix", true)) {
                ImmersionBar.with(this).destroy();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv24", "odes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (Live.getService() != null && ((Boolean) Live.getService().getLiveSettingValue("live_multi_scene_inner_draw_preload_handle_mem_leak", Boolean.FALSE)).booleanValue()) {
            this.F = null;
        }
        l4(Boolean.FALSE, null, 0L);
        E4(GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params"), "playActivity$onDestroy");
        C1220930hlg.LJIIJJI(this.f11013J);
        Iterator<C063W> it = C063V.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJZLJL();
        }
        C1131504Ny.LIZ(this.f11014O);
        if (o4()) {
            C0N33.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.LivePlayActivity.finish():void");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.q = activityResultListener;
    }

    public static void q4(LivePlayActivity livePlayActivity) {
        livePlayActivity.t4();
        super.finish();
    }

    @Override // android.view.ContextThemeWrapper
    public final void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
        C1220930hlg.LJIIIZ(this.f11013J);
    }

    public final void n4(Configuration configuration) {
        if (configuration.orientation == 2) {
            C1314670kCs.LIZ(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 2048);
            return;
        }
        c4();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent(C1089130eL6 c1089130eL6) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live_preview_show", c1089130eL6.LIZ, "com.ss.android.ugc.aweme.live.LivePlayActivity", "com.ss.android.ugc.aweme.live.LivePlayActivity", "onEvent", "(Lcom/bytedance/android/livesdkapi/depend/event/PosterPreviewShowEvent;)V", "0");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv24", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTrimMemory level:");
        sb.append(i);
        C1EWD.LIZJ(4, "LivePlayActivity_memory", StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null && bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getParcelable("live.intent.extra.SOURCE_POSITION") != null) {
            super.setTheme(i);
        } else {
            super.setTheme(R.style.AppTheme);
        }
    }

    public final void P4(final Runnable runnable) {
        if (this.e == null) {
            this.e = new C1228120hxH();
        }
        C1228100hxF.LIZ(this, this.e);
        if (this.e.LIZ) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LivePlayActivity_waitToFinish_handler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.1DhI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.e.LIZ) {
                    runnable.run();
                } else {
                    transmitHandler2.postDelayed(this, 50L);
                }
            }
        }, 50L);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void addLayoutInflaterFactory(C1301940jsL c1301940jsL) {
        super.addLayoutInflaterFactory(c1301940jsL);
        if (((Number) LiveRelativeLayoutOpt.LIZ.getValue()).intValue() == 1) {
            c1301940jsL.LIZ(new C156R());
        }
        if (((Number) LiveFrameLayoutOpt.LIZ.getValue()).intValue() == 1) {
            c1301940jsL.LIZ(new C2266951DhS());
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("layout_inflater".equals(str) && !isFinishing() && C1220930hlg.LJI(this.f11013J)) {
            if (getBaseContext() != null) {
                LayoutInflater layoutInflaterLIZJ = this.f11013J.LIZJ(this, "live");
                if (layoutInflaterLIZJ != null) {
                    return layoutInflaterLIZJ;
                }
            } else {
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(str);
    }

    public final String h4(Bundle bundle) {
        String string;
        String strRelease = "";
        if (bundle == null) {
            string = "";
        } else {
            string = bundle.getString("extra_enter_source_uniqueid", "");
        }
        StringBuilder sb = StringBuilderCache.get();
        if (!TextUtils.isEmpty(string)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append("_");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append("LPA-");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public static void w4(Bundle bundle) {
        if (C276370Alc.LIZ) {
            String strLIZJ = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_STREAM_DATA");
            if (!TextUtils.isEmpty(strLIZJ)) {
                bundle.remove("live.intent.extra.PULL_STREAM_DATA");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_STREAM_DATA", new BinderC280170Ark(strLIZJ));
            }
            Serializable serializableLIZIZ = C276370Alc.LIZIZ(bundle);
            if (serializableLIZIZ != null && (serializableLIZIZ instanceof StreamUrl)) {
                bundle.remove("live.intent.extra.PULL_ORIGIN_STREAM_URL");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", new BinderC280170Ark(serializableLIZIZ));
            }
            String strLIZJ2 = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_SHARE_URL");
            if (!TextUtils.isEmpty(strLIZJ2)) {
                bundle.remove("live.intent.extra.PULL_SHARE_URL");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(strLIZJ2));
            }
        }
    }

    public final void B4(Bundle bundle) {
        this.F = bundle;
        if (Live.getService() != null && bundle != null && !bundle.getBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", false) && bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
            Live.getService().prepareReplayPlayer(bundle.getString("live.intent.extra.VIDEO_MODEL", null), this, bundle);
            Live.getService().registerReplayPrepareListener(Long.valueOf(this.F.getLong("live.intent.extra.ITEM_ID", 0L)), this.P);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            a4(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        a4(z);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        IScreenRotateMonitor iScreenRotateMonitorScreenRotateMonitor;
        ILiveMiscService iLiveMiscServiceLIZJ = C912940Zkv.LIZJ();
        if (iLiveMiscServiceLIZJ != null && (iScreenRotateMonitorScreenRotateMonitor = iLiveMiscServiceLIZJ.screenRotateMonitor()) != null) {
            iScreenRotateMonitorScreenRotateMonitor.onActivityReqOrientationChanged(i);
        }
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (getClass().getSimpleName().equals("LivePlayActivity") || getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    public final void a4(boolean z) {
        if (z && C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZ();
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 6 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 8) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
                C1314670kCs.LIZIZ(this);
                if (C2268051DjE.LIZ() == 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
                    C071K.LIZJ.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024 | iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
                    getWindow().setStatusBarColor(0);
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & (-1025));
                getWindow().setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                return;
            }
            if (getWindow() == null) {
                return;
            }
            C1314670kCs.LIZ(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 2048);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws JSONException {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv24", "INVOKESPECIAL_com_ss_android_ugc_aweme_live_LivePlayActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZ();
            if (C0ZUU.LIZ()) {
                ILiveMiscService iLiveMiscServiceLIZJ = C912940Zkv.LIZJ();
                if (iLiveMiscServiceLIZJ != null && iLiveMiscServiceLIZJ.isPadInVSFullScreen()) {
                    n4(configuration);
                } else {
                    c4();
                }
            } else {
                n4(configuration);
            }
        } else if (this.d != null && configuration.orientation == 2) {
            try {
                C624702Pa.LIZ(this, "convertFromTranslucent", new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv24", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
                ALogService.dSafely("LivePlayActivity", Log.getStackTraceString(th));
            }
        }
        if (this.B) {
            if (configuration.orientation == 2 && (viewPager22 = this.i) != null && this.h != null) {
                viewPager22.setUserInputEnabled(false);
                this.h.LLLLJI(true);
                J4();
            } else if (configuration.orientation == 1 && (viewPager2 = this.i) != null && this.h != null) {
                viewPager2.setUserInputEnabled(true);
                this.h.LLLLJI(false);
                J4();
            }
        }
        try {
            if (this.v && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow())) != null) {
                if (configuration.orientation == 2 && !this.f11016t) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstBGInverse));
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.transparent));
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv24", "ocon22cha1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Subscribe
    public void onEvent(ShareCompleteEvent shareCompleteEvent) {
        List<IMContact> list;
        if (TextUtils.equals("live_episode", shareCompleteEvent.itemType) && shareCompleteEvent.contact != null) {
            if (TextUtils.equals(shareCompleteEvent.enterFrom, "match_episode_room")) {
                if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 6 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 8) && !C0ZUU.LIZ()) {
                    DmtToast.makeNeutralToast(this, R.string.__res_0x7f117ac9).show();
                    return;
                }
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 6 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) == 8 || ((list = shareCompleteEvent.contactList) != null && list.size() > 1)) {
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f117ac9).show();
            } else {
                if (this.y == null) {
                    return;
                }
                this.y.LIZ(getResources().getString(R.string.__res_0x7f1153d3, shareCompleteEvent.contact.getDisplayName()), new ACListenerS59S0200000_48(this, shareCompleteEvent, 5));
            }
        }
    }

    @Subscribe
    public void onPublishStatusUpdate(C16EX c16ex) {
        if (Live.getService() == null) {
            return;
        }
        int i = c16ex.LIZ;
        if (i == 2) {
            Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_START, 0);
            return;
        }
        if (i == 10) {
            Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_FINISH, 100);
            if (!TextUtils.equals("live_duet", c16ex.LJIILIIL) || LiveAdOuterService.LJIIL() == null || k4() == null || k4().getRealAction() == null || k4().getRealAction().getCurrentFragment() == null || k4().getRealAction().getCurrentFragment().getRealAction() == null || k4().getRealAction().getCurrentFragment().getRealAction().getCurRoom() == null) {
                return;
            }
            LiveAdOuterService.LJIIL().LIZJ(k4().getRealAction().getCurrentFragment().getRealAction().getCurRoom().getId(), this);
            return;
        }
        if (i != 9) {
            return;
        }
        Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_FAILED, 0);
        boolean z = c16ex.LJFF;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return;
        }
        iExternalService.publishService().showUploadRecoverIfNeed(null, z, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0157  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNewIntent(android.content.Intent r27) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.LivePlayActivity.onNewIntent(android.content.Intent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06bb  */
    /* JADX WARN: Type inference failed for: r0v136, types: [android.view.View, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r0v144, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.List, java.util.List<? extends X.1EMe>] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v44, types: [android.view.View, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r21) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.LivePlayActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC20520815Bj
    public final void onPublishServiceConnected(String str, Object obj) {
        C997103oM.LIZ.LJ = false;
        C1289400jY7.LIZ();
        EventBusWrapper.post(new C0TS6());
        if (ServiceManagerExt.getOrNull(IExternalService.class) != null) {
            ((IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.live.LivePlayActivity.8
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "LivePlayActivity";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult endResult, PublishModel publishModel) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdate(String str2, State state, PublishModel publishModel, Object obj2) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str2, float f) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    if (Live.getService() != null) {
                        Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_PROGRESS, i);
                    }
                }
            }, str);
        }
    }

    public static void r4(long j, Bundle bundle) {
        Bundle bundle2;
        if (bundle == null || bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA") == null) {
            bundle2 = Bundle.EMPTY;
        } else {
            bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
        }
        String string = bundle2.getString("enter_from_merge", "");
        String string2 = bundle2.getString("enter_method", "");
        C1131504Ny.LIZIZ(new C04O1(Boolean.TRUE, string2, string));
        LiveFeedMainMonitor.printFeedLog("feed", "playactivity#start#Done", String.valueOf(j), "", bundle.getString("extra_enter_source_uniqueid", ""), String.format("enter_from_merge=%s;enter_method=%s;%s", string, string2, ""));
    }

    public final void E4(Bundle bundle, String str) {
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        String strValueOf = String.valueOf(getIntent().getLongExtra("room_id", 0L));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LPA-");
        sb.append(hashCode());
        String string = bundle.getString("extra_enter_source_uniqueid", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter_from_merge=");
        sb2.append(j4());
        sb2.append("; enter_method=");
        sb2.append(getEnterMethod());
        sb2.append(";");
        sb2.append("");
        LiveFeedMainMonitor.printFeedLog("room", str, strValueOf, "", string, StringBuilderCache.release(sb2));
    }

    public final boolean N4(Intent intent, boolean z) {
        boolean zProcessPublish;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || !(zProcessPublish = iExternalService.publishService().processPublish(this, intent))) {
            return false;
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "publish_bundle");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            i = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("publish_private_state", 0);
            i2 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("publish_story_ttl", 0);
            z2 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("publish_is_story", false);
        } else {
            z2 = false;
            i = 0;
            i2 = 0;
        }
        if (i == 0 && (!z2 || i2 <= 0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        LiveHostOuterService.LJ().LJJJ(z3);
        boolean zHasExtra = intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT");
        if (!zHasExtra) {
            NotificationManager.LIZ().LJIILLIIL();
        } else {
            NotificationManager.LIZ().LJJIIZ();
        }
        ToolsLogUtil.LIZ(String.format(Locale.US, "Publish from Live ProcessPublish isPublishVideo:%b isSaveDraft:%b isOnCreate:%b", Boolean.valueOf(zProcessPublish), Boolean.valueOf(zHasExtra), Boolean.FALSE));
        return true;
    }

    public final void d4(Bundle bundle, String str) {
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        String strValueOf = String.valueOf(getIntent().getLongExtra("room_id", 0L));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LPA-");
        sb.append(hashCode());
        String string = bundle.getString("extra_enter_source_uniqueid", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter_from_merge=");
        sb2.append(j4());
        sb2.append("; enter_method=");
        sb2.append(getEnterMethod());
        sb2.append(";");
        sb2.append(str);
        LiveFeedMainMonitor.LIZ("room", "playActivity#onNewIntent#start", strValueOf, string, StringBuilderCache.release(sb2));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        for (InterfaceC714370RtQ interfaceC714370RtQ : this.r) {
            if (interfaceC714370RtQ != null && interfaceC714370RtQ.onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        if (Live.getService() == null) {
            return true;
        }
        boolean zLIZIZ = ((C06AB) Live.getService().eventService()).LIZIZ(i, keyEvent);
        if (zLIZIZ && (i == 25 || i == 24)) {
            return zLIZIZ;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F4(java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.LivePlayActivity.F4(java.lang.String, boolean):void");
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
        C1220930hlg.LJII(this.f11013J);
    }

    public static void l4(Boolean bool, Bundle bundle, long j) {
        Lazy lazy = ServiceCache.LIZ;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null) {
            if (bool.booleanValue()) {
                iFeatureService.onLivePlayActivityCreate(bundle, j);
            } else {
                iFeatureService.onLivePlayActivityDestroy(bundle, j);
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.q;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        if (i == 8 && i2 == 9) {
            String stringExtra = intent.getStringExtra("live_capture_responce");
            if (TextUtils.equals("publish", stringExtra)) {
                N4(intent, false);
            } else if (TextUtils.equals("draft", stringExtra)) {
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f115333).show();
                Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.SAVE_DRAFT_SUCCESS, 0);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    public static void L4(long j, Bundle bundle, Context context) {
        Bundle bundle2;
        boolean z;
        String str;
        if (C1409160mfH.LIZ()) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C937580aOf.LIZ(context, j, bundle, null);
            return;
        }
        if (bundle == null || bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA") == null) {
            bundle2 = Bundle.EMPTY;
        } else {
            bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
        }
        LiveFeedMainMonitor.printFeedLog("feed", "playactivity#start", String.valueOf(j), "", bundle.getString("extra_enter_source_uniqueid", ""), String.format("enter_from_merge=%s;enter_method=%s;%s", bundle2.getString("enter_from_merge", ""), bundle2.getString("enter_method", ""), ""));
        if (!C937480aOV.LIZ(context, j, bundle)) {
            C1EWD.LIZJ(4, "LiveEnterRoom", "preEnterRoomCheck 拦截");
            return;
        }
        w4(bundle);
        if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
            z = true;
        } else {
            z = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Q = jCurrentTimeMillis;
        bundle.putLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", jCurrentTimeMillis);
        bundle.putInt("personalized_feed_backend_index", 0);
        ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
        if (iLiveHostOuterServiceLJ != null && iLiveHostOuterServiceLJ.isTeenModeON()) {
            Bundle bundle3 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            String string = bundle3.getString("enter_from_merge", "");
            String string2 = bundle3.getString("enter_method", "");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("enter_from_merge", string);
                jSONObject.put("enter_method", string2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv24", "st", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (C912940Zkv.LIZJ() != null) {
                C912940Zkv.LIZJ().monitorStatus("ttlive_teenmode_live_start_monitor", 1, jSONObject);
            }
        }
        String string3 = bundle.getString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", "");
        if (!LiveHostOuterService.LJ().isEnableShowTeenageTip()) {
            Intent intent = new Intent(context, (Class<?>) LivePlayActivity.class);
            if (IndependentTaskManager.LIZ.isMultiTaskOpen()) {
                intent = new Intent(context, (Class<?>) LivePlayShadowActivity.class);
            }
            intent.putExtra("room_id", j);
            intent.putExtra("live_play_params", bundle);
            intent.putExtra("backurl", bundle.getString("backUrl"));
            if (!TextUtils.isEmpty(string3)) {
                intent.putExtra("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", string3);
            }
            int i = bundle.getInt("live.intent.extra.BACK_TAB_INDEX", -1);
            if (i >= 0) {
                intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", C1271850j5o.LIZ(Integer.valueOf(i)));
                intent.putExtra("route_cid", "LivePlayActivity_start_3_back_tab_index");
            }
            if (bundle.containsKey("live.intent.extra.BACK_TAB_ID")) {
                str = null;
                intent.putExtra("live.intent.extra.BACK_TAB_ID", bundle.getString("live.intent.extra.BACK_TAB_ID", null));
            } else {
                str = null;
            }
            if (bundle.containsKey("template_id")) {
                intent.putExtra("template_id", bundle.getString("template_id", str));
            }
            boolean z2 = context instanceof Activity;
            if (!z2) {
                intent.addFlags(268435456);
            }
            String strWarmUpRoomPlayer = Live.getService().warmUpRoomPlayer(j, bundle, context);
            if (strWarmUpRoomPlayer != null) {
                intent.putExtra("player_tag", strWarmUpRoomPlayer);
            }
            if (!AppContextManager.INSTANCE.isDouyinLite() || !SettingsManager.getInstance().getBooleanValue("live_close_pre_create_surface", false)) {
                Live.getService().preCreateSurface(context, j, bundle);
            }
            Live.getService().prePullStream(j, bundle);
            if (!bundle.getBoolean("live_reenter_room", false)) {
                Live.getService().roomService().preEnterRoom(j, bundle);
            }
            Live.getService().roomService().prepareLiveFeedCache(j, bundle);
            if (z) {
                if (!bundle.getBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", false) && !bundle.getBoolean("live.intent.extra.EXTRA_VS_PRELOAD_IGNORED", false)) {
                    Live.getService().getReplayPlayService().LIZ(j, bundle);
                }
                ArrayList<String> stringArrayList = bundle.getStringArrayList("live.intent.extra.BG_URLS");
                if (stringArrayList != null && stringArrayList.size() > 0) {
                    Live.getService().prepareReplayBackground(j, new ImageModel(null, stringArrayList));
                }
            }
            if (z2 && !TextUtils.isEmpty(bundle.getString("key_extra_origin_schema"))) {
                DeeplinkVendorHelper.LIZ(DeeplinkHandlerActivityLaunchOptimizeExp.LIZ(), context, intent, Uri.parse(bundle.getString("key_extra_origin_schema", "")));
            }
            intent.putExtra("live_start_from_normal_model_flag", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            r4(j, bundle);
            return;
        }
        if (!TextUtils.equals(bundle.getString("enter_method", ""), "push")) {
            return;
        }
        C930890aDs.LJIILJJIL(j, bundle.getString("anchor_id", ""), "user_is_teen_mode");
    }

    public final void Z3(long j, final Bundle bundle, final Intent intent, final Boolean bool) {
        boolean zBooleanValue;
        if (bundle != null && bundle.getInt("live.intent.extra.ITEM_TYPE", 1) != 25 && j > 0) {
            String string = bundle.getString("enable_replay", "0");
            Lazy lazy = ServiceCache.LIZ;
            ServiceCache.LIZJ(ILiveSDKService.class, false);
            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService() != null && ((Boolean) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService().getLiveSettingValue("live_replay_enable_replay_by_bundle", Boolean.TRUE)).booleanValue()) {
                try {
                    if (((int) Float.parseFloat(string)) == 1) {
                        final Long lValueOf = Long.valueOf(j);
                        bundle.putString("enable_replay", null);
                        if (Live.getService() != null) {
                            Live.getService().tryGetReplayRoom(lValueOf.longValue(), bundle.getLong("live.intent.extra.EXTRA_VS_MATCH_ID", 0L), null, new IEnterReplayCallback() { // from class: X.1DhB
                                @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback
                                public final void LIZ(String str) {
                                    this.LJ.Z3(lValueOf.longValue(), bundle, intent, bool);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("get replay data failed");
                                    sb.append(str);
                                    C1EWD.LIZJ(6, "LivePlayActivity", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback
                                public final void onEnterReplaySuccess(Episode episode, Long l) {
                                    if (episode != null && episode.getId() > 0) {
                                        bundle.putInt("live.intent.extra.ITEM_TYPE", 25);
                                        bundle.putLong("live.intent.extra.ITEM_ID", episode.getId());
                                        if (episode.getPlayVideoModel() != null) {
                                            bundle.putString("live.intent.extra.VIDEO_MODEL", episode.getPlayVideoModel());
                                        }
                                        this.LJ.Z3(episode.getId(), bundle, intent, bool);
                                        return;
                                    }
                                    this.LJ.Z3(lValueOf.longValue(), bundle, intent, bool);
                                }
                            });
                            return;
                        }
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv24", "isenarep4", "java/lang/Exception", ProfileManager.VERSION);
                    C1EWD.LIZJ(6, "LivePlayActivity", O.C("enable replay not int or float", string));
                }
            }
        }
        if (j == -3) {
            C939450aRg c939450aRg = new C939450aRg(this);
            this.p = c939450aRg;
            c939450aRg.LIZLLL();
            this.p.LIZJ();
        } else {
            hideLoading();
            z0();
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            InterfaceC282640Avj interfaceC282640AvjCreateLiveRoomFragment = Live.getService().createLiveRoomFragment(j, bundle);
            this.g = interfaceC282640AvjCreateLiveRoomFragment;
            interfaceC282640AvjCreateLiveRoomFragment.getRealAction().nc(new C04K2() { // from class: X.1Dh6
                @Override // X.C04K2
                public final /* synthetic */ void LIZIZ(int i, String str) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LIZJ(int i, String str) {
                }

                @Override // X.C04K2
                public final void LIZLLL(boolean z) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJ(int i, String str) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJI() {
                }

                @Override // X.C04K2
                public final void LJIIIIZZ() {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIIJ(String str, String str2) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIIJJI() {
                }

                @Override // X.C04K2
                public final void LJIIL(boolean z, View view, View view2, View view3) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILIIL() {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILJJIL(long j2, EndReason endReason) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILL(long j2) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILLIIL(Boolean bool2) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIIZILJ(String str) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIJJ(long j2, EndReason endReason) {
                }

                @Override // X.C04K2
                public final void onConfigurationChanged(Configuration configuration) {
                }

                @Override // X.C04K2
                public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                    C282610Avg.LIZ(this, liveRoomHostEvent);
                }

                @Override // X.C04K2
                public final void LJFF() {
                    LivePlayActivity livePlayActivity = this.LIZ;
                    C1005980cAz c1005980cAz = livePlayActivity.N;
                    Intent intent2 = livePlayActivity.getIntent();
                    c1005980cAz.getClass();
                    if (C1005980cAz.LIZ(intent2)) {
                        this.LIZ.v4();
                    }
                }

                @Override // X.C04K2
                public final void LJII() {
                    LivePlayActivity livePlayActivity = this.LIZ;
                    C1005980cAz c1005980cAz = livePlayActivity.N;
                    Intent intent2 = livePlayActivity.getIntent();
                    c1005980cAz.getClass();
                    if (C1005980cAz.LIZ(intent2)) {
                        this.LIZ.v4();
                    }
                }

                @Override // X.C04K2
                public final void LIZ(long j2) {
                    EventBusWrapper.post(new C923550a22(j2));
                }

                @Override // X.C04K2
                public final void LJIJ(Room room) {
                    C1EWD.LIZJ(4, "LivePlayActivity", " onExitRoom ");
                    EventBusWrapper.post(new C986703mg(room));
                }

                @Override // X.C04K2
                public final void LJIJI(Room room) {
                    TextureRenderView textureRenderView;
                    this.LIZ.M = Long.valueOf(room.getRoomId());
                    C1EWD.LIZJ(4, "LivePlayActivity", " onEnterRoom ");
                    EventBusWrapper.post(new C779000UaN(room));
                    LivePlayActivity livePlayActivity = this.LIZ;
                    if (livePlayActivity.u && (textureRenderView = (TextureRenderView) livePlayActivity.findViewById(R.id.z_r)) != null) {
                        textureRenderView.setVisibility(8);
                    }
                }

                @Override // X.C04K2
                public final void LJIIIZ(View view, View view2) {
                    if (this.LIZ.g.getRealAction().getCurrentFragment() != null && this.LIZ.g.getRealAction().getCurrentFragment().getRealAction() != null && this.LIZ.g.getRealAction().getCurrentFragment().getRealAction().getCurRoom() != null) {
                        EventBusWrapper.post(new C0US1(this.LIZ.g.getRealAction().getCurrentFragment().getRealAction().getCurRoom().getId()));
                    }
                }
            });
            Fragment fragmentSelf = this.g.getRealAction().self();
            this.f = fragmentSelf;
            if (fragmentSelf.getArguments() != null) {
                if (bundle != null) {
                    this.f.getArguments().putString("preview_stream_status", bundle.getString("preview_stream_status", GeckoXAdapter.INVALID_BUCKET_ID));
                }
                this.f.getArguments().putLong("live.intent.extra.ROOM_ID", j);
                this.f.getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "click");
                this.f.getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", Q);
                this.f.getArguments().putInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", C2268051DjE.LIZ());
                String stringExtra = intent.getStringExtra("player_tag");
                if (stringExtra != null) {
                    this.f.getArguments().putString("live.intent.extra.WARM_UP_PLAYER_TAG", stringExtra);
                }
            }
            if (Live.getService() != null) {
                zBooleanValue = ((Boolean) Live.getService().getLiveSettingValue("live_play_activity_replace_room", Boolean.TRUE)).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                fragmentTransactionBeginTransaction.replace(R.id.hkp, this.f);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, this.f);
            }
            if (bool.booleanValue()) {
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                fragmentTransactionBeginTransaction.commit();
            }
            this.H = false;
        }
        if (Live.getService() != null && Live.getService().getLiveGiftPlayControllerManager() != null) {
            Live.getService().getLiveGiftPlayControllerManager().LIZIZ(hashCode(), this);
        }
        if (C912940Zkv.LIZJ() != null) {
            this.o.add(C912940Zkv.LIZJ().getRxBus().LIZIZ(JumpFromOutsideLiveAdEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 83)));
            this.o.add(C912940Zkv.LIZJ().getRxBus().LIZIZ(ShareCompleteEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 84)));
        }
    }
}
