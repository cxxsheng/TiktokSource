package com.bytedance.sdk.xbridge.cn.protocol;

import X.InterfaceC1508160pEx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalOperationException;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalOutputParamException;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseBridgeHandler<INPUT, OUTPUT> {
    public final String LIZ = "__test_register";

    public abstract OUTPUT LIZIZ(int i, String str);

    public abstract InterfaceC1508160pEx<INPUT, OUTPUT> LIZJ();

    public final OUTPUT LIZ(BaseBridgeCall<INPUT> call, int i, String message) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(message, "message");
        call.LJIIIZ = i;
        call.LJIIJ = message;
        call.LJIIJJI = false;
        return LIZIZ(i, message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final BaseBridgeCall<INPUT> call, INPUT input, final IDLXBridgeMethod bridge, final IBDXBridgeContext bridgeContext, final BridgeResultCallback<OUTPUT> callback) {
        IDLXBridgeMethod.Callback callback2;
        Map<String, ? extends Object> mapTransformPlatformDataToMap;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            callback2 = new IDLXBridgeMethod.Callback() { // from class: X.0pEw
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                public final void invoke(Map<String, ? extends Object> data) {
                    Integer num;
                    int iIntValue;
                    String str;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Object obj = data.get("code");
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    boolean z = true;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    BaseBridgeCall<INPUT> baseBridgeCall = call;
                    baseBridgeCall.LJIIIZ = iIntValue;
                    Object obj2 = data.get("msg");
                    if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                        Object obj3 = data.get("message");
                        if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
                            str = "unknown error 1";
                        }
                    }
                    baseBridgeCall.getClass();
                    baseBridgeCall.LJIIJ = str;
                    BaseBridgeCall<INPUT> baseBridgeCall2 = call;
                    if (iIntValue != 1) {
                        z = false;
                    }
                    baseBridgeCall2.LJIIJJI = z;
                    callback.invoke(this.LIZJ().LIZJ(data, bridge.getClass(), call));
                }
            };
        } catch (IllegalInputParamException e) {
            e = e;
        } catch (IllegalOperationException e2) {
            e = e2;
        } catch (IllegalOutputParamException e3) {
            e = e3;
        } catch (Throwable th) {
            th = th;
        }
        try {
            IDLXBridgeMethod.Callback callback3 = new IDLXBridgeMethod.Callback() { // from class: X.0pEv
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                public final void invoke(Map<String, ? extends Object> data) {
                    int iIntValue;
                    String str;
                    Integer num;
                    int iIntValue2;
                    String str2;
                    Object objOpt;
                    JSONObject jSONObject;
                    JSONObject jSONObject2;
                    Integer num2;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Object obj = data.get("__jsb2__data__");
                    boolean z = false;
                    Object objCreateFailure = null;
                    if (obj != null && (obj instanceof JSONObject)) {
                        Object objOpt2 = ((JSONObject) obj).opt("code");
                        if ((objOpt2 instanceof Integer) && (num2 = (Integer) objOpt2) != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 1;
                        }
                        call.LJIIIZ = iIntValue2;
                        try {
                            Object objOpt3 = ((JSONObject) obj).opt("msg");
                            if ((objOpt3 instanceof String) && ((String) objOpt3) != null) {
                                objCreateFailure = ((JSONObject) obj).opt("msg");
                            } else {
                                Object objOpt4 = ((JSONObject) obj).opt("message");
                                if ((objOpt4 instanceof String) && ((String) objOpt4) != null) {
                                    objCreateFailure = ((JSONObject) obj).opt("message");
                                } else {
                                    Object objOpt5 = ((JSONObject) obj).opt("data");
                                    if ((objOpt5 instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt5) != null) {
                                        objOpt = jSONObject2.opt("msg");
                                    } else {
                                        objOpt = null;
                                    }
                                    if ((objOpt instanceof String) && ((String) objOpt) != null) {
                                        Object objOpt6 = ((JSONObject) obj).opt("data");
                                        if ((objOpt6 instanceof JSONObject) && (jSONObject = (JSONObject) objOpt6) != null) {
                                            objCreateFailure = jSONObject.opt("msg");
                                        }
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("wrap1 data: ");
                                        sb.append(obj);
                                        objCreateFailure = StringBuilderCache.release(sb);
                                    }
                                }
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.pro12.BaseBridgeHandler$handle$jsb2CallBack$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("wrap2 data: ");
                            sb2.append(obj);
                            objCreateFailure = StringBuilderCache.release(sb2);
                        }
                        BaseBridgeCall<INPUT> baseBridgeCall = call;
                        if (!(objCreateFailure instanceof String) || (str2 = (String) objCreateFailure) == null) {
                            str2 = "wrap3 data: " + obj;
                        }
                        baseBridgeCall.getClass();
                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                        baseBridgeCall.LJIIJ = str2;
                        BaseBridgeCall<INPUT> baseBridgeCall2 = call;
                        if (iIntValue2 == 1) {
                            z = true;
                        }
                        baseBridgeCall2.LJIIJJI = z;
                        callback.invoke(this.LIZJ().LIZJ(data, bridge.getClass(), call));
                        return;
                    }
                    Map mapLIZ = C1506570pCO.LIZ(call.getMethodName(), data, bridgeContext);
                    Object obj2 = mapLIZ.get("code");
                    if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    BaseBridgeCall<INPUT> baseBridgeCall3 = call;
                    baseBridgeCall3.LJIIIZ = iIntValue;
                    Object obj3 = mapLIZ.get("msg");
                    if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
                        Object obj4 = mapLIZ.get("message");
                        if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
                            str = "unknown error 2";
                        }
                    }
                    baseBridgeCall3.LJIIJ = str;
                    BaseBridgeCall<INPUT> baseBridgeCall4 = call;
                    if (iIntValue == 1) {
                        z = true;
                    }
                    baseBridgeCall4.LJIIJJI = z;
                    callback.invoke(this.LIZJ().LIZJ(mapLIZ, bridge.getClass(), call));
                }
            };
            if (bridge.getCompatibility().getValue()) {
                Map<String, ? extends Object> mapLIZ = LIZJ().LIZ(input);
                if (Intrinsics.areEqual(mapLIZ.get(this.LIZ), (Object) 1)) {
                    callback.invoke(LIZ(call, 0, "bridge已注册"));
                    return;
                } else if (Intrinsics.areEqual(call.getNamespace(), "webcast")) {
                    bridge.realHandle(bridgeContext, mapLIZ, callback3);
                    return;
                } else {
                    bridge.realHandle(bridgeContext, mapLIZ, callback2);
                    return;
                }
            }
            if (Intrinsics.areEqual(call.getNamespace(), "webcast")) {
                mapTransformPlatformDataToMap = LIZJ().LIZIZ(bridge.getClass(), input, call.getNamespace());
            } else {
                mapTransformPlatformDataToMap = LIZJ().transformPlatformDataToMap(input, bridge.getClass());
            }
            if (mapTransformPlatformDataToMap == null) {
                callback.invoke(LIZ(call, -10, "XBridge IDL 数据转换失败"));
                return;
            }
            if (Intrinsics.areEqual(mapTransformPlatformDataToMap.get(this.LIZ), (Object) 1)) {
                callback.invoke(LIZ(call, 0, "bridge已注册"));
            } else if (Intrinsics.areEqual(call.getNamespace(), "webcast")) {
                bridge.realHandle(bridgeContext, mapTransformPlatformDataToMap, callback3);
            } else {
                bridge.realHandle(bridgeContext, mapTransformPlatformDataToMap, callback2);
            }
        } catch (IllegalInputParamException e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pro12.bas27", "h", "com/bytedance/sdk/xbridge/cn/registry/core/exception/IllegalInputParamException", ProfileManager.VERSION);
            OUTPUT outputLIZ = LIZ(call, -3, e.toString());
            Intrinsics.checkNotNull(outputLIZ);
            callback.invoke(outputLIZ);
        } catch (IllegalOperationException e5) {
            e = e5;
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pro12.bas27", "h", "com/bytedance/sdk/xbridge/cn/registry/core/exception/IllegalOperationException", ProfileManager.VERSION);
            OUTPUT outputLIZ2 = LIZ(call, -10, e.toString());
            Intrinsics.checkNotNull(outputLIZ2);
            callback.invoke(outputLIZ2);
        } catch (IllegalOutputParamException e6) {
            e = e6;
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pro12.bas27", "h", "com/bytedance/sdk/xbridge/cn/registry/core/exception/IllegalOutputParamException", ProfileManager.VERSION);
            OUTPUT outputLIZ3 = LIZ(call, -5, e.toString());
            Intrinsics.checkNotNull(outputLIZ3);
            callback.invoke(outputLIZ3);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pro12.bas27", "h", "java/lang/Throwable", ProfileManager.VERSION);
            OUTPUT outputLIZ4 = LIZ(call, -11, th.toString());
            Intrinsics.checkNotNull(outputLIZ4);
            callback.invoke(outputLIZ4);
        }
    }
}
