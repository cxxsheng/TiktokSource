package com.ss.android.ugc.aweme.openplatform.model;

import X.C0LHW;
import android.os.Bundle;

/* loaded from: classes5.dex */
public abstract class DYBaseResp extends C0LHW {
    public int errorCode;
    public String errorMsg;
    public Bundle extras;

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public boolean checkArgs() {
        return true;
    }

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public abstract int getType();

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public boolean isSuccess() {
        if (this.errorCode == 20000) {
            return true;
        }
        return false;
    }

    @Override // X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.errorCode = bundle.getInt("_aweme_open_sdk_params_error_code");
        this.errorMsg = bundle.getString("_aweme_open_sdk_params_error_msg");
        this.extras = bundle.getBundle("_bytedance_params_extra");
    }

    @Override // X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putInt("_aweme_open_sdk_params_error_code", this.errorCode);
        bundle.putString("_aweme_open_sdk_params_error_msg", this.errorMsg);
        bundle.putInt("_aweme_open_sdk_params_type", getType());
        bundle.putBundle("_bytedance_params_extra", this.extras);
    }
}
