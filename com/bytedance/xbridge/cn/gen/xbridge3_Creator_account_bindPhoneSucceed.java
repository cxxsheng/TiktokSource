package com.bytedance.xbridge.cn.gen;

import X.AbstractC805180VbV;
import X.InterfaceC805200VbX;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_bindPhoneSucceed {
    public static IDLXBridgeMethod create() {
        return new AbstractC805180VbV() { // from class: X.0VbU
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: com.ss.android.ugc.aweme.account.web.bridge.AccountBindPhoneSucceedMethod$handle$handler$1
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void LJI(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (msg.what == 0) {
                            Object obj = msg.obj;
                            if (obj instanceof User) {
                                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                                Object obj2 = msg.obj;
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                                iAccountUserServiceUserService.updateCurUser((User) obj2, "bind_phone_succeed_js_method");
                            } else if (obj instanceof UserResponse) {
                                IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                                Object obj3 = msg.obj;
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.presenter.UserResponse");
                                iAccountUserServiceUserService2.updateCurUser(((UserResponse) obj3).getUser(), "bind_phone_succeed_js_method");
                            }
                            AccountProxyService.userService().refreshPassportUser(new ALambdaS903S0100000_19(callback, (CompletionBlock<InterfaceC805200VbX>) 401));
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "queryProfileResponseWithDoubleId fail", null, 4, null);
                    }
                };
                QmiHandler.setName2(transmitHandler, "AccountBindPhoneSucceedMethod_handle_handler");
                C19512111Fk.LIZIZ.queryProfileResponseWithDoubleId(transmitHandler, AccountProxyService.userService().getCurUserId(), AccountProxyService.userService().getCurSecUserId(), null, 0, -1);
            }
        };
    }
}
