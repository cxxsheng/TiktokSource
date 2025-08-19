package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.UserInfoFlavor;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes44.dex */
public final class l implements AccountProxyService.OnLoginCallback {
    public final /* synthetic */ String a;
    public final /* synthetic */ BdpTransferActivity b;

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultOK() {
        Intent intent = new Intent();
        intent.putExtra("data", UserInfoFlavor.toBundle(((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(this.a)));
        this.b.setResult(0, intent);
        this.b.finish();
    }

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultCancelled(Bundle bundle) {
        this.b.setResult(1);
        this.b.finish();
    }

    public l(BdpTransferActivity bdpTransferActivity, String str) {
        this.b = bdpTransferActivity;
        this.a = str;
    }
}
