package com.bytedance.xbridge.cn.gen;

import X.C0KU0;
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
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_removeUserDomainStorageItem {
    public static IDLXBridgeMethod create() {
        return new C0KU0() { // from class: X.0KTz
            public final String d = "x.removeUserDomainStorageItem";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                String strLIZ;
                String userId;
                Pair<Boolean, Boolean> pairLIZIZ;
                C0KU1 params = (C0KU1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Boolean enableAppIdIsolation = params.getEnableAppIdIsolation();
                if (enableAppIdIsolation != null) {
                    zBooleanValue = enableAppIdIsolation.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC522390KTy interfaceC522390KTy = (InterfaceC522390KTy) bridgeContext.getService(InterfaceC522390KTy.class);
                Object objValueOf = null;
                if (interfaceC522390KTy != null) {
                    strLIZ = interfaceC522390KTy.LIZ();
                } else {
                    strLIZ = null;
                }
                if (zBooleanValue && (strLIZ == null || strLIZ.length() == 0)) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                    ((C0KU2) xBaseModelCreateXModel).setStatus("APPID_IS_EMPTY");
                    callback.onFailure(1001, "Use Annie Pro but app_id is empty", (XBaseResultModel) xBaseModelCreateXModel);
                    return;
                }
                XBaseRuntime.INSTANCE.getClass();
                IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend != null) {
                    objValueOf = Boolean.valueOf(iHostUserDepend.hasLogin());
                }
                if (!Intrinsics.areEqual(objValueOf, Boolean.TRUE)) {
                    String str = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isLogin:");
                    if (objValueOf == null) {
                        objValueOf = "false";
                    }
                    sb.append(objValueOf);
                    XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeParam", bridgeContext.getContainerID());
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                    ((C0KU2) xBaseModelCreateXModel2).setStatus("USER_NOT_LOGIN");
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "The user is not logged in");
                    return;
                }
                IHostUserDepend iHostUserDepend2 = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend2 != null && (userId = iHostUserDepend2.getUserId()) != null && userId.length() != 0) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (ownerActivity == null) {
                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                        ((C0KU2) xBaseModelCreateXModel3).setStatus("CONTEXT_IS_NULL");
                        callback.onFailure(0, "Context not provided in host", (XBaseResultModel) xBaseModelCreateXModel3);
                        return;
                    }
                    String key = params.getKey();
                    if (key != null && key.length() != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (zBooleanValue) {
                            IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(userId);
                            sb2.append("appId_");
                            sb2.append(strLIZ);
                            pairLIZIZ = iUserDomainNativeStorageProviderUserDomainNativeStorage.LIZIZ(StringBuilderCache.release(sb2), key);
                        } else {
                            IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage2 = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity);
                            Intrinsics.checkNotNull(userId);
                            pairLIZIZ = iUserDomainNativeStorageProviderUserDomainNativeStorage2.LIZIZ(userId, key);
                        }
                        boolean zBooleanValue2 = pairLIZIZ.getFirst().booleanValue();
                        boolean zBooleanValue3 = pairLIZIZ.getSecond().booleanValue();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String strLIZLLL = bridgeContext.getBridgeCall().LIZLLL();
                        String strName = bridgeContext.getPlatformType().name();
                        if (!zBooleanValue2) {
                            XBridgeInjectLogger.i(this.d, "Key is not exist,remove fail", "BridgeParam", bridgeContext.getContainerID());
                            XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                            ((C0KU2) xBaseModelCreateXModel4).setStatus("DATA_NOT_EXIST");
                            callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel4, "Key is not exist,remove fail");
                            C857820XeD.LIZIZ(0L, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "DATA_NOT_EXIST");
                            return;
                        }
                        if (zBooleanValue3) {
                            String str2 = this.d;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("key ");
                            sb3.append(key);
                            sb3.append(",removed succeed.");
                            XBridgeInjectLogger.i(str2, StringBuilderCache.release(sb3), "BridgeParam", bridgeContext.getContainerID());
                            XBaseModel xBaseModelCreateXModel5 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KU2.class);
                            ((C0KU2) xBaseModelCreateXModel5).setStatus("REMOVE_SUCCESS");
                            callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel5, "Remove succeed");
                            C857820XeD.LIZIZ(0L, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "REMOVE_SUCCESS");
                            return;
                        }
                        String str3 = this.d;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("key ");
                        sb4.append(key);
                        sb4.append(",removed failed,unknown reason.");
                        XBridgeInjectLogger.i(str3, StringBuilderCache.release(sb4), "BridgeParam", bridgeContext.getContainerID());
                        XBaseModel xBaseModelCreateXModel6 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                        ((C0KU2) xBaseModelCreateXModel6).setStatus("REMOVE_FAIL_UNKNOWN_REASON");
                        callback.onFailure(0, "Remove fail, unknown reason", (XBaseResultModel) xBaseModelCreateXModel6);
                        C857820XeD.LIZIZ(0L, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "REMOVE_FAIL_UNKNOWN_REASON");
                        return;
                    }
                    XBridgeInjectLogger.i(this.d, "key is exmpty,remove fail", "BridgeParam", bridgeContext.getContainerID());
                    XBaseModel xBaseModelCreateXModel7 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                    ((C0KU2) xBaseModelCreateXModel7).setStatus("INVALID_PARAM");
                    callback.onFailure(-3, "The key should not be empty", (XBaseResultModel) xBaseModelCreateXModel7);
                    return;
                }
                String str4 = this.d;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("|isLogin:");
                if (objValueOf == null) {
                    objValueOf = "false";
                }
                sb5.append(objValueOf);
                sb5.append(",uid is empty");
                XBridgeInjectLogger.i(str4, StringBuilderCache.release(sb5), "BridgeParam", bridgeContext.getContainerID());
                XBaseModel xBaseModelCreateXModel8 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KU2.class));
                ((C0KU2) xBaseModelCreateXModel8).setStatus("UIS_IS_EMPTY");
                callback.onFailure(0, "The user ID cannot be empty or null", (XBaseResultModel) xBaseModelCreateXModel8);
            }
        };
    }
}
