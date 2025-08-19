package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DeviceOrientationService extends ContextService<BdpAppContext> implements DeviceOrientationHandler.IDeviceOrientationCallback {
    public static final Companion Companion = new Companion();
    public final double PI;
    public final Lazy deviceOrientationHandler$delegate;
    public boolean hasListened;
    public BridgeType type;

    public static final class Companion {
    }

    public final double getPI() {
        return this.PI;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        stopListen();
    }

    private final DeviceOrientationHandler getDeviceOrientationHandler() {
        return (DeviceOrientationHandler) this.deviceOrientationHandler$delegate.getValue();
    }

    public final boolean stopListen() {
        getDeviceOrientationHandler().stopListen();
        this.hasListened = false;
        return true;
    }

    private final float convert(float f) {
        return (float) ((f * 180) / this.PI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceOrientationService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.PI = 3.141592653589793d;
        this.deviceOrientationHandler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(context, this, 68));
        this.type = BridgeType.API_COMMON;
    }

    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationHandler.IDeviceOrientationCallback
    public void onOrientationBack(float[] data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("alpha", Float.valueOf(convert(-data[0])));
        jSONObject.putOpt("beta", Float.valueOf(convert(-data[1])));
        jSONObject.putOpt("gamma", Float.valueOf(convert(data[2])));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOrientationBack ");
        sb.append(jSONObject);
        BdpLogger.i("DeviceOrientationService", StringBuilderCache.release(sb));
        ((BridgeShareContextService) getAppContext().getService(BridgeShareContextService.class)).nativeCallJs(this.type, "onDeviceMotionChange", jSONObject);
    }

    public final boolean startListen(ApiInvokeInfo apiInvokeInfo) {
        BridgeType bridgeType;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String string = apiInvokeInfo.getJsonParams().getString("interval");
        String string2 = apiInvokeInfo.getJsonParams().getString("__bridge_type__");
        if (string2 != null) {
            bridgeType = BridgeType.API_BUFFER_ARRAY;
            if (!Intrinsics.areEqual(string2, bridgeType.getType())) {
                bridgeType = BridgeType.UNBRIDGE;
                if (!Intrinsics.areEqual(string2, bridgeType.getType())) {
                    bridgeType = BridgeType.API_COMMON;
                }
            }
        } else {
            bridgeType = null;
        }
        Intrinsics.checkNotNull(bridgeType);
        this.type = bridgeType;
        if (this.hasListened) {
            return false;
        }
        getDeviceOrientationHandler().startListen(string);
        this.hasListened = true;
        return true;
    }
}
