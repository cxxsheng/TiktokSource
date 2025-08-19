package com.ss.android.ugc.aweme.cjpay.hostimpl;

import X.InterfaceC547490LSm;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CodePayPushData;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.awemepushapi.IPushApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CJSkmHostServiceImpl implements ICJSkmHostService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(385));

    @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService
    public final void registerLoginInOrLogOutListener(final ICJSkmHostService.LoginInOrLoginOutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.12Ih
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "CJSkmHostServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2) {
                    if (i == 3) {
                        listener.onLoginOut();
                        return;
                    }
                    return;
                }
                listener.onAccountSwitch();
            }
        });
    }

    @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService
    public final void unRegisterPushMsgListener(String msgType) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IPushApi) value).unRegisterPushCustomActionListener(msgType);
    }

    @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService
    public final void registerPushMsgListener(String msgType, final ICJSkmHostService.PushMsgListener listener) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IPushApi) value).registerPushCustomActionListener(msgType, new InterfaceC547490LSm() { // from class: X.0LSl
            @Override // X.InterfaceC547490LSm
            public final void LIZ(JSONObject msgData) {
                Intrinsics.checkNotNullParameter(msgData, "msgData");
                listener.handleMsg(new CodePayPushData(msgData));
            }
        });
    }
}
