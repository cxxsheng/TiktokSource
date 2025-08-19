package com.bytedance.xbridge.cn.gen;

import X.AbstractC1185280gqB;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressResultItem;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.JsonUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge3_Creator_ec_getAddress {
    public static IDLXBridgeMethod create() {
        return new AbstractC1185280gqB() { // from class: X.0gqD
            public final Map<String, Object> LIZIZ(JSONObject jSONObject) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt instanceof Long) {
                        Intrinsics.checkNotNull(next);
                        linkedHashMap.put(next, Long.valueOf(jSONObject.optLong(next)));
                    } else if (objOpt instanceof Double) {
                        Intrinsics.checkNotNull(next);
                        linkedHashMap.put(next, Double.valueOf(jSONObject.optDouble(next)));
                    } else if (objOpt instanceof Integer) {
                        Intrinsics.checkNotNull(next);
                        linkedHashMap.put(next, Integer.valueOf(jSONObject.optInt(next)));
                    } else if (objOpt instanceof String) {
                        Intrinsics.checkNotNull(next);
                        String strOptString = jSONObject.optString(next);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        linkedHashMap.put(next, strOptString);
                    } else if (objOpt instanceof JSONObject) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject != null) {
                            Intrinsics.checkNotNull(next);
                            linkedHashMap.put(next, LIZIZ(jSONObjectOptJSONObject));
                        }
                    } else if (objOpt instanceof JSONArray) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            Intrinsics.checkNotNull(next);
                            JsonUtils.INSTANCE.getClass();
                            linkedHashMap.put(next, JsonUtils.LIZ(jSONArrayOptJSONArray));
                        }
                    } else if (objOpt instanceof Boolean) {
                        Intrinsics.checkNotNull(next);
                        linkedHashMap.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                    }
                }
                return linkedHashMap;
            }

            public static void LIZ(Throwable th, String str, CompletionBlock completionBlock) {
                String str2 = Logger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ec.getAddress ");
                sb.append(str);
                sb.append(", error message: ");
                sb.append(th.getMessage());
                Logger.LIZIZ(StringBuilderCache.release(sb), th);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(", ");
                sb2.append(th.getMessage());
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb2), null, 4, null);
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int iIntValue;
                boolean zBooleanValue;
                ArrayList arrayList;
                Map<String, ? extends Object> linkedHashMap;
                InterfaceC1185290gqC params = (InterfaceC1185290gqC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    try {
                        Number addressType = params.getAddressType();
                        if (addressType != null) {
                            iIntValue = addressType.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        Boolean needDetail = params.getNeedDetail();
                        if (needDetail != null) {
                            zBooleanValue = needDetail.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                        if (iAddressService == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "address service not found", null, 4, null);
                            return;
                        }
                        AddressResult address = iAddressService.getAddress(null, null, iIntValue);
                        if (address == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "result is null", null, 4, null);
                            return;
                        }
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1185270gqA.class);
                        InterfaceC1185270gqA interfaceC1185270gqA = (InterfaceC1185270gqA) xBaseModelCreateXModel;
                        address.toJSONObject(!zBooleanValue, null, null);
                        List<AddressResultItem> addressList = address.getAddressList();
                        if (addressList != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(addressList, 10));
                            for (AddressResultItem addressResultItem : addressList) {
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1185260gq9.class);
                                InterfaceC1185260gq9 interfaceC1185260gq9 = (InterfaceC1185260gq9) xBaseModelCreateXModel2;
                                try {
                                    JSONObject address2 = addressResultItem.getAddress();
                                    if (address2 != null) {
                                        linkedHashMap = LIZIZ(address2);
                                    } else {
                                        linkedHashMap = null;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.hy.br.ecg", "h", "java/lang/Exception", ProfileManager.VERSION);
                                    Logger.LIZIZ("getAddress error", e);
                                    linkedHashMap = new LinkedHashMap<>();
                                }
                                interfaceC1185260gq9.setAddress(linkedHashMap);
                                interfaceC1185260gq9.setBizCode(addressResultItem.getBizCode());
                                arrayList.add((InterfaceC1185260gq9) xBaseModelCreateXModel2);
                            }
                        } else {
                            arrayList = null;
                        }
                        interfaceC1185270gqA.setAddressList(arrayList);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    } catch (UndeclaredThrowableException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.bl.ba.co.hy.br.ecg", "h", "java/lang/reflect/UndeclaredThrowableException", ProfileManager.VERSION);
                        Throwable cause = e2.getCause();
                        if (cause != null) {
                            LIZ(cause, "UndeclaredThrowableException", callback);
                        } else {
                            LIZ(e2, "UndeclaredThrowableExceptionNoCause", callback);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.br.ecg", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    LIZ(th, "CommonThrowable", callback);
                }
            }
        };
    }
}
