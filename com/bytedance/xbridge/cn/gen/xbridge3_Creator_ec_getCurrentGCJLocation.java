package com.bytedance.xbridge.cn.gen;

import X.C14XT;
import android.app.Activity;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class xbridge3_Creator_ec_getCurrentGCJLocation {
    public static IDLXBridgeMethod create() {
        return new C14XT() { // from class: X.14XW
            public boolean e;
            public final IHostLocationService d = ECBaseHostService.INSTANCE.getLocationService();
            public final C14XY f = C14XY.LIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C14XU params = (C14XU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.d != null) {
                    try {
                        this.f.getClass();
                        ECBaseBridgeMethod.IReturn iReturn = new ECBaseBridgeMethod.IReturn() { // from class: X.14XQ
                            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                            public final void onSuccess(Object obj) {
                            }

                            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                            public final void onSuccess(Object obj, int i, String str) {
                            }

                            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                            public final void onRawSuccess(JSONObject jSONObject) {
                                JSONObject jSONObjectOptJSONObject;
                                String strOptString;
                                Double dValueOf;
                                Double dValueOf2;
                                String strOptString2;
                                String strOptString3;
                                if (jSONObject != null) {
                                    jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    strOptString = jSONObject.optString("permission");
                                } else {
                                    jSONObjectOptJSONObject = null;
                                    strOptString = null;
                                }
                                CompletionBlock<C14XR> completionBlock = callback;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C14XR.class);
                                C14XR c14xr = (C14XR) xBaseModelCreateXModel;
                                c14xr.setPermission(strOptString);
                                C14XS c14xs = (C14XS) XBridgeKTXKt.createXModel(C14XS.class);
                                if (jSONObjectOptJSONObject != null && (strOptString3 = jSONObjectOptJSONObject.optString("latitude")) != null) {
                                    dValueOf = Double.valueOf(Double.parseDouble(strOptString3));
                                } else {
                                    dValueOf = null;
                                }
                                c14xs.setLatitude(dValueOf);
                                if (jSONObjectOptJSONObject != null && (strOptString2 = jSONObjectOptJSONObject.optString("longitude")) != null) {
                                    dValueOf2 = Double.valueOf(Double.parseDouble(strOptString2));
                                } else {
                                    dValueOf2 = null;
                                }
                                c14xs.setLongitude(dValueOf2);
                                c14xr.setData(c14xs);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }

                            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                            public final void onFailed(int i, String str) {
                                CompletionBlock<C14XR> completionBlock = callback;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("HostLocationService Fail: ");
                                sb.append(str);
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, StringBuilderCache.release(sb), null, 4, null);
                            }
                        };
                        Activity ownerActivity = bridgeContext.getOwnerActivity();
                        this.d.initInvokeStatus();
                        boolean zAreEqual = Intrinsics.areEqual((Object) params.getSilent(), (Object) 1);
                        this.e = Intrinsics.areEqual((Object) params.getForceLocate(), (Object) 1);
                        if (!zAreEqual) {
                            IHostLocationService iHostLocationService = this.d;
                            Intrinsics.checkNotNull(ownerActivity);
                            iHostLocationService.getLocationWithDialog(ownerActivity, iReturn, this.e);
                        } else {
                            IHostLocationService iHostLocationService2 = this.d;
                            Intrinsics.checkNotNull(ownerActivity);
                            iHostLocationService2.getLocationWithoutDialog(ownerActivity, iReturn, this.e);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.hy.br.EcGetCurrentGCJLocationMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "EcGetCurrentGCJLocationMethod Method error", null, 4, null);
                    }
                }
            }
        };
    }
}
