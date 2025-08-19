package com.bytedance.bdp.serviceapi.hostimpl.account.listener;

import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;

/* loaded from: classes48.dex */
public interface BdpLoginCallback {
    void onCancel(String str, String str2);

    void onFail(String str, String str2);

    void onSuccess(BdpUserInfo bdpUserInfo);
}
