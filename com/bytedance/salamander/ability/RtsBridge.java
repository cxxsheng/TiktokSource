package com.bytedance.salamander.ability;

import X.C1520750pZG;
import android.content.Context;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RtsBridge extends BDXBridge<ReadableMap, Object> implements JSEventDelegate {
    public final String LJIIJJI;
    public final String LJIIL;
    public C1520750pZG LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Boolean LJIILL;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final void onRelease() {
        C1520750pZG c1520750pZG = this.LJIILIIL;
        if (c1520750pZG != null) {
            c1520750pZG.release();
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final BaseBridgeHandler<ReadableMap, Object> getBridgeHandler() {
        return (BaseBridgeHandler) this.LJIILJJIL.getValue();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<ReadableMap> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.areEqual(this.LJIILL, Boolean.FALSE);
        return null;
    }

    public final void LIZJ(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        C1520750pZG c1520750pZG = new C1520750pZG(this.LJIIJJI, (AnnieXLynxView) lynxView, this, this.LJIIL);
        this.LJIILIIL = c1520750pZG;
        initialize(c1520750pZG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtsBridge(Context context, String containerID) {
        super(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LJIIJJI = containerID;
        this.LJIIL = "default_bid";
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(206));
        this.LJIILL = Boolean.FALSE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            jSONObject = new JSONObject(map);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("data", jSONObject);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        LynxConvertUtils.INSTANCE.getClass();
        javaOnlyArray.pushMap(LynxConvertUtils.LJIIJJI(jSONObject2));
        C1520750pZG c1520750pZG = this.LJIILIIL;
        if (c1520750pZG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtsBridgeContext");
            c1520750pZG = null;
        }
        c1520750pZG.getClass();
        c1520750pZG.LIZ.sendGlobalEvent(eventName, javaOnlyArray);
    }
}
