package com.bytedance.minigame.merge.appbase.service.protocol.device;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Vibrator;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IScreenManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IVibrateManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class DeviceService extends ContextService<BdpAppContext> {
    public final String TAG;
    public final DeviceService$mNetworkManager$1 mNetworkManager;
    public final DeviceService$mVibrateManager$1 mVibrateManager;

    /* loaded from: classes30.dex */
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
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService$mVibrateManager$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService$mNetworkManager$1] */
    public DeviceService(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "DeviceService";
        this.mVibrateManager = new IVibrateManager() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService$mVibrateManager$1
            public Vibrator mVibrator;

            public final Vibrator getMVibrator() {
                return this.mVibrator;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IVibrateManager
            public boolean isVibratorEnable() {
                Vibrator vibrator = getVibrator();
                if (vibrator != null && vibrator.hasVibrator()) {
                    return true;
                }
                return false;
            }

            private final Vibrator getVibrator() {
                if (this.mVibrator == null) {
                    this.mVibrator = (Vibrator) context.getApplicationContext().getSystemService("vibrator");
                }
                return this.mVibrator;
            }

            public final void setMVibrator(Vibrator vibrator) {
                this.mVibrator = vibrator;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IVibrateManager
            public void vibrate(long j) {
                Vibrator vibrator = getVibrator();
                if (vibrator != null) {
                    vibrator.vibrate(j);
                }
            }
        };
        this.mNetworkManager = new INetworkManager() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService$mNetworkManager$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManager
            public String getNetworkType() {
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
                    String netGeneration = NetUtil.getNetGeneration(context.getApplicationContext());
                    Intrinsics.checkNotNullExpressionValue(netGeneration, "getNetGeneration(context.applicationContext)");
                    return netGeneration;
                }
                return "none";
            }
        };
    }
}
