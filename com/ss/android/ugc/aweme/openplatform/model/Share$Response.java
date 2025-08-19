package com.ss.android.ugc.aweme.openplatform.model;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes5.dex */
public class Share$Response extends DYBaseResp {
    public int responseType = 4;
    public String state;
    public int subErrorCode;

    @Override // com.ss.android.ugc.aweme.openplatform.model.DYBaseResp, com.bytedance.sdk.account.common.model.BaseResp
    public int getType() {
        return this.responseType;
    }

    public Share$Response() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{state='");
        sb.append(this.state);
        sb.append('\'');
        sb.append(", subErrorCode=");
        sb.append(this.subErrorCode);
        sb.append(", responseType=");
        sb.append(this.responseType);
        sb.append(", errorCode=");
        sb.append(((DYBaseResp) this).errorCode);
        sb.append(", errorMsg='");
        sb.append(((DYBaseResp) this).errorMsg);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Share$Response(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.model.DYBaseResp, X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.state = bundle.getString("_aweme_open_sdk_params_state");
        this.subErrorCode = bundle.getInt("_aweme_open_sdk_params_sub_error_code");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.model.DYBaseResp, X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putString("_aweme_open_sdk_params_state", this.state);
        bundle.putInt("_aweme_open_sdk_params_sub_error_code", this.subErrorCode);
    }
}
