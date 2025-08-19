package com.ss.android.ecom.pigeon.user.repo;

import X.C1099660ec5;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class STS2TokenResponse implements Serializable {
    public static final C1099660ec5 Companion = new Object() { // from class: X.0ec5
    };
    public String accessKeyID;
    public String secretAccessKey;
    public String serviceId;
    public String sessionToken;

    public final String getAccessKeyID() {
        return this.accessKeyID;
    }

    public final String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final void setAccessKeyID(String str) {
        this.accessKeyID = str;
    }

    public final void setSecretAccessKey(String str) {
        this.secretAccessKey = str;
    }

    public final void setServiceId(String str) {
        this.serviceId = str;
    }

    public final void setSessionToken(String str) {
        this.sessionToken = str;
    }
}
