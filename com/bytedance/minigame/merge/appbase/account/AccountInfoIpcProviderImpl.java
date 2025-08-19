package com.bytedance.minigame.merge.appbase.account;

import android.os.Bundle;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;

/* loaded from: classes4.dex */
public class AccountInfoIpcProviderImpl implements AccountInfoIpcProvider {
    @Override // com.bytedance.minigame.merge.appbase.account.AccountInfoIpcProvider
    public Bundle getUserInfo(String str) {
        return UserInfoFlavor.toBundle(((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getUserInfo(str));
    }
}
