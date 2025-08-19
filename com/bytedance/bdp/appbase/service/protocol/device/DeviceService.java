package com.bytedance.bdp.appbase.service.protocol.device;

import X.C1804280wwZ;
import X.C438860H2r;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Vibrator;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.IScreenManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.IVibrateManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class DeviceService extends ContextService<BdpAppContext> {
    public final String TAG;
    public final C438860H2r mNetworkManager;
    public final C1804280wwZ mVibrateManager;

    public interface ScanCodeResultListener {
        void onNotSupport();

        void onScanCancel();

        void onScanSuccess(String str, String str2);
    }

    public abstract Float getScreenBrightness();

    public abstract IScreenManager getScreenManager();

    public abstract DataFetchResult<Float> getSystemVolume();

    public abstract void scanCode(ScanCodeResultListener scanCodeResultListener);

    public abstract void setScreenBrightness(float f, ResultCallback resultCallback);

    public abstract BaseOperateResult setSystemVolume(float f);

    public final INetworkManager getNetworkManager() {
        return this.mNetworkManager;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final IVibrateManager getVibrateManager() {
        return this.mVibrateManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wwZ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H2r] */
    public DeviceService(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "DeviceService";
        this.mVibrateManager = new IVibrateManager() { // from class: X.0wwZ
            public Vibrator LIZ;

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.IVibrateManager
            public final boolean isVibratorEnable() {
                if (this.LIZ == null) {
                    this.LIZ = (Vibrator) context.getApplicationContext().getSystemService("vibrator");
                }
                Vibrator vibrator = this.LIZ;
                if (vibrator != null && vibrator.hasVibrator()) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.IVibrateManager
            public final void vibrate(long j) {
                if (this.LIZ == null) {
                    this.LIZ = (Vibrator) context.getApplicationContext().getSystemService("vibrator");
                }
                Vibrator vibrator = this.LIZ;
                if (vibrator != null) {
                    vibrator.vibrate(j);
                }
            }
        };
        this.mNetworkManager = new INetworkManager() { // from class: X.0H2r
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManager
            public final String getNetworkType() {
                Object systemService = context.getApplicationContext().getSystemService("connectivity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                    int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            return "unknown";
                        }
                        return "wifi";
                    }
                    IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
                    Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…eInfoService::class.java)");
                    return ((BdpBpeaDeviceInfoService) service).getNetGeneration(context.getApplicationContext(), "bpea-miniapp_deviceService_getNetworkType");
                }
                return "none";
            }
        };
    }
}
