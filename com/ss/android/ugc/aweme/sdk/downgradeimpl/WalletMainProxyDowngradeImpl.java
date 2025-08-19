package com.ss.android.ugc.aweme.sdk.downgradeimpl;

import android.content.Context;
import com.ss.android.ugc.aweme.sdk.IWalletMainProxy;

/* loaded from: classes43.dex */
public class WalletMainProxyDowngradeImpl implements IWalletMainProxy {
    public boolean enableShoppingTotal() {
        return false;
    }

    public int getDiamondType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    public String getHost() {
        return "";
    }

    public String getIapKey() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    public String getSchema(String str) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    public void openSchema(Context context, String str) {
    }
}
