package com.bytedance.xbridge.cn.gen;

import X.AbstractC20694115rc;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class xbridge3_Creator_ec_sharePanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC20694115rc() { // from class: X.15tT
            public final C350580Di1 d = new IECSendJsEventCallBack() { // from class: X.0Di1
                @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
                public final void sendJsEvent(String name, JSONObject params) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(params, "params");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strOptString = params.optString("code");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    linkedHashMap.put("code", strOptString);
                    String strOptString2 = params.optString("error_msg");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    linkedHashMap.put("error_msg", strOptString2);
                    ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), name, "", linkedHashMap, true, false));
                }
            };

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                IECShareHostService iECHostShareService;
                IECShareHostService iECHostShareService2;
                BcmRawChain bcmChainByFinder;
                JSONObject json;
                InterfaceC20705715tU params = (InterfaceC20705715tU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("requestPage", params.getRequestPage());
                    jSONObject.put("needBeforeShare", params.getNeedBeforeShare());
                    jSONObject.put("beforeShareRequestParams", params.getBeforeShareRequestParams());
                    jSONObject.put("panelType", params.getPanelType());
                    jSONObject.put("channelList", new JSONArray((Collection) params.getChannelList()));
                    jSONObject.put("actionList", new JSONArray((Collection) params.getActionList()));
                    jSONObject.put("goToAppWithoutDialog", params.getGoToAppWithoutDialog());
                    jSONObject.put("shareUrl", params.getShareUrl());
                    jSONObject.put("qrExtra", params.getQrExtra());
                    jSONObject.put("shareTemplate", params.getShareTemplate());
                    jSONObject.put("detailUrl", params.getDetailUrl());
                    jSONObject.put("shoppingPosterLynxUrl", params.getShoppingPosterLynxUrl());
                    jSONObject.put("shoppingPosterJsonData", params.getShoppingPosterJsonData());
                    jSONObject.put("shoppingLynxQrUrl", params.getShoppingLynxQrUrl());
                    jSONObject.put("shoppingLynxQrJsonData", params.getShoppingLynxQrJsonData());
                    jSONObject.put("ecomShareTrackParams", params.getEcomShareTrackParams());
                    jSONObject.put("enterFrom", params.getEnterFrom());
                    jSONObject.put("shareScene", params.getShareScene());
                    jSONObject.put("objectId", params.getObjectId());
                    jSONObject.put("tokenExtra", params.getTokenExtra());
                    jSONObject.put("innerUrl", params.getInnerUrl());
                    jSONObject.put("imExtra", params.getImExtra());
                    jSONObject.put("imCover", params.getImCover());
                    jSONObject.put("bcmChain", params.getBcmChain());
                    jSONObject.put("beforeShareExtra", params.getBeforeShareExtra());
                    jSONObject.put("needBeforeShareCache", params.getNeedBeforeShareCache());
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1497260oxN.class));
                    InterfaceC1497260oxN interfaceC1497260oxN = (InterfaceC1497260oxN) xBaseModelCreateXModel;
                    interfaceC1497260oxN.setCode(1);
                    interfaceC1497260oxN.setMsg("分享成功");
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "分享成功");
                    String strOptString = jSONObject.optString("bcmChain");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() == 0 && (bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(ownerActivity), 20, false)) != null && (json = bcmChainByFinder.toJSON()) != null) {
                        jSONObject.put("bcmChain", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
                    }
                    if (ownerActivity != null) {
                        ECSdk eCSdk = ECSdk.INSTANCE;
                        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
                        if (iEShoppingHostService != null && (iECHostShareService2 = iEShoppingHostService.getIECHostShareService()) != null) {
                            iECHostShareService2.reportECShareClick(jSONObject, "click", jSONObject.optString("enterFrom"));
                        }
                        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
                        if (iEShoppingHostService2 != null && (iECHostShareService = iEShoppingHostService2.getIECHostShareService()) != null) {
                            iECHostShareService.openJsbPanel(jSONObject, this.d);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.br.ecs103", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZIZ("sharePanel error", th);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "分享面板吊起失败", null, 4, null);
                }
            }
        };
    }
}
