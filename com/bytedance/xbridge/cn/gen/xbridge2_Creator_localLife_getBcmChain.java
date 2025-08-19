package com.bytedance.xbridge.cn.gen;

import X.AbstractC1019970cXY;
import android.view.View;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class xbridge2_Creator_localLife_getBcmChain {
    public static IDLXBridgeMethod create() {
        return new AbstractC1019970cXY() { // from class: X.0cXX
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                View viewObtainView;
                int iIntValue;
                boolean zBooleanValue;
                JSONObject jSONObjectLJI;
                Map<String, ? extends Object> linkedHashMap;
                InterfaceC1019980cXZ params = (InterfaceC1019980cXZ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null) {
                    viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
                } else {
                    viewObtainView = null;
                }
                Number chainLength = params.getChainLength();
                if (chainLength != null) {
                    iIntValue = chainLength.intValue();
                } else {
                    iIntValue = 20;
                }
                Boolean boolIsDomainStandard = params.isDomainStandard();
                if (boolIsDomainStandard != null) {
                    zBooleanValue = boolIsDomainStandard.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Boolean autoFind = params.getAutoFind();
                if (autoFind != null && autoFind.booleanValue()) {
                    jSONObjectLJI = C1008860cFd.LJI(iIntValue, null, zBooleanValue);
                } else if (viewObtainView != null) {
                    jSONObjectLJI = C1008860cFd.LJI(iIntValue, viewObtainView, zBooleanValue);
                } else {
                    jSONObjectLJI = null;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1019950cXW.class);
                InterfaceC1019950cXW interfaceC1019950cXW = (InterfaceC1019950cXW) xBaseModelCreateXModel;
                if (jSONObjectLJI == null || (linkedHashMap = BtmExtKt.toMap(jSONObjectLJI)) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                interfaceC1019950cXW.setChain(linkedHashMap);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
