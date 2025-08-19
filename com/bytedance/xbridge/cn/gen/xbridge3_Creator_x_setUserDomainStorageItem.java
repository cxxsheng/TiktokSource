package com.bytedance.xbridge.cn.gen;

import X.C0KUA;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_setUserDomainStorageItem {
    public static IDLXBridgeMethod create() {
        return new C0KUA() { // from class: X.0KU9
            public final String d = "x.setUserDomainStorageItem";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                Long lValueOf;
                String strLIZ;
                Object objValueOf;
                String userId;
                Object obj;
                boolean userDomainStorageItem;
                C0KUB params = (C0KUB) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Boolean enableAppIdIsolation = params.getEnableAppIdIsolation();
                if (enableAppIdIsolation != null) {
                    zBooleanValue = enableAppIdIsolation.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                String key = params.getKey();
                Object data = params.getData();
                Number expiredTime = params.getExpiredTime();
                if (expiredTime != null) {
                    lValueOf = Long.valueOf(expiredTime.longValue());
                } else {
                    lValueOf = null;
                }
                InterfaceC522390KTy interfaceC522390KTy = (InterfaceC522390KTy) bridgeContext.getService(InterfaceC522390KTy.class);
                if (interfaceC522390KTy != null) {
                    strLIZ = interfaceC522390KTy.LIZ();
                } else {
                    strLIZ = null;
                }
                if (zBooleanValue && (strLIZ == null || strLIZ.length() == 0)) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                    ((C0KUC) xBaseModelCreateXModel).setStatus("APPID_IS_EMPTY");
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
                    sb.append("|data:");
                    sb.append(data);
                    sb.append("|isLogin:");
                    if (objValueOf == null) {
                        objValueOf = "false";
                    }
                    sb.append(objValueOf);
                    XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeParam", bridgeContext.getContainerID());
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                    ((C0KUC) xBaseModelCreateXModel2).setStatus("USER_NOT_LOGIN");
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "The user is not logged in");
                    return;
                }
                IHostUserDepend iHostUserDepend2 = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend2 != null && (userId = iHostUserDepend2.getUserId()) != null && userId.length() != 0) {
                    String str2 = this.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("context:");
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
                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                        ((C0KUC) xBaseModelCreateXModel3).setStatus("CONTEXT_IS_NULL");
                        callback.onFailure(0, "Context not provided in host", (XBaseResultModel) xBaseModelCreateXModel3);
                        return;
                    }
                    if (key.length() == 0) {
                        XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                        ((C0KUC) xBaseModelCreateXModel4).setStatus("INVALID_PARAM");
                        callback.onFailure(-3, "The key should not be empty.", (XBaseResultModel) xBaseModelCreateXModel4);
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (zBooleanValue) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(userId);
                        sb3.append("appId_");
                        sb3.append(strLIZ);
                        userDomainStorageItem = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity).setUserDomainStorageItem(StringBuilderCache.release(sb3), key, data, lValueOf, this.d, bridgeContext.getContainerID());
                    } else {
                        Intrinsics.checkNotNull(userId);
                        userDomainStorageItem = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity).setUserDomainStorageItem(userId, key, data, lValueOf, this.d, bridgeContext.getContainerID());
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String strLIZLLL = bridgeContext.getBridgeCall().LIZLLL();
                    byte[] bytes = C1146850fqC.LIZIZ(data).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    long length = bytes.length;
                    String strName = bridgeContext.getPlatformType().name();
                    String str3 = this.d;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("success:");
                    sb4.append(userDomainStorageItem);
                    XBridgeInjectLogger.i(str3, StringBuilderCache.release(sb4), "BridgeResult", bridgeContext.getContainerID());
                    if (userDomainStorageItem) {
                        XBaseModel xBaseModelCreateXModel5 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                        ((C0KUC) xBaseModelCreateXModel5).setStatus("WRITE_SUCCESS");
                        callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel5, "Write succeed");
                        C857820XeD.LIZIZ(length, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "WRITE_SUCCESS");
                        return;
                    }
                    XBaseModel xBaseModelCreateXModel6 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                    ((C0KUC) xBaseModelCreateXModel6).setStatus("WRITE_FAIL_UNKNOWN_REASON");
                    callback.onFailure(0, "Write failed for unknown reasons. Check data type First.", (XBaseResultModel) xBaseModelCreateXModel6);
                    C857820XeD.LIZIZ(length, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "WRITE_FAIL_UNKNOWN_REASON");
                    return;
                }
                String str4 = this.d;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("key:");
                sb5.append(key);
                sb5.append("|data:");
                sb5.append(data);
                sb5.append("|isLogin:");
                sb5.append(objValueOf);
                sb5.append(", but uid is empty");
                XBridgeInjectLogger.i(str4, StringBuilderCache.release(sb5), "BridgeParam", bridgeContext.getContainerID());
                XBaseModel xBaseModelCreateXModel7 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KUC.class));
                ((C0KUC) xBaseModelCreateXModel7).setStatus("UIS_IS_EMPTY");
                callback.onFailure(0, "The user ID cannot be empty or null", (XBaseResultModel) xBaseModelCreateXModel7);
            }
        };
    }
}
