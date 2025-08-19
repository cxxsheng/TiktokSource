package com.ss.android.ugc.aweme.live;

import O.O;
import X.AbstractC1270880j4F;
import X.AbstractC1548420qHt;
import X.AbstractC1566370qkq;
import X.AbstractC945640abf;
import X.C01Z8;
import X.C0LOC;
import X.C0YVD;
import X.C1030040cnn;
import X.C1289120jXf;
import X.C1323370kQu;
import X.C1323410kQy;
import X.C13ZT;
import X.C141P;
import X.C1505250pAG;
import X.C1520340pYb;
import X.C1532150pre;
import X.C1551570qMy;
import X.C15BD;
import X.C1690670tzK;
import X.C1690690tzM;
import X.C16X7;
import X.C16YH;
import X.C1890520zBf;
import X.C19716611yL;
import X.C19716711yM;
import X.C19K6;
import X.C19KB;
import X.C1B0H;
import X.C1G1S;
import X.C20786416Fn;
import X.C20838916Zs;
import X.C2377771Hvo;
import X.C667602cJ;
import X.C818660VxF;
import X.InterfaceC1215940hdd;
import X.InterfaceC537170KvI;
import Y.ACallableS27S1200000_26;
import Y.AFunctionS242S0000000_44;
import Y.AObjectS143S0000000_53;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.business.container.AnnieXLiveFragment;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyServiceImpl;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.longervideo.landscape.LongerVideoLandscapeServiceImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.net.NetworkInitTask;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.services.publish.TopicListData;
import com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XBridgeServiceInitializer;
import com.ss.android.ugc.aweme.zhima.ZhiMaInterActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class LiveHostOuterService implements ILiveHostOuterService {
    public static volatile LiveHostOuterService LJ;
    public final TransmitHandler LIZ;
    public boolean LIZIZ;
    public final Map<String, FEDataContainer> LIZJ;
    public final Gson LIZLLL;

    public static LiveHostOuterService LJFF() {
        if (LJ == null) {
            synchronized (LiveHostOuterService.class) {
                if (LJ == null) {
                    LJ = new LiveHostOuterService();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJZ() {
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void getAppIcon() {
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LJJIL() {
        return C1532150pre.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean enableMiraClassLoaderOpt() {
        return C19KB.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Activity getPreviousActivity() {
        return ActivityStack.getPreviousActivity();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final String getSessionId() {
        return C818660VxF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Activity getTopActivity() {
        return ActivityStack.getTopActivity();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJIJLIJ() {
        AppUpdateService.LIZ().checkForUpdateNew(new IBDNetworkTagContextProvider() { // from class: com.ss.android.ugc.aweme.live.LiveHostOuterService.4
            @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final Map<String, Object> extra() {
                return null;
            }

            @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int launchType() {
                return 0;
            }

            @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public boolean markAsNewUser() {
                return false;
            }

            @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }, true);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJZ() {
        this.LIZ.post(new Runnable() { // from class: X.0jKD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C818230VwY.LIZ().LIZJ() == null) {
                    new NetworkInitTask().run();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Class LJJJLIIL() {
        return LiveOuterService.LLLLLLIL().LLLFZ();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final String LJJJLL() {
        return FreeFlowMemberServiceImpl.LJIJI().LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean enableBoe() {
        return LocalTest.get().enableBoe();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean enablePpe() {
        return LocalTest.get().enablePpe();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final List<Activity> getAllActivity() {
        return Arrays.asList(ActivityStack.getActivityStack());
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final String getOfflineRootDir() {
        AbstractC1270880j4F.LIZ().getClass();
        return C1532150pre.LJ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final String getTimingCloseActivityName() {
        return ComplianceServiceProvider.antiAddictionService().getTimingCloseActivityName();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean isEnableShowTeenageTip() {
        return ComplianceServiceProvider.teenModeService().isEnableShowTeenageTip(R.string.__res_0x7f1188c8);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean isFreeFlow() {
        return FreeFlowMemberServiceImpl.LJIJI().LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean isNeedProtectUnderage() {
        return ComplianceServiceProvider.teenModeService().isContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean isTeenModeON() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    public static ILiveHostOuterService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveHostOuterService.class, false);
        if (serviceFromMap != null) {
            return (ILiveHostOuterService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LIZLLL() {
        try {
            return XrtcProxyServiceImpl.LJJIJ().LIZLLL();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "isinfeshflwi", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Ensure.ensureNotReachHere(e, "isInFeedShareFloatWindow NullPointerException");
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final List<String> LJIIIZ() {
        return C1520340pYb.LIZ(Arrays.asList("host", "webcast"), false);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LJIIJ() {
        if (LiveOuterService.LLLLLLIL() != null) {
            return LiveOuterService.LLLLLLIL().LJIIJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LJJIZ() {
        try {
            return C01Z8.LIZIZ.LIZ.getEnableAutoLiveState().booleanValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "genaautlivsta1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final long LJJJJLI() {
        try {
            return C01Z8.LIZIZ.LIZ.getAutoLiveStateIntervalMills().longValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "gautlivsta1int6mil", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return 60000L;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LJJLI() {
        try {
            return XrtcProxyServiceImpl.LJJIJ().isInAvCall();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "isinvoi1cal", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Ensure.ensureNotReachHere(e, "isInVoipCall NullPointerException");
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJLIIIJJIZ() {
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureVmSdkInitialized();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean isFull() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(3))).booleanValue();
    }

    public LiveHostOuterService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveHostOuterService_<init>_mUiHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = false;
        this.LIZJ = new HashMap(4);
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Boolean.class, new JsonDeserializer<Boolean>() { // from class: com.ss.android.ugc.aweme.live.LiveHostOuterService.5
            @Override // com.google.gson.JsonDeserializer
            public final Boolean deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                try {
                    boolean z = true;
                    if (jsonElement.getAsInt() != 1) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveHostOuterService$5", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        return Boolean.valueOf(jsonElement.getAsBoolean());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.LiveHostOuterService$5", "des2", "java/lang/Exception", ProfileManager.VERSION);
                        return Boolean.FALSE;
                    }
                }
            }
        });
        this.LIZLLL = gsonBuilder.create();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final List<Class> getAllWatchLiveActivity() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LiveDetailActivity.class);
        arrayList.add(DetailActivity.class);
        arrayList.add(HotSpotDetailActivity.class);
        arrayList.add(LiveOuterService.LLLLLLIL().getLivePlayActivityClass());
        arrayList.add(LongerVideoLandscapeServiceImpl.LJIILL().LJII());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Boolean isHostPlaying() {
        boolean z = true;
        if (!C1323370kQu.LIZ.LIZ() && !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            int i = C0YVD.LIZJ;
            Iterator<IPlayerManager> it = C0LOC.LIZ.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().isPlaying()) {
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LIZ() {
        List<Class<? extends XBridgeMethod>> listLJIJI;
        XBridgeServiceInitializer.initialize();
        C1505250pAG.LIZ();
        try {
            ServiceManager.get();
            Set<ILiveHostOuterService.ILiveJsbProvider> setCom_ss_android_ugc_aweme_live_ILiveHostOuterService$ILiveJsbProvider = MonsterSingleTon.com_ss_android_ugc_aweme_live_ILiveHostOuterService$ILiveJsbProvider(false);
            if (setCom_ss_android_ugc_aweme_live_ILiveHostOuterService$ILiveJsbProvider != null) {
                ArrayList<Class<?>> arrayList = new ArrayList<>();
                for (ILiveHostOuterService.ILiveJsbProvider iLiveJsbProvider : setCom_ss_android_ugc_aweme_live_ILiveHostOuterService$ILiveJsbProvider) {
                    if (iLiveJsbProvider != null && (listLJIJI = iLiveJsbProvider.LJIJI()) != null) {
                        arrayList.addAll(listLJIJI);
                    }
                }
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null) {
                    liveService.addXBridgeList(arrayList);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "inexjsb", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("LiveHostOuterService", "initExtraJsb but error", e);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final List<Class> getAllLiveActivity() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LiveDetailActivity.class);
        arrayList.add(DetailActivity.class);
        arrayList.add(LiveOuterService.LLLLLLIL().getLivePlayActivityClass());
        arrayList.add(LiveOuterService.LLLLLLIL().LLLFZ());
        arrayList.add(LiveOuterService.LLLLLLIL().LLFFF());
        if (LiveOuterService.LLLLLLIL() != null && LiveOuterService.LLLLLLIL().LJLLLLLL()) {
            arrayList.add(MainActivity.class);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Boolean isHostUnMutePlaying() {
        WeakReference<C13ZT> weakReference;
        C13ZT c13zt;
        ISimplifyPlayer iSimplifyPlayer;
        C1323410kQy c1323410kQy = C1323370kQu.LIZ;
        boolean z = true;
        if ((!c1323410kQy.LIZ() || ((weakReference = c1323410kQy.a) != null && (c13zt = weakReference.get()) != null && (iSimplifyPlayer = c13zt.a) != null && iSimplifyPlayer.isMute())) && (!C1690670tzK.LJII().isPlaying() || C1690670tzK.LJII().isMute())) {
            int i = C0YVD.LIZJ;
            Iterator<IPlayerManager> it = C0LOC.LIZ.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    IPlayerManager next = it.next();
                    if (next.isPlaying() && !next.isMute()) {
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Map<String, String> getCacheInfo() {
        double d;
        int count;
        int sizeInBytes;
        double d2;
        int count2;
        HashMap map = new HashMap();
        C1890520zBf c1890520zBfLIZ = C1890520zBf.LIZ();
        int i = c1890520zBfLIZ.LIZJ;
        int i2 = c1890520zBfLIZ.LIZLLL + i;
        double d3 = 0.0d;
        if (i2 <= 0) {
            d = 0.0d;
        } else {
            d = (i * 1.0d) / i2;
        }
        map.put("cache_hit_ratio", String.valueOf(d));
        CountingMemoryCache<?, ?> countingMemoryCache = C1890520zBf.LIZ().LIZ;
        int sizeInBytes2 = 0;
        if (countingMemoryCache == null) {
            count = 0;
        } else {
            count = countingMemoryCache.getCount();
        }
        map.put("cache_count", String.valueOf(count));
        CountingMemoryCache<?, ?> countingMemoryCache2 = C1890520zBf.LIZ().LIZ;
        if (countingMemoryCache2 == null) {
            sizeInBytes = 0;
        } else {
            sizeInBytes = countingMemoryCache2.getSizeInBytes();
        }
        map.put("cache_size", String.valueOf(sizeInBytes));
        C1890520zBf c1890520zBfLIZ2 = C1890520zBf.LIZ();
        int i3 = c1890520zBfLIZ2.LJ;
        int i4 = c1890520zBfLIZ2.LJFF + i3;
        if (i4 <= 0) {
            d2 = 0.0d;
        } else {
            d2 = (i3 * 1.0d) / i4;
        }
        map.put("encoded_cache_hit_ratio", String.valueOf(d2));
        CountingMemoryCache<?, ?> countingMemoryCache3 = C1890520zBf.LIZ().LIZIZ;
        if (countingMemoryCache3 == null) {
            count2 = 0;
        } else {
            count2 = countingMemoryCache3.getCount();
        }
        map.put("encoded_cache_count", String.valueOf(count2));
        CountingMemoryCache<?, ?> countingMemoryCache4 = C1890520zBf.LIZ().LIZIZ;
        if (countingMemoryCache4 != null) {
            sizeInBytes2 = countingMemoryCache4.getSizeInBytes();
        }
        map.put("encoded_cache_size", String.valueOf(sizeInBytes2));
        C1890520zBf c1890520zBfLIZ3 = C1890520zBf.LIZ();
        int i5 = c1890520zBfLIZ3.LJI;
        int i6 = c1890520zBfLIZ3.LJII + i5;
        if (i6 > 0) {
            d3 = (i5 * 1.0d) / i6;
        }
        map.put("disk_cache_hit_ratio", String.valueOf(d3));
        return map;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LIZJ(Activity activity) {
        StatusBarUtil.LIZIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void loadLynxSoLib(View view) {
        C19K6.LIZ(view);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJ(boolean z) {
        UserMaterialAuthManager.LIZ.getClass();
        UserMaterialAuthManager.LJFF = z;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Intent getVerifyActivityIntent(Context context) {
        return new Intent(context, (Class<?>) ZhiMaInterActivity.class);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void notifyRnAndH5(JSONObject jSONObject) {
        C20786416Fn.LJIIIIZZ(jSONObject, null);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LJIIL(long j) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            return iLiveOuterServiceLLLLLLIL.LJIIL(j);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJJL(Context context) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) LiveDetailActivity.class));
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final TextView LJJJJZI(Context context) {
        return LegacyBindServiceImpl.LJIIJ().LJII(context);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Intent LJJJLZIJ(Context context) {
        return new Intent(context, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void preloadClass(String str) {
        PerfServiceImpl.LIZ().getDexImageManager().preloadClass(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void requestBlockGc(int i) {
        if (JatoXL.isInited()) {
            JatoXL.requestBlockGc(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void setDexImageEnable(boolean z) {
        PerfServiceImpl.LIZ().getDexImageManager().setDexImageEnable(z);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void startBlockGc(String str) {
        if (JatoXL.isInited()) {
            JatoXL.startBlockGc(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void stopBlockGc(String str) {
        if (JatoXL.isInited()) {
            JatoXL.stopBlockGc(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJJ(long j) {
        EventBusWrapper.post(new C141P(j));
        EventBusWrapper.post(new Object() { // from class: X.19K5
        });
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final boolean LJJLIIIJJI(Context context) {
        return TextUtils.equals(DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName(), context.getClass().getName());
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void endDoFrameBoost(String str) {
        if (C2377771Hvo.LIZJ(str) && C1289120jXf.LIZ().LIZ()) {
            C2377771Hvo.LIZIZ(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void requestBlockJitCompile(boolean z) {
        if (!this.LIZIZ) {
            JitBlock.initJitBlock(true);
            this.LIZIZ = true;
        }
        if (z) {
            JitBlock.lightJitBlockStart();
        } else {
            JitBlock.lightJitBlockStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void startDexImageCollect(String str) {
        PerfServiceImpl.LIZ().getDexImageManager().start(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJIJIIJIL(String str) throws JSONException {
        try {
            JSONObject jSONObjectLIZ = FreeFlowMemberServiceImpl.LJIJI().LIZ();
            jSONObjectLIZ.put("type", "toast");
            if (C1G1S.LJII() != null) {
                C1G1S.LJII().onEvent(str, jSONObjectLIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "fre3flo1ehel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJIILL(Context context) {
        View viewFindViewById;
        if ((context instanceof Activity) && (viewFindViewById = ((Activity) context).findViewById(android.R.id.content)) != null && (viewFindViewById.getTag(R.id.b___res_0x7f0a1347) instanceof Map)) {
            Iterator it = ((Map) viewFindViewById.getTag(R.id.b___res_0x7f0a1347)).entrySet().iterator();
            while (it.hasNext()) {
                ((FEDataContainer) ((Map.Entry) it.next()).getValue()).onDestroy();
            }
            viewFindViewById.setTag(R.id.b___res_0x7f0a1347, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void addTopicToPublish(JsonObject jsonObject) {
        JsonArray asJsonArray = jsonObject.getAsJsonArray("topic_list");
        if (asJsonArray == null) {
            return;
        }
        Iterator<JsonElement> it = asJsonArray.iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next.isJsonObject()) {
                arrayList.add(new TopicData(next.getAsJsonObject().get("name").getAsString()));
            }
        }
        EventBusWrapper.post(new C20838916Zs(new TopicListData(arrayList)));
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void beginDoFrameBoost(String str) {
        if (C667602cJ.LIZ() && C1289120jXf.LIZ().LIZ()) {
            C2377771Hvo.LIZ(str, C1289120jXf.LIZ().LIZLLL(), 1, C1289120jXf.LIZ().LJFF(), C1289120jXf.LIZ().LJI(), C1289120jXf.LIZ().LJII(), C1289120jXf.LIZ().LJIIIIZZ(), C1289120jXf.LIZ().LIZIZ(), C1289120jXf.LIZ().LIZJ(), C1289120jXf.LIZ().LJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final List<Class> getAllWatchLiveActivity(boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LiveDetailActivity.class);
        arrayList.add(DetailActivity.class);
        arrayList.add(HotSpotDetailActivity.class);
        arrayList.add(LiveOuterService.LLLLLLIL().getLivePlayActivityClass());
        arrayList.add(LongerVideoLandscapeServiceImpl.LJIILL().LJII());
        arrayList.addAll(CommerceService.createICommerceServicebyMonsterPlugin(false).getLivePlayActivityClass());
        if (z) {
            arrayList.add(MainActivity.class);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJIZL(Fragment fragment) {
        if (TTLiveService.getLiveService() == null) {
            return;
        }
        final Disposable disposableSubscribe = TTLiveService.getLiveService().addExternalJsBridgeFactory("openplatformdy", new AbstractC945640abf() { // from class: X.0qN4
            @Override // X.AbstractC945640abf
            public final Map<String, BaseStatefulMethod.Provider> LIZ() {
                return OpenPlatformServiceImpl.LJJIII().LJII();
            }

            @Override // X.AbstractC945640abf
            public final Map<String, BaseStatelessMethod<?, ?>> LIZIZ() {
                HashMap map = new HashMap();
                map.put("openConfig", OpenPlatformServiceImpl.LJJIII().LJIILLIIL());
                return map;
            }
        }).subscribe();
        if (fragment != null) {
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Vw
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    disposableSubscribe.dispose();
                }
            });
            if ((fragment instanceof AnnieXLiveFragment) && ABManager.getInstance().getIntValue(true, "annie_x_mix_experiment", 31744, 1) == 1) {
                return;
            }
        }
        C1505250pAG.LIZ();
        try {
            ArrayList<Class<?>> arrayList = new ArrayList<>();
            Iterator<Map.Entry<String, Class<? extends XBridgeMethod>>> it = XBridge.INSTANCE.getMethodList(XBridgePlatformType.LYNX, "DEFAULT").entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            TTLiveService.getLiveService().addXBridgeList(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "regoppla1jsbmet", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJLIIIJILLIZJL(JsonObject jsonObject) {
        int asInt;
        String asString;
        String asString2;
        int asInt2;
        UrlModel urlModel;
        if (jsonObject == null) {
            return;
        }
        if (jsonObject.get("type") != null) {
            asInt = jsonObject.get("type").getAsInt();
        } else {
            asInt = 0;
        }
        String asString3 = "";
        if (jsonObject.get("anchor_title") == null) {
            asString = "";
        } else {
            asString = jsonObject.get("anchor_title").getAsString();
        }
        if (jsonObject.get("anchor_icon") == null) {
            asString2 = "";
        } else {
            asString2 = jsonObject.get("anchor_icon").getAsString();
        }
        String string = jsonObject.toString();
        if (jsonObject.get("anchor_id") != null) {
            asString3 = jsonObject.get("anchor_id").getAsString();
        }
        if (jsonObject.get("source_type") != null) {
            asInt2 = jsonObject.get("source_type").getAsInt();
        } else {
            asInt2 = 1;
        }
        if (!TextUtils.isEmpty(asString2)) {
            urlModel = new UrlModel();
            urlModel.setUrlList(new ArrayList(Collections.singletonList(asString2)));
        } else {
            urlModel = null;
        }
        new Object() { // from class: X.19K4
        }.getClass();
        if (SettingsManager.getInstance().getBooleanValue("video_anchor_use_stickiness", true)) {
            EventBusWrapper.postSticky(new C1030040cnn(new AnchorTransData("user_click", asInt, string, asString, "", Integer.valueOf(asInt2), asString3, urlModel)));
        } else {
            EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", asInt, string, asString, "", Integer.valueOf(asInt2), asString3, urlModel)));
        }
        EventBusWrapper.post(new C16X7());
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJIILIIL(Context context, String str) {
        AbstractC1566370qkq.LJJIJIIJI(context, str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Intent LJJLIIIIJ(Context context, Uri uri) {
        return AbstractC1548420qHt.LIZIZ(uri);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void bulletHandleSchema(Context context, Uri uri) {
        BulletSdk.INSTANCE.open(context, uri, null, "default_bid");
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final <T> T getLiveSettingValue(String str, T t2) {
        return (T) LiveOuterService.LLLLLLIL().getLiveSettingValue(str, t2);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void stopDexImageCollect(String str, boolean z) {
        PerfServiceImpl.LIZ().getDexImageManager().stop(str, z);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Single<String> LJJLIIIJ(Activity activity, String str) {
        return AwemeTwiceVerifyServiceImpl.LIZJ().LIZIZ(activity, str, "live").onErrorResumeNext(new AFunctionS242S0000000_44(0));
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final Single<String> startTwiceVerify(Activity activity, String str) {
        return AwemeTwiceVerifyServiceImpl.LIZJ().LIZ(activity, str).onErrorResumeNext(new AFunctionS242S0000000_44(1));
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final JsBridge2 LJJIJIIJI(Context context, Object obj) {
        C1551570qMy c1551570qMy = new C1551570qMy(context);
        DMTJsBridge dMTJsBridgeCreateDummy = DMTJsBridge.createDummy((JsBridge2) obj);
        dMTJsBridgeCreateDummy.setIsDebug(false);
        dMTJsBridgeCreateDummy.useInjection(true);
        dMTJsBridgeCreateDummy.bindJsMessageHandler(c1551570qMy);
        dMTJsBridgeCreateDummy.setup(Arrays.asList("host", "webcast"), false);
        c1551570qMy.setIesJsBridge(dMTJsBridgeCreateDummy, null);
        return dMTJsBridgeCreateDummy.getJsBridge2();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void startVBoost(int i, int i2) {
        if (i2 <= 0) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            CapabilityScheduler.requestCpuBoost();
                            return;
                        }
                        return;
                    }
                    CapabilityScheduler.requestOptimizedScene(CustomScene.DY_LIVING_ENTER_GOODS_LIST, i2);
                    return;
                }
                CapabilityScheduler.requestOptimizedScene(CustomScene.DY_LIVING_ENTER_GIFT_PANEL, i2);
                return;
            }
            CapabilityScheduler.requestOptimizedScene(CustomScene.DY_LIVING_SCROLL, i2);
            return;
        }
        CapabilityScheduler.requestOptimizedScene(CustomScene.DY_TAB_LIVING_LOAD, i2);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJL(Context context, String str) {
        new StringBuilder();
        String strC = O.C(Api.LIZIZ, str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_dou_plus_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.LiveHostOuterService", "com.ss.android.ugc.aweme.live.LiveHostOuterService", "showDouPlusOrdersH5", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
        Intent intent = new Intent();
        intent.setData(Uri.parse(strC));
        intent.putExtra("hide_nav_bar", true);
        intent.putExtra("hide_status_bar", false);
        intent.putExtra("status_bar_color", "FFFFFF");
        intent.putExtra("status_font_dark", true);
        intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060005));
        AppBaseUtils.LIZJ(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void startDexImageCollect(String str, long j, boolean z) {
        PerfServiceImpl.LIZ().getDexImageManager().start(str, j, z);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJIJL(Activity activity, boolean z, boolean z2) {
        if (z && z2 && !AppMonitor.INSTANCE.isAppHot()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) MainActivity.class));
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJI(Context context, Intent intent, final C15BD c15bd) {
        IExternalService.Companion.getOrDefault().legacyService().legacyRouterService().provideRouterIntentParser().handlePublishVideoIntent(context, intent, new IAVRouterIntentParser.Callback() { // from class: X.15BE
            @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser.Callback
            public final void response(int i, String str, String str2) {
                C15BF c15bf;
                C14OC c14oc = c15bd;
                if (c14oc != null && (c15bf = ((C15BD) c14oc).LIZ) != null) {
                    c15bf.response(i, str, str2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJLL(Context context, JSONObject jSONObject, final C19716611yL c19716611yL) throws JSONException {
        FEDataContainer fEDataContainer;
        View viewFindViewById;
        if ((context instanceof Activity) && (viewFindViewById = ((Activity) context).findViewById(android.R.id.content)) != null) {
            viewFindViewById.setTag(R.id.b___res_0x7f0a1347, this.LIZJ);
        }
        if (!jSONObject.has("react_id")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("code", -1);
                c19716611yL.onRawSuccess(jSONObject2);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "lofee2flo1", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        String strOptString = jSONObject.optString("react_id");
        if (jSONObject.optBoolean("clearOldData", false) && (fEDataContainer = (FEDataContainer) ((HashMap) this.LIZJ).remove(strOptString)) != null) {
            fEDataContainer.onDestroy();
        }
        FEDataContainer fEDataContainer2 = (FEDataContainer) ((HashMap) this.LIZJ).get(strOptString);
        if (fEDataContainer2 == null) {
            fEDataContainer2 = new FEDataContainer(this.LIZLLL, context, new InterfaceC1215940hdd() { // from class: X.18BP
                @Override // X.InterfaceC1215940hdd
                public final void LIZ(JSONObject jSONObject3) {
                    c19716611yL.sendEvent(jSONObject3);
                }
            }, strOptString);
            ((HashMap) this.LIZJ).put(strOptString, fEDataContainer2);
        }
        fEDataContainer2.LIZIZ(jSONObject, new InterfaceC537170KvI() { // from class: X.18BQ
            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str) {
            }

            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str, Object obj) {
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj) {
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj, int i, String str) {
            }

            @Override // X.InterfaceC537170KvI
            public final void onRawSuccess(JSONObject jSONObject3) {
                c19716611yL.onRawSuccess(jSONObject3);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJL(Context context, JSONObject jSONObject, C19716711yM c19716711yM) throws JSONException {
        int i;
        Boolean bool = Boolean.FALSE;
        try {
            if (jSONObject.has("react_id") && jSONObject.has("aweme_id")) {
                String strOptString = jSONObject.optString("react_id");
                String strOptString2 = jSONObject.optString("aweme_id");
                String strOptString3 = jSONObject.optString("enter_from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://aweme/detail/");
                sb.append(strOptString2);
                C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                c1b0h.LIZIZ("react_session_id", strOptString);
                c1b0h.LIZIZ("page_type", strOptString3);
                c1b0h.LIZIZ("refer", strOptString3);
                c1b0h.LIZIZ("video_from", "from_feeds_operate_optimized");
                c1b0h.LIZIZ("entrance_info", jSONObject.optString("entrance_info"));
                c1b0h.LIZIZ("feed_param_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (jSONObject.has("log_extra")) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("log_extra"));
                    c1b0h.LIZIZ("carrier_type", jSONObject2.optString("carrier_type"));
                    c1b0h.LIZIZ("from_group_id", jSONObject2.optString("from_group_id"));
                    c1b0h.LIZIZ("refer_commodity_id", jSONObject2.optString("refer_commodity_id"));
                    c1b0h.LIZIZ("data_type", jSONObject2.optString("data_type"));
                    c1b0h.LIZIZ("previous_page", jSONObject2.optString("previous_page"));
                    c1b0h.LIZIZ("enter_from", jSONObject2.optString("enter_from"));
                    c1b0h.LIZIZ("tab_name", jSONObject2.optString("tab_name"));
                }
                if (jSONObject.has("new_log_extra")) {
                    c1b0h.LIZIZ("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(jSONObject.optString("new_log_extra"))));
                }
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
                if (strOptString3.equals("page_mission_list") && iCommerceNationalTaskServiceLJJIIJZLJL != null && iCommerceNationalTaskServiceLJJIIJZLJL.LJIL()) {
                    String strLJIILJJIL = iCommerceNationalTaskServiceLJJIIJZLJL.LJIILJJIL();
                    if (!TextUtils.isEmpty(strLJIILJJIL)) {
                        c1b0h.LIZIZ("challenge_id", strLJIILJJIL);
                        c1b0h.LIZIZ("previous_page", "light_mission_detail");
                    }
                }
                if (jSONObject.has("current_time")) {
                    c1b0h.LIZ((int) (jSONObject.optDouble("current_time") * 1000.0d), "video_current_position");
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        Object tag = activity.findViewById(android.R.id.content).getTag(R.id.b___res_0x7f0a1347);
                        if ((tag instanceof Map) && (((Map) tag).get(strOptString) instanceof FEDataContainer)) {
                            FEDataContainer fEDataContainer = (FEDataContainer) ((Map) tag).get(strOptString);
                            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.buildRoute(activity);
                            detailFeedRouterBuildRoute.dataExtension(FEDataExtension.class, fEDataContainer);
                            detailFeedRouterBuildRoute.withUrl(c1b0h.LIZJ());
                            detailFeedRouterBuildRoute.open();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Task.call(new ACallableS27S1200000_26(context, strOptString, c1b0h, 4), Task.UI_THREAD_EXECUTOR);
                bool = Boolean.TRUE;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (bool.booleanValue()) {
                i = 1;
            } else {
                i = -1;
            }
            jSONObject3.put("code", i);
            c19716711yM.onRawSuccess(jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv31", "opawdet", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final LiveHotSpotListDialog LJJIJIL(Activity activity, String str, String str2, boolean z) {
        return new LiveHotSpotListDialog(activity, z, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final void LJJJJ(Activity activity, String str, String str2, String str3, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("report_type", str).appendQueryParameter("report_from", "live").appendQueryParameter("object_id", str2).appendQueryParameter("owner_id", str3);
        HashMap map2 = (HashMap) map;
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        ComplianceServiceProvider.reportService().LIZIZ(activity, builderAppendQueryParameter);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService
    public final AbstractDialog LJIIJJI(Context context, String str, CharSequence charSequence, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
        if (context == null) {
            return null;
        }
        GameCPLogger.LIZ("LiveHostOuterService", "buildDuxDialog: ");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(str);
        duxAlertDialogBuilder.message(charSequence);
        duxAlertDialogBuilder.LJJIL = false;
        if (!TextUtils.isEmpty(str2)) {
            duxAlertDialogBuilder.LJIILJJIL(str2, onClickListener);
        }
        if (!TextUtils.isEmpty(str3)) {
            duxAlertDialogBuilder.LJIIIZ(str3, onClickListener2);
        }
        return duxAlertDialogBuilder.build();
    }
}
