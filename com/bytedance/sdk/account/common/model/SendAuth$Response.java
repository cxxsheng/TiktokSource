package com.bytedance.sdk.account.common.model;

import android.os.Bundle;

/* loaded from: classes5.dex */
public class SendAuth$Response extends BaseResp {
    public String LIZ;
    public String authCode;
    public String grantedPermissions;

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public final int getType() {
        return 2;
    }

    public SendAuth$Response() {
    }

    public SendAuth$Response(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.authCode = bundle.getString("_bytedance_params_authcode");
        this.LIZ = bundle.getString("_bytedance_params_state");
        this.grantedPermissions = bundle.getString("_bytedance_params_granted_permission");
    }

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putString("_bytedance_params_authcode", this.authCode);
        bundle.putString("_bytedance_params_state", this.LIZ);
        bundle.putString("_bytedance_params_granted_permission", this.grantedPermissions);
    }
}
