package com.ss.android.ugc.aweme.sdk.wallet.module.withdraw;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* loaded from: classes26.dex */
public class AliPayApiImpl {
    public static AliPayApi aliPayApi;

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        if (iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin != null) {
            aliPayApi = (AliPayApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit("https://aweme.snssdk.com/aweme/v1/").create(AliPayApi.class);
        }
    }

    public static BaseResponse checkBindResult(int i, int i2, String str) {
        return aliPayApi.checkBindResult(i, i2, str).get();
    }
}
