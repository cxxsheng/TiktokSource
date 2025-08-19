package com.ss.android.ugc.aweme.sdk;

import android.content.Context;

/* loaded from: classes35.dex */
public class DefaultWalletMainProxy implements IWalletMainProxy {
    public boolean enableShoppingTotal() {
        return false;
    }

    public int getDiamondType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    public String getHost() {
        return "aweme.snssdk.com";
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
