package com.bytedance.ies.xbridge.account.idl_bridge;

import X.AbstractC21545519Dm;
import X.InterfaceC21543519Cs;
import X.InterfaceC21545619Dn;
import X.InterfaceC21545919Dq;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes40.dex */
public final class XGetUserInfoMethod extends AbstractC21545519Dm {
    private final IHostUserDepend getUserDependInstance() {
        IHostUserDepend hostUserDepend;
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime == null || (hostUserDepend = xBaseRuntime.getHostUserDepend()) == null) {
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null) {
                return instance.getHostUserDepend();
            }
            return null;
        }
        return hostUserDepend;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public /* bridge */ /* synthetic */ void handle(XBaseParamModel xBaseParamModel, CompletionBlock completionBlock, XBridgePlatformType xBridgePlatformType) {
        handle((InterfaceC21543519Cs) xBaseParamModel, (CompletionBlock<InterfaceC21545619Dn>) completionBlock, xBridgePlatformType);
    }

    public void handle(InterfaceC21543519Cs params, CompletionBlock<InterfaceC21545619Dn> callback, XBridgePlatformType type) {
        boolean z;
        String shortID;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        IHostUserDepend userDependInstance = getUserDependInstance();
        if (userDependInstance != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21545619Dn.class));
            InterfaceC21545619Dn interfaceC21545619Dn = (InterfaceC21545619Dn) xBaseModelCreateXModel;
            boolean zHasLogin = userDependInstance.hasLogin();
            interfaceC21545619Dn.setHasLoggedIn(Boolean.valueOf(zHasLogin));
            interfaceC21545619Dn.setLogin(Boolean.valueOf(zHasLogin));
            if (zHasLogin) {
                InterfaceC21545919Dq interfaceC21545919Dq = (InterfaceC21545919Dq) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21545919Dq.class));
                String userId = userDependInstance.getUserId();
                String str = "";
                if (userId == null) {
                    userId = "";
                }
                interfaceC21545919Dq.setUserID(userId);
                String secUid = userDependInstance.getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                interfaceC21545919Dq.setSecUserID(secUid);
                String uniqueID = userDependInstance.getUniqueID();
                if (uniqueID == null) {
                    uniqueID = "";
                }
                interfaceC21545919Dq.setUniqueID(uniqueID);
                String nickname = userDependInstance.getNickname();
                if (nickname == null) {
                    nickname = "";
                }
                interfaceC21545919Dq.setNickname(nickname);
                String avatarURL = userDependInstance.getAvatarURL();
                if (avatarURL == null) {
                    avatarURL = "";
                }
                interfaceC21545919Dq.setAvatarURL(avatarURL);
                String boundPhone = userDependInstance.getBoundPhone();
                if (boundPhone == null) {
                    boundPhone = "";
                }
                if (boundPhone.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC21545919Dq.setHasBoundPhone(Boolean.valueOf(z));
                interfaceC21545919Dq.setBoundPhone(interfaceC21545919Dq.getHasBoundPhone());
                if (Intrinsics.areEqual(interfaceC21545619Dn.getHasLoggedIn(), Boolean.TRUE)) {
                    IHostUserDepend.UserModelExt userModelExt = userDependInstance.getUserModelExt();
                    if (userModelExt != null && (shortID = userModelExt.getShortID()) != null) {
                        str = shortID;
                    }
                    interfaceC21545919Dq.setShortID(str);
                }
                interfaceC21545619Dn.setUserInfo(interfaceC21545919Dq);
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostUserDepend is null", null, 4, null);
    }
}
