package com.bytedance.minigame.merge.appbase.service.protocol.device;

import android.location.LocationManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ILocationManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class DeviceServiceCn extends ContextService<BdpAppContext> {
    public final DeviceServiceCn$mCallManager$1 mCallManager;
    public final DeviceServiceCn$mClipboardManager$1 mClipboardManager;
    public final DeviceServiceCn$mLocationManger$1 mLocationManger;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final ICallManager getCallManager() {
        return this.mCallManager;
    }

    public final IClipboardManager getClipboardManager() {
        return this.mClipboardManager;
    }

    public final ILocationManager getLocationManager() {
        return this.mLocationManger;
    }

    public ICaptureScreenManager getCaptureScreenManager() {
        throw new UnsupportedOperationException("override method in sub classes");
    }

    public INetworkManagerCn getNetworkManagerCn() {
        throw new UnsupportedOperationException("override method in sub classes");
    }

    public ISensorManager getSensorManager() {
        throw new UnsupportedOperationException("override method in sub classes");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mLocationManger$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mCallManager$1] */
    public DeviceServiceCn(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mClipboardManager = new DeviceServiceCn$mClipboardManager$1(context, this);
        this.mLocationManger = new ILocationManager() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mLocationManger$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ILocationManager
            public boolean isGpsProviderEnable() {
                Object systemService = context.getApplicationContext().getSystemService("location");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                return ((LocationManager) systemService).isProviderEnabled("gps");
            }
        };
        this.mCallManager = new ICallManager() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mCallManager$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICallManager
            public void jumpPhoneCallPage(String phoneNumber, SimpleOperateListener simpleOperateListener) {
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                Intrinsics.checkNotNullParameter(simpleOperateListener, "simpleOperateListener");
                BdpPool.runOnMain(this.this$0.getAppContext(), new ALambdaS140S1200000_11(context, phoneNumber, simpleOperateListener, 10));
            }
        };
    }
}
