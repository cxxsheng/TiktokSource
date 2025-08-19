package com.bytedance.xbridge.cn.gen;

import X.AbstractC517830KCk;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_getUserDomainStorageInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC517830KCk() { // from class: X.0KTx
            public final String d = "x.getUserDomainStorageInfo";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                String strLIZ;
                String userId;
                Set<String> setLIZ;
                InterfaceC517860KCn params = (InterfaceC517860KCn) xBaseParamModel;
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
                InterfaceC522390KTy interfaceC522390KTy = (InterfaceC522390KTy) bridgeContext.getService(InterfaceC522390KTy.class);
                Object objValueOf = null;
                if (interfaceC522390KTy != null) {
                    strLIZ = interfaceC522390KTy.LIZ();
                } else {
                    strLIZ = null;
                }
                if (zBooleanValue && (strLIZ == null || strLIZ.length() == 0)) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC517850KCm.class));
                    ((InterfaceC517850KCm) xBaseModelCreateXModel).setStatus("APPID_IS_EMPTY");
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
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC517850KCm.class));
                    ((InterfaceC517850KCm) xBaseModelCreateXModel2).setStatus("USER_NOT_LOGIN");
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "The user is not logged in");
                    return;
                }
                IHostUserDepend iHostUserDepend2 = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend2 != null && (userId = iHostUserDepend2.getUserId()) != null && userId.length() != 0) {
                    if (ownerActivity == null) {
                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC517850KCm.class));
                        ((InterfaceC517850KCm) xBaseModelCreateXModel3).setStatus("CONTEXT_IS_NULL");
                        callback.onFailure(0, "Context not provided in host", (XBaseResultModel) xBaseModelCreateXModel3);
                        return;
                    }
                    XBridgeInjectLogger.i(this.d, "Get all keys", "BridgeParam", bridgeContext.getContainerID());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (zBooleanValue) {
                        IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(userId);
                        sb2.append("appId_");
                        sb2.append(strLIZ);
                        setLIZ = iUserDomainNativeStorageProviderUserDomainNativeStorage.LIZ(StringBuilderCache.release(sb2));
                    } else {
                        IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage2 = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(ownerActivity);
                        Intrinsics.checkNotNull(userId);
                        setLIZ = iUserDomainNativeStorageProviderUserDomainNativeStorage2.LIZ(userId);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String strLIZLLL = bridgeContext.getBridgeCall().LIZLLL();
                    long size = setLIZ.size();
                    String strName = bridgeContext.getPlatformType().name();
                    XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC517850KCm.class);
                    InterfaceC517850KCm interfaceC517850KCm = (InterfaceC517850KCm) xBaseModelCreateModel;
                    interfaceC517850KCm.setKeys(CollectionsKt___CollectionsKt.toList(setLIZ));
                    interfaceC517850KCm.setStatus("READ_SUCCEED");
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateModel, "Read keys Succeed.");
                    C857820XeD.LIZIZ(size, jCurrentTimeMillis2, ownerActivity, userId, strLIZLLL, this.d, strName, "READ_SUCCEED");
                    return;
                }
                String str2 = this.d;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("|isLogin:");
                if (objValueOf == null) {
                    objValueOf = "false";
                }
                sb3.append(objValueOf);
                sb3.append(",uid is empty");
                XBridgeInjectLogger.i(str2, StringBuilderCache.release(sb3), "BridgeParam", bridgeContext.getContainerID());
                XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC517850KCm.class));
                ((InterfaceC517850KCm) xBaseModelCreateXModel4).setStatus("UIS_IS_EMPTY");
                callback.onFailure(0, "The user ID cannot be empty or null", (XBaseResultModel) xBaseModelCreateXModel4);
            }
        };
    }
}
