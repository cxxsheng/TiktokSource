package com.huawei.hms.push.plugin.notification;

import android.app.Activity;
import android.content.IntentSender;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.api.client.Result;

/* loaded from: classes3.dex */
public class NotificationStatus extends Result {

    @Packed
    public int a = -1;

    public int getRetCode() {
        return this.a;
    }

    public boolean hasResolution() {
        if (getStatus() != null && getStatus().hasResolution()) {
            return true;
        }
        return false;
    }

    public void setRetCode(int i) {
        this.a = i;
    }

    public void startResolutionForResult(Activity activity, int i) throws IntentSender.SendIntentException {
        if (getStatus() != null && getStatus().hasResolution() && activity != null) {
            getStatus().startResolutionForResult(activity, i);
        }
    }
}
