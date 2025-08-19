package com.bytedance.bdp.appbase.service.protocol.device;

import X.C0HED;
import X.C1799050wo8;
import android.location.LocationManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.IClipboardManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ILocationManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveServiceHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS162S1200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public class DeviceServiceCn extends ContextService<BdpAppContext> {
    public final C0HED mCaptureScreenManager;
    public final DeviceServiceCn$mClipboardManager$1 mClipboardManager;
    public final C1799050wo8 mLocationManger;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public ICaptureScreenManager getCaptureScreenManager() {
        return this.mCaptureScreenManager;
    }

    public final IClipboardManager getClipboardManager() {
        return this.mClipboardManager;
    }

    public final ILocationManager getLocationManager() {
        return this.mLocationManger;
    }

    public ICallManager getCallManager() {
        throw new UnsupportedOperationException("override method in sub classes");
    }

    public INetworkManagerCn getNetworkManagerCn() {
        throw new UnsupportedOperationException("override method in sub classes");
    }

    public ISensorManager getSensorManager() {
        throw new UnsupportedOperationException("override method in sub classes");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn$mClipboardManager$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wo8] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0HED] */
    public DeviceServiceCn(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mClipboardManager = new IClipboardManager() { // from class: com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn$mClipboardManager$1
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.IClipboardManager
            public final void getClipboardData(SimpleDataFetchListener<String> clipboardDataFetchListener) {
                Intrinsics.checkNotNullParameter(clipboardDataFetchListener, "clipboardDataFetchListener");
                BdpPool.runOnMain(new ALambdaS560S0200000_35(context, (BdpAppContext) clipboardDataFetchListener, (SimpleDataFetchListener<String>) 15));
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.IClipboardManager
            public final void setClipboardData(String str, SimpleOperateListener setClipboardDataListener) {
                Intrinsics.checkNotNullParameter(setClipboardDataListener, "setClipboardDataListener");
                BdpPool.runOnMain(new ALambdaS162S1200000_35(context, str, setClipboardDataListener, 1));
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    SensitiveServiceHelper.INSTANCE.getClass();
                    SensitiveServiceHelper.LIZIZ(str);
                }
            }
        };
        this.mLocationManger = new ILocationManager() { // from class: X.0wo8
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ILocationManager
            public final boolean isGpsProviderEnable() {
                Object systemService = context.getApplicationContext().getSystemService("location");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                return ((LocationManager) systemService).isProviderEnabled("gps");
            }
        };
        this.mCaptureScreenManager = new ICaptureScreenManager() { // from class: X.0HED
            public ICaptureScreenManager.CaptureScreenListener LIZ;

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void unregisterCpApiCaptureScreenListener() {
                unregisterCaptureScreenListener(this.LIZ);
                this.LIZ = null;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void registerCaptureScreenListener(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
                C0HEF.LIZ.LIZ(captureScreenListener);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void registerCpApiCaptureScreenListener(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
                Intrinsics.checkNotNullParameter(captureScreenListener, "captureScreenListener");
                registerCaptureScreenListener(captureScreenListener);
                unregisterCaptureScreenListener(this.LIZ);
                this.LIZ = captureScreenListener;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void unregisterCaptureScreenListener(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
                C0HEC c0hec = C0HEF.LIZ;
                if (captureScreenListener == null) {
                    c0hec.getClass();
                    return;
                }
                ((CopyOnWriteArrayList) c0hec.LIZIZ).remove(captureScreenListener);
                if (((CopyOnWriteArrayList) c0hec.LIZIZ).size() != 0) {
                    return;
                }
                C0HEB c0heb = c0hec.LIZ;
                if (!c0heb.LIZ) {
                    if (!DebugUtil.DEBUGLOG) {
                        return;
                    }
                    BdpLogger.d("TakeScreenshotManager", "observers is unregister");
                    return;
                }
                if (c0heb.LIZIZ != null) {
                    C0HEB.LIZIZ(c0heb.LJ.getContentResolver(), c0heb.LIZIZ);
                }
                if (c0heb.LIZJ != null) {
                    C0HEB.LIZIZ(c0heb.LJ.getContentResolver(), c0heb.LIZJ);
                }
                c0heb.LIZIZ = null;
                c0heb.LIZJ = null;
                c0heb.LIZ = false;
            }
        };
    }
}
