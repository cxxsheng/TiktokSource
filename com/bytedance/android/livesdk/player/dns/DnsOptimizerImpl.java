package com.bytedance.android.livesdk.player.dns;

import X.C0ZZ2;
import X.C0ZZ9;
import X.C435790GwA;
import X.C442780HHt;
import X.InterfaceC437270GyY;
import X.InterfaceC442770HHs;
import X.InterfaceC908060Zd3;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.utils.PlayerRequestHelper;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.dns.DnsOptimizerImpl;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.optimizer.live.sdk.base.IHttpExecutor;
import com.ss.optimizer.live.sdk.base.LiveSDKConfig;
import com.ss.optimizer.live.sdk.base.LiveSDKManager;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import com.ss.optimizer.live.sdk.dns.IDns;
import com.ss.videoarch.live.ILiveIOListener;
import com.ss.videoarch.live.LiveIOConfig;
import com.ss.videoarch.live.LiveIOLibraryLoader;
import com.ss.videoarch.live.LiveIOWrapper;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DnsOptimizerImpl implements InterfaceC442770HHs {
    public IDns LIZ;
    public final TransmitHandler LIZIZ;
    public final InterfaceC908060Zd3 LIZJ;

    @Override // X.InterfaceC442770HHs
    public final IDns LIZ() {
        return this.LIZ;
    }

    public DnsOptimizerImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DnsOptimizerImpl_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = LivePlayerService.INSTANCE.vqosLogger();
        C0ZZ2.LIZIZ("instance DnsOptimizerImpl");
    }

    public static void LIZLLL() {
        int iUpdateVersionCode;
        Context context;
        C0ZZ2.LIZIZ("start init dns optimizer");
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.player.dns.DnsOptimizerImpl$initDns$adapter$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        C0ZZ9 c0zz9 = (C0ZZ9) livePlayerService.getConfig(C0ZZ9.class);
        int iLaunchType = bDNetworkTagContextProviderAdapter.launchType();
        boolean zEquals = Boolean.valueOf(bDNetworkTagContextProviderAdapter.markAsNewUser()).equals(Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s=");
        sb.append(iLaunchType);
        sb.append(";t=");
        sb.append(0);
        sb.append(";n=");
        sb.append(zEquals ? 1 : 0);
        sb.append(";p=1");
        final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("x-tt-request-tag", StringBuilderCache.release(sb)));
        LiveSDKConfig.Builder builder = new LiveSDKConfig.Builder();
        builder.setApiHost("https://i.snssdk.com");
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iUpdateVersionCode = iLivePlayerHostServiceHostService.updateVersionCode();
        } else {
            iUpdateVersionCode = 0;
        }
        builder.setUpdateVersionCode(iUpdateVersionCode);
        builder.setEnableTfoPreconnect(c0zz9.LJIILJJIL());
        builder.setRequestRetryConfig(MapsKt__MapsKt.mapOf(TuplesKt.to("request_retry_interval", Integer.valueOf(c0zz9.LIZLLL())), TuplesKt.to("request_max_retry_times", Integer.valueOf(c0zz9.LIZJ()))));
        builder.setHttpExecutor(new IHttpExecutor() { // from class: X.0HNN
            @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
            public final String executeGet(String url) {
                byte[] bArr;
                C437180GyP c437180GyPLIZ;
                Intrinsics.checkNotNullParameter(url, "url");
                C0HNU c0hnuLIZ = PlayerRequestHelper.LIZ(url, mapMapOf);
                if (c0hnuLIZ == null || (c437180GyPLIZ = c0hnuLIZ.LIZ()) == null || (bArr = c437180GyPLIZ.LIZIZ) == null) {
                    bArr = new byte[0];
                }
                return new String(bArr, Charsets.UTF_8);
            }

            @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
            public final String executePost(String url, byte[] data, String contentEncoding, String contentType) {
                byte[] bArr;
                Call<TypedInput> callPost;
                C437180GyP c437180GyPLIZ;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(contentEncoding, "contentEncoding");
                Intrinsics.checkNotNullParameter(contentType, "contentType");
                Map<String, String> map = mapMapOf;
                ILivePlayerApi iLivePlayerApi = (ILivePlayerApi) PlayerRequestHelper.LIZ.getValue();
                if (iLivePlayerApi == null || (callPost = iLivePlayerApi.post(url, new TypedByteArray(contentType, data, new String[0]), map)) == null || (c437180GyPLIZ = new C0HNU(callPost).LIZ()) == null || (bArr = c437180GyPLIZ.LIZIZ) == null) {
                    bArr = new byte[0];
                }
                return new String(bArr, Charsets.UTF_8);
            }
        });
        LiveSDKManager.inst().init(builder.build());
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService2 != null) {
            context = iLivePlayerHostServiceHostService2.context();
        } else {
            context = null;
        }
        DnsOptimizer dnsOptimizer = new DnsOptimizer(context);
        dnsOptimizer.setAppInfoBundle(new InterfaceC437270GyY() { // from class: X.0GyX
            @Override // X.InterfaceC437270GyY
            public final <T> T getAppInfoForKey(String str, T defaultValue) {
                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                if (Intrinsics.areEqual(str, "TTNet_NQE_INFO")) {
                    T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C908700Ze5.LIZ());
                    if (t2 != null) {
                        return t2;
                    }
                    return defaultValue;
                }
                ILivePlayerHostService iLivePlayerHostServiceHostService3 = LivePlayerService.INSTANCE.hostService();
                if (iLivePlayerHostServiceHostService3 != null) {
                    if (str == null) {
                        str = "";
                    }
                    T t3 = (T) iLivePlayerHostServiceHostService3.getSettingsValueForKey(str, defaultValue);
                    if (t3 != null) {
                        return t3;
                    }
                }
                return defaultValue;
            }
        });
        livePlayerService.dnsOptimizer().LIZIZ(dnsOptimizer);
        dnsOptimizer.start();
        C0ZZ2.LIZIZ("init dns optimizer success");
    }

    @Override // X.InterfaceC442770HHs
    public final void LIZJ() {
        String absolutePath;
        float fDeviceScore;
        Context context;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null && iLivePlayerHostServiceHostService.enableLiveIO()) {
            C0ZZ2.LIZIZ("init liveIo");
            LiveIOWrapper liveIOWrapperLIZIZ = LiveIOWrapper.LIZIZ();
            ILiveIOListener iLiveIOListener = new ILiveIOListener() { // from class: X.0HHu
                @Override // com.ss.videoarch.live.ILiveIOListener
                public final void LIZIZ(String str) {
                    ILivePlayerHostService iLivePlayerHostServiceHostService2;
                    ILivePlayerALogger iLivePlayerALoggerAlog;
                    LivePlayerService livePlayerService2 = LivePlayerService.INSTANCE;
                    if (!((PlayerOptimizeConfig) livePlayerService2.getConfig(PlayerOptimizeConfig.class)).getDisableLiveIoLog() && (iLivePlayerHostServiceHostService2 = livePlayerService2.hostService()) != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService2.alog()) != null) {
                        iLivePlayerALoggerAlog.d("ttlive_player_sdk", str);
                    }
                }

                @Override // com.ss.videoarch.live.ILiveIOListener
                public final void LIZ(String str, JSONObject jSONObject) {
                    this.LIZ.LIZJ.LIZIZ(str, jSONObject);
                }
            };
            liveIOWrapperLIZIZ.getClass();
            LiveIOWrapper.LJIL = iLiveIOListener;
            LiveIOLibraryLoader.LIZ = new LiveIOLibraryLoader.Loader() { // from class: X.0HHq
                @Override // com.ss.videoarch.live.LiveIOLibraryLoader.Loader
                public final int loadLibrary(String shortName) {
                    int iLoadLibrary;
                    String str;
                    Intrinsics.checkNotNullParameter(shortName, "shortName");
                    ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayerService.INSTANCE.hostService();
                    if (iLivePlayerHostServiceHostService2 != null) {
                        iLoadLibrary = iLivePlayerHostServiceHostService2.loadLibrary(shortName);
                    } else {
                        iLoadLibrary = -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("live io load ");
                    sb.append(shortName);
                    sb.append(" so ");
                    if (iLoadLibrary == 0) {
                        str = "success";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    C0ZZ2.LIZIZ(StringBuilderCache.release(sb));
                    return iLoadLibrary;
                }
            };
            ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
            if (iLivePlayerHostServiceHostService2 != null) {
                try {
                    context = iLivePlayerHostServiceHostService2.context();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.dn.dns1", "startLiveIo", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) != null) {
                    absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                LiveIOConfig.Builder builder = new LiveIOConfig.Builder();
                builder.LIZ = absolutePath;
                builder.LIZJ = iLivePlayerHostServiceHostService2.appId();
                builder.LIZIZ = iLivePlayerHostServiceHostService2.appLogServerDeviceID();
                ILivePlayerHostService iLivePlayerHostServiceHostService3 = LivePlayerService.INSTANCE.hostService();
                if (iLivePlayerHostServiceHostService3 != null) {
                    fDeviceScore = iLivePlayerHostServiceHostService3.deviceScore();
                } else {
                    fDeviceScore = 1.0f;
                }
                builder.LIZLLL = fDeviceScore;
                LiveIOWrapper.LIZIZ().LJII(iLivePlayerHostServiceHostService2.context(), new C435790GwA(), new LiveIOConfig(builder));
                C0ZZ2.LIZIZ("start liveIo");
            }
        }
    }

    @Override // X.InterfaceC442770HHs
    public final void sync() {
        Context context;
        try {
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService != null) {
                context = iLivePlayerHostServiceHostService.context();
            } else {
                context = null;
            }
            if (!ToolUtils.isMainProcess(context)) {
                C0ZZ2.LIZIZ("init DnsOptimizer error! must init in main process!");
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.dn.dns1", SyncSampleEntry.TYPE, "java/lang/Throwable", ProfileManager.VERSION);
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            C0ZZ2.LIZIZ(ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService2 == null) {
            return;
        }
        C442780HHt c442780HHt = (C442780HHt) livePlayerService.getConfig(C442780HHt.class);
        if (!c442780HHt.LIZ) {
            C0ZZ2.LIZIZ("dns optimizer disable");
            return;
        }
        if ((!iLivePlayerHostServiceHostService2.isFreeFlow() || c442780HHt.LIZIZ || NetworkUtils.isWifi(iLivePlayerHostServiceHostService2.context())) && livePlayerService.dnsOptimizer().LIZ() == null) {
            long jDnsDelayLoadTime = iLivePlayerHostServiceHostService2.dnsDelayLoadTime("video_live_qos_v2_ipSettings");
            if (jDnsDelayLoadTime != 0) {
                this.LIZIZ.postDelayed(new Runnable() { // from class: X.0HHr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getClass();
                        DnsOptimizerImpl.LIZLLL();
                    }
                }, jDnsDelayLoadTime);
            } else {
                LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC442770HHs
    public final void LIZIZ(DnsOptimizer dnsOptimizer) {
        this.LIZ = dnsOptimizer;
    }
}
