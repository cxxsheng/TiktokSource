package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125170fHE;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_userFollowStateChange {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125170fHE() { // from class: X.0fHG
            public final int LIZJ(String str) {
                switch (str.hashCode()) {
                    case -382454902:
                        str.equals("unfollow");
                        return 0;
                    case -262471713:
                        if (!str.equals("double_follow")) {
                            return 0;
                        }
                        return 2;
                    case 301801488:
                        if (!str.equals("followed")) {
                            return 0;
                        }
                        return 1;
                    case 693933934:
                        if (!str.equals("requested")) {
                            return 0;
                        }
                        return 4;
                    default:
                        return 0;
                }
            }

            public final void LIZLLL(InterfaceC1125180fHF interfaceC1125180fHF) {
                if (interfaceC1125180fHF != null) {
                    IUserService iUserService = C556160Lkp.LIZ;
                    String user_id = interfaceC1125180fHF.getUser_id();
                    String str = "";
                    if (user_id == null) {
                        user_id = "";
                    }
                    String follow_str = interfaceC1125180fHF.getFollow_str();
                    if (follow_str == null) {
                        follow_str = "";
                    }
                    iUserService.LJJII(new FollowStatus(user_id, LIZJ(follow_str)));
                    FollowStatus followStatus = new FollowStatus();
                    String follow_str2 = interfaceC1125180fHF.getFollow_str();
                    if (follow_str2 == null) {
                        follow_str2 = "";
                    }
                    followStatus.setFollowStatus(LIZJ(follow_str2));
                    String user_id2 = interfaceC1125180fHF.getUser_id();
                    if (user_id2 == null) {
                        user_id2 = "";
                    }
                    followStatus.setUserId(user_id2);
                    String sec_user_id = interfaceC1125180fHF.getSec_user_id();
                    if (sec_user_id != null) {
                        str = sec_user_id;
                    }
                    followStatus.setSecUserId(str);
                    EventBusWrapper.post(followStatus);
                }
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1125180fHF params = (InterfaceC1125180fHF) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    LIZLLL(params);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1125200fHH.class)), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xus", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XUserFollowStateChangeMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
