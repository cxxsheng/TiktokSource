package com.bytedance.xbridge.cn.gen;

import X.AbstractC1216680hep;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge3_Creator_showRecommendWords {
    public static IDLXBridgeMethod create() {
        return new AbstractC1216680hep() { // from class: X.0heo
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                InterfaceC893040Ytv interfaceC893040Ytv;
                InterfaceC1216690heq params = (InterfaceC1216690heq) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                    if (contextProviderFactory != null && (interfaceC893040Ytv = (InterfaceC893040Ytv) contextProviderFactory.provideInstance(InterfaceC893040Ytv.class)) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fromGroupId", params.getFromGroupId());
                        jSONObject.put("query", params.getQuery());
                        jSONObject.put("businessId", params.getBusinessId());
                        jSONObject.put("pd", params.getPd());
                        jSONObject.put("categoryName", params.getCategoryName());
                        jSONObject.put("searchPosition", params.getSearchPosition());
                        jSONObject.put("penetrateParams", params.getPenetrateParams());
                        interfaceC893040Ytv.LJIL(C1216670heo.class, jSONObject);
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1216700her.class));
                    InterfaceC1216700her interfaceC1216700her = (InterfaceC1216700her) xBaseModelCreateXModel;
                    interfaceC1216700her.setCode(1);
                    interfaceC1216700her.setMsg("success");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xsh3", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XShowRecommendWordsMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
