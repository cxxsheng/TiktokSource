package com.bytedance.locallife.bridge.live.method;

import X.AbstractC1123810fF2;
import X.C1018900cVp;
import X.InterfaceC1123800fF1;
import X.InterfaceC1123830fF4;
import X.InterfaceC1511230pJu;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XPostMsgMethod extends AbstractC1123810fF2 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void handle(InterfaceC1123830fF4 params, CompletionBlock<InterfaceC1123800fF1> callback, XBridgePlatformType type) {
        String strProvideContainerID;
        Map<String, ? extends Object> linkedHashMap;
        String json;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
        if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
            strProvideContainerID = "";
        }
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        JsonObject jsonObjectPostMsg = ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).postMsg(params.getEventName(), C1018900cVp.LIZ(params.getExtra(), new ALambdaS82S1000000_31(strProvideContainerID, 4)), C1018900cVp.LIZ(params.getParams(), null), new ALambdaS999S0100000_12(jSEventDelegate, 1));
        if (jsonObjectPostMsg.get("status").getAsInt() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
            return;
        }
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1123800fF1.class);
        InterfaceC1123800fF1 interfaceC1123800fF1 = (InterfaceC1123800fF1) xBaseModelCreateXModel;
        Object obj = jsonObjectPostMsg.get("data");
        if (obj != null) {
            Gson gson = HostServiceUtilsKt.LJJLI().getGson();
            Type type2 = new TypeToken<Map<String, Object>>() { // from class: X.01lj
            }.getType();
            if (obj instanceof String) {
                json = (String) obj;
            } else {
                json = GsonProtectorUtils.toJson(gson, obj);
            }
            try {
                Object objFromJson = gson.fromJson(json, type2);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n            gson.fromJ…ing, typeToken)\n        }");
                linkedHashMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.br.l.met.XPostMsgMethod", "toMap$locallife_bridge_release", "java/lang/Exception", ProfileManager.VERSION);
                linkedHashMap = new LinkedHashMap<>();
            }
        } else {
            linkedHashMap = null;
        }
        interfaceC1123800fF1.setData(linkedHashMap);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }
}
