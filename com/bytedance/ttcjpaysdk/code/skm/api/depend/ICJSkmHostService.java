package com.bytedance.ttcjpaysdk.code.skm.api.depend;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CodePayPushData;

/* loaded from: classes35.dex */
public interface ICJSkmHostService extends ICJService {

    public interface LoginInOrLoginOutListener {
        void onAccountSwitch();

        void onLoginOut();
    }

    /* loaded from: classes6.dex */
    public interface PushMsgListener {
        void handleMsg(CodePayPushData codePayPushData);
    }

    void registerLoginInOrLogOutListener(LoginInOrLoginOutListener loginInOrLoginOutListener);

    void registerPushMsgListener(String str, PushMsgListener pushMsgListener);

    void unRegisterPushMsgListener(String str);
}
