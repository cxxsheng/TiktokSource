package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import com.ss.android.ugc.aweme.account.service.IAccountService;

/* loaded from: classes44.dex */
public final class j implements IAccountService.OnLoginAndLogoutResult {
    public final /* synthetic */ BdpTransferActivity a;

    public j(BdpTransferActivity bdpTransferActivity) {
        this.a = bdpTransferActivity;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
    public final void onResult(int i, int i2, Object obj) {
        if (i == 7) {
            if (i2 == 1) {
                this.a.setResult(0);
            } else {
                this.a.setResult(2);
            }
        }
        this.a.finish();
    }
}
