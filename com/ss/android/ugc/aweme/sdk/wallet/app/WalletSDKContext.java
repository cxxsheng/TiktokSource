package com.ss.android.ugc.aweme.sdk.wallet.app;

import android.content.Context;
import com.bytedance.common.utility.StringUtils;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/* loaded from: classes35.dex */
public class WalletSDKContext {
    public static WalletSDKContext sInstance = new WalletSDKContext();
    public String currentOrderId;
    public String mWxAppId = "wx76fdd06dde311af3";

    public static WalletSDKContext getInstance() {
        return sInstance;
    }

    public String getCurrentOrderId() {
        return this.currentOrderId;
    }

    public void setCurrentOrderId(String str) {
        this.currentOrderId = str;
    }

    public IWXAPI createWXAPI(Context context) {
        if (!StringUtils.isEmpty(this.mWxAppId)) {
            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, this.mWxAppId, true);
            iwxapiCreateWXAPI.registerApp(this.mWxAppId);
            return iwxapiCreateWXAPI;
        }
        return null;
    }
}
