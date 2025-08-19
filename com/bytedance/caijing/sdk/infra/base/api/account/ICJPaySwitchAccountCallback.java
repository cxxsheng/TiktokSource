package com.bytedance.caijing.sdk.infra.base.api.account;

/* loaded from: classes13.dex */
public interface ICJPaySwitchAccountCallback {

    public static final class DefaultImpls {
    }

    void onSwitchAccountFail(String str, String str2);

    void onSwitchAccountResult();
}
