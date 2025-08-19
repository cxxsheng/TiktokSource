package com.oplus.ocs.base.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.oplus.ocs.base.common.constant.CommonStatusCodes;
import com.oplus.ocs.base.utils.e;

/* loaded from: classes43.dex */
public class ConnectionResult {
    public int mErrorCode;
    public PendingIntent mPendingIntent;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public PendingIntent getResolution() {
        return this.mPendingIntent;
    }

    public String getErrorMessage() {
        return CommonStatusCodes.getStatusCodeString(this.mErrorCode);
    }

    public boolean hasResolution() {
        if (this.mErrorCode != 0 && this.mPendingIntent != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        e.a aVarA = e.a(this);
        aVarA.a("statusCode", CommonStatusCodes.getStatusCodeString(this.mErrorCode));
        return aVarA.toString();
    }

    public ConnectionResult(int i) {
        this(i, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent) {
        this.mErrorCode = i;
        this.mPendingIntent = pendingIntent;
    }

    public void startResolutionForResult(Activity activity, int i) throws IntentSender.SendIntentException {
        if (hasResolution()) {
            activity.startIntentSenderForResult(this.mPendingIntent.getIntentSender(), i, null, 0, 0, 0);
        }
    }
}
