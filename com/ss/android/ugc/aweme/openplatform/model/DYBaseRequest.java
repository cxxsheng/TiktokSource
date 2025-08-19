package com.ss.android.ugc.aweme.openplatform.model;

import X.C0LHV;
import android.os.Bundle;

/* loaded from: classes5.dex */
public abstract class DYBaseRequest extends C0LHV {
    public Bundle extras;
    public String mCallerPackage;
    public String mCallerSDKVersion;
    public String mClientKey;
    public String mState;

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public abstract int getType();

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public String getCallerLocalEntry() {
        return this.callerLocalEntry;
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public String getCallerPackage() {
        return this.mCallerPackage;
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public String getCallerVersion() {
        return this.mCallerSDKVersion;
    }

    @Override // X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.mCallerPackage = bundle.getString("_aweme_open_sdk_params_caller_package");
        this.mCallerSDKVersion = bundle.getString("_aweme_open_sdk_params_caller_sdk_version");
        this.extras = bundle.getBundle("_bytedance_params_extra");
        this.callerLocalEntry = bundle.getString("_aweme_open_sdk_params_caller_local_entry");
        this.mState = bundle.getString("_aweme_open_sdk_params_state");
        this.mClientKey = bundle.getString("_aweme_open_sdk_params_client_key");
    }

    @Override // X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putInt("_aweme_open_sdk_params_type", getType());
        bundle.putBundle("_bytedance_params_extra", this.extras);
        bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.callerLocalEntry);
        bundle.putString("_aweme_open_sdk_params_client_key", this.mClientKey);
        bundle.putString("_aweme_open_sdk_params_caller_sdk_version", this.mCallerSDKVersion);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.mCallerPackage);
        bundle.putString("_aweme_open_sdk_params_state", this.mState);
    }
}
