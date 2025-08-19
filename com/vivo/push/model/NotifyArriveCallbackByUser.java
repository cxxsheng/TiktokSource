package com.vivo.push.model;

import android.content.Intent;

/* loaded from: classes43.dex */
public class NotifyArriveCallbackByUser {
    public Intent mIntent;
    public boolean mIsIntercept;

    public Intent getIntent() {
        return this.mIntent;
    }

    public boolean isIntercept() {
        return this.mIsIntercept;
    }

    public NotifyArriveCallbackByUser(Intent intent, boolean z) {
        this.mIntent = intent;
        this.mIsIntercept = z;
    }
}
