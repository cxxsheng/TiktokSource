package com.sina.weibo.sdk.network.base;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes3.dex */
public class WbResponse {
    public WbResponseBody responseBody;
    public int resultCode;

    public WbResponseBody body() {
        return this.responseBody;
    }

    public boolean isSuccessful() {
        if (this.resultCode == 200) {
            return true;
        }
        return false;
    }

    public WbResponse(WbResponseBody wbResponseBody) {
        this.resultCode = CameraPositionSearchWaitTime.DEFAULT;
        this.responseBody = wbResponseBody;
    }

    public WbResponse(WbResponseBody wbResponseBody, int i) {
        this.responseBody = wbResponseBody;
        this.resultCode = i;
    }
}
