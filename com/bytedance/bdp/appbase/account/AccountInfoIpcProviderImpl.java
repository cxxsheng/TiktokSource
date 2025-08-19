package com.bytedance.bdp.appbase.account;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.UserInfoFlavor;

/* loaded from: classes4.dex */
public class AccountInfoIpcProviderImpl implements AccountInfoIpcProvider {
    @Override // com.bytedance.bdp.appbase.account.AccountInfoIpcProvider
    public Bundle getUserInfo(String str) {
        return UserInfoFlavor.toBundle(((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str));
    }

    @Override // com.bytedance.bdp.appbase.account.AccountInfoIpcProvider
    public String getUserUniqueId(String str) {
        return ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserUniqueId(str);
    }
}
