package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LiveReserveResult extends BaseResponse {

    @SerializedName("data")
    public LiveMessage data;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker
    public final <T> T checkValid() {
        checkStatusCode();
        super.checkValid();
        return this;
    }

    public final void checkStatusCode() {
        if (this.status_code == 0) {
            return;
        }
        ApiServerException apiServerException = new ApiServerException(this.status_code);
        LiveMessage liveMessage = this.data;
        Intrinsics.checkNotNull(liveMessage);
        apiServerException.setErrorMsg(liveMessage.LIZ());
        LiveMessage liveMessage2 = this.data;
        Intrinsics.checkNotNull(liveMessage2);
        apiServerException.setPrompt(liveMessage2.LIZIZ());
        apiServerException.setResponse(this);
        throw apiServerException;
    }
}
