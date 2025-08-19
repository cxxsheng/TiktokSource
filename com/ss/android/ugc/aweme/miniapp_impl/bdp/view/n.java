package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import android.content.Intent;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;

/* loaded from: classes35.dex */
public final class n implements IH5PayCallback {
    public final /* synthetic */ BdpTransferActivity LIZ;

    public n(BdpTransferActivity bdpTransferActivity) {
        this.LIZ = bdpTransferActivity;
    }

    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
    public final void onResult(int i, String str) {
        Intent intent = new Intent();
        intent.putExtra("code", i);
        intent.putExtra("msg", str);
        this.LIZ.setResult(0, intent);
        TTCJPayUtils.getInstance().closeSDK();
        this.LIZ.finish();
    }
}
