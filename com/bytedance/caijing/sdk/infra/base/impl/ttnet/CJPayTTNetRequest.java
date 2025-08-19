package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.bytedance.retrofit2.Call;

/* loaded from: classes35.dex */
public class CJPayTTNetRequest implements ICJPayRequest {
    public final Call LIZ;

    @Override // com.android.ttcjpaysdk.base.network.CancelAble
    public final void cancel() {
        Call call = this.LIZ;
        if (call != null && !call.isCanceled() && !this.LIZ.isExecuted()) {
            this.LIZ.cancel();
        }
    }

    public CJPayTTNetRequest(Call call) {
        this.LIZ = call;
    }
}
