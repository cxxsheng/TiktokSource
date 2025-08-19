package com.huawei.hms.api;

import android.content.Intent;

/* loaded from: classes43.dex */
public class UserRecoverableException extends Exception {
    public final Intent a;

    public Intent getIntent() {
        return new Intent(this.a);
    }

    public UserRecoverableException(String str, Intent intent) {
        super(str);
        this.a = intent;
    }
}
