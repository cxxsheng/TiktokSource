package com.tt.miniapp.device;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager;
import com.miniapp.net.WifiObject;
import com.tt.miniapp.msg.wifi.AppbrandWifiManager;
import com.tt.miniapp.senser.AccelerometerManager;
import com.tt.miniapp.senser.CompassManager;
import com.tt.miniapp.senser.GyroscopeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DeviceServiceCnImpl extends DeviceServiceCn {
    public final Lazy mAccelerometerManager$delegate;
    public final DeviceServiceCnImpl$mCallManager$1 mCallManager;
    public final Lazy mCompassManager$delegate;
    public final Lazy mGyroscopeManager$delegate;
    public final DeviceServiceCnImpl$mNetworkManagerCn$1 mNetworkManagerCn;
    public final DeviceServiceCnImpl$mSensorManager$1 mSensorManager;

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn
    public ICallManager getCallManager() {
        return this.mCallManager;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn
    public INetworkManagerCn getNetworkManagerCn() {
        return this.mNetworkManagerCn;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn
    public ISensorManager getSensorManager() {
        return this.mSensorManager;
    }

    public final AccelerometerManager getMAccelerometerManager() {
        return (AccelerometerManager) this.mAccelerometerManager$delegate.getValue();
    }

    public final CompassManager getMCompassManager() {
        return (CompassManager) this.mCompassManager$delegate.getValue();
    }

    public final GyroscopeManager getMGyroscopeManager() {
        return (GyroscopeManager) this.mGyroscopeManager$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        getSensorManager().unregisterCpApiAccelerometerListener();
        getSensorManager().unregisterCpApiCompassListener();
        getCaptureScreenManager().unregisterCpApiCaptureScreenListener();
        getNetworkManagerCn().unregisterCpApiWifiListScanListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.tt.miniapp.device.DeviceServiceCnImpl$mNetworkManagerCn$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.tt.miniapp.device.DeviceServiceCnImpl$mSensorManager$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.tt.miniapp.device.DeviceServiceCnImpl$mCallManager$1] */
    public DeviceServiceCnImpl(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAccelerometerManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 415));
        this.mCompassManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 416));
        this.mGyroscopeManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 417));
        this.mNetworkManagerCn = new INetworkManagerCn() { // from class: com.tt.miniapp.device.DeviceServiceCnImpl$mNetworkManagerCn$1
            public INetworkManagerCn.WifiListScanListener mCpApiWifiListScanListener;

            public final INetworkManagerCn.WifiListScanListener getMCpApiWifiListScanListener() {
                return this.mCpApiWifiListScanListener;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public boolean isWifiEnable() {
                return AppbrandWifiManager.getInstance().isWifiEnable();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public boolean triggerWifiScan() {
                return AppbrandWifiManager.getInstance().startWifiScan();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public void unregisterCpApiWifiListScanListener() {
                unregisterWifiListScanListener(this.mCpApiWifiListScanListener);
                this.mCpApiWifiListScanListener = null;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public INetworkManagerCn.WifiInfo getConnectWifiInfo() {
                WifiObject wifiObject = new WifiObject(context.getApplicationContext());
                return new INetworkManagerCn.WifiInfo(wifiObject.getSSID(), wifiObject.getBSSID(), wifiObject.getSecurity(), wifiObject.getSignalStrength());
            }

            public final void setMCpApiWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) {
                this.mCpApiWifiListScanListener = wifiListScanListener;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public void registerWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) throws Exception {
                AppbrandWifiManager.getInstance().registerWifiScan(wifiListScanListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public void unregisterWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) {
                AppbrandWifiManager.getInstance().unregisterWifiScan(wifiListScanListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn
            public void registerCpApiWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) throws Exception {
                Intrinsics.checkNotNullParameter(wifiListScanListener, "wifiListScanListener");
                registerWifiListScanListener(wifiListScanListener);
                unregisterWifiListScanListener(this.mCpApiWifiListScanListener);
                this.mCpApiWifiListScanListener = wifiListScanListener;
            }
        };
        this.mSensorManager = new ISensorManager() { // from class: com.tt.miniapp.device.DeviceServiceCnImpl$mSensorManager$1
            public ISensorManager.AccelerometerListener mCpApiAccelerometerListener;
            public ISensorManager.CompassListener mCpApiCompassListener;
            public ISensorManager.GyroscopeListener mCpApiGyroscopeListener;

            public final ISensorManager.AccelerometerListener getMCpApiAccelerometerListener() {
                return this.mCpApiAccelerometerListener;
            }

            public final ISensorManager.CompassListener getMCpApiCompassListener() {
                return this.mCpApiCompassListener;
            }

            public final ISensorManager.GyroscopeListener getMCpApiGyroscopeListener() {
                return this.mCpApiGyroscopeListener;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void unregisterCpApiAccelerometerListener() {
                unregisterAccelerometerListener(this.mCpApiAccelerometerListener);
                this.mCpApiAccelerometerListener = null;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void unregisterCpApiCompassListener() {
                unregisterCompassListener(this.mCpApiCompassListener);
                this.mCpApiCompassListener = null;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void unregisterCpApiGyroscopeListener() {
                unregisterGyroscopeListener(this.mCpApiGyroscopeListener);
                this.mCpApiGyroscopeListener = null;
            }

            public final void setMCpApiAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                this.mCpApiAccelerometerListener = accelerometerListener;
            }

            public final void setMCpApiCompassListener(ISensorManager.CompassListener compassListener) {
                this.mCpApiCompassListener = compassListener;
            }

            public final void setMCpApiGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                this.mCpApiGyroscopeListener = gyroscopeListener;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public boolean registerAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                return this.this$0.getMAccelerometerManager().registerAccelerometerListener(accelerometerListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public boolean registerCompassListener(ISensorManager.CompassListener compassListener) {
                return this.this$0.getMCompassManager().registerCompassListener(compassListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public boolean registerGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                return this.this$0.getMGyroscopeManager().registerGyroscopeListener(gyroscopeListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void setAccelerometerInterval(int i) {
                this.this$0.getMAccelerometerManager().setInterval(i);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void setGyroscopeInterval(int i) {
                this.this$0.getMGyroscopeManager().setInterval(i);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void unregisterAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                this.this$0.getMAccelerometerManager().unregisterAccelerometerListener(accelerometerListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void unregisterCompassListener(ISensorManager.CompassListener compassListener) {
                this.this$0.getMCompassManager().unregisterCompassListener(compassListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public void unregisterGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                this.this$0.getMGyroscopeManager().unregisterGyroscopeListener(gyroscopeListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public boolean registerCpApiAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                Intrinsics.checkNotNullParameter(accelerometerListener, "accelerometerListener");
                if (this.mCpApiAccelerometerListener == null) {
                    this.mCpApiAccelerometerListener = accelerometerListener;
                    return registerAccelerometerListener(accelerometerListener);
                }
                return true;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public boolean registerCpApiCompassListener(ISensorManager.CompassListener compassListener) {
                Intrinsics.checkNotNullParameter(compassListener, "compassListener");
                if (this.mCpApiCompassListener == null) {
                    this.mCpApiCompassListener = compassListener;
                    return registerCompassListener(compassListener);
                }
                return true;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager
            public boolean registerCpApiGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                Intrinsics.checkNotNullParameter(gyroscopeListener, "gyroscopeListener");
                if (this.mCpApiGyroscopeListener == null) {
                    this.mCpApiGyroscopeListener = gyroscopeListener;
                    return registerGyroscopeListener(gyroscopeListener);
                }
                return true;
            }
        };
        this.mCallManager = new ICallManager() { // from class: com.tt.miniapp.device.DeviceServiceCnImpl$mCallManager$1
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager
            public void jumpPhoneCallPage(String phoneNumber, ExtendOperateListener<ICallManager.CallPhoneError> simpleOperateListener) {
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                Intrinsics.checkNotNullParameter(simpleOperateListener, "simpleOperateListener");
                BdpPool.runOnMain(this.this$0.getAppContext(), new ALambdaS140S1200000_11(context, (BdpAppContext) phoneNumber, (String) simpleOperateListener, (ExtendOperateListener<ICallManager.CallPhoneError>) 20));
            }
        };
    }
}
