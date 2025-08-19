package com.huawei.hms.common.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class AvailabilityException extends Exception {
    public String TAG = "AvailabilityException";
    public String message = null;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    private ConnectionResult generateConnectionResult(int i) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The availability check result is: ");
        sb.append(i);
        HMSLog.i(str, StringBuilderCache.release(sb));
        setMessage(i);
        return new ConnectionResult(i);
    }

    private void setMessage(int i) {
        if (i != 21) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            this.message = "INTERNAL_ERROR";
                            return;
                        } else {
                            this.message = "SERVICE_DISABLED";
                            return;
                        }
                    }
                    this.message = "SERVICE_VERSION_UPDATE_REQUIRED";
                    return;
                }
                this.message = "SERVICE_MISSING";
                return;
            }
            this.message = "success";
            return;
        }
        this.message = "ANDROID_VERSION_UNSUPPORT";
    }

    public ConnectionResult getConnectionResult(HuaweiApiCallable huaweiApiCallable) {
        if (huaweiApiCallable != null && huaweiApiCallable.getHuaweiApi() != null) {
            return generateConnectionResult(HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(huaweiApiCallable.getHuaweiApi().getContext(), 30000000));
        }
        HMSLog.e(this.TAG, "The huaweiApi is null.");
        return generateConnectionResult(8);
    }

    public ConnectionResult getConnectionResult(HuaweiApi<? extends Api.ApiOptions> huaweiApi) {
        if (huaweiApi == null) {
            HMSLog.e(this.TAG, "The huaweiApi is null.");
            return generateConnectionResult(8);
        }
        return generateConnectionResult(HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(huaweiApi.getContext(), 30000000));
    }
}
