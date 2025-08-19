package com.bytedance.xbridge.cn.gen;

import X.C0KU5;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_getUserDomainStorageItem {
    public static IDLXBridgeMethod create() {
        return new C0KU5() { // from class: X.0KU4
            public final String d = "x.getUserDomainStorageItem";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                String strLIZ;
                Object objValueOf;
                String userId;
                Object obj;
                Triple<Boolean, Boolean, Object> userDomainStorageItem;
                long length;
                C0KU6 params = (C0KU6) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String key = params.getKey();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Boolean enableAppIdIsolation = params.getEnableAppIdIsolation();
                if (enableAppIdIsolation != null) {
                    zBooleanValue = enableAppIdIsolation.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC522390KTy interfaceC522390KTy = (InterfaceC522390KTy) bridgeContext.getService(InterfaceC522390KTy.class);
                if (interfaceC522390KTy != null) {
                    strLIZ = interfaceC522390KTy.LIZ();
                } else {
                    strLIZ = null;
                }
                if (zBooleanValue && (strLIZ == null || strLIZ.length() == 0)) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                    ((C0KU7) xBaseModelCreateXModel).setStatus("APPID_IS_EMPTY");
                    callback.onFailure(1001, "Use Annie Pro but app_id is empty", (XBaseResultModel) xBaseModelCreateXModel);
                    return;
                }
                XBaseRuntime.INSTANCE.getClass();
                IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend != null) {
                    objValueOf = Boolean.valueOf(iHostUserDepend.hasLogin());
                } else {
                    objValueOf = null;
                }
                if (!Intrinsics.areEqual(objValueOf, Boolean.TRUE)) {
                    String str = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key:");
                    sb.append(key);
                    sb.append("|isLogin:");
                    if (objValueOf == null) {
                        objValueOf = "false";
                    }
                    sb.append(objValueOf);
                    XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeParam", bridgeContext.getContainerID());
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                    ((C0KU7) xBaseModelCreateXModel2).setStatus("USER_NOT_LOGIN");
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "The user is not logged in");
                    return;
                }
                IHostUserDepend iHostUserDepend2 = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend2 != null && (userId = iHostUserDepend2.getUserId()) != null && userId.length() != 0) {
                    String str2 = this.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("context:");
                    Object obj2 = "null";
                    if (ownerActivity == null) {
                        obj = "null";
                    } else {
                        obj = ownerActivity;
                    }
                    sb2.append(obj);
                    sb2.append("|key:");
                    sb2.append(key);
                    XBridgeInjectLogger.i(str2, StringBuilderCache.release(sb2), "BridgeParam", bridgeContext.getContainerID());
                    if (ownerActivity == null) {
                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                        ((C0KU7) xBaseModelCreateXModel3).setStatus("CONTEXT_IS_NULL");
                        callback.onFailure(0, "Context not provided in host", (XBaseResultModel) xBaseModelCreateXModel3);
                        return;
                    }
                    if (key.length() == 0) {
                        XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                        ((C0KU7) xBaseModelCreateXModel4).setStatus("INVALID_PARAM");
                        callback.onFailure(-3, "The key should not be empty.", (XBaseResultModel) xBaseModelCreateXModel4);
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (zBooleanValue) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(userId);
                        sb3.append("appId_");
                        sb3.append(strLIZ);
                        userDomainStorageItem = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity).getUserDomainStorageItem(StringBuilderCache.release(sb3), key, this.d, bridgeContext.getContainerID());
                    } else {
                        Intrinsics.checkNotNull(userId);
                        userDomainStorageItem = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity).getUserDomainStorageItem(userId, key, this.d, bridgeContext.getContainerID());
                    }
                    boolean zBooleanValue2 = userDomainStorageItem.getFirst().booleanValue();
                    boolean zBooleanValue3 = userDomainStorageItem.getSecond().booleanValue();
                    Object third = userDomainStorageItem.getThird();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String strLIZLLL = bridgeContext.getBridgeCall().LIZLLL();
                    if (third != null) {
                        byte[] bytes = C1146850fqC.LIZIZ(third).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        length = bytes.length;
                    } else {
                        length = 0;
                    }
                    String strName = bridgeContext.getPlatformType().name();
                    String str3 = this.d;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("isDataExist:");
                    sb4.append(zBooleanValue2);
                    sb4.append(",isExpired:");
                    sb4.append(zBooleanValue3);
                    sb4.append(",value:");
                    sb4.append(third);
                    XBridgeInjectLogger.i(str3, StringBuilderCache.release(sb4), "BridgeParam", bridgeContext.getContainerID());
                    if (!zBooleanValue2) {
                        String str4 = this.d;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("context:");
                        sb5.append(ownerActivity);
                        sb5.append("|key:");
                        sb5.append(key);
                        sb5.append(" is not exist.");
                        XBridgeInjectLogger.i(str4, StringBuilderCache.release(sb5), "BridgeParam", bridgeContext.getContainerID());
                        XBaseModel xBaseModelCreateXModel5 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                        C0KU7 c0ku7 = (C0KU7) xBaseModelCreateXModel5;
                        c0ku7.setStatus("DATA_NOT_EXIST");
                        c0ku7.setValue(null);
                        callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel5, "Read Fail. Data does not exist ");
                        C857820XeD.LIZIZ(length, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "DATA_NOT_EXIST");
                        return;
                    }
                    if (zBooleanValue3) {
                        XBaseModel xBaseModelCreateXModel6 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                        C0KU7 c0ku72 = (C0KU7) xBaseModelCreateXModel6;
                        c0ku72.setStatus("DATA_IS_EXPIRED");
                        c0ku72.setValue(null);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel6, null, 2, null);
                        C857820XeD.LIZIZ(length, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "DATA_IS_EXPIRED");
                        return;
                    }
                    String str5 = this.d;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("storageValue:");
                    if (third != null) {
                        obj2 = third;
                    }
                    sb6.append(obj2);
                    XBridgeInjectLogger.i(str5, StringBuilderCache.release(sb6), "BridgeResult", bridgeContext.getContainerID());
                    if (third == null) {
                        XBaseModel xBaseModelCreateXModel7 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                        C0KU7 c0ku73 = (C0KU7) xBaseModelCreateXModel7;
                        c0ku73.setStatus("READE_FAIL_UNKNOWN_REASON");
                        c0ku73.setValue(null);
                        callback.onFailure(0, "Read Fail. Unknown reason", (XBaseResultModel) xBaseModelCreateXModel7);
                        C857820XeD.LIZIZ(length, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "READE_FAIL_UNKNOWN_REASON");
                        return;
                    }
                    XBaseModel xBaseModelCreateXModel8 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                    C0KU7 c0ku74 = (C0KU7) xBaseModelCreateXModel8;
                    c0ku74.setStatus("READ_SUCCEED");
                    c0ku74.setValue(XBridgeKTXKt.assignX(third));
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel8, "Read Succeed.");
                    C857820XeD.LIZIZ(length, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "READ_SUCCEED");
                    return;
                }
                String str6 = this.d;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("key:");
                sb7.append(key);
                sb7.append("|isLogin:");
                if (objValueOf == null) {
                    objValueOf = "false";
                }
                sb7.append(objValueOf);
                sb7.append(",uid is empty");
                XBridgeInjectLogger.i(str6, StringBuilderCache.release(sb7), "BridgeParam", bridgeContext.getContainerID());
                XBaseModel xBaseModelCreateXModel9 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU7.class));
                ((C0KU7) xBaseModelCreateXModel9).setStatus("UIS_IS_EMPTY");
                callback.onFailure(0, "The user ID cannot be empty or null", (XBaseResultModel) xBaseModelCreateXModel9);
            }
        };
    }
}
