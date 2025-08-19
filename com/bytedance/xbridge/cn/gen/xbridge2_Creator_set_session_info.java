package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491640ooJ;
import android.view.View;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.lynx.tasm.LynxView;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_set_session_info {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491640ooJ() { // from class: X.0ooN
            /* JADX WARN: Type inference failed for: r1v12, types: [X.0ooO, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                View viewRealView;
                String templateUrl;
                int i;
                LynxView lynxView;
                ContextProviderFactory contextProviderFactory;
                IBulletContainer iBulletContainer;
                IKitViewService kitView;
                InterfaceC1491670ooM params = (InterfaceC1491670ooM) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1491640ooJ() { // from class: X.0ooO
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1491670ooM params2, CompletionBlock<InterfaceC1491650ooK> callback2, XBridgePlatformType type2) {
                            View viewRealView2;
                            String templateUrl2;
                            int i2;
                            LynxView lynxView2;
                            ContextProviderFactory contextProviderFactory2;
                            IBulletContainer iBulletContainer2;
                            IKitViewService kitView2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            String identifier = params2.getIdentifier();
                            if (identifier.length() == 0) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "no input key", null, 4, null);
                                return;
                            }
                            Object xValue = getXValue(params2.getInfo());
                            Intrinsics.checkNotNull(xValue, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                            JSONObject jSONObjectLIZLLL = C600502Fs.LIZLLL((Map) xValue);
                            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                            if (contextProviderFactory3 != null && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer2 = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class)) != null && (kitView2 = iBulletContainer2.getKitView()) != null) {
                                viewRealView2 = kitView2.realView();
                            } else {
                                viewRealView2 = null;
                            }
                            if (!(viewRealView2 instanceof LynxView) || (lynxView2 = (LynxView) viewRealView2) == null || (templateUrl2 = lynxView2.getTemplateUrl()) == null) {
                                templateUrl2 = "";
                            }
                            JSONArray jSONArrayNames = jSONObjectLIZLLL.names();
                            if (jSONArrayNames != null) {
                                HashMap map = new HashMap();
                                for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                                    String name = jSONArrayNames.optString(i3);
                                    Intrinsics.checkNotNullExpressionValue(name, "name");
                                    String strOptString = jSONObjectLIZLLL.optString(name);
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "info.optString(name)");
                                    map.put(name, strOptString);
                                }
                                boolean zLJ = HostServiceUtilsKt.LJJJJL().LJ(identifier, templateUrl2, map);
                                HostServiceUtilsKt.LJJJJL().LJFF(identifier, templateUrl2);
                                InterfaceC1491650ooK interfaceC1491650ooK = (InterfaceC1491650ooK) XBridgeKTXKt.createXModel(InterfaceC1491650ooK.class);
                                if (zLJ) {
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                interfaceC1491650ooK.setId_existed(i2);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC1491650ooK, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "no valid values", null, 4, null);
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                String identifier = params.getIdentifier();
                if (identifier.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no input key", null, 4, null);
                    return;
                }
                Object xValue = getXValue(params.getInfo());
                Intrinsics.checkNotNull(xValue, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                JSONObject jSONObjectLIZLLL = C600502Fs.LIZLLL((Map) xValue);
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (kitView = iBulletContainer.getKitView()) != null) {
                    viewRealView = kitView.realView();
                } else {
                    viewRealView = null;
                }
                if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null || (templateUrl = lynxView.getTemplateUrl()) == null) {
                    templateUrl = "";
                }
                JSONArray jSONArrayNames = jSONObjectLIZLLL.names();
                if (jSONArrayNames != null) {
                    HashMap map = new HashMap();
                    for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                        String strOptString = jSONArrayNames.optString(i2);
                        map.put(strOptString, jSONObjectLIZLLL.optString(strOptString));
                    }
                    boolean zLJI = C167H.LJI(identifier, templateUrl, map);
                    InterfaceC1491650ooK interfaceC1491650ooK = (InterfaceC1491650ooK) XBridgeKTXKt.createXModel(InterfaceC1491650ooK.class);
                    if (zLJI) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    interfaceC1491650ooK.setId_existed(i);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1491650ooK, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no valid values", null, 4, null);
            }
        };
    }
}
