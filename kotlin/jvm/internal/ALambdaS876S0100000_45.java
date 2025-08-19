package kotlin.jvm.internal;

import X.C00FU;
import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.Config;
import com.byted.cast.proxy.Event;
import com.byted.cast.proxy.IMonitor;
import com.byted.cast.proxy.INetwork;
import com.byted.cast.proxy.IServerListener;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.utils.PaidCastManager;
import com.bytedance.applog.params.lifecycle.LifecycleValueObserver;
import com.bytedance.applog.priority.original.Worker;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.NetworkInterfaceEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.MiSafetyDetectServiceImpl;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS876S0100000_45;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class ALambdaS876S0100000_45 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS876S0100000_45 aLambdaS876S0100000_45) {
        ((LifecycleValueObserver) aLambdaS876S0100000_45.l0).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS876S0100000_45 aLambdaS876S0100000_45) {
        final Worker worker = (Worker) aLambdaS876S0100000_45.l0;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: X.19nE
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ALambdaS876S0100000_45.m3195lambda$semisugar$invoke$lambda1$0$0(worker, runnable);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS876S0100000_45 aLambdaS876S0100000_45) {
        int i;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        boolean z = C00FU.LIZ;
        boolean z2 = false;
        if (C00FU.LIZ) {
            MiSafetyDetectServiceImpl miSafetyDetectServiceImpl = (MiSafetyDetectServiceImpl) aLambdaS876S0100000_45.l0;
            miSafetyDetectServiceImpl.getClass();
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(miSafetyDetectServiceImpl.LIZ.getPackageManager(), "com.miui.securitycenter", 128);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "getSafetyDetectServerVersion", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.metaData.containsKey("com.xiaomi.security.xsof.service.version")) {
                i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.metaData.getInt("com.xiaomi.security.xsof.service.version");
            } else {
                i = 0;
            }
            if (i == 1) {
                z2 = true;
            }
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS876S0100000_45 aLambdaS876S0100000_45) {
        String serverDeviceId;
        Config.Builder builder = new Config.Builder();
        builder.enableDebug(false);
        ((PaidCastManager) aLambdaS876S0100000_45.l0).getClass();
        builder.appId("1128");
        Integer value = LiveInfraSettingKeys.LIVE_PAID_CAST_DISCARD_FRAME_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        builder.discardFrameDelay(value.intValue());
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext == null || (serverDeviceId = iHostContext.getServerDeviceId()) == null) {
            serverDeviceId = "";
        }
        builder.deviceId(serverDeviceId);
        Boolean value2 = LiveInfraSettingKeys.LIVE_PAID_CAST_SWITCH_SOCKET_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        builder.switchSocketOptimization(value2.booleanValue());
        Integer value3 = LiveInfraSettingKeys.LIVE_PAID_CAST_SOCKET_TIMEOUT.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        builder.socketTimeout(value3.intValue());
        Integer value4 = LiveInfraSettingKeys.LIVE_PAID_CAST_SOCKET_BUFFER_LENGTH.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        builder.socketBufferLength(value4.intValue());
        Integer value5 = LiveInfraSettingKeys.LIVE_PAID_CAST_QUEUE_LENGTH.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        builder.queueLength(value5.intValue());
        Boolean value6 = LiveInfraSettingKeys.LIVE_PAID_CAST_AV_FRAME_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        builder.isAVFrameOpt(value6.booleanValue());
        Boolean value7 = LiveInfraSettingKeys.LIVE_PAID_CAST_OPEN_INPUT_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        builder.isOpenInputOpt(value7.booleanValue());
        builder.network(new INetwork() { // from class: X.0Hjv
            @Override // com.byted.cast.proxy.INetwork
            public final Enumeration<NetworkInterface> getNetworkInterfaces() {
                return NetworkInterfaceEntry.Companion.getNetworkInterfaces(TokenCert.Companion.with("bpea-bpea-castproxy_Utils_getLocalIpAddr_getNetworkinterfaces"));
            }
        });
        builder.monitor(new IMonitor() { // from class: X.06sO
            @Override // com.byted.cast.proxy.IMonitor
            public void onEvent(String str, Event event) {
            }

            @Override // com.byted.cast.proxy.IMonitor
            public final void onException(String str, Exception exc) throws JSONException {
                String string;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tag", str);
                if (exc != null) {
                    string = exc.toString();
                } else {
                    string = null;
                }
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, string);
                IHostLiveByteCast iHostLiveByteCastLIZLLL = LiveByteCastManager.LIZLLL();
                if (iHostLiveByteCastLIZLLL != null) {
                    iHostLiveByteCastLIZLLL.sendCastSDKLog("castsdk_mobile_live_castproxy_exception", jSONObject);
                }
            }

            @Override // com.byted.cast.proxy.IMonitor
            public void onEvent(String str, Map<String, String> map) throws JSONException {
                String key;
                if (str == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getKey() != null && (key = entry.getKey()) != null && key.length() > 0) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                IHostLiveByteCast iHostLiveByteCastLIZLLL = LiveByteCastManager.LIZLLL();
                if (iHostLiveByteCastLIZLLL != null) {
                    iHostLiveByteCastLIZLLL.sendCastSDKLog(str, jSONObject);
                }
            }
        });
        builder.serverListener(new IServerListener() { // from class: X.06sP
            @Override // com.byted.cast.proxy.IServerListener
            public final void onError(int i, String str) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", i);
                jSONObject.put("error_msg", str);
                jSONObject.put("isLive", true);
                IHostLiveByteCast iHostLiveByteCastLIZLLL = LiveByteCastManager.LIZLLL();
                if (iHostLiveByteCastLIZLLL != null) {
                    iHostLiveByteCastLIZLLL.sendCastSDKLog("castsdk_mobile_castproxy_error", jSONObject);
                }
            }
        });
        return builder.build();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS876S0100000_45(LifecycleValueObserver lifecycleValueObserver, int i) {
        super(0);
        this.$t = i;
        this.l0 = lifecycleValueObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS876S0100000_45(PaidCastManager paidCastManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = paidCastManager;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$0, reason: not valid java name */
    public static Thread m3195lambda$semisugar$invoke$lambda1$0$0(Worker this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WorkerScheduler-");
        sb.append(this$0);
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        transmitThread.setDaemon(true);
        return transmitThread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS876S0100000_45(MiSafetyDetectServiceImpl miSafetyDetectServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = miSafetyDetectServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS876S0100000_45(Worker worker, int i) {
        super(0);
        this.$t = i;
        this.l0 = worker;
    }
}
