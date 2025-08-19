package com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp;

import O.O;
import X.AbstractC1806040wzP;
import X.C0J9U;
import X.C0JMJ;
import X.C0JMK;
import X.C0JMS;
import X.C0ZPA;
import X.C1363110lT0;
import X.C1809660x5F;
import X.C1809720x5L;
import X.C1809740x5N;
import X.C18350070n;
import X.C481170InA;
import X.C481640Inv;
import X.C485620IuL;
import X.HandlerC435800GwB;
import X.InterfaceC1809870x5a;
import Y.ACListenerS66S0100000_29;
import Y.ACListenerS72S0100000_35;
import Y.AObjectS320S0100000_29;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter;
import com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.VmSdk;
import com.facebook.drawee.view.SimpleDraweeView;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppRtcSoInitHelper;
import com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppSoLoader;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp.hostmethod.CheckContactsPermissionMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.RequestContactsPermissionMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ShowOpenAuthHalfMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoListMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoMethod;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.VideoShareHelper;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowHelper;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowLayout;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.services.MiniGameMergeLauncherServiceImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.optimizer.live.sdk.base.IHttpExecutor;
import com.ss.optimizer.live.sdk.base.LiveSDKConfig;
import com.ss.optimizer.live.sdk.base.LiveSDKManager;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import com.ss.videoarch.liveplayer.ILiveSettingBundle;
import com.ss.videoarch.liveplayer.INetworkClient;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.model.LiveURL;
import com.ss.videoarch.liveplayer.utils.URLBuilder;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpCustomMiniAppServiceImpl extends BdpMiniAppServiceImpl {
    public AppbrandLiveWindow a;
    public final List<InterfaceC1809870x5a> b;
    public boolean c;
    public long d;

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final AbstractC1806040wzP getClipManager() {
        return new AbstractC1806040wzP() { // from class: X.0wzk
            @Override // X.AbstractC1806040wzP
            public final void LIZ() {
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [X.0wze] */
            @Override // X.AbstractC1806040wzP
            public final C1806190wze LIZIZ(Activity activity, String templateId, List materialFilePathList, ShareInfoModel shareInfoModel, C1806050wzQ clipCallback, BdpShareCallback shareCallback) {
                Intrinsics.checkNotNullParameter(templateId, "templateId");
                Intrinsics.checkNotNullParameter(materialFilePathList, "materialFilePathList");
                Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
                Intrinsics.checkNotNullParameter(clipCallback, "clipCallback");
                Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
                ?? r0 = new InterfaceC1806180wzd() { // from class: X.0wze
                    @Override // X.InterfaceC1806180wzd
                    public final void cancelClip() {
                        C0J9U.LIZIZ(new Runnable() { // from class: X.0wzt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).cancelCutsame();
                            }
                        });
                    }
                };
                if (activity != null) {
                    VideoShareHelper.LIZ.LIZIZ(activity, templateId, materialFilePathList, shareInfoModel, clipCallback, shareCallback);
                }
                return r0;
            }
        };
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void onFirstFramePaint() throws NumberFormatException {
        this.c = true;
        LIZIZ();
    }

    public BdpCustomMiniAppServiceImpl() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new C1809660x5F());
        arrayList.add(new C1809720x5L());
        arrayList.add(new InterfaceC1809870x5a() { // from class: X.0x5D
            public String LIZ;

            @Override // X.InterfaceC1809870x5a
            public final boolean canHandle(String str) throws UnsupportedEncodingException {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                try {
                    str = URLDecoder.decode(str, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.m.com197", "canh", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.LIZ = Uri.parse(str).getQueryParameter("other_open");
                return !TextUtils.isEmpty(r0);
            }

            @Override // X.InterfaceC1809870x5a
            public final boolean handleAppbrandDisablePage(Context context, String str) {
                MiniGameService.inst().getRouterDepend().handleAppbrandDisablePage(context, this.LIZ);
                return true;
            }
        });
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void destroyLiveWindowView() throws JSONException {
        AppbrandLiveWindow appbrandLiveWindow = this.a;
        if (appbrandLiveWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(appbrandLiveWindow.LJJIIJ, appbrandLiveWindow.LJJIIJZLJL);
        }
        AppbrandLiveWindow appbrandLiveWindow2 = this.a;
        if (appbrandLiveWindow2 != null) {
            BdpLogger.i("AppbrandLiveWindow", "destroyLiveWindow");
            VideoLiveManager videoLiveManager = appbrandLiveWindow2.LJIJI;
            if (videoLiveManager != null && appbrandLiveWindow2.LJIILIIL != null) {
                videoLiveManager.stop();
                appbrandLiveWindow2.LJIJI.releaseAsync();
                appbrandLiveWindow2.LJIJI = null;
                UIUtils.removeParentView(appbrandLiveWindow2.LJIILIIL);
                appbrandLiveWindow2.LJ();
                appbrandLiveWindow2.LJIILIIL = null;
                appbrandLiveWindow2.LIZ = null;
                C0J9U.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).liveWindowAction("unregister_live_stream_end_listener", new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow.8.1
                            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                            public void onResponse(int i, String str, String str2) {
                            }
                        });
                    }
                });
            }
        }
        this.a = null;
        C0J9U.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.destroyLiveWindowView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).liveWindowAction("resume_live_stream", new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.destroyLiveWindowView.1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, String str2) {
                    }
                });
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8 A[PHI: r5
      0x00c8: PHI (r5v1 com.bytedance.bdp.appbase.context.BdpAppContext) = (r5v0 com.bytedance.bdp.appbase.context.BdpAppContext), (r5v3 com.bytedance.bdp.appbase.context.BdpAppContext) binds: [B:37:0x006d, B:39:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.lang.NumberFormatException {
        /*
            r12 = this;
            r7 = r12
            com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow r1 = r7.a
            if (r1 == 0) goto L47
            r4 = 1
            r3 = 0
            boolean r0 = r1.LJJIFFI
            if (r0 == r4) goto L47
            boolean r0 = r7.c
            if (r0 == 0) goto L47
            r5 = 0
            java.lang.String r8 = r1.LJJI
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r0 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r6 = r0.parse(r8)
            com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow r0 = r7.a
            if (r0 == 0) goto L4a
            X.0Inv r2 = r0.LJI
        L1e:
            if (r6 == 0) goto L48
            java.lang.String r0 = "bdp_launch_type"
            java.lang.String r1 = r6.getCustomField(r0)
        L26:
            java.lang.String r0 = "restart"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4c
            java.lang.String r0 = "live_restart_window_status"
            java.lang.String r0 = r6.getCustomField(r0)
            if (r0 == 0) goto L3a
            int r3 = java.lang.Integer.parseInt(r0)
        L3a:
            com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow r2 = r7.a
            if (r2 == 0) goto L47
            Y.ARunnableS39S0101000_29 r1 = new Y.ARunnableS39S0101000_29
            r0 = 0
            r1.<init>(r2, r3, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMainQuickly(r1)
        L47:
            return
        L48:
            r1 = r5
            goto L26
        L4a:
            r2 = r5
            goto L1e
        L4c:
            if (r6 == 0) goto L5e
            java.lang.String r1 = r6.getLocation()
        L52:
            java.lang.String r0 = "lottery"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            r7.LIZ(r4, r3)
            return
        L5e:
            r1 = r5
            goto L52
        L60:
            if (r2 == 0) goto Lcb
            int r1 = r2.LIZLLL
            r0 = 2
            if (r1 != r0) goto L6b
            r7.LIZ(r4, r4)
            return
        L6b:
            com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow r0 = r7.a
            if (r0 == 0) goto Lc8
            com.bytedance.bdp.appbase.context.BdpAppContext r5 = r0.LJFF
            long r0 = r0.LJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto Lc8
            long r0 = r0.longValue()
        L7d:
            long r9 = r2.LIZ
            X.0x5Z r2 = com.ss.android.ugc.aweme.minigame.merge.live.LiveLotteryApi.LIZ
            r2.getClass()
            java.lang.String r2 = "https://webcast.amemv.com"
            com.bytedance.ies.ugc.aweme.network.IRetrofit r3 = com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt.createRetrofit(r2)
            java.lang.Class<com.ss.android.ugc.aweme.minigame.merge.live.LiveLotteryApi> r2 = com.ss.android.ugc.aweme.minigame.merge.live.LiveLotteryApi.class
            java.lang.Object r3 = r3.create(r2)
            java.lang.String r2 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            com.ss.android.ugc.aweme.minigame.merge.live.LiveLotteryApi r3 = (com.ss.android.ugc.aweme.minigame.merge.live.LiveLotteryApi) r3
            io.reactivex.Observable r0 = r3.checkUserRight(r0, r9)
            io.reactivex.Observable r4 = com.im.infra.utils.IMExtKt.composeNetwork(r0)
            kotlin.jvm.internal.ALambdaS13S1100100_11 r6 = new kotlin.jvm.internal.ALambdaS13S1100100_11
            r11 = 1
            r6.<init>(r7, r8, r9, r11)
            Y.AConsumerS122S0100000_35 r3 = new Y.AConsumerS122S0100000_35
            r0 = 19
            r3.<init>(r6, r0)
            r0 = 285(0x11d, float:4.0E-43)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r2
            Y.AConsumerS122S0100000_35 r1 = new Y.AConsumerS122S0100000_35
            r0 = 19
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.im.infra.utils.IMExtKt.autoDispose(r1, r5)
            return
        Lc8:
            r0 = 0
            goto L7d
        Lcb:
            r7.LIZ(r3, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.LIZIZ():void");
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void initVmSdkIfNeed() {
        boolean z;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("interactive_load_vm_config");
        if (settingJson != null && settingJson.optInt("interactive_load_vm_enable") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            BdpLogger.e("MiniAppInitHelper", "do not load vmsdk ");
            return;
        }
        Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
        hostApplication.getPackageName();
        String v8PluginName = VmSdk.getV8PluginName();
        String vmSdkPluginName = VmSdk.getVmSdkPluginName();
        Intrinsics.checkNotNull(v8PluginName);
        C1809740x5N.LIZ(v8PluginName, "v8_libfull.cr");
        Intrinsics.checkNotNull(vmSdkPluginName);
        C1809740x5N.LIZ(vmSdkPluginName, "napi_v8");
        try {
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                if (baseLibDepend.loadSoInHost("lynx_v8_bridge")) {
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.bd.se.m.int43", "lov8brinhos", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vmsdk load liblynx_v8_bridge.so in host error:");
            sb.append(th.getMessage());
            BdpLogger.e("MiniAppInitHelper", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("vmsdk load liblynx_v8_bridge.so");
            sb2.append(" Failed");
            BdpLogger.i("MiniAppInitHelper", StringBuilderCache.release(sb2));
        }
        C1809740x5N.LIZ(vmSdkPluginName, "lynx_v8_bridge");
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, kotlin.Unit] */
    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void initMiniApp(BdpMiniAppService.InitCompleteListener initCompleteListener) {
        super.initMiniApp(initCompleteListener);
        Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
        if (!ProcessUtils.isMainProcess(hostApplication) && !ProcessUtils.isMiniGameProcess()) {
            return;
        }
        MiniAppSoLoader.INSTANCE.initSoLoader(hostApplication);
        MiniAppRtcSoInitHelper.INSTANCE.tryInitRtcSo();
        BdpHostMethodManager.getInstance().registerHostMethod(new BdpHostMethod() { // from class: X.0x57
            public long LIZ;

            public final long LIZ(BdpAppContext bdpAppContext) {
                Bundle bundleLJI = C485620IuL.LJI();
                if (bundleLJI != null) {
                    try {
                        this.LIZ = Long.parseLong(bundleLJI.getString("userId"));
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.hos4.add9", "gusid", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return this.LIZ;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final BdpHostMethodResult callSync(BdpHostMethodParams bdpHostMethodParams) {
                String shareToken;
                try {
                    shareToken = ((com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider) C485620IuL.LJFF(com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider.class)).getShareToken();
                } catch (IpcException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.hos4.add9", "calsy", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                    shareToken = null;
                }
                if (TextUtils.isEmpty(shareToken)) {
                    return buildOk(new JSONObject().put("failed", "token is empty"));
                }
                C1810170x64.LIZ(bdpHostMethodParams.getActivity(), shareToken, LIZ((BdpAppContext) bdpHostMethodParams.getAppContext()), new BdpHostMethodCallback() { // from class: X.0x58
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
                    public final void onResponse(BdpHostMethodResult bdpHostMethodResult) {
                    }
                });
                return buildOk();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final void callAsync(BdpHostMethodParams bdpHostMethodParams, BdpHostMethodCallback bdpHostMethodCallback) {
                String shareToken;
                try {
                    shareToken = ((com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider) C485620IuL.LJFF(com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider.class)).getShareToken();
                } catch (IpcException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.hos4.add9", "calas", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                    shareToken = null;
                }
                if (TextUtils.isEmpty(shareToken)) {
                    bdpHostMethodCallback.onResponse(buildOk(new JSONObject().put("failed", "token is empty")));
                } else {
                    C1810170x64.LIZ(bdpHostMethodParams.getActivity(), shareToken, LIZ((BdpAppContext) bdpHostMethodParams.getAppContext()), bdpHostMethodCallback);
                }
            }
        });
        BdpHostMethodManager.getInstance().registerHostMethod(new ShowVideoMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ShowVideoListMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new CheckContactsPermissionMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new RequestContactsPermissionMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new BdpHostMethod() { // from class: X.0x55
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
            public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).noticeVenusUpdateInfo(params.getActivity().hashCode(), 0);
            }
        });
        BdpHostMethodManager.getInstance().registerHostMethod(new ShowOpenAuthHalfMethod());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        GameCenterServiceImpl.LIZIZ().registerMiniAppMethod(hostApplication);
        if (!ProcessUtils.isMainProcess(hostApplication)) {
            hostApplication.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0wzv
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C0J9U.LIZIZ(new Runnable() { // from class: X.0wzu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).onCloseMicroApp();
                        }
                    });
                }
            });
        }
        if (ProcessUtils.isMainProcess(hostApplication)) {
            final IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.registerLoginOrOutListener(new MpLoginOrOutListener() { // from class: X.0x5B
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener
                    public final void onAccountResult(boolean z, boolean z2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAccountResult: success = ");
                        sb.append(z2);
                        sb.append(", logoutOrSwitchAccount = ");
                        sb.append(z);
                        BdpLogger.i("MergeMiniGameInitHelper", StringBuilderCache.release(sb));
                        if (z2 && z) {
                            try {
                                baseLibDepend.callInBackground(new Runnable() { // from class: X.0IqW
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
                                        Application hostApplication2 = HostAppInfoUtil.getHostApplication();
                                        Intrinsics.checkNotNullExpressionValue(hostApplication2, "getHostApplication(...)");
                                        miniAppIniter.finishAllMiniApp(hostApplication2, "external_miniapp");
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.m.MiniAppInitHelper$registerAccountRefreshListener$1$1", "oacc1res", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("MergeMiniGameInitHelper", e.getStackTrace());
                            }
                        }
                    }
                });
            }
        } else if (ProcessUtils.isMiniGameProcess()) {
            MiniGameService.inst().getBaseLibDepend().initTaskManager();
            MiniGameService.inst().getBaseLibDepend().initALog(hostApplication, "");
            MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).initFresco(hostApplication);
            IMiniGameBaseLibDepend baseLibDepend2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend2 != null) {
                baseLibDepend2.enableStartUpApiWhiteList(false);
                baseLibDepend2.initAlertDialog();
                baseLibDepend2.initJsBridge2();
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                baseLibDepend2.initMiniAppNpth(hostApplication, String.valueOf(MiniAppPluginSelector.LIZ(bizType).getPluginVersionInCurrentProcess()), MiniAppVersionHelper.INSTANCE.getBaseEventParam(hostApplication));
            }
        }
        if (initCompleteListener == null) {
            return;
        }
        initCompleteListener.onComplete();
    }

    public final void LIZ(final boolean z, final boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLiveLotteryTaskView: hasCompletePreTasks=");
        sb.append(z);
        sb.append(", hasCompleteAllTasks=");
        sb.append(z2);
        BdpLogger.i("BdpCustomMiniAppServiceImpl", StringBuilderCache.release(sb));
        final AppbrandLiveWindow appbrandLiveWindow = this.a;
        if (appbrandLiveWindow == null || appbrandLiveWindow.LJJIFFI) {
            return;
        }
        BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0lT6
            @Override // java.lang.Runnable
            public final void run() {
                AppbrandLiveWindow appbrandLiveWindow2 = appbrandLiveWindow;
                boolean z3 = z;
                boolean z4 = z2;
                if (z3) {
                    appbrandLiveWindow2.LIZIZ(z4);
                }
                appbrandLiveWindow2.getClass();
                appbrandLiveWindow2.LJFF(new C1363160lT5(appbrandLiveWindow2));
            }
        });
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean handleAppDisablePage(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC1809870x5a interfaceC1809870x5a = (InterfaceC1809870x5a) it.next();
            if (interfaceC1809870x5a.canHandle(str)) {
                return interfaceC1809870x5a.handleAppbrandDisablePage(context, str);
            }
        }
        return super.handleAppDisablePage(context, str);
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void dismissLiveWindowView(String str, boolean z) throws JSONException {
        AppbrandLiveWindow appbrandLiveWindow = this.a;
        if (appbrandLiveWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(appbrandLiveWindow.LJJIIJ, appbrandLiveWindow.LJJIIJZLJL);
        }
        if (!z) {
            AppbrandLiveWindow appbrandLiveWindow2 = this.a;
            if (appbrandLiveWindow2 != null && !appbrandLiveWindow2.LJJIFFI) {
                BdpLogger.i("AppbrandLiveWindow", "dismissLiveWindow");
                VideoLiveManager videoLiveManager = appbrandLiveWindow2.LJIJI;
                if (videoLiveManager != null && appbrandLiveWindow2.LJIILIIL != null) {
                    videoLiveManager.stop();
                    appbrandLiveWindow2.LJIJI.releaseAsync();
                    appbrandLiveWindow2.LJIJI = null;
                    appbrandLiveWindow2.LJIILIIL.setVisibility(8);
                    appbrandLiveWindow2.LJIJJ.setVisibility(8);
                    C0J9U.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow.7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).liveWindowAction("unregister_live_stream_end_listener", new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow.7.1
                                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                                public void onResponse(int i, String str2, String str3) {
                                }
                            });
                        }
                    });
                }
            }
            C0J9U.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.dismissLiveWindowView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).liveWindowAction("resume_live_stream", new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.dismissLiveWindowView.1.1
                        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                        public void onResponse(int i, String str2, String str3) {
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void showLiveWindowView(BdpAppContext bdpAppContext, String str) throws JSONException, NumberFormatException {
        JSONObject jsonObjectCustomField;
        C481640Inv c481640Inv;
        String str2;
        JSONObject value;
        if (bdpAppContext != null && bdpAppContext.getCurrentActivity() != null) {
            Lazy<JSONObject> lazy = MiniGameCloudSettings.LIZ;
            if (C481170InA.LIZIZ(bdpAppContext.getAppInfo().getAppId()) && (value = MiniGameCloudSettings.LIZ.getValue()) != null && value.optBoolean("closeLiveWindow", false)) {
                BdpLogger.i("BdpCustomMiniAppServiceImpl", "cloud game skip live window");
                return;
            }
            SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
            if (schemaInfo != null && (jsonObjectCustomField = schemaInfo.getJsonObjectCustomField("live_info")) != null) {
                String strOptString = jsonObjectCustomField.optString("live_url");
                String strOptString2 = jsonObjectCustomField.optString("live_user_name");
                String strOptString3 = jsonObjectCustomField.optString("live_user_avatar");
                jsonObjectCustomField.optBoolean("is_landscape");
                long jOptLong = jsonObjectCustomField.optLong("room_id");
                String strOptString4 = jsonObjectCustomField.optString("live_type");
                JSONObject jsonObjectCustomField2 = schemaInfo.getJsonObjectCustomField("lottery_info");
                if (jsonObjectCustomField2 != null) {
                    c481640Inv = new C481640Inv(jsonObjectCustomField2.optLong("lottery_id"), jsonObjectCustomField2.optLong("lottery_draw_time"), jsonObjectCustomField2.optLong("lottery_condition"), jsonObjectCustomField2.optInt("lottery_state"));
                } else {
                    c481640Inv = null;
                }
                if (this.a == null) {
                    this.a = new AppbrandLiveWindow(bdpAppContext, strOptString, strOptString2, strOptString3, C481170InA.LIZIZ(bdpAppContext.getAppInfo().getAppId()), jOptLong, strOptString4, c481640Inv);
                }
                final AppbrandLiveWindow appbrandLiveWindow = this.a;
                if (appbrandLiveWindow != null) {
                    if (appbrandLiveWindow.LJJIFFI) {
                        return;
                    }
                    BdpLogger.i("AppbrandLiveWindow", "showLiveWindow");
                    appbrandLiveWindow.LJJI = str;
                    if (appbrandLiveWindow.LJIILIIL == null) {
                        LayoutInflater layoutInflater = (LayoutInflater) appbrandLiveWindow.LIZ.getSystemService("layout_inflater");
                        ViewGroup viewGroup = (ViewGroup) appbrandLiveWindow.LIZ.findViewById(R.id.content);
                        if (C1363110lT0.LIZIZ()) {
                            RelativeLayout relativeLayout = (RelativeLayout) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d24a8, (ViewGroup) null);
                            appbrandLiveWindow.LJIILIIL = relativeLayout;
                            appbrandLiveWindow.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2487, relativeLayout, false);
                            appbrandLiveWindow.LJIILJJIL = new LiveWindowHelper(appbrandLiveWindow.LJIILIIL, (LiveWindowLayout) appbrandLiveWindow.LJIIIIZZ, new AbsFloatViewDelegate.Property().copy(Intrinsics.areEqual(C1363110lT0.LIZ().LIZ(), Boolean.TRUE) ? 1 : 0, 250, C0ZPA.LIZ(12), C0ZPA.LIZ(12)), appbrandLiveWindow.LJFF.getAppInfo().isLandScape(), "voice_live".equals(appbrandLiveWindow.LJIJJLI), new AObjectS320S0100000_29(appbrandLiveWindow, 7));
                        } else {
                            RelativeLayout relativeLayout2 = (RelativeLayout) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d24a7, (ViewGroup) null);
                            appbrandLiveWindow.LJIILIIL = relativeLayout2;
                            appbrandLiveWindow.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout2, com.ss.android.ugc.aweme.R.id.qup);
                        }
                        viewGroup.addView(appbrandLiveWindow.LJIILIIL);
                        appbrandLiveWindow.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nlz);
                        appbrandLiveWindow.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nnk);
                        appbrandLiveWindow.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nnl);
                        appbrandLiveWindow.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nnj);
                        appbrandLiveWindow.LJIIIZ = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.qu6);
                        if ("voice_live".equals(appbrandLiveWindow.LJIJJLI)) {
                            HSImageView hSImageView = appbrandLiveWindow.LJIIIZ;
                            String strValueOf = String.valueOf(appbrandLiveWindow.LJ);
                            if (!TextUtils.isEmpty(strValueOf) && strValueOf.charAt(strValueOf.length() - 1) % 2 != 0) {
                                str2 = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_j.png";
                            } else {
                                str2 = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_o.png";
                            }
                            ImageLoader.LJIIJ(hSImageView, str2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.qu5).setVisibility(0);
                            RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.quz);
                            roundedImageView.setIsOval(true);
                            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                            Activity activity = appbrandLiveWindow.LIZ;
                            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(appbrandLiveWindow.LIZLLL));
                            bdpLoadImageOptions.into(roundedImageView);
                            bdpImageService.loadImage(activity, bdpLoadImageOptions);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.qu2)).setText(appbrandLiveWindow.LIZJ);
                            C18350070n.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.qu0), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/big_party_radio_effect.webp");
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.qu5).setVisibility(8);
                            float screenWidth = UIUtils.getScreenWidth(appbrandLiveWindow.LIZ) / UIUtils.getScreenHeight(appbrandLiveWindow.LIZ);
                            if (!TextUtils.isEmpty(appbrandLiveWindow.LIZLLL)) {
                                LiveImageUtils.LJIILLIIL(appbrandLiveWindow.LJIIIZ, appbrandLiveWindow.LIZLLL, new LiveBlurProcessor(2, screenWidth, null));
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("res://");
                                sb.append(appbrandLiveWindow.LJFF.getApplicationContext().getPackageName());
                                sb.append("/");
                                sb.append(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0845cd);
                                LiveImageUtils.LJIILLIIL(appbrandLiveWindow.LJIIIZ, StringBuilderCache.release(sb), new LiveBlurProcessor(2, screenWidth, null));
                            }
                        }
                        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0GwB
                            @Override // android.os.Handler
                            public final void handleMessage(Message message) {
                                VideoLiveManager videoLiveManager;
                                try {
                                    StackCarrier.replay(message);
                                    if (1 == message.what && (videoLiveManager = appbrandLiveWindow.LJIJI) != null) {
                                        videoLiveManager.getStaticLog();
                                        sendMessageDelayed(obtainMessage(1), 1000L);
                                    }
                                } finally {
                                    StackCarrier.restore();
                                }
                            }
                        };
                        QmiHandler.setName2(transmitHandler, "AppbrandLiveWindow_initCusView_mEventHandler");
                        appbrandLiveWindow.LJIL = (HandlerC435800GwB) transmitHandler;
                        SurfaceView surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nni);
                        appbrandLiveWindow.LJIJJ = surfaceView;
                        surfaceView.getHolder().setFormat(1);
                        RoundedImageView roundedImageView2 = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nmz);
                        appbrandLiveWindow.LJIILLIIL = roundedImageView2;
                        roundedImageView2.setIsOval(true);
                        BdpImageService bdpImageService2 = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                        Activity activity2 = appbrandLiveWindow.LIZ;
                        BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(Uri.parse(appbrandLiveWindow.LIZLLL));
                        bdpLoadImageOptions2.into(appbrandLiveWindow.LJIILLIIL);
                        bdpImageService2.loadImage(activity2, bdpLoadImageOptions2);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.nna)).setText(appbrandLiveWindow.LIZJ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appbrandLiveWindow.LJIJJ, new ACListenerS66S0100000_29(appbrandLiveWindow, 33));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appbrandLiveWindow.LJIILL, new ACListenerS72S0100000_35(appbrandLiveWindow, 37));
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.q2w);
                        appbrandLiveWindow.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(appbrandLiveWindow.LJJIII);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appbrandLiveWindow.LJIIZILJ, new ACListenerS72S0100000_35(appbrandLiveWindow, 38));
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow.LJIILIIL, com.ss.android.ugc.aweme.R.id.q2x);
                        appbrandLiveWindow.LJIJ = textView;
                        textView.setTextSize(11.0f);
                    }
                    if (appbrandLiveWindow.LIZIZ != null && appbrandLiveWindow.LJIJI == null) {
                        appbrandLiveWindow.LJIILIIL.setVisibility(4);
                        appbrandLiveWindow.LJIJJ.setVisibility(4);
                        String str3 = appbrandLiveWindow.LIZIZ;
                        VideoLiveManager.Builder builderNewBuilder = VideoLiveManager.newBuilder(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication());
                        builderNewBuilder.setRetryTimeout(300000);
                        builderNewBuilder.setProjectKey("android_live_player_demo");
                        builderNewBuilder.setNetworkClient(new INetworkClient() { // from class: X.0IGy
                            public final OkHttpClient LIZ;

                            @Override // com.ss.videoarch.liveplayer.INetworkClient
                            public final INetworkClient.Result doPost(String str4, String str5) {
                                return null;
                            }

                            {
                                OkHttpClient.Builder builderNewBuilder2 = new OkHttpClient().newBuilder();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                builderNewBuilder2.connectTimeout(10L, timeUnit);
                                builderNewBuilder2.readTimeout(10L, timeUnit);
                                builderNewBuilder2.writeTimeout(10L, timeUnit);
                                this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder2);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.videoarch.liveplayer.INetworkClient$Result$Builder] */
                            /* JADX WARN: Type inference failed for: r0v17, types: [org.json.JSONObject] */
                            /* JADX WARN: Type inference failed for: r7v2, types: [org.json.JSONObject] */
                            /* JADX WARN: Type inference failed for: r7v7 */
                            /* JADX WARN: Type inference failed for: r7v9 */
                            @Override // com.ss.videoarch.liveplayer.INetworkClient
                            public final INetworkClient.Result doRequest(String str4, String str5) {
                                String str6;
                                String strString;
                                String str7 = null;
                                String jSONObject = null;
                                ?? r7 = 0;
                                try {
                                    try {
                                        Request.Builder builder = new Request.Builder();
                                        builder.url(str4);
                                        builder.addHeader("host", str5);
                                        Response responseExecute = this.LIZ.newCall(builder.build()).execute();
                                        if (responseExecute.isSuccessful()) {
                                            strString = responseExecute.body().string();
                                            try {
                                                responseExecute.headers().toString();
                                                jSONObject = new JSONObject(strString);
                                                r7 = jSONObject;
                                            } catch (JSONException e) {
                                                e = e;
                                                str6 = jSONObject;
                                                str7 = strString;
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app33", "dore", "org/json/JSONException", ProfileManager.VERSION);
                                                INetworkClient.Result.Builder builderNewBuilder2 = INetworkClient.Result.newBuilder();
                                                builderNewBuilder2.setBody(str7);
                                                builderNewBuilder2.setHeader(str6);
                                                builderNewBuilder2.setException(e);
                                                return builderNewBuilder2.build();
                                            }
                                        } else {
                                            strString = null;
                                        }
                                        ?? NewBuilder = INetworkClient.Result.newBuilder();
                                        NewBuilder.setResponse(r7);
                                        NewBuilder.setBody(strString);
                                        return NewBuilder.build();
                                    } catch (JSONException e2) {
                                        e = e2;
                                        str6 = null;
                                    }
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mi.me.vie3.app33", "dore", "java/io/IOException", ProfileManager.VERSION);
                                    INetworkClient.Result.Builder builderNewBuilder3 = INetworkClient.Result.newBuilder();
                                    builderNewBuilder3.setException(e3);
                                    return builderNewBuilder3.build();
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.mi.me.vie3.app33", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                    INetworkClient.Result.Builder builderNewBuilder4 = INetworkClient.Result.newBuilder();
                                    builderNewBuilder4.setException(e4);
                                    return builderNewBuilder4.build();
                                }
                            }
                        });
                        builderNewBuilder.setForceHttpDns(false);
                        builderNewBuilder.setForceTTNetHttpDns(true);
                        builderNewBuilder.setPlayerType(1);
                        builderNewBuilder.setListener(appbrandLiveWindow.LJJIJIL);
                        builderNewBuilder.setSeiCheckTimeOut(6000L);
                        builderNewBuilder.setSettingsBundle(new ILiveSettingBundle() { // from class: X.0Gtp
                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                            /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[RETURN] */
                            @Override // com.ss.videoarch.liveplayer.ILiveSettingBundle
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final <T> T getSettingsValueForKey(java.lang.String r4, T r5) {
                                /*
                                    r3 = this;
                                    r4.getClass()
                                    int r1 = r4.hashCode()
                                    r0 = 1
                                    java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                    switch(r1) {
                                        case 618674745: goto L49;
                                        case 1377762944: goto L38;
                                        case 1396483895: goto L27;
                                        case 1460202280: goto L10;
                                        default: goto Lf;
                                    }
                                Lf:
                                    return r5
                                L10:
                                    java.lang.String r0 = "live_start_play_buffer_thres"
                                    boolean r0 = r4.equals(r0)
                                    if (r0 == 0) goto Lf
                                    java.lang.Class r1 = r5.getClass()
                                    java.lang.Class<java.lang.Long> r0 = java.lang.Long.class
                                    if (r1 != r0) goto Lf
                                    r0 = 1000(0x3e8, double:4.94E-321)
                                    java.lang.Long r5 = java.lang.Long.valueOf(r0)
                                    return r5
                                L27:
                                    java.lang.String r0 = "live_check_buffering_end_advance"
                                    boolean r0 = r4.equals(r0)
                                    if (r0 == 0) goto Lf
                                    java.lang.Class r1 = r5.getClass()
                                    java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                                    if (r1 != r0) goto Lf
                                    return r2
                                L38:
                                    java.lang.String r0 = "live_direct_start_after_prepared"
                                    boolean r0 = r4.equals(r0)
                                    if (r0 == 0) goto Lf
                                    java.lang.Class r1 = r5.getClass()
                                    java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                                    if (r1 != r0) goto Lf
                                    return r2
                                L49:
                                    java.lang.String r0 = "live_check_buffering_end_ignore_video"
                                    boolean r0 = r4.equals(r0)
                                    if (r0 == 0) goto Lf
                                    java.lang.Class r1 = r5.getClass()
                                    java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                                    if (r1 != r0) goto Lf
                                    return r2
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C434340Gtp.getSettingsValueForKey(java.lang.String, java.lang.Object):java.lang.Object");
                            }
                        });
                        VideoLiveManager videoLiveManagerBuild = builderNewBuilder.build();
                        appbrandLiveWindow.LJIJI = videoLiveManagerBuild;
                        videoLiveManagerBuild.setSurfaceHolder(appbrandLiveWindow.LJIJJ.getHolder());
                        SurfaceHolder holder = appbrandLiveWindow.LJIJJ.getHolder();
                        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0PnA
                            public AsyncContext _async_context;

                            @Override // android.view.SurfaceHolder.Callback
                            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                            }

                            @Override // android.view.SurfaceHolder.Callback
                            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                            }

                            @Override // android.view.SurfaceHolder.Callback
                            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
                                    canvasLockCanvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
                                    surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }
                        };
                        CallbackContextCarrier.captureAndSet(callback);
                        holder.addCallback(callback);
                        appbrandLiveWindow.LJIJI.setIntOption(18, 0);
                        appbrandLiveWindow.LJIJI.setIntOption(17, 7);
                        appbrandLiveWindow.LJIJI.setFloatOption(19, 1.1f);
                        appbrandLiveWindow.LJIJI.setIntOption(21, 3);
                        appbrandLiveWindow.LJIJI.setFloatOption(20, 0.9f);
                        appbrandLiveWindow.LJIJI.setIntOption(45, LivePhotoEditExperiments.DEFAULT);
                        appbrandLiveWindow.LJIJI.setIntOption(41, 0);
                        appbrandLiveWindow.LJIJI.setProjectKey("hotsoon-miniapp");
                        appbrandLiveWindow.LJIJI.setIntOption(4, 2);
                        appbrandLiveWindow.LJIJI.setIntOption(38, 1);
                        appbrandLiveWindow.LJIJI.setIntOption(62, 1);
                        appbrandLiveWindow.LJIJI.setPlayURLs(new LiveURL[]{new LiveURL(str3, null, "{\"VCodec\":\"h264\"}")});
                        LiveSDKConfig.Builder builder = new LiveSDKConfig.Builder();
                        builder.setApiHost("https://i.snssdk.com");
                        builder.setUpdateVersionCode(4200);
                        builder.setHttpExecutor(new IHttpExecutor() { // from class: X.0IGz
                            public final OkHttpClient LIZ;

                            {
                                OkHttpClient.Builder builderNewBuilder2 = new OkHttpClient().newBuilder();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                builderNewBuilder2.connectTimeout(10L, timeUnit);
                                builderNewBuilder2.readTimeout(10L, timeUnit);
                                builderNewBuilder2.writeTimeout(10L, timeUnit);
                                this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder2);
                            }

                            @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
                            public final String executeGet(String str4) {
                                new StringBuilder();
                                String strC = O.C(str4, "?aid=32");
                                String host = URLBuilder.build(strC).getHost();
                                JSONObject jSONObject = null;
                                try {
                                    Request.Builder builder2 = new Request.Builder();
                                    builder2.url(strC);
                                    builder2.addHeader("host", host);
                                    Response responseExecute = this.LIZ.newCall(builder2.build()).execute();
                                    if (responseExecute.isSuccessful()) {
                                        String strString = responseExecute.body().string();
                                        responseExecute.headers().toString();
                                        jSONObject = new JSONObject(strString);
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.AppbrandLiveWindow$15", "exeg", "java/io/IOException", ProfileManager.VERSION);
                                    return null;
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.vie3.AppbrandLiveWindow$15", "exeg", "org/json/JSONException", ProfileManager.VERSION);
                                    return null;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mi.me.vie3.AppbrandLiveWindow$15", "exeg", "java/lang/Exception", ProfileManager.VERSION);
                                    return null;
                                }
                            }

                            @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
                            public final String executePost(String str4, byte[] bArr, String str5, String str6) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str4);
                                sb2.append("?aid=32");
                                String strRelease = StringBuilderCache.release(sb2);
                                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new String(bArr));
                                Request.Builder builder2 = new Request.Builder();
                                builder2.url(strRelease);
                                builder2.post(requestBodyCreate);
                                return this.LIZ.newCall(builder2.build()).execute().body().string();
                            }
                        });
                        LiveSDKManager.inst().init(builder.build());
                        DnsOptimizer dnsOptimizer = new DnsOptimizer(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication());
                        dnsOptimizer.start();
                        appbrandLiveWindow.LJIJI.setDns(dnsOptimizer);
                        String[] strArr = {"android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.ACCESS_NETWORK_STATE"};
                        ArrayList arrayList = new ArrayList();
                        int i = 0;
                        do {
                            String str4 = strArr[i];
                            if (ContextCompat.checkSelfPermission(appbrandLiveWindow.LIZ, str4) != 0) {
                                arrayList.add(str4);
                            }
                            i++;
                        } while (i < 2);
                        if (!arrayList.isEmpty()) {
                            ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(appbrandLiveWindow.LIZ, (String) null, new HashSet(arrayList), new AbsPermitListener() { // from class: X.0wvr
                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public final void onDenied(List<PermitResult> list) {
                                }

                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public final void onGranted() {
                                }
                            });
                        }
                    }
                    if (appbrandLiveWindow.LJJ <= 0) {
                        appbrandLiveWindow.LJJ = System.currentTimeMillis();
                    }
                }
                AppbrandLiveWindow appbrandLiveWindow2 = this.a;
                if (appbrandLiveWindow2 != null) {
                    appbrandLiveWindow2.LIZJ();
                }
                LIZIZ();
                C0J9U.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.showLiveWindowView.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MainHostIpcProvider mainHostIpcProvider = (MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class);
                        final BdpCustomMiniAppServiceImpl bdpCustomMiniAppServiceImpl = BdpCustomMiniAppServiceImpl.this;
                        mainHostIpcProvider.liveWindowAction("register_live_stream_end_listener", new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.showLiveWindowView.1.1
                            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                            public void onResponse(int i2, String str5, String str6) {
                                final AppbrandLiveWindow appbrandLiveWindow3 = bdpCustomMiniAppServiceImpl.a;
                                if (appbrandLiveWindow3 != null) {
                                    C0J9U.LIZLLL(new Runnable() { // from class: X.0x5O
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            appbrandLiveWindow3.LJIIIZ.setVisibility(0);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appbrandLiveWindow3.LJIILIIL, com.ss.android.ugc.aweme.R.id.qu5).setVisibility(8);
                                            appbrandLiveWindow3.LJIIJ.setVisibility(0);
                                            appbrandLiveWindow3.LJIIL.setVisibility(0);
                                            CountDownTimer countDownTimer = appbrandLiveWindow3.LJII;
                                            if (countDownTimer != null) {
                                                countDownTimer.cancel();
                                                appbrandLiveWindow3.LJII = null;
                                            }
                                            appbrandLiveWindow3.LJIJ.setVisibility(8);
                                            AppbrandLiveWindow appbrandLiveWindow4 = appbrandLiveWindow3;
                                            appbrandLiveWindow4.LJJIIZI = 0;
                                            appbrandLiveWindow4.LIZLLL("0");
                                        }
                                    }, true);
                                }
                            }
                        });
                    }
                });
                return;
            }
            if (this.a != null) {
                destroyLiveWindowView();
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void showIncentiveCard(BdpAppContext bdpAppContext, FragmentActivity fragmentActivity, int i, final BdpMiniAppService.BdpIncentiveCardResultListener bdpIncentiveCardResultListener) {
        IGameModuleManagerService iGameModuleManagerService;
        Intent intent = new Intent(fragmentActivity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 10);
        intent.putExtra("card", i);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0wzz
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                BdpMiniAppService.BdpIncentiveCardResultListener bdpIncentiveCardResultListener2 = bdpIncentiveCardResultListener;
                if (bdpIncentiveCardResultListener2 != null) {
                    bdpIncentiveCardResultListener2.onResult(-1, 0);
                }
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle == null) {
                    BdpMiniAppService.BdpIncentiveCardResultListener bdpIncentiveCardResultListener2 = bdpIncentiveCardResultListener;
                    if (bdpIncentiveCardResultListener2 != null) {
                        bdpIncentiveCardResultListener2.onResult(-1, 0);
                        return;
                    }
                    return;
                }
                int i2 = bundle.getInt("followState");
                int i3 = bundle.getInt("followCount");
                BdpMiniAppService.BdpIncentiveCardResultListener bdpIncentiveCardResultListener3 = bdpIncentiveCardResultListener;
                if (bdpIncentiveCardResultListener3 == null) {
                    return;
                }
                bdpIncentiveCardResultListener3.onResult(i2, i3);
            }
        });
        if (fragmentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, intent);
        }
        if (bdpAppContext != null && (iGameModuleManagerService = (IGameModuleManagerService) bdpAppContext.getService(IGameModuleManagerService.class)) != null) {
            iGameModuleManagerService.coverByTransparentActivity(true);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final void joinGroup(Activity activity, String str, boolean z, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 20);
        intent.putExtra("isHalfPage", z);
        intent.putExtra("micro_app_id", str);
        if (!z) {
            intent.addFlags(268435456);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&finish_activity=1");
            schema = StringBuilderCache.release(sb);
        }
        intent.putExtra("schema", schema);
        BdpPool.execute(new ALambdaS536S0200000_11(activity, intent, 106));
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0JMR] */
    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean showReenterDialog(BdpAppContext bdpAppContext, Activity activity, String appId, Runnable runnable) throws InterruptedException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appId, "appId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.d < 1000) {
            BdpLogger.i("BdpCustomMiniAppServiceImpl", "click more times in a short time");
            this.d = jCurrentTimeMillis;
            return true;
        }
        this.d = jCurrentTimeMillis;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C0JMJ c0jmj = new C0JMJ();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        BdpThreadUtil.runOnWorkIO(new C0JMK(c0jmj, bdpAppContext, new C0JMS() { // from class: X.0JMR
            @Override // X.C0JMS
            public final void LIZ(boolean z) {
                booleanRef.element = z;
                countDownLatch.countDown();
            }
        }, appId, activity, runnable));
        countDownLatch.await(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
        return booleanRef.element;
    }
}
