package com.bytedance.bdp.serviceapi.hostimpl.im;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PrivacyAgreementConfig {
    public final String privacyAgreementTitle;
    public final String privacyAgreementUrl;
    public final String privacyScopes;

    private Object[] getObjects() {
        return new Object[]{this.privacyAgreementTitle, this.privacyAgreementUrl, this.privacyScopes};
    }

    public final PrivacyAgreementConfig copy(String privacyAgreementTitle, String privacyAgreementUrl, String privacyScopes) {
        Intrinsics.checkNotNullParameter(privacyAgreementTitle, "privacyAgreementTitle");
        Intrinsics.checkNotNullParameter(privacyAgreementUrl, "privacyAgreementUrl");
        Intrinsics.checkNotNullParameter(privacyScopes, "privacyScopes");
        return new PrivacyAgreementConfig(privacyAgreementTitle, privacyAgreementUrl, privacyScopes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrivacyAgreementConfig) {
            return CheckNpe.checkEqual(((PrivacyAgreementConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrivacyAgreementConfig:%s,%s,%s", getObjects());
    }

    public final String getPrivacyAgreementTitle() {
        return this.privacyAgreementTitle;
    }

    public final String getPrivacyAgreementUrl() {
        return this.privacyAgreementUrl;
    }

    public final String getPrivacyScopes() {
        return this.privacyScopes;
    }

    public PrivacyAgreementConfig(String privacyAgreementTitle, String privacyAgreementUrl, String privacyScopes) {
        Intrinsics.checkNotNullParameter(privacyAgreementTitle, "privacyAgreementTitle");
        Intrinsics.checkNotNullParameter(privacyAgreementUrl, "privacyAgreementUrl");
        Intrinsics.checkNotNullParameter(privacyScopes, "privacyScopes");
        this.privacyAgreementTitle = privacyAgreementTitle;
        this.privacyAgreementUrl = privacyAgreementUrl;
        this.privacyScopes = privacyScopes;
    }
}
