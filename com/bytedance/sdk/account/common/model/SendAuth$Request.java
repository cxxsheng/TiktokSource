package com.bytedance.sdk.account.common.model;

import android.os.Bundle;

/* loaded from: classes13.dex */
public class SendAuth$Request extends BaseReq {
    public String clientKey;
    public String optionalScope0;
    public String optionalScope1;
    public String redirectUri;
    public String scope;
    public String state;
    public String authFrom = "opensdk";
    public int wapRequestedOrientation = -1;

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public int getType() {
        return 1;
    }

    public String getClientKey() {
        return this.clientKey;
    }

    public SendAuth$Request() {
    }

    public SendAuth$Request(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putString("_bytedance_params_state", this.state);
        bundle.putString("_bytedance_params_client_key", this.clientKey);
        bundle.putString("_bytedance_params_redirect_uri", this.redirectUri);
        bundle.putString("_bytedance_params_scope", this.scope);
        bundle.putString("_bytedance_params_optional_scope0", this.optionalScope0);
        bundle.putString("_bytedance_params_optional_scope1", this.optionalScope1);
        bundle.putInt("wap_requested_orientation", this.wapRequestedOrientation);
        bundle.putString("wap_to_native_from_tag", this.authFrom);
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.state = bundle.getString("_bytedance_params_state");
        this.clientKey = bundle.getString("_bytedance_params_client_key");
        this.redirectUri = bundle.getString("_bytedance_params_redirect_uri");
        this.scope = bundle.getString("_bytedance_params_scope");
        this.optionalScope0 = bundle.getString("_bytedance_params_optional_scope0");
        this.optionalScope1 = bundle.getString("_bytedance_params_optional_scope1");
        this.wapRequestedOrientation = bundle.getInt("wap_requested_orientation", -1);
        this.authFrom = bundle.getString("wap_to_native_from_tag", "opensdk");
    }
}
