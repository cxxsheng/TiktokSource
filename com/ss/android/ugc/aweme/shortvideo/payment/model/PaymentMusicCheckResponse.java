package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class PaymentMusicCheckResponse extends BaseResponse implements Serializable, QModel {

    @SerializedName("check_result")
    public final String checkResult;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public final String getCheckResult() {
        return this.checkResult;
    }
}
