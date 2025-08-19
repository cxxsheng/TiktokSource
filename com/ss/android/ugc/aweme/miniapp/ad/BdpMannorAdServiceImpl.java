package com.ss.android.ugc.aweme.miniapp.ad;

import X.AnonymousClass1905;
import X.C0O44;
import X.C0XNL;
import X.C1532120prb;
import X.C1532150pre;
import X.C1550160qKh;
import X.C1552100qNp;
import X.C1558210qXg;
import X.C1565490qjQ;
import X.C1565560qjX;
import X.C1565940qk9;
import X.C1569060qpB;
import X.C1795880wj1;
import X.C190B;
import X.C190C;
import X.C191R;
import X.C21505118z8;
import X.C21505918zG;
import X.C21507818zZ;
import X.C21510218zx;
import X.C879220YUj;
import X.InterfaceC1519340pWz;
import X.InterfaceC1565110qio;
import X.InterfaceC1567060qlx;
import X.InterfaceC1573890qwy;
import X.InterfaceC1791480wbv;
import X.InterfaceC21386218fx;
import X.InterfaceC21430118n2;
import X.InterfaceC21491418wv;
import X.InterfaceC21491918x0;
import X.InterfaceC21493018xB;
import X.InterfaceC21493718xI;
import X.InterfaceC21493818xJ;
import X.InterfaceC21500418yN;
import X.InterfaceC21501618yZ;
import X.InterfaceC21502718yk;
import X.InterfaceC21504018yx;
import X.InterfaceC21504618z3;
import X.InterfaceC21505018z7;
import X.InterfaceC21506818zP;
import X.InterfaceC21508118zc;
import X.InterfaceC21508218zd;
import X.InterfaceC215114190j;
import X.InterfaceC877700YOn;
import X.InterfaceC880320YYp;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiDataServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.IMannorAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorBridgeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.settings.MannorLynxRawDataKeyPathConfig;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.miniapp.ad.download.MiniAppMannorDownloadHandler;
import com.ss.android.ugc.aweme.miniapp.utils.GsonUtil;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoHelper;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS66S0500000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpMannorAdServiceImpl implements BdpMannorAdService {
    public final ConcurrentHashMap<String, ILokiBus> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, InterfaceC1565110qio> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, ConcurrentHashSet<String>> c = new ConcurrentHashMap<>();

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$mannorAdJump$1, reason: invalid class name */
    public static final class AnonymousClass1 implements C191R {
        public final /* synthetic */ String LIZ;

        public AnonymousClass1(String str) {
            this.LIZ = str;
        }

        @Override // X.C191R
        public final void LIZ(String uuid, Integer num, String str, boolean z) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AdIpcBridge.iLokiReturn(this.LIZ, uuid, z, num, str);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$mannorAdJump$2, reason: invalid class name */
    public static final class AnonymousClass2 implements C191R {
        public final /* synthetic */ String LIZ;

        public AnonymousClass2(String str) {
            this.LIZ = str;
        }

        @Override // X.C191R
        public final void LIZ(String uuid, Integer num, String str, boolean z) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AdIpcBridge.iLokiReturn(this.LIZ, uuid, z, num, str);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$mannorAdJump$3, reason: invalid class name */
    public static final class AnonymousClass3 implements C191R {
        public final /* synthetic */ String LIZ;

        public AnonymousClass3(String str) {
            this.LIZ = str;
        }

        @Override // X.C191R
        public final void LIZ(String uuid, Integer num, String str, boolean z) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AdIpcBridge.iLokiReturn(this.LIZ, uuid, z, num, str);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$mannorAdJump$4, reason: invalid class name */
    public static final class AnonymousClass4 implements C191R {
        public final /* synthetic */ String LIZ;

        public AnonymousClass4(String str) {
            this.LIZ = str;
        }

        @Override // X.C191R
        public final void LIZ(String uuid, Integer num, String str, boolean z) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AdIpcBridge.iLokiReturn(this.LIZ, uuid, z, num, str);
        }
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void clearReturnListener(int i) {
        ConcurrentHashSet<String> concurrentHashSet = this.c.get(String.valueOf(i));
        if (concurrentHashSet != null) {
            Iterator<String> it = concurrentHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                this.b.remove(next);
                this.a.remove(next);
            }
        }
    }

    public static Bundle LIZIZ(AdRouterParams adRouterParams) {
        if (adRouterParams == null) {
            return new Bundle();
        }
        Intent intent = new Intent();
        intent.putExtra("bundle_download_app_log_extra", adRouterParams.getCommonData().getLogExtra());
        intent.putExtra("ad_id", adRouterParams.getCommonData().getAdId());
        intent.putExtra("creative_id", String.valueOf(adRouterParams.getCommonData().getCreativeId()));
        intent.putExtra("bundle_web_url", adRouterParams.getWebUrlData().getWebUrl());
        intent.putExtra("bundle_web_title", adRouterParams.getWebUrlData().getWebTitle());
        intent.putExtra("ad_type", adRouterParams.getCommonData().getAdType());
        if (!TextUtils.isEmpty(adRouterParams.getDownloadData().getDownloadUrl())) {
            intent.putExtra("bundle_download_url", adRouterParams.getDownloadData().getDownloadUrl());
            intent.putExtra("bundle_download_app_name", adRouterParams.getDownloadData().getAppName());
            intent.putExtra("bundle_is_from_app_ad", true);
            intent.putExtra("bundle_download_app_icon", adRouterParams.getDownloadData().getAppIcon());
            intent.putExtra(Constants.PACKAGE_NAME, adRouterParams.getDownloadData().getPackageName());
            intent.putExtra("bundle_app_ad_event", adRouterParams.getDownloadData().getAppAdEventTag());
        }
        return intent.getExtras();
    }

    public static boolean LIZLLL(AdInfoData adInfoData, final BdpAppContext bdpAppContext) {
        AdData adData = adInfoData.adData;
        if (adData == null || adData.getGroupType() != 304) {
            return false;
        }
        String strCreateLiveSchema = AdInfoHelper.INSTANCE.createLiveSchema(adInfoData);
        if (!TextUtils.isEmpty(strCreateLiveSchema)) {
            if (strCreateLiveSchema == null) {
                strCreateLiveSchema = "";
            }
            ExtendOperateListener<OpenSchemaError> extendOperateListener = new ExtendOperateListener<OpenSchemaError>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$openLiveRoom$1
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() {
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    String value = MicroAppDrawAdView.AdType.LIVE.getValue();
                    Integer netErrorCode = operateResult.getNetErrorCode();
                    if (netErrorCode != null) {
                        iIntValue = netErrorCode.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    AdEventServiceImpl.drawAdCustomError(bdpAppContext2, value, iIntValue, operateResult.getErrMsg());
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    String value = MicroAppDrawAdView.AdType.LIVE.getValue();
                    Integer netErrorCode = operateResult.getNetErrorCode();
                    if (netErrorCode != null) {
                        iIntValue = netErrorCode.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    AdEventServiceImpl.drawAdCustomError(bdpAppContext2, value, iIntValue, operateResult.getErrMsg());
                }
            };
            RouterService routerService = (RouterService) bdpAppContext.getService(RouterService.class);
            Uri uri = Uri.parse(strCreateLiveSchema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            routerService.openSchema(new RouterService.OpenSchemaEntity(uri, false, true), extendOperateListener);
        }
        return true;
    }

    public final void LIZ(int i, String str) {
        if (this.c.get(String.valueOf(i)) == null) {
            this.c.put(String.valueOf(i), new ConcurrentHashSet<>());
        }
        ConcurrentHashSet<String> concurrentHashSet = this.c.get(String.valueOf(i));
        if (concurrentHashSet != null) {
            concurrentHashSet.add(str);
        }
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void initMannorAd(BdpAppContext context, BdpMannorAdService.MannorInitCallback callback) {
        GeckoClient geckoClientCreate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("BdpMannorAdServiceImpl", "start initMannorAd");
        if (ProcessUtil.isMiniAppProcess(context.getApplicationContext())) {
            BdpLogger.i("BdpMannorAdServiceImpl", "initMannorAd in mini process");
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            MiniAppBDASdkRuntimeInitHelper.INSTANCE.ensureInit();
            C1532150pre c1532150pre = C1532150pre.LJ;
            String strLIZ = c1532150pre.LIZ();
            C21505118z8 c21505118z8 = C21505118z8.LIZ;
            C190C c190c = new C190C();
            HashMap map = new HashMap();
            Application applicationContext = context.getApplicationContext();
            BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
            try {
                GeckoConfig.Builder builder = new GeckoConfig.Builder(applicationContext);
                String str = C1532120prb.LIZ;
                builder.host("gecko.zijieapi.com");
                builder.netStack((INetWork) new GeckoXNetImpl());
                builder.statisticMonitor(GeckoUtils.getStatisticMonitor());
                builder.needServerMonitor(GeckoUtils.isNeedServerMonitor());
                builder.appVersion(bdpInfoService.getHostInfo().getUpdateVersionCode());
                String appId = bdpInfoService.getHostInfo().getAppId();
                Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
                builder.appId(Long.parseLong(appId));
                builder.deviceId(bdpInfoService.getHostInfo().getDeviceId(""));
                builder.region("CN");
                builder.accessKey(strLIZ);
                builder.allLocalAccessKeys(strLIZ);
                builder.resRootDir(c1532150pre.LJI());
                builder.setEnableSync(true);
                geckoClientCreate = GeckoClient.create(builder.build());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpMannorAdServiceImpl", "ingecxcli", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initGeckoXClient: ");
                sb.append(Log.getStackTraceString(e));
                BdpLogger.e("BdpMannorAdServiceImpl", StringBuilderCache.release(sb));
                geckoClientCreate = null;
            }
            map.put(strLIZ, geckoClientCreate);
            c190c.LIZ.LIZ = new C0O44(map, CommercializeFeedServiceImpl.LJJJJZI().LJJJ().getLynxBehaviors(), hostApplication);
            C1565940qk9 c1565940qk9 = new C1565940qk9();
            c1565940qk9.LIZ = new InterfaceC21430118n2() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$2$1
                @Override // X.InterfaceC21430118n2
                public final void LIZ(C1795880wj1 atmAdComponentEvent) {
                    Intrinsics.checkNotNullParameter(atmAdComponentEvent, "atmAdComponentEvent");
                }

                @Override // X.InterfaceC21430118n2
                public void onEvent(final C1795880wj1 atmAdComponentEvent) {
                    Intrinsics.checkNotNullParameter(atmAdComponentEvent, "atmAdComponentEvent");
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$2$1$onEvent$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            long jLongValue;
                            AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                            C1795880wj1 c1795880wj1 = atmAdComponentEvent;
                            String str2 = c1795880wj1.LIZ;
                            String str3 = c1795880wj1.LIZIZ;
                            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(c1795880wj1.LIZJ);
                            if (longOrNull != null) {
                                jLongValue = longOrNull.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            JSONObject jSONObject = new JSONObject();
                            C1795880wj1 c1795880wj12 = atmAdComponentEvent;
                            jSONObject.put("is_ad_event", 1);
                            jSONObject.put("log_extra", c1795880wj12.LJ);
                            jSONObject.put("refer", c1795880wj12.LIZLLL);
                            JSONObject jSONObject2 = new JSONObject();
                            Map<String, Object> map2 = c1795880wj12.LJFF;
                            if (map2 != null) {
                                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                                    jSONObject2.put(entry.getKey(), entry.getValue());
                                }
                            }
                            jSONObject.put("ad_extra_data", jSONObject2);
                            adHostIpcProvider.onAdEvent(str2, str3, jLongValue, 0L, jSONObject, null);
                        }
                    });
                }
            };
            c190c.LIZ.LJ = c1565940qk9;
            c190c.LIZ.LJI = new InterfaceC21505018z7() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$3
                @Override // X.InterfaceC21505018z7
                public final boolean isEnable() {
                    return true;
                }

                @Override // X.InterfaceC21505018z7
                public final void LIZ(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    AdALogHelper.LJIIJJI("Spider_Mannor_SDK_Warn", msg);
                }

                @Override // X.InterfaceC21505018z7
                public final void error(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    AdALogHelper.LIZJ(tag, msg);
                }

                @Override // X.InterfaceC21505018z7
                public final void info(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    AdALogHelper.LJIIIIZZ(tag, msg);
                }
            };
            c190c.LIZ.LIZIZ = new InterfaceC21502718yk() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$4
                @Override // X.InterfaceC21502718yk
                public final void sendLogV3(final String str2, final JSONObject jSONObject) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$4$sendLogV3$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).logEventV3(str2, jSONObject);
                        }
                    });
                }

                @Override // X.InterfaceC21502718yk
                public final void track(final String trackLabel, final List list, final Long l, final String str2) {
                    Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$4$track$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long jLongValue;
                            AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                            Gson gson = new Gson();
                            Long l2 = l;
                            if (l2 != null) {
                                jLongValue = l2.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            String json = GsonProtectorUtils.toJson(gson, new AdTrackEventModel(trackLabel, list, jLongValue, str2, null, true, -1L, null));
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            adHostIpcProvider.onC2SEvent(json);
                        }
                    });
                }

                @Override // X.InterfaceC21502718yk
                public final void LIZ(final String str2, final String str3, final String str4, String str5, final String str6, String str7, final String str8, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
                    final JSONObject jSONObject3;
                    if (jSONObject2 == null) {
                        jSONObject3 = new JSONObject();
                    } else {
                        jSONObject3 = jSONObject2;
                    }
                    jSONObject3.put("is_ad_event", 1);
                    jSONObject3.put("log_extra", str7);
                    if (!jSONObject3.has("refer")) {
                        jSONObject3.put("refer", str5);
                    }
                    jSONObject3.put("ad_extra_data", jSONObject);
                    if (jSONObject2 != null) {
                        Iterator<String> itKeys = jSONObject2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject3.put(next, jSONObject2.opt(next));
                        }
                    }
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$4$sendAdLog$2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long jLongValue;
                            Long longOrNull;
                            Long longOrNull2;
                            AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                            String str9 = str3;
                            String str10 = str2;
                            String str11 = str6;
                            long jLongValue2 = -1;
                            if (str11 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str11)) != null) {
                                jLongValue = longOrNull2.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            String str12 = str8;
                            if (str12 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str12)) != null) {
                                jLongValue2 = longOrNull.longValue();
                            }
                            adHostIpcProvider.onAdEvent(str9, str10, jLongValue, jLongValue2, jSONObject3, str4);
                        }
                    });
                }
            };
            AnonymousClass1905 anonymousClass1905 = new AnonymousClass1905();
            anonymousClass1905.LIZ = false;
            anonymousClass1905.LIZIZ = MannorLynxRawDataKeyPathConfig.LIZ();
            c190c.LIZ.LJII = anonymousClass1905;
            c190c.LIZ.LIZJ = new InterfaceC1791480wbv() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$6
                @Override // X.InterfaceC1791480wbv
                public final BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1 LIZ() {
                    return new BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1();
                }
            };
            C1558210qXg c1558210qXg = new C1558210qXg();
            c1558210qXg.LIZ = hostApplication;
            c1558210qXg.LIZIZ = strLIZ;
            c1558210qXg.LIZJ = C1532150pre.LJ.LIZLLL();
            c1558210qXg.LIZLLL = new ALambdaS981S0100000_44(context, 31);
            C190B c190b = c190c.LIZ;
            c190b.LIZLLL = c1558210qXg;
            c21505118z8.LIZLLL(c190b);
            callback.onSuccess();
            return;
        }
        callback.onFailed(1006, "The process does not support advertising");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void postMannorEvent(String uuid, String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ILokiBus iLokiBus = this.a.get(uuid);
        if (iLokiBus != null) {
            iLokiBus.LIZIZ(new C21507818zZ(key, null, null, value));
        }
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void iLokiReturn(String uuid, boolean z, int i, String data) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1565110qio interfaceC1565110qio = this.b.get(uuid);
        if (interfaceC1565110qio != null) {
            if (z) {
                interfaceC1565110qio.onSuccess(data);
            } else {
                interfaceC1565110qio.onFailed(i, data);
            }
        }
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void storeAdDataFromIPC(String uuid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        IMannorBridgeService iMannorBridgeServiceLJIIIIZZ = MannorBridgeServiceImpl.LJIIIIZZ();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
        iMannorBridgeServiceLJIIIIZZ.LJI(hostApplication, uuid, str, str2, str3);
    }

    public static void LIZJ(ViewGroup rootView, final InterfaceC215114190j interfaceC215114190j, final MiniAppContext context, AdInfoData adInfo, final String uuid) {
        int i;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        View viewRealView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        boolean zIsVideoAd = adInfo.isVideoAd();
        if (zIsVideoAd) {
            i = R.id.qha;
        } else {
            i = R.id.qg__res_0x7f0a6d7f;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (zIsVideoAd) {
            if (interfaceC215114190j != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("1275")) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                BdpPool.runOnMain(new ALambdaS66S0500000_44(adInfo, viewGroup, viewRealView, rootView, interfaceC877700YOnLJIIJ, 2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRealView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, BdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(BdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2 bdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2, View view) {
                        String simpleName;
                        AdIpcActivity.mannorAdJumpWithSnapshot(context, uuid, AdIpcActivity.MannorType.FeedLearnMoreButtonClick, "", new JSONObject(), "");
                        interfaceC215114190j.Yd().LJFF(MicroAppDrawAdView.Companion.getAdTag(), new JSONObject(), new JSONObject());
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(bdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2", "com_ss_android_ugc_aweme_miniapp_ad_BdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            }
            return;
        }
        BdpPool.runOnMain(new ALambdaS526S0200000_1(rootView, adInfo, 42));
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void dealMannorMethod(String uuid, String method, String str, JSONObject params, String iLokiReturnUUID, IpcBaseCallback<Boolean> ipcListener) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnUUID, "iLokiReturnUUID");
        Intrinsics.checkNotNullParameter(ipcListener, "ipcListener");
        IMannorBridgeService iMannorBridgeServiceLJIIIIZZ = MannorBridgeServiceImpl.LJIIIIZZ();
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(method, AdIpcBridge.MethodType.shouldShow.value)) {
            ipcListener.onResponse(8, "", Boolean.valueOf(iMannorBridgeServiceLJIIIIZZ.LJ(uuid, str)));
        } else if (Intrinsics.areEqual(method, AdIpcBridge.MethodType.hideComponentOnClose.value)) {
            iMannorBridgeServiceLJIIIIZZ.LIZ(uuid, str, params);
        } else {
            if (!Intrinsics.areEqual(method, AdIpcBridge.MethodType.hideComponentOnHide.value)) {
                return;
            }
            iMannorBridgeServiceLJIIIIZZ.LIZJ(uuid, str, params);
        }
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void reportOtherEvent(final String tag, final String label, String logExtraStr, String refer, final AdData adData, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(logExtraStr, "logExtraStr");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adData, "adData");
        final JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("is_ad_event", 1);
        jSONObject2.put("log_extra", logExtraStr);
        if (!jSONObject2.has("refer")) {
            jSONObject2.put("refer", refer);
        }
        jSONObject2.put("ad_extra_data", jSONObject);
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl.reportOtherEvent.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLongValue;
                AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                String str = tag;
                String str2 = label;
                Long creativeId = adData.getCreativeId();
                long jLongValue2 = -1;
                if (creativeId != null) {
                    jLongValue = creativeId.longValue();
                } else {
                    jLongValue = -1;
                }
                Long groupId = adData.getGroupId();
                if (groupId != null) {
                    jLongValue2 = groupId.longValue();
                }
                adHostIpcProvider.onAdEvent(str, str2, jLongValue, jLongValue2, jSONObject2, "umeng");
            }
        });
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final void mannorAdJump(final Context context, String str, String uuid, String mannorType, String type, JSONObject params, String iLokiReturnUUID) throws JSONException {
        String lynxSchema;
        AdRouterParams.WebUrlData webUrlData;
        String webUrl;
        AdRouterParams.WebUrlData webUrlData2;
        AdRouterParams.LynxData lynxData;
        AdRouterParams.LynxData lynxData2;
        List<String> geckoChannel;
        AdRouterParams.LynxData lynxData3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mannorType, "mannorType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnUUID, "iLokiReturnUUID");
        if (Intrinsics.areEqual(mannorType, AdIpcActivity.MannorType.OpenSchemaInner.value)) {
            AdRouterParams adRouterParams = AdIpcActivity.toAdRouterParams(params);
            String webUrl2 = null;
            if (adRouterParams != null && (lynxData3 = adRouterParams.getLynxData()) != null) {
                lynxSchema = lynxData3.getLynxSchema();
            } else {
                lynxSchema = null;
            }
            String string = "";
            if (!TextUtils.isEmpty(lynxSchema)) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryHandleLynx: lynxData = ");
                if (adRouterParams != null) {
                    lynxData = adRouterParams.getLynxData();
                } else {
                    lynxData = null;
                }
                sb.append(lynxData);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.d("BdpMannorAdServiceImpl", objArr);
                Rifle.Companion companion = Rifle.Companion;
                if (adRouterParams != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(adRouterParams.getLynxData().getLynxSchema()).buildUpon();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("siteId", adRouterParams.getLynxData().getSiteId());
                    jSONObject.put("adId", adRouterParams.getCommonData().getAdId());
                    jSONObject.put("creativeId", String.valueOf(adRouterParams.getCommonData().getCreativeId()));
                    jSONObject.put("logExtra", adRouterParams.getCommonData().getLogExtra());
                    jSONObject.put("webUrl", adRouterParams.getWebUrlData().getWebUrl());
                    jSONObject.put("pageData", adRouterParams.getLynxData().getNativeSiteAdInfo());
                    jSONObject.put("appData", adRouterParams.getLynxData().getAppData());
                    jSONObject.put("hideReport", 1);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    builderBuildUpon.appendQueryParameter("lynx_landing_page_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    builderBuildUpon.appendQueryParameter("lynx_landing_page_title", adRouterParams.getWebUrlData().getWebTitle());
                    string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(string, new ContainerActivityStrategy() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$tryHandleLynx$1
                    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return context;
                    }
                });
                rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
                Bundle bundleLIZIZ = LIZIZ(adRouterParams);
                if (bundleLIZIZ == null) {
                    bundleLIZIZ = new Bundle();
                }
                bundleLIZIZ.putBoolean("hide_nav_bar", true);
                bundleLIZIZ.putBoolean("hide_status_bar", false);
                bundleLIZIZ.putBoolean("bundle_nav_bar_status_padding", true);
                if (adRouterParams != null && (lynxData2 = adRouterParams.getLynxData()) != null && (geckoChannel = lynxData2.getGeckoChannel()) != null) {
                    webUrl2 = (String) CollectionsKt___CollectionsKt.first((List) geckoChannel);
                }
                bundleLIZIZ.putString("lynx_channel_name", webUrl2);
                bundleLIZIZ.putBoolean("is_lynx_landing_page", true);
                bundleLIZIZ.putBoolean("bundle_show_download_status_bar", true);
                rifleLoaderBuilderWith.params(bundleLIZIZ);
                rifleLoaderBuilderWith.LJJIJL = false;
                rifleLoaderBuilderWith.load();
                return;
            }
            if (adRouterParams != null && (webUrlData2 = adRouterParams.getWebUrlData()) != null) {
                webUrl2 = webUrlData2.getWebUrl();
            }
            if (TextUtils.isEmpty(webUrl2)) {
                return;
            }
            BdpLogger.d("BdpMannorAdServiceImpl", "tryHandleWeb");
            Rifle.Companion companion2 = Rifle.Companion;
            if (adRouterParams != null && (webUrlData = adRouterParams.getWebUrlData()) != null && (webUrl = webUrlData.getWebUrl()) != null) {
                string = webUrl;
            }
            RifleLoaderBuilder rifleLoaderBuilderWith2 = companion2.with(string, new ContainerActivityStrategy() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$tryHandleWeb$1
                @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    return context;
                }
            });
            rifleLoaderBuilderWith2.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
            rifleLoaderBuilderWith2.LJJIJL = false;
            rifleLoaderBuilderWith2.LJJIJIL = true;
            rifleLoaderBuilderWith2.params(LIZIZ(adRouterParams));
            rifleLoaderBuilderWith2.load();
            return;
        }
        if (Intrinsics.areEqual(mannorType, AdIpcActivity.MannorType.FeedLearnMoreButtonClick.value)) {
            MannorBridgeServiceImpl.LJIIIIZZ().LIZIZ(uuid, params, iLokiReturnUUID, new AnonymousClass1(str));
            return;
        }
        if (Intrinsics.areEqual(mannorType, AdIpcActivity.MannorType.ButtonClick.value)) {
            MannorBridgeServiceImpl.LJIIIIZZ().LIZLLL(uuid, type, params, iLokiReturnUUID, new AnonymousClass2(str));
        } else if (Intrinsics.areEqual(mannorType, AdIpcActivity.MannorType.CardClick.value)) {
            MannorBridgeServiceImpl.LJIIIIZZ().LJFF(uuid, type, params, iLokiReturnUUID, new AnonymousClass3(str));
        } else {
            if (!Intrinsics.areEqual(mannorType, AdIpcActivity.MannorType.OpenSchema.value)) {
                return;
            }
            MannorBridgeServiceImpl.LJIIIIZZ().LJII(uuid, params, iLokiReturnUUID, new AnonymousClass4(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, X.190j] */
    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public final MicroAppDrawAdView.MannorComponentInfo renderBizComponentAndMannor(final BdpAppContext context, final MicroAppDrawAdView microAppDrawAdView, final AdInfoData adInfo, final int i, final ViewGroup rootView, final NativeComponentService.NativeComponent component, final ParamsProvider componentParamsProvider) throws Throwable {
        Map<String, ComponentData> componentDataMap;
        Map<String, ComponentData> componentDataMap2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(microAppDrawAdView, "microAppDrawAdView");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentParamsProvider, "componentParamsProvider");
        AdData adData = adInfo.adData;
        if (adData == null) {
            return null;
        }
        final String str = adInfo.logExtraStr;
        StyleTemplate styleTemplate = adInfo.styleTemplate;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context.getApplicationContext());
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2531, rootView, true);
        }
        final MiniAppContext miniAppContext = (MiniAppContext) context;
        WebView currentWebView = ((MiniAppStatusService) context.getService(MiniAppStatusService.class)).getCurrentWebView();
        Intrinsics.checkNotNull(currentWebView, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.NestWebView");
        final AbsoluteLayout absoluteLayout = new AbsoluteLayout(miniAppContext, (NestWebView) currentWebView, 0);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zd1)).addView(absoluteLayout, new FrameLayout.LayoutParams(-1, -1));
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$renderBizComponent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                objectRef.element = ((NativeComponentService) context.getService(NativeComponentService.class)).createComponentV1WithContainer(String.valueOf(ComponentIDCreator.create()), i, component, NativeComponentService.RenderType.COVER, componentParamsProvider, absoluteLayout).getData();
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        });
        countDownLatch.await();
        BaseAppComponent baseAppComponent = (BaseAppComponent) objectRef.element;
        if (baseAppComponent == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qg_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            linkedHashMap.put("default", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qg__res_0x7f0a6d7e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            linkedHashMap.put("full_screen", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (!adInfo.isVideoAd()) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0tj_res_0x7f0aae8a);
            if (imageView != null) {
                imageView.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, BdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(BdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1 bdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1, View view) throws JSONException {
                        String simpleName;
                        BdpMannorAdServiceImpl bdpMannorAdServiceImpl = bdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1.a;
                        AdInfoData adInfoData = adInfo;
                        bdpMannorAdServiceImpl.getClass();
                        String logExtraStr = adInfoData.logExtraStr;
                        Intrinsics.checkNotNullExpressionValue(logExtraStr, "logExtraStr");
                        AdData adData2 = adInfoData.adData;
                        Intrinsics.checkNotNullExpressionValue(adData2, "adData");
                        bdpMannorAdServiceImpl.reportOtherEvent("draw_ad", "realtime_click", logExtraStr, "live_button", adData2, null);
                        BdpMannorAdServiceImpl bdpMannorAdServiceImpl2 = bdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1.a;
                        AdInfoData adInfoData2 = adInfo;
                        BdpAppContext bdpAppContext = context;
                        bdpMannorAdServiceImpl2.getClass();
                        BdpMannorAdServiceImpl.LIZLLL(adInfoData2, bdpAppContext);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(bdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1", "com_ss_android_ugc_aweme_miniapp_ad_BdpMannorAdServiceImpl$renderBizComponentAndMannor$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qg__res_0x7f0a6d7e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl.renderBizComponentAndMannor.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC2432452.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC2432452 viewOnClickListenerC2432452, View view) {
                        String simpleName;
                        BdpMannorAdServiceImpl bdpMannorAdServiceImpl = BdpMannorAdServiceImpl.this;
                        AdInfoData adInfoData = adInfo;
                        BdpAppContext bdpAppContext = context;
                        bdpMannorAdServiceImpl.getClass();
                        BdpMannorAdServiceImpl.LIZLLL(adInfoData, bdpAppContext);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC2432452.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpMannorAdServiceImpl$renderBizComponentAndMannor$2", "com_ss_android_ugc_aweme_miniapp_ad_BdpMannorAdServiceImpl$renderBizComponentAndMannor$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Application applicationContext = miniAppContext.getApplicationContext();
        Map<String, Class<? extends InterfaceC1519340pWz>> mapU1 = LokiDataServiceImpl.LIZIZ().u1();
        final int componentId = baseAppComponent.getComponentId();
        if (GsonUtil.LIZ == null) {
            GsonUtil.LIZ = new Gson();
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.LIZ, adData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        if (GsonUtil.LIZ == null) {
            GsonUtil.LIZ = new Gson();
        }
        String json2 = GsonProtectorUtils.toJson(GsonUtil.LIZ, styleTemplate);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        Intrinsics.checkNotNull(str);
        final ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(objectRef2, (Ref.ObjectRef<DuxBasicPanel>) 427);
        final String appId = context.getAppInfo().getAppId();
        AdIpcBridge.storeAdDataFromIPC(string, json, json2, str);
        C1569060qpB c1569060qpB = new C1569060qpB();
        c1569060qpB.LIZJ(InterfaceC21504018yx.class, new InterfaceC21504018yx() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$registerGetJsAppDownloadManager$1
            @Override // X.InterfaceC21504018yx
            public final IMannorDownloadHandler LIZ(ILokiBus lokibus) {
                Intrinsics.checkNotNullParameter(lokibus, "lokibus");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                this.LIZ.a.put(string2, lokibus);
                this.LIZ.LIZ(componentId, string2);
                return new MiniAppMannorDownloadHandler(string2, appId);
            }
        });
        c1569060qpB.LIZJ(InterfaceC1567060qlx.class, new InterfaceC1567060qlx() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$registerSendAdEvent$1
            @Override // X.InterfaceC1567060qlx
            public final void LIZ(final String trackLabel, final List list, final Long l, final String str2, InterfaceC1565110qio iReturn) {
                Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$registerSendAdEvent$1$track$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jLongValue;
                        AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                        Gson gson = new Gson();
                        Long l2 = l;
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        String json3 = GsonProtectorUtils.toJson(gson, new AdTrackEventModel(trackLabel, list, jLongValue, str2, null, true, -1L, null));
                        Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                        adHostIpcProvider.onC2SEvent(json3);
                    }
                });
            }

            @Override // X.InterfaceC1567060qlx
            public void onAdEvent(final String tag, final String label, final String creativeId, String str2, final String str3, final String str4, String str5, JSONObject jSONObject) throws JSONException {
                final JSONObject jSONObject2 = jSONObject;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                jSONObject2.put("is_ad_event", 1);
                jSONObject2.put("log_extra", str2);
                if (!jSONObject2.has("refer")) {
                    jSONObject2.put("refer", str5);
                }
                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$registerSendAdEvent$1$onAdEvent$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jLongValue;
                        Long longOrNull;
                        AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                        String str6 = tag;
                        String str7 = label;
                        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(creativeId);
                        long jLongValue2 = 0;
                        if (longOrNull2 != null) {
                            jLongValue = longOrNull2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String str8 = str3;
                        if (str8 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str8)) != null) {
                            jLongValue2 = longOrNull.longValue();
                        }
                        adHostIpcProvider.onAdEvent(str6, str7, jLongValue, jLongValue2, jSONObject2, str4);
                    }
                });
            }
        });
        c1569060qpB.LIZJ(InterfaceC21491418wv.class, new InterfaceC21491418wv() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$registerGetAppInfo$1
            @Override // X.InterfaceC21491418wv
            public final JSONObject LIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return IMannorAdServiceImpl.LIZJ().LIZ(params);
            }
        });
        c1569060qpB.LIZJ(InterfaceC21500418yN.class, new InterfaceC21500418yN() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$registerHandleJsEvent$1
            @Override // X.InterfaceC21500418yN
            public final void LIZ(JSONObject jSONObject, Object obj) {
                IAdLandPageService.Companion.getClass();
                C1550160qKh.LIZ().adLightPageHandleJs(new C1552100qNp("mannor.openLightLandingPage", jSONObject, null, null, obj));
            }
        });
        c1569060qpB.LIZJ(InterfaceC21501618yZ.class, new InterfaceC21501618yZ() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$1
            @Override // X.InterfaceC21501618yZ
            public final void LIZ(String str2, JSONObject params, InterfaceC1565110qio iReturn) {
                String clickTrackUrlList;
                Object objCreateFailure;
                InterfaceC21502718yk interfaceC21502718yk;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                AdData adData2 = adInfo.adData;
                if (adData2 != null && (clickTrackUrlList = adData2.getClickTrackUrlList()) != null && clickTrackUrlList.length() > 0) {
                    Long creativeId = null;
                    if (1 != 0) {
                        try {
                            UrlModel urlModel = (UrlModel) new Gson().fromJson(clickTrackUrlList, UrlModel.class);
                            if (urlModel != null) {
                                objCreateFailure = urlModel.getUrlList();
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$1", "felea3morbutcl", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        List list = (List) objCreateFailure;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                String str3 = (String) obj;
                                if (str3 != null && str3.length() != 0) {
                                    arrayList.add(obj);
                                }
                            }
                            AdInfoData adInfoData = adInfo;
                            String str4 = str;
                            C190B c190bLIZ = C21505118z8.LIZ.LIZ();
                            if (c190bLIZ != null && (interfaceC21502718yk = c190bLIZ.LIZIZ) != null) {
                                AdData adData3 = adInfoData.adData;
                                if (adData3 != null) {
                                    creativeId = adData3.getCreativeId();
                                }
                                AdData adData4 = adInfoData.adData;
                                if (adData4 != null) {
                                    adData4.getGroupId();
                                }
                                AdData adData5 = adInfoData.adData;
                                if (adData5 != null) {
                                    adData5.getAdId();
                                }
                                interfaceC21502718yk.track("click", arrayList, creativeId, str4);
                            }
                        }
                    }
                }
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                this.b.put(string2, iReturn);
                this.LIZ(componentId, string2);
                AdIpcActivity.mannorAdJumpWithSnapshot(context, string, AdIpcActivity.MannorType.FeedLearnMoreButtonClick, str2, params, string2);
            }
        });
        c1569060qpB.LIZJ(InterfaceC21493018xB.class, new InterfaceC21493018xB() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$2
            @Override // X.InterfaceC21493018xB
            public final boolean LIZ(String str2, JSONObject params) throws InterruptedException {
                Intrinsics.checkNotNullParameter(params, "params");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final CountDownLatch countDownLatch2 = new CountDownLatch(1);
                AdIpcBridge.dealMannorMethod(string, AdIpcBridge.MethodType.shouldShow.value, str2, params, string2, new IpcBaseCallback<Boolean>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$2$shouldShow$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str3, Boolean bool) {
                        if (bool != null) {
                            booleanRef.element = bool.booleanValue();
                        }
                        countDownLatch2.countDown();
                    }
                });
                countDownLatch2.await(2000L, TimeUnit.MILLISECONDS);
                return booleanRef.element;
            }
        });
        c1569060qpB.LIZJ(InterfaceC21508118zc.class, new InterfaceC21508118zc() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$3
            @Override // X.InterfaceC21508118zc
            public final void LIZIZ(String str2, JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                AdIpcBridge.dealMannorMethod(string, AdIpcBridge.MethodType.hideComponentOnHide.value, str2, params, string2, null);
            }

            @Override // X.InterfaceC21508118zc
            public final void LIZ(String str2, JSONObject params) {
                InterfaceC215114190j interfaceC215114190jInvoke;
                InterfaceC21506818zP interfaceC21506818zPLIZLLL;
                InterfaceC877700YOn interfaceC877700YOnLJIIJ;
                View viewRealView;
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(str2, "1281") && (interfaceC215114190jInvoke = aLambdaS875S0100000_44.invoke()) != null && (interfaceC21506818zPLIZLLL = interfaceC215114190jInvoke.LIZLLL(str2)) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                    viewRealView.setVisibility(8);
                }
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                AdIpcBridge.dealMannorMethod(string, AdIpcBridge.MethodType.hideComponentOnClose.value, str2, params, string2, null);
            }
        });
        c1569060qpB.LIZJ(InterfaceC21508218zd.class, new InterfaceC21508218zd() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$4
            @Override // X.InterfaceC21508218zd
            public final void LIZ(String str2, JSONObject params) {
                InterfaceC215114190j interfaceC215114190jInvoke;
                InterfaceC21506818zP interfaceC21506818zPLIZLLL;
                InterfaceC877700YOn interfaceC877700YOnLJIIJ;
                View viewRealView;
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(str2, "1281") && (interfaceC215114190jInvoke = aLambdaS875S0100000_44.invoke()) != null && (interfaceC21506818zPLIZLLL = interfaceC215114190jInvoke.LIZLLL(str2)) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                    viewRealView.setVisibility(0);
                }
            }
        });
        c1569060qpB.LIZJ(InterfaceC21493718xI.class, new InterfaceC21493718xI() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$5
            @Override // X.InterfaceC21493718xI
            public final void LIZ(String str2, JSONObject params, InterfaceC1565110qio iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                this.LIZ.b.put(string2, iReturn);
                this.LIZ.LIZ(componentId, string2);
                AdIpcActivity.mannorAdJumpWithSnapshot(context, string, AdIpcActivity.MannorType.ButtonClick, str2, params, string2);
            }
        });
        c1569060qpB.LIZJ(InterfaceC21493818xJ.class, new InterfaceC21493818xJ() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$6
            @Override // X.InterfaceC21493818xJ
            public final void LIZ(String str2, JSONObject params, InterfaceC1565110qio iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                BdpMannorAdServiceImpl bdpMannorAdServiceImpl = this.LIZ;
                AdInfoData adInfoData = adInfo;
                BdpAppContext bdpAppContext = context;
                bdpMannorAdServiceImpl.getClass();
                if (BdpMannorAdServiceImpl.LIZLLL(adInfoData, bdpAppContext)) {
                    return;
                }
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                this.LIZ.b.put(string2, iReturn);
                this.LIZ.LIZ(componentId, string2);
                AdIpcActivity.mannorAdJumpWithSnapshot(context, string, AdIpcActivity.MannorType.CardClick, str2, params, string2);
            }
        });
        c1569060qpB.LIZJ(InterfaceC21491918x0.class, new InterfaceC21491918x0() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$7
            @Override // X.InterfaceC21491918x0
            public final void LIZ(String str2, JSONObject params, InterfaceC1565110qio iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                this.LIZ.b.put(string2, iReturn);
                this.LIZ.LIZ(componentId, string2);
                AdIpcActivity.mannorAdJumpWithSnapshot(context, string, AdIpcActivity.MannorType.OpenSchema, str2, params, string2);
            }
        });
        c1569060qpB.LIZJ(InterfaceC880320YYp.class, new InterfaceC880320YYp() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$8
            @Override // X.InterfaceC880320YYp
            public final void LIZ(JSONObject params, InterfaceC1565110qio iReturn) {
                boolean zOperateComponent;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("status");
                if (Intrinsics.areEqual(strOptString, "pause")) {
                    zOperateComponent = microAppDrawAdView.operateComponent(MicroAppDrawAdView.OperateType.STOP);
                } else {
                    if (Intrinsics.areEqual(strOptString, "play")) {
                        zOperateComponent = microAppDrawAdView.operateComponent(MicroAppDrawAdView.OperateType.START);
                    }
                    iReturn.onFailed(-1, "");
                }
                if (zOperateComponent) {
                    iReturn.onSuccess(null);
                    return;
                }
                iReturn.onFailed(-1, "");
            }
        });
        c1569060qpB.LIZJ(InterfaceC1573890qwy.class, new InterfaceC1573890qwy() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$9
            @Override // X.InterfaceC1573890qwy
            public final void LIZ(InterfaceC1565110qio iReturn) {
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress_time", Long.valueOf(microAppDrawAdView.getCurrentTime())))));
            }
        });
        c1569060qpB.LIZJ(InterfaceC21386218fx.class, new InterfaceC21386218fx() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorContextProviderFactory$1$10
            @Override // X.InterfaceC21386218fx
            public final void LIZ(InterfaceC1565110qio iReturn) {
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(microAppDrawAdView.getCurrentTime())))));
            }
        });
        C21510218zx c21510218zx = new C21510218zx(mapU1, c1569060qpB, null);
        C1565560qjX.LIZIZ();
        C1565490qjQ c1565490qjQ = new C1565490qjQ(C1565560qjX.LIZ, 2);
        final ALambdaS875S0100000_44 aLambdaS875S0100000_442 = new ALambdaS875S0100000_44(objectRef2, (Ref.ObjectRef<DuxBasicPanel>) 428);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (styleTemplate != null && (componentDataMap2 = styleTemplate.getComponentDataMap()) != null) {
            Iterator<Map.Entry<String, ComponentData>> it = componentDataMap2.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (!TextUtils.isEmpty(key)) {
                    linkedHashMap2.put(key, new InterfaceC21504618z3() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$getMannorComponentLifeCycleMap$1$1
                        @Override // X.InterfaceC21504618z3
                        public final void LIZ(InterfaceC21506818zP interfaceC21506818zP) {
                            C879220YUj.LIZJ(this, interfaceC21506818zP);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LIZIZ(InterfaceC21506818zP interfaceC21506818zP) {
                            C879220YUj.LJIIJ(this, interfaceC21506818zP);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJII(InterfaceC21506818zP interfaceC21506818zP) {
                            C879220YUj.LJII(this, interfaceC21506818zP);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJIIIIZZ(InterfaceC21506818zP interfaceC21506818zP) {
                            C879220YUj.LJFF(this, interfaceC21506818zP);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJIIJ(InterfaceC21506818zP interfaceC21506818zP) {
                            C879220YUj.LIZIZ(this, interfaceC21506818zP);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJ(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                            C879220YUj.LJIIL(this, interfaceC21506818zP, jSONObject);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJFF(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                            C879220YUj.LJI(this, interfaceC21506818zP, jSONObject);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJI(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                            C879220YUj.LJIIIIZZ(this, interfaceC21506818zP, jSONObject);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LJIIIZ(InterfaceC21506818zP mannorComponent, JSONObject extra) {
                            Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                            Intrinsics.checkNotNullParameter(extra, "extra");
                            C879220YUj.LJIIJJI(this, mannorComponent, extra);
                            AdEventServiceImpl.drawAdMannorShowSuccess(miniAppContext, adInfo.type.getValue());
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LIZLLL(InterfaceC21506818zP interfaceC21506818zP, String str2, JSONObject jSONObject) {
                            C879220YUj.LIZ(this, interfaceC21506818zP, str2, jSONObject);
                        }

                        @Override // X.InterfaceC21504618z3
                        public final void LIZJ(InterfaceC21506818zP mannorComponent, int i2, int i3, String str2, JSONObject extra) {
                            Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                            Intrinsics.checkNotNullParameter(extra, "extra");
                            C879220YUj.LIZLLL(this, mannorComponent, extra);
                            BdpMannorAdServiceImpl bdpMannorAdServiceImpl = this;
                            ViewGroup viewGroup = rootView;
                            InterfaceC215114190j interfaceC215114190jInvoke = aLambdaS875S0100000_442.invoke();
                            AdInfoData adInfoData = adInfo;
                            MiniAppContext miniAppContext2 = miniAppContext;
                            String str3 = string;
                            bdpMannorAdServiceImpl.getClass();
                            BdpMannorAdServiceImpl.LIZJ(viewGroup, interfaceC215114190jInvoke, miniAppContext2, adInfoData, str3);
                            AdEventServiceImpl.drawAdMannorShowFail(miniAppContext, adInfo.type.getValue(), i2, str2);
                        }
                    });
                }
            }
        }
        ?? LIZJ = C21505118z8.LIZ.LIZJ(new C21505918zG(applicationContext, adData, str, styleTemplate, "miniapp_draw", linkedHashMap, null, c21510218zx, null, c1565490qjQ, null, null, linkedHashMap2, null, null, false, 2076672));
        objectRef2.element = LIZJ;
        if (LIZJ != 0) {
            LIZJ.render();
            StyleTemplate styleTemplate2 = adInfo.styleTemplate;
            if (styleTemplate2 != null && (componentDataMap = styleTemplate2.getComponentDataMap()) != null && componentDataMap.size() == 2 && componentDataMap.containsKey("1275") && componentDataMap.containsKey("1439")) {
                LIZJ(rootView, LIZJ, miniAppContext, adInfo, string);
            }
        }
        return new MicroAppDrawAdView.MannorComponentInfo(baseAppComponent, (InterfaceC215114190j) objectRef2.element);
    }
}
