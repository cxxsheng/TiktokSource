package com.bytedance.xbridge.cn.gen;

import X.AbstractC1499470p0w;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanStartParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_search_openScanPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1499470p0w() { // from class: X.0p10
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                Object obj;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                InterfaceC1499480p0x params = (InterfaceC1499480p0x) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Boolean cameraOnly = params.getCameraOnly();
                Boolean autoJump = params.getAutoJump();
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cameraOnly:");
                Object obj2 = "null";
                if (cameraOnly == null) {
                    obj = "null";
                } else {
                    obj = cameraOnly;
                }
                sb.append(obj);
                sb.append("|autoJump:");
                if (autoJump != null) {
                    obj2 = autoJump;
                }
                sb.append(obj2);
                XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeParam", bridgeContext.getContainerID());
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    XBridgeInjectLogger.i(this.a, "success:false", "BridgeResult", bridgeContext.getContainerID());
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context cannot be null", null, 4, null);
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "h5");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.visual.scan.xbridge.XSearchOpenScanPageMethod", "com.ss.android.ugc.aweme.search.entrance.visual.scan.xbridge.XSearchOpenScanPageMethod", "handle", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Lcom/ss/android/ugc/aweme/search/entrance/visual/scan/xbridge/AbsSearchOpenScanPageMethodIDL$SearchOpenScanPageParamModel;Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;)V", "0");
                boolean zBooleanValue3 = false;
                if (cameraOnly != null) {
                    zBooleanValue = cameraOnly.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                PerceptionScanStartParam perceptionScanStartParam = new PerceptionScanStartParam(false, 4, zBooleanValue);
                perceptionScanStartParam.setScene("XScanCodeMethod");
                if (autoJump != null) {
                    zBooleanValue2 = autoJump.booleanValue();
                } else {
                    zBooleanValue2 = true;
                }
                perceptionScanStartParam.setDisableAutoJump(true ^ zBooleanValue2);
                Boolean avoidLogin = params.getAvoidLogin();
                if (avoidLogin != null) {
                    zBooleanValue3 = avoidLogin.booleanValue();
                }
                perceptionScanStartParam.setAvoidLogin(zBooleanValue3);
                perceptionScanStartParam.setEnterFrom(params.getEnterFrom());
                String landingTab = params.getLandingTab();
                if (landingTab == null) {
                    landingTab = "scan";
                }
                perceptionScanStartParam.setLandingTab(landingTab);
                Context actContext = XBridgeMethodHelper.INSTANCE.getActContext(ownerActivity);
                if (actContext == null) {
                    return;
                }
                QrCodeScanImpl.LJIIL().LJIIIIZZ(actContext, perceptionScanStartParam, new IPerceptionScanCallback() { // from class: X.0p0z
                    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback
                    public final void onScanFinish(PerceptionScanResult perceptionScanResult) {
                        Intrinsics.checkNotNullParameter(perceptionScanResult, "perceptionScanResult");
                        CompletionBlock<InterfaceC1499490p0y> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1499490p0y.class));
                        C1499510p10 c1499510p10 = this;
                        IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                        InterfaceC1499490p0y interfaceC1499490p0y = (InterfaceC1499490p0y) xBaseModelCreateXModel;
                        String text = perceptionScanResult.getText();
                        String str2 = c1499510p10.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("success:true|result:");
                        sb2.append(text);
                        XBridgeInjectLogger.i(str2, StringBuilderCache.release(sb2), "BridgeResult", iBDXBridgeContext.getContainerID());
                        if (text == null || text.length() == 0) {
                            text = "";
                        }
                        interfaceC1499490p0y.setResult(text);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                });
            }
        };
    }
}
