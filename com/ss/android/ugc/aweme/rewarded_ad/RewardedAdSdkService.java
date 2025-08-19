package com.ss.android.ugc.aweme.rewarded_ad;

import X.AbstractC21454518qy;
import X.C12GU;
import X.C1552630qOg;
import X.C1558640qYN;
import X.C18O9;
import X.C18PG;
import X.C18PI;
import X.C18PX;
import X.C19761912Dm;
import X.C19809812Vx;
import X.C21455918rC;
import X.C21456018rD;
import X.C21472318tq;
import X.C21484618vp;
import X.C2405641Izf;
import X.C709802j7;
import X.C943760aYd;
import X.InterfaceC1149120ftr;
import X.InterfaceC1251780iZR;
import X.InterfaceC1552640qOh;
import X.InterfaceC19807012Uv;
import X.InterfaceC21320818Pb;
import X.InterfaceC21455018r3;
import X.InterfaceC21456618rJ;
import X.InterfaceC21457118rO;
import X.InterfaceC21460018rr;
import X.InterfaceC21471818tl;
import X.InterfaceC776490URg;
import X.InterfaceC822190W7a;
import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.IExternalLynxBridgeMethodProvider;
import com.bytedance.android.ad.rewarded.api.IHostBehaviorsProvider;
import com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.web.IWebView;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.PlayableAdJsBridge;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ad.lynx.api.ILynxEmojiAdapterFactory;
import com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper;
import com.ss.android.ad.lynx.api.model.LynxBaseEmojiWrapper;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IOpenWebListener;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.IVideoCreativeListener;
import com.ss.android.excitingvideo.depend.IRouterDepend;
import com.ss.android.excitingvideo.dynamicad.DynamicAdManager;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.AdEventModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.view.LoadingDialogStyle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.download.RewardedAdDownloadHelperKt;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.model.IPlugin;
import com.ss.android.ugc.aweme.rewarded_ad.model.PluginState;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import com.ss.android.ugc.aweme.rewarded_ad.network.ResourcePreloadListenerImpl;
import com.ss.android.ugc.aweme.rewarded_ad.plugin.RewardedAdPluginDepend;
import com.ss.android.ugc.aweme.rewarded_ad.router.RewardedAdRouterUtils;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RewardedAdSdkService implements IRewardedAdSdkService {
    public static volatile boolean LIZ;
    public static final RewardedAdPluginDepend LIZIZ = new RewardedAdPluginDepend();
    public static volatile boolean LIZJ;
    public static volatile RewardedAdSdkService LIZLLL;

    public static RewardedAdSdkService LIZIZ() {
        if (LIZLLL == null) {
            synchronized (RewardedAdSdkService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new RewardedAdSdkService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void sendAppBackLog(AdInfo adInfo, String str) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
    }

    public static IRewardedAdSdkService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRewardedAdSdkService.class, false);
        if (serviceFromMap != null) {
            return (IRewardedAdSdkService) serviceFromMap;
        }
        return LIZIZ();
    }

    public static void LJ() {
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        RewardedAdPluginDepend rewardedAdPluginDepend = LIZIZ;
        rewardedAdPluginDepend.LIZ(IPlugin.LYNX, new InterfaceC776490URg() { // from class: X.18r9
            @Override // X.InterfaceC776490URg
            public final void LIZ(PluginState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(IPlugin.LYNX);
                sb.append(' ');
                sb.append(state);
                sb.append(", isDynamicAdEnable=");
                sb.append(DynamicAdManager.getInstance().isDynamicAdEnable());
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
            }
        });
        rewardedAdPluginDepend.LIZ(IPlugin.REWARD_AD, new InterfaceC776490URg() { // from class: X.18rA
            @Override // X.InterfaceC776490URg
            public final void LIZ(PluginState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(IPlugin.REWARD_AD);
                sb.append(' ');
                sb.append(state);
                sb.append(", isDynamicAdEnable=");
                sb.append(DynamicAdManager.getInstance().isDynamicAdEnable());
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void setDialogInfoListener(InterfaceC21471818tl interfaceC21471818tl) {
        IDialogInfoListener iDialogInfoListenerUnWrap;
        if (interfaceC21471818tl != null) {
            iDialogInfoListenerUnWrap = RewardedAdUtilsKt.unWrap(interfaceC21471818tl);
        } else {
            iDialogInfoListenerUnWrap = null;
        }
        ExcitingVideoAd.setDialogInfoListener(iDialogInfoListenerUnWrap);
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void ensureInitialized(Context context) {
        IRewardedAdHostService iRewardedAdHostServiceLJII;
        RewardedAdSdkInitTask rewardedAdSdkInitTaskLIZ;
        if (LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardedAdService not initialized before used in process ");
        sb.append(C709802j7.LIZ());
        RewardLogUtils.error(StringBuilderCache.release(sb), new IllegalStateException());
        if (C709802j7.LIZIZ() && (iRewardedAdHostServiceLJII = RewardedAdHostService.LJII()) != null && (rewardedAdSdkInitTaskLIZ = iRewardedAdHostServiceLJII.LIZ()) != null) {
            rewardedAdSdkInitTaskLIZ.run(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final boolean openAdLynxPage(Context context, AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1558640qYN.LIZ(context, adInfo);
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final boolean openSSLocalUrlForMiniApp(Context context, AdInfo adInfo) {
        String openUrl;
        if (context == null || adInfo == null || (openUrl = adInfo.getOpenUrl()) == null || openUrl.length() <= 0 || 1 == 0) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(openUrl, "sslocal://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(openUrl, "localsdk://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://", false, 2, null)) {
            return false;
        }
        return RewardedAdRouterUtils.open(context, adInfo);
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final boolean openWechatForMiniApp(Context context, AdInfo adInfo, Runnable runnable) {
        return C19809812Vx.LIZ(context, adInfo, runnable);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final synchronized void init(Application application, RewardedAdDependParams rewardedAdDependParams, boolean z) {
        boolean zIsDebug;
        ILiveService iLiveService;
        if (LIZ) {
            return;
        }
        if (application == null) {
            return;
        }
        if (rewardedAdDependParams == null) {
            return;
        }
        LIZ = true;
        RewardLogUtils.debug("RewardedAdService init start");
        if (!z) {
            C2405641Izf.LIZ(application);
        }
        C1552630qOg.LIZ = rewardedAdDependParams;
        BDAServiceManager.setEnableAdSdkRuntime(true);
        Object liveService = null;
        if (!z) {
            ExcitingVideoAd.init(null, null, null, new IOpenWebListener() { // from class: X.18rB
                @Override // com.ss.android.excitingvideo.IOpenWebListener
                public final void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
                    if (context == null) {
                        return;
                    }
                    new C21472318tq().open(context, new RouterParams(baseAd, str, str2, null, str3, null, null, null, null, null, null, Boolean.TRUE, null));
                }
            }, null);
            BDAServiceManager.registerService(ITTDownloaderDepend.class, new C12GU() { // from class: X.12GV
                @Override // X.C12GU, com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
                public final void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
                    RewardedAdDownloadHelperKt.replaceBackUrlForDownloadModelIfNeed(downloadModel);
                    super.bind(context, i, downloadStatusChangeListener, downloadModel);
                }
            });
            ExcitingVideoAd.setResourcePreloadListener(new ResourcePreloadListenerImpl());
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService.init.1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final int getPriority() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    boolean zIsDebug2;
                    IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                    if (iAppContextDepend != null) {
                        zIsDebug2 = iAppContextDepend.isDebug();
                    } else {
                        zIsDebug2 = false;
                    }
                    ExcitingVideoAd.initDynamicAd(null, zIsDebug2);
                }
            });
            transaction.commit();
        } else {
            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
            if (iAppContextDepend != null) {
                zIsDebug = iAppContextDepend.isDebug();
            } else {
                zIsDebug = false;
            }
            ExcitingVideoAd.initDynamicAd(null, zIsDebug);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJ();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ExcitingVideoAd.initSDKMonitor(null, null, null);
        BDAServiceManager.registerServiceFactory(InterfaceC822190W7a.class, new InterfaceC19807012Uv<InterfaceC822190W7a>() { // from class: X.18bs
            @Override // X.InterfaceC19807012Uv
            public final InterfaceC822190W7a create(Object obj) {
                return new InterfaceC822190W7a() { // from class: X.0WNw
                    @Override // X.InterfaceC822190W7a
                    public final void LIZ(Context context, String content) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(content, "content");
                        Object systemService = context.getSystemService("clipboard");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                        TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) systemService, TokenCert.Companion.with("bpea-reward_ad_clipboard"), ClipData.newPlainText(content, content));
                    }
                };
            }
        });
        BDAServiceManager.registerServiceFactory(InterfaceC1251780iZR.class, new InterfaceC19807012Uv<InterfaceC1251780iZR>() { // from class: X.18bt
            @Override // X.InterfaceC19807012Uv
            public final InterfaceC1251780iZR create(Object obj) {
                return new InterfaceC1251780iZR() { // from class: X.0iZQ
                    @Override // X.InterfaceC1251780iZR
                    public final Sensor LIZ(SensorManager sensorManager) {
                        if (sensorManager != null) {
                            return SensorEntry.Companion.getDefaultSensor(sensorManager, 1, TokenCert.Companion.with("bpea-reward_ad_get_sensor"));
                        }
                        return null;
                    }
                };
            }
        });
        BDAServiceManager.registerService(InterfaceC21455018r3.class, new InterfaceC21455018r3() { // from class: X.0Hju
            @Override // X.InterfaceC21455018r3
            public final String LIZIZ(Context context) {
                return C453330HjM.LJIILIIL(context);
            }

            @Override // X.InterfaceC21455018r3
            public final String LIZ(Context context) {
                WifiInfo wifiInfoLJIJJLI = C453330HjM.LJIJJLI(context);
                if (wifiInfoLJIJJLI != null) {
                    return WifiInfoEntry.Companion.getSSID(wifiInfoLJIJJLI, TokenCert.Companion.with("bpea-reward_ad_ssid"));
                }
                return null;
            }
        });
        BDAServiceManager.registerService(InterfaceC1552640qOh.class, new InterfaceC1552640qOh() { // from class: X.0qOd
            @Override // X.InterfaceC1552640qOh
            public final IWebView LIZ(Activity activity, String type, String url, JSONObject jSONObject, VideoAd ad, List list) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(ad, "ad");
                ViewOnAttachStateChangeListenerC1552570qOa viewOnAttachStateChangeListenerC1552570qOa = new ViewOnAttachStateChangeListenerC1552570qOa(activity, type, url, ad, list);
                viewOnAttachStateChangeListenerC1552570qOa.loadUrl(url);
                return viewOnAttachStateChangeListenerC1552570qOa;
            }
        });
        if (!z) {
            ExcitingVideoAd.setRewardAdEventBusImpl(new InterfaceC21460018rr() { // from class: X.18s4
                @Override // X.InterfaceC21460018rr
                public final void register() {
                    EventBusWrapper.register(this);
                }

                @Override // X.InterfaceC21460018rr
                public final void unregister() {
                    EventBusWrapper.unregister(this);
                }

                @Subscribe
                public final void onDiggChanged(C788780Uq9 c788780Uq9) {
                    String str;
                    if (c788780Uq9 == null) {
                        return;
                    }
                    String aid = c788780Uq9.LIZ;
                    Intrinsics.checkNotNullExpressionValue(aid, "aid");
                    if (c788780Uq9.LIZIZ) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk(aid, str) { // from class: X.18s3
                        public final String LIZIZ;
                        public final String LIZJ;

                        @Override // X.AbstractC21459318rk
                        public final JSONObject LIZ() throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("aid", this.LIZIZ);
                            jSONObject.put("status", String.valueOf(this.LIZJ));
                            return jSONObject;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("diggStatusChange");
                            Intrinsics.checkNotNullParameter(aid, "aId");
                            this.LIZIZ = aid;
                            this.LIZJ = str;
                        }
                    });
                }

                @Subscribe
                public final void onFollowStatusChanged(FollowStatus followStatus) {
                    String userId;
                    String str;
                    if (followStatus == null || (userId = followStatus.getUserId()) == null) {
                        return;
                    }
                    if (followStatus.getFollowStatus() == 1) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk(userId, str) { // from class: X.14w8
                        public final String LIZIZ;
                        public final String LIZJ;

                        @Override // X.AbstractC21459318rk
                        public final JSONObject LIZ() throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("user_id", this.LIZIZ);
                            jSONObject.put("status", String.valueOf(this.LIZJ));
                            return jSONObject;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("followStatusChange");
                            Intrinsics.checkNotNullParameter(userId, "userId");
                            this.LIZIZ = userId;
                            this.LIZJ = str;
                        }
                    });
                }
            });
            ExcitingVideoAd.setRouterDepend(new C21472318tq());
            BDAServiceManager.registerService(ILiveService.class, new C21484618vp());
        } else {
            final IMiniAppProcessDepend miniAppProcessDepend = rewardedAdDependParams.getMiniAppProcessDepend();
            if (miniAppProcessDepend != null) {
                ExcitingVideoAd.setRouterDepend(new IRouterDepend(miniAppProcessDepend) { // from class: X.18rG
                    public final IMiniAppProcessDepend LIZ;

                    {
                        Intrinsics.checkNotNullParameter(miniAppProcessDepend, "miniAppProcessDepend");
                        this.LIZ = miniAppProcessDepend;
                    }

                    @Override // com.ss.android.excitingvideo.depend.IRouterDepend
                    public final boolean open(Context context, RouterParams params) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(params, "params");
                        return this.LIZ.router(context, params);
                    }
                });
            }
            IMiniAppProcessDepend miniAppProcessDepend2 = rewardedAdDependParams.getMiniAppProcessDepend();
            if (miniAppProcessDepend2 != null) {
                liveService = miniAppProcessDepend2.getLiveService();
            }
            if ((liveService instanceof ILiveService) && (iLiveService = (ILiveService) liveService) != null) {
                BDAServiceManager.unRegisterServiceFactory(ILiveService.class);
                BDAServiceManager.registerService(ILiveService.class, iLiveService);
            }
        }
        ExcitingVideoAd.setLynxEmojiAdapterFactory(new ILynxEmojiAdapterFactory() { // from class: X.0vKq
            @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterFactory
            public final ILynxEmojiAdapterWrapper create(Context context) {
                if (context == null) {
                    return null;
                }
                final ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
                return new ILynxEmojiAdapterWrapper() { // from class: X.0vKp
                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final int getAllEmojiCount() {
                        return smartAdapter.getAllEmojiCount();
                    }

                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final String getEmojiResourceMd5() {
                        return smartAdapter.getEmojiResourceMd5();
                    }

                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final Drawable getTabIcon(Context context2) {
                        return smartAdapter.getTabIcon(context2);
                    }

                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final boolean isValidEmojiText(String str) {
                        return smartAdapter.isValidEmojiText(str);
                    }

                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final Drawable getRealDrawable(Context context2, String str) {
                        return smartAdapter.getRealDrawable(context2, str);
                    }

                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final List<LynxBaseEmojiWrapper> loadBaseEmoji(int i, int i2) {
                        List<BaseEmoji> listLoadBaseEmoji = smartAdapter.loadBaseEmoji(i, i2);
                        C1742450vKq c1742450vKq = this;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmoji, 10));
                        for (BaseEmoji baseEmoji : listLoadBaseEmoji) {
                            c1742450vKq.getClass();
                            arrayList.add(new LynxBaseEmojiWrapper(baseEmoji.LIZ, baseEmoji.getLocalFilePath(), baseEmoji.getText()));
                        }
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    }

                    @Override // com.ss.android.ad.lynx.api.ILynxEmojiAdapterWrapper
                    public final List<LynxBaseEmojiWrapper> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
                        List<BaseEmoji> listLoadBaseEmojiAndEnsureSize = smartAdapter.loadBaseEmojiAndEnsureSize(list, i);
                        C1742450vKq c1742450vKq = this;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmojiAndEnsureSize, 10));
                        for (BaseEmoji baseEmoji : listLoadBaseEmojiAndEnsureSize) {
                            c1742450vKq.getClass();
                            arrayList.add(new LynxBaseEmojiWrapper(baseEmoji.LIZ, baseEmoji.getLocalFilePath(), baseEmoji.getText()));
                        }
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    }
                };
            }
        });
        ExcitingVideoAd.setVideoCreativeListener(new IVideoCreativeListener() { // from class: X.18rV
            @Override // com.ss.android.excitingvideo.IVideoCreativeListener
            public final void openVideoDetail(Activity activity, VideoAd videoAd) {
            }

            @Override // com.ss.android.excitingvideo.IVideoCreativeListener
            public final void preloadForm(Activity activity, BaseAd baseAd) {
            }

            @Override // com.ss.android.excitingvideo.IVideoCreativeListener
            public final void openCreative(Activity activity, BaseAd baseAd, JSONObject jSONObject) {
                if (activity == null || baseAd == null) {
                    return;
                }
                String type = baseAd.getType();
                if (Intrinsics.areEqual(type, "form")) {
                    IOpenWebListener iOpenWebListener = (IOpenWebListener) BDAServiceManager.getService(IOpenWebListener.class, null);
                    if (iOpenWebListener != null) {
                        iOpenWebListener.openWebUrl(activity, "", baseAd.getFormUrl(), "", "", baseAd);
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(type, "action")) {
                    return;
                }
                String phoneNumber = baseAd.getPhoneNumber();
                if (TextUtils.isEmpty(phoneNumber)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tel:");
                sb.append(Uri.encode(phoneNumber));
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent("android.intent.action.DIAL", Uri.parse(StringBuilderCache.release(sb))));
            }
        });
        if (!z) {
            BDAServiceManager.registerService(AbstractC21454518qy.class, new AbstractC21454518qy() { // from class: X.0hkv
                public long LIZ;
                public int LIZIZ;

                @Override // X.AbstractC21454518qy
                public final Integer LIZ() {
                    C1200880hFL.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    return Integer.valueOf(C1200880hFL.LIZJ);
                }

                @Override // X.AbstractC21454518qy
                public final Integer LIZJ() {
                    SmartHARService.Companion.getClass();
                    return Integer.valueOf(C135L.LIZ.getLastStatus());
                }

                @Override // X.AbstractC21454518qy
                public final Boolean LJII() {
                    C1200880hFL.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    return Boolean.valueOf(C1200880hFL.LIZIZ);
                }

                @Override // X.AbstractC21454518qy
                public final Boolean LJIIIIZZ() {
                    return Boolean.valueOf(NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext()));
                }

                @Override // X.AbstractC21454518qy
                public final JSONObject LIZIZ() {
                    SmartHARService.Companion.getClass();
                    Map<String, Float> lastResult = C135L.LIZ.getLastResult();
                    if (lastResult == null) {
                        return new JSONObject();
                    }
                    return new JSONObject(lastResult);
                }

                @Override // X.AbstractC21454518qy
                public final Float LIZLLL() {
                    C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
                    if (c962250b2SLIZ != null) {
                        return Float.valueOf(c962250b2SLIZ.LIZ);
                    }
                    return null;
                }

                @Override // X.AbstractC21454518qy
                public final Integer LJ() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.LIZ > 30000) {
                        this.LIZIZ = TTNetInit.getEffectiveConnectionType();
                        this.LIZ = jCurrentTimeMillis;
                    }
                    return Integer.valueOf(this.LIZIZ);
                }

                @Override // X.AbstractC21454518qy
                public final Integer LJFF() {
                    C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
                    if (c962250b2SLIZ != null) {
                        return Integer.valueOf(c962250b2SLIZ.LIZ());
                    }
                    return null;
                }
            });
        }
        BDAServiceManager.registerService(IExternalLynxBridgeMethodProvider.class, new IExternalLynxBridgeMethodProvider() { // from class: X.0pOK
            @Override // com.bytedance.android.ad.rewarded.api.IExternalLynxBridgeMethodProvider
            public final List<Class<? extends IDLXBridgeMethod>> providerXBridgeIDLMethods() {
                return null;
            }

            @Override // com.bytedance.android.ad.rewarded.api.IExternalLynxBridgeMethodProvider
            public final List<Class<? extends XCoreBridgeMethod>> provideXBridgeMethods() {
                Object objCreateFailure;
                List<Class<? extends XBridgeMethod>> bridges = BtmBridgeProvider.INSTANCE.getBridges();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = bridges.iterator();
                while (it.hasNext()) {
                    try {
                        objCreateFailure = ((Class) it.next()).asSubclass(XCoreBridgeMethod.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rew.web.ext29", "pro12xbrmet5", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    if (objCreateFailure != null) {
                        arrayList.add(objCreateFailure);
                    }
                }
                return arrayList;
            }

            @Override // com.bytedance.android.ad.rewarded.api.IExternalLynxBridgeMethodProvider
            public final List<IJsBridgeMethod> provide(Context context) {
                if (context == null) {
                    return null;
                }
                final PlayableAdJsBridge playableAdJsBridge = new PlayableAdJsBridge(context);
                Set<String> jsbFunctions = playableAdJsBridge.getJsbFunctions();
                Intrinsics.checkNotNullExpressionValue(jsbFunctions, "getJsbFunctions(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(jsbFunctions, 10));
                for (final String str : jsbFunctions) {
                    Intrinsics.checkNotNull(str);
                    arrayList.add(new IJsBridgeMethod(str, playableAdJsBridge) { // from class: X.0pOa
                        public final String LIZ;
                        public final PlayableAdJsBridge LIZIZ;

                        @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                        public final String getName() {
                            return this.LIZ;
                        }

                        {
                            Intrinsics.checkNotNullParameter(str, "methodName");
                            Intrinsics.checkNotNullParameter(playableAdJsBridge, "playableAdJsBridge");
                            this.LIZ = str;
                            this.LIZIZ = playableAdJsBridge;
                        }

                        @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                        public final void handle(JSONObject jSONObject, IJsBridge jsBridge) {
                            Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                            jsBridge.invokeJsCallback(this.LIZIZ.invoke(this.LIZ, jSONObject));
                        }
                    });
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            }
        });
        if (!z) {
            BDAServiceManager.registerService(IHostBehaviorsProvider.class, new C943760aYd());
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                CallResult callResult2 = callScope2.getCallResult();
                RewardLogUtils.debug("current AP not support IAdShoppingService");
                callResult2.value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
        }
        RewardLogUtils.debug("RewardedAdService init finish");
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final boolean loadAndShowRewardedVideoAd(final Context context, final String str, final String str2, final JSONObject jSONObject, final RewardedVideoAdListener rewardedVideoAdListener) {
        ensureInitialized(context);
        if (context == null) {
            if (rewardedVideoAdListener != null) {
                rewardedVideoAdListener.onError(1003, "client_error: context is null", null);
            }
            return false;
        }
        final ExcitingAdParamsModel excitingAdParamsModelBuild = LIZJ(str, str2, jSONObject, null, false).build();
        ExcitingVideoAd.requestExcitingVideo(excitingAdParamsModelBuild, new InterfaceC21320818Pb(str, str2, context, rewardedVideoAdListener, this, excitingAdParamsModelBuild, jSONObject) { // from class: X.18r7
            public final /* synthetic */ String LIZ;
            public final /* synthetic */ String LIZIZ;
            public final /* synthetic */ Context LIZJ;
            public final /* synthetic */ RewardedVideoAdListener LIZLLL;
            public final /* synthetic */ RewardedAdSdkService LJ;
            public final /* synthetic */ ExcitingAdParamsModel LJFF;

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onComplete(int i, int i2, int i3) {
            }

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onSuccess() {
                final RewardedAdSdkService rewardedAdSdkService = this.LJ;
                Context context2 = this.LIZJ;
                ExcitingAdParamsModel excitingAdParamsModel = this.LJFF;
                Intrinsics.checkNotNull(excitingAdParamsModel);
                String str3 = this.LIZ;
                final RewardedVideoAdListener rewardedVideoAdListener2 = this.LIZLLL;
                rewardedAdSdkService.getClass();
                ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(excitingAdParamsModel, context2, null, 12);
                AdEventModel.Builder builder = new AdEventModel.Builder();
                builder.setTag("landing_ad");
                builder.setLabel("otherclick");
                builder.setRefer(str3);
                AdEventModel adEventModelBuild = builder.build();
                FpsMonitorFactory.Companion.create("reward_ad_sdk").start();
                ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, adEventModelBuild, new IRewardCompleteListener() { // from class: X.18rL
                    @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                    public final void onDestroy() {
                        rewardedAdSdkService.setDialogInfoListener(null);
                        rewardedAdSdkService.getClass();
                        FpsMonitorFactory.Companion.create("reward_ad_sdk").stop();
                    }

                    @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                    public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams completeParams) {
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startExcitingVideo onComplete: rewardType=");
                        sb.append(i);
                        sb.append(", watchTime=");
                        sb.append(completeParams.getWatchTime());
                        sb.append(", inspireTime=");
                        sb.append(completeParams.getInspireTime());
                        sb.append(", rewardedTimes=");
                        C21436218o1 c21436218o1 = completeParams.LIZLLL;
                        if (c21436218o1 != null) {
                            numValueOf = Integer.valueOf(c21436218o1.LIZ);
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        RewardedVideoAdListener rewardedVideoAdListener3 = rewardedVideoAdListener2;
                        if (rewardedVideoAdListener3 != null) {
                            rewardedVideoAdListener3.onComplete(completeParams.getWatchTime(), completeParams.getInspireTime(), completeParams.getInspireTime());
                        }
                    }
                });
                RewardedVideoAdListener rewardedVideoAdListener3 = this.LIZLLL;
                if (rewardedVideoAdListener3 != null) {
                    rewardedVideoAdListener3.onSuccess();
                }
            }

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onError(int i, String str3) {
                onError(i, str3, null);
            }

            @Override // X.InterfaceC21320818Pb
            public final void onError(int i, String str3, JSONObject jSONObject2) {
                AdLog.Log log = AdLog.get(InnerVideoAd.inst().getVideoAd(this.LIZ, this.LIZIZ));
                log.tag("landing_ad");
                log.label("show_fail");
                log.adExtraData("error_code", Integer.valueOf(i));
                log.adExtraData("error_msg", str3);
                log.sendV1(this.LIZJ, true);
                RewardedVideoAdListener rewardedVideoAdListener2 = this.LIZLLL;
                if (rewardedVideoAdListener2 != null) {
                    rewardedVideoAdListener2.onError(i, str3, jSONObject2);
                }
            }
        });
        return true;
    }

    public static ExcitingAdParamsModel.Builder LIZJ(String str, String str2, JSONObject jSONObject, RewardInfo rewardInfo, boolean z) throws JSONException {
        String strOptString;
        JSONObject jSONObjectLIZ;
        ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
        builder.setAdFrom(str);
        builder.setCreatorId(str2);
        builder.setJsonExtra(jSONObject);
        builder.setEnableRewardOneMore(true);
        if (jSONObject != null) {
            builder.setNeedOneStageAmount(jSONObject.optInt("need_one_stage_amount"));
            String strOptString2 = jSONObject.optString("ad_inspire");
            if (!TextUtils.isEmpty(strOptString2)) {
                builder.setAdInspire(strOptString2);
            }
            if (rewardInfo != null && (jSONObjectLIZ = rewardInfo.LIZ()) != null) {
                strOptString = jSONObjectLIZ.optString("task_key");
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                builder.setTaskKey(strOptString);
            }
            String strOptString3 = jSONObject.optString("gid");
            if (strOptString3 != null && strOptString3.length() > 0) {
                builder.setGroupId(strOptString3);
            }
            int iOptInt = jSONObject.optInt("amount", 0);
            if (iOptInt > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("amount", iOptInt);
                jSONObject2.put("amount_type", "gold");
                if (jSONObject.has("experience")) {
                    jSONObject2.put("experience", jSONObject.opt("experience"));
                }
                builder.setRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                builder.setRewardExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            if (rewardInfo != null) {
                JSONObject jSONObject3 = new JSONObject();
                com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject3, "amount", Integer.valueOf(rewardInfo.getAmount()));
                com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject3, "amount_type", rewardInfo.getAmountType());
                com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject3, MiPushMessage.KEY_TITLE, rewardInfo.LIZIZ());
                com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject3, rewardInfo.LIZ());
                builder.setRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                builder.setRewardExtra(rewardInfo.getExtra());
            }
            builder.setIsPreload(z);
        }
        return builder;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void preloadRewardVideoAd(Activity activity, String adFrom, String creatorId, RewardInfo rewardInfo, JSONObject jSONObject, final InterfaceC21456618rJ interfaceC21456618rJ, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        ensureInitialized(activity);
        ExcitingVideoAd.requestExcitingVideo(LIZJ(adFrom, creatorId, jSONObject, rewardInfo, z).build(), new InterfaceC21320818Pb() { // from class: X.18rI
            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onComplete(int i, int i2, int i3) {
            }

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onSuccess() {
                InterfaceC21456618rJ interfaceC21456618rJ2 = interfaceC21456618rJ;
                if (interfaceC21456618rJ2 != null) {
                    interfaceC21456618rJ2.onSuccess();
                }
            }

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onError(int i, String str) {
                InterfaceC21456618rJ interfaceC21456618rJ2 = interfaceC21456618rJ;
                if (interfaceC21456618rJ2 != null) {
                    interfaceC21456618rJ2.onError(i, str, null);
                }
            }

            @Override // X.InterfaceC21320818Pb
            public final void onError(int i, String str, JSONObject jSONObject2) {
                InterfaceC21456618rJ interfaceC21456618rJ2 = interfaceC21456618rJ;
                if (interfaceC21456618rJ2 != null) {
                    interfaceC21456618rJ2.onError(i, str, jSONObject2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void loadRewardVideoAdV2(Activity activity, String adFrom, String creatorId, int i, C19761912Dm c19761912Dm, final InterfaceC21456618rJ interfaceC21456618rJ, JSONObject jSONObject, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        ensureInitialized(activity);
        ExcitingVideoAd.requestExcitingVideo(LIZLLL(this, adFrom, creatorId, i, c19761912Dm, jSONObject, num, null, 64).build(), new InterfaceC21320818Pb() { // from class: X.18rH
            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onComplete(int i2, int i3, int i4) {
            }

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onSuccess() {
                InterfaceC21456618rJ interfaceC21456618rJ2 = interfaceC21456618rJ;
                if (interfaceC21456618rJ2 != null) {
                    interfaceC21456618rJ2.onSuccess();
                }
            }

            @Override // com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onError(int i2, String str) {
                InterfaceC21456618rJ interfaceC21456618rJ2 = interfaceC21456618rJ;
                if (interfaceC21456618rJ2 != null) {
                    interfaceC21456618rJ2.onError(i2, str, null);
                }
            }

            @Override // X.InterfaceC21320818Pb
            public final void onError(int i2, String str, JSONObject jSONObject2) {
                InterfaceC21456618rJ interfaceC21456618rJ2 = interfaceC21456618rJ;
                if (interfaceC21456618rJ2 != null) {
                    interfaceC21456618rJ2.onError(i2, str, jSONObject2);
                }
            }
        });
    }

    public static ExcitingAdParamsModel.Builder LIZLLL(RewardedAdSdkService rewardedAdSdkService, String str, String str2, int i, C19761912Dm c19761912Dm, JSONObject jSONObject, Integer num, C21455918rC c21455918rC, int i2) {
        if ((i2 & 16) != 0) {
            jSONObject = null;
        }
        if ((i2 & 32) != 0) {
            num = null;
        }
        if ((i2 & 64) != 0) {
            c21455918rC = null;
        }
        rewardedAdSdkService.getClass();
        ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
        builder.setAdFrom(str);
        builder.setCreatorId(str2);
        builder.setRitIdentity(i);
        builder.setEnableRewardOneMore(true);
        if (jSONObject != null) {
            builder.setBusinessExtraData(jSONObject);
        }
        if (c19761912Dm != null) {
            builder.setRewardInfo(GsonUtilKt.toJsonString(c19761912Dm));
            builder.setRewardExtra(GsonUtilKt.toJsonString(c19761912Dm));
        }
        if (num != null && ArraysKt___ArraysKt.getIndices(LoadingDialogStyle.values()).contains(num.intValue())) {
            builder.setShowRequestLoading(true);
            builder.setRequestLoadingDialogStyle(LoadingDialogStyle.values()[num.intValue()]);
        }
        if (c21455918rC != null && c21455918rC.LJ()) {
            builder.setActivityTransitionAnimStyle(new C21456018rD(c21455918rC.LIZJ(), c21455918rC.LIZLLL(), c21455918rC.LIZ(), c21455918rC.LIZIZ()));
        }
        return builder;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void showPreloadedRewardVideoAd(Activity activity, String adFrom, String creatorId, RewardInfo rewardInfo, final JSONObject jSONObject, final InterfaceC21457118rO interfaceC21457118rO, C18PI c18pi, boolean z, boolean z2) {
        final C18PG c18pg;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        ensureInitialized(activity);
        if (!InnerVideoAd.inst().hasVideoCacheModel(adFrom, creatorId)) {
            if (interfaceC21457118rO != null) {
                interfaceC21457118rO.onError(1006, "no ad cache", null);
                return;
            }
            return;
        }
        ExcitingAdParamsModel excitingAdParamsModelBuild = LIZJ(adFrom, creatorId, jSONObject, rewardInfo, z2).build();
        if (c18pi == null) {
            c18pg = null;
        } else {
            c18pg = new C18PG(rewardInfo, c18pi);
        }
        Intrinsics.checkNotNull(excitingAdParamsModelBuild);
        ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(excitingAdParamsModelBuild, activity, c18pg, 8);
        excitingVideoConfig.LJFF = z;
        excitingVideoConfig.LJI = new C18O9(jSONObject) { // from class: X.18O8
            public final JSONObject LIZ;

            {
                this.LIZ = jSONObject;
            }

            @Override // X.C18O9
            public final void LIZ(C18O6 oneStageModel, C18OA callback) throws JSONException {
                Intrinsics.checkNotNullParameter(oneStageModel, "oneStageModel");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1758450vke c1758450vke = oneStageModel.LIZIZ;
                if (c1758450vke != null) {
                    Integer numValueOf = Integer.valueOf(c1758450vke.LIZ);
                    if (numValueOf.intValue() > 0) {
                        int iIntValue = numValueOf.intValue();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("amount", iIntValue);
                        jSONObject2.put("amount_type", "gold");
                        JSONObject jSONObject3 = this.LIZ;
                        if (jSONObject3 != null && jSONObject3.has("experience")) {
                            jSONObject2.put("experience", this.LIZ.opt("experience"));
                        }
                        callback.LIZIZ(new C0CV9(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("one stage amount is not valid = ");
                sb.append(oneStageModel);
                StringBuilderCache.release(sb);
                callback.LIZ();
            }
        };
        FpsMonitorFactory.Companion.create("reward_ad_sdk").start();
        ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, null, new IRewardCompleteListener() { // from class: X.18rM
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onDestroy() {
                InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                if (interfaceC21457118rO2 != null) {
                    interfaceC21457118rO2.onClose();
                }
                this.setDialogInfoListener(null);
                this.getClass();
                FpsMonitorFactory.Companion.create("reward_ad_sdk").stop();
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onShow(int i, int i2) {
                InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                if (interfaceC21457118rO2 != null) {
                    interfaceC21457118rO2.LIZIZ(i, i2);
                }
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                if (interfaceC21457118rO2 != null) {
                    interfaceC21457118rO2.onError(1006, errorMsg, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.18PJ] */
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams completeParams) {
                Integer numValueOf;
                int i2;
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showPreloadedRewardVideoAd onRewardComplete: rewardType=");
                sb.append(i);
                sb.append(", watchTime=");
                sb.append(completeParams.getWatchTime());
                sb.append(", inspireTime=");
                sb.append(completeParams.getInspireTime());
                sb.append(", rewardedTimes=");
                C21436218o1 c21436218o1 = completeParams.LIZLLL;
                String strOptString = null;
                if (c21436218o1 != null) {
                    numValueOf = Integer.valueOf(c21436218o1.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                        if (interfaceC21457118rO2 != null) {
                            int watchTime = completeParams.getWatchTime();
                            int inspireTime = completeParams.getInspireTime();
                            C21436218o1 c21436218o12 = completeParams.LIZLLL;
                            if (c21436218o12 != null) {
                                i4 = c21436218o12.LIZ;
                            } else {
                                i4 = 0;
                            }
                            int i5 = i4 + 1;
                            C21457218rP c21457218rP = completeParams.LJ;
                            interfaceC21457118rO2.LIZ(new C12CW(watchTime, inspireTime, i5, c21457218rP.LIZ, c21457218rP.LIZIZ, completeParams.LIZJ));
                        }
                        C18PG c18pg2 = c18pg;
                        if (c18pg2 != null) {
                            C21436218o1 c21436218o13 = completeParams.LIZLLL;
                            if (c21436218o13 != null) {
                                i3 = c21436218o13.LIZ;
                            } else {
                                i3 = 0;
                            }
                            int i6 = i3 - 1;
                            JSONObject jSONObject2 = completeParams.LIZJ;
                            if (jSONObject2 != null) {
                                strOptString = jSONObject2.optString("post_done_extra");
                            }
                            RewardInfo rewardInfo2 = (RewardInfo) ((LinkedHashMap) c18pg2.LIZJ).get(Integer.valueOf(i6));
                            if (rewardInfo2 != null) {
                                if (strOptString != null && strOptString.length() != 0) {
                                    rewardInfo2.LIZJ(strOptString);
                                }
                                c18pg2.LIZIZ.LIZIZ(i6, new C18PQ() { // from class: X.18PJ
                                    @Override // X.C18PQ
                                    public final void onError(int i7, String str) {
                                    }

                                    @Override // X.C18PQ
                                    public final void onSuccess(RewardInfo rewardInfo3) {
                                        Intrinsics.checkNotNullParameter(rewardInfo3, "rewardInfo");
                                    }
                                }, rewardInfo2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC21457118rO interfaceC21457118rO3 = interfaceC21457118rO;
                if (interfaceC21457118rO3 == null) {
                    return;
                }
                int watchTime2 = completeParams.getWatchTime();
                int inspireTime2 = completeParams.getInspireTime();
                if (completeParams.getWatchTime() >= completeParams.getInspireTime()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                C21457218rP c21457218rP2 = completeParams.LJ;
                interfaceC21457118rO3.LIZ(new C12CW(watchTime2, inspireTime2, i2, c21457218rP2.LIZ, c21457218rP2.LIZIZ, completeParams.LIZJ));
            }
        });
        if (interfaceC21457118rO != null) {
            interfaceC21457118rO.onSuccess();
        }
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService
    public final void showRewardVideoAdV2(Activity activity, String adFrom, String creatorId, int i, C19761912Dm c19761912Dm, final InterfaceC21457118rO interfaceC21457118rO, InterfaceC1149120ftr interfaceC1149120ftr, JSONObject jSONObject, C21455918rC c21455918rC) {
        final C18PX c18px;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        ensureInitialized(activity);
        ExcitingAdParamsModel excitingAdParamsModelBuild = LIZLLL(this, adFrom, creatorId, i, c19761912Dm, jSONObject, null, c21455918rC, 32).build();
        if (!ExcitingVideoAd.hasAdCache(excitingAdParamsModelBuild)) {
            if (interfaceC21457118rO != null) {
                interfaceC21457118rO.onError(4, "no ad cache", null);
                return;
            }
            return;
        }
        if (interfaceC1149120ftr == null) {
            c18px = null;
        } else {
            c18px = new C18PX(c19761912Dm, interfaceC1149120ftr);
        }
        Intrinsics.checkNotNull(excitingAdParamsModelBuild);
        ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(excitingAdParamsModelBuild, activity, c18px, 8);
        excitingVideoConfig.LJFF = true;
        FpsMonitorFactory.Companion.create("reward_ad_sdk").start();
        ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, null, new IRewardCompleteListener() { // from class: X.18rN
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onDestroy() {
                InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                if (interfaceC21457118rO2 != null) {
                    interfaceC21457118rO2.onClose();
                }
                ExcitingVideoAd.setDialogInfoListener(null);
                this.getClass();
                FpsMonitorFactory.Companion.create("reward_ad_sdk").stop();
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onShow(int i2, int i3) {
                InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                if (interfaceC21457118rO2 != null) {
                    interfaceC21457118rO2.LIZIZ(i2, i3);
                }
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onError(int i2, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                if (interfaceC21457118rO2 != null) {
                    interfaceC21457118rO2.onError(4, errorMsg, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.12gm] */
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onRewardComplete(int i2, IRewardCompleteListener.RewardCompleteParams completeParams) {
                Integer numValueOf;
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showRewardVideoAdV2 onRewardComplete: rewardType=");
                sb.append(i2);
                sb.append(", watchTime=");
                sb.append(completeParams.getWatchTime());
                sb.append(", inspireTime=");
                sb.append(completeParams.getInspireTime());
                sb.append(", rewardedTimes=");
                C21436218o1 c21436218o1 = completeParams.LIZLLL;
                if (c21436218o1 != null) {
                    numValueOf = Integer.valueOf(c21436218o1.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                int i5 = 0;
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 4) {
                        InterfaceC21457118rO interfaceC21457118rO2 = interfaceC21457118rO;
                        if (interfaceC21457118rO2 != null) {
                            int watchTime = completeParams.getWatchTime();
                            int inspireTime = completeParams.getInspireTime();
                            C21436218o1 c21436218o12 = completeParams.LIZLLL;
                            if (c21436218o12 != null) {
                                i4 = c21436218o12.LIZ;
                            } else {
                                i4 = 0;
                            }
                            int i6 = i4 + 1;
                            C21457218rP c21457218rP = completeParams.LJ;
                            interfaceC21457118rO2.LIZ(new C12CW(watchTime, inspireTime, i6, c21457218rP.LIZ, c21457218rP.LIZIZ, completeParams.LIZJ));
                        }
                        C18PX c18px2 = c18px;
                        if (c18px2 != null) {
                            C21436218o1 c21436218o13 = completeParams.LIZLLL;
                            if (c21436218o13 != null) {
                                i5 = c21436218o13.LIZ;
                            }
                            int i7 = i5 - 1;
                            C19761912Dm c19761912Dm2 = (C19761912Dm) ((LinkedHashMap) c18px2.LIZIZ).get(Integer.valueOf(i7));
                            if (c19761912Dm2 != null) {
                                c18px2.LIZ.LIZ(c19761912Dm2, i7, new Object() { // from class: X.12gm
                                });
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC21457118rO interfaceC21457118rO3 = interfaceC21457118rO;
                if (interfaceC21457118rO3 == null) {
                    return;
                }
                int watchTime2 = completeParams.getWatchTime();
                int inspireTime2 = completeParams.getInspireTime();
                if (completeParams.getWatchTime() >= completeParams.getInspireTime()) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                C21457218rP c21457218rP2 = completeParams.LJ;
                interfaceC21457118rO3.LIZ(new C12CW(watchTime2, inspireTime2, i3, c21457218rP2.LIZ, c21457218rP2.LIZIZ, completeParams.LIZJ));
            }
        });
        if (interfaceC21457118rO != null) {
            interfaceC21457118rO.onSuccess();
        }
    }
}
