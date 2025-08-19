package com.bytedance.bdp.serviceapi.hostimpl.im;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BdpDouYinOpenAuthRequest {
    public final String clientKey;
    public final String commentId;
    public final boolean notSkipConfirm;
    public final String optionalScope0;
    public final String optionalScope1;
    public final PrivacyAgreementConfig privacyAgreementConfig;
    public final String scope;
    public final String state;
    public final String verifyScope;

    public final BdpDouYinOpenAuthRequest copy(String clientKey, String str, String scope, String str2, String str3, String str4, String str5, boolean z, PrivacyAgreementConfig privacyAgreementConfig) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new BdpDouYinOpenAuthRequest(clientKey, str, scope, str2, str3, str4, str5, z, privacyAgreementConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpDouYinOpenAuthRequest)) {
            return false;
        }
        BdpDouYinOpenAuthRequest bdpDouYinOpenAuthRequest = (BdpDouYinOpenAuthRequest) obj;
        return Intrinsics.areEqual(this.clientKey, bdpDouYinOpenAuthRequest.clientKey) && Intrinsics.areEqual(this.state, bdpDouYinOpenAuthRequest.state) && Intrinsics.areEqual(this.scope, bdpDouYinOpenAuthRequest.scope) && Intrinsics.areEqual(this.optionalScope0, bdpDouYinOpenAuthRequest.optionalScope0) && Intrinsics.areEqual(this.optionalScope1, bdpDouYinOpenAuthRequest.optionalScope1) && Intrinsics.areEqual(this.verifyScope, bdpDouYinOpenAuthRequest.verifyScope) && Intrinsics.areEqual(this.commentId, bdpDouYinOpenAuthRequest.commentId) && this.notSkipConfirm == bdpDouYinOpenAuthRequest.notSkipConfirm && Intrinsics.areEqual(this.privacyAgreementConfig, bdpDouYinOpenAuthRequest.privacyAgreementConfig);
    }

    public int hashCode() {
        int iHashCode = this.clientKey.hashCode() * 31;
        String str = this.state;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.scope.hashCode()) * 31;
        String str2 = this.optionalScope0;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.optionalScope1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verifyScope;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.commentId;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.notSkipConfirm ? 1231 : 1237)) * 31;
        PrivacyAgreementConfig privacyAgreementConfig = this.privacyAgreementConfig;
        return iHashCode6 + (privacyAgreementConfig != null ? privacyAgreementConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpDouYinOpenAuthRequest(clientKey=");
        sb.append(this.clientKey);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", scope=");
        sb.append(this.scope);
        sb.append(", optionalScope0=");
        sb.append(this.optionalScope0);
        sb.append(", optionalScope1=");
        sb.append(this.optionalScope1);
        sb.append(", verifyScope=");
        sb.append(this.verifyScope);
        sb.append(", commentId=");
        sb.append(this.commentId);
        sb.append(", notSkipConfirm=");
        sb.append(this.notSkipConfirm);
        sb.append(", privacyAgreementConfig=");
        sb.append(this.privacyAgreementConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final boolean getNotSkipConfirm() {
        return this.notSkipConfirm;
    }

    public final String getOptionalScope0() {
        return this.optionalScope0;
    }

    public final String getOptionalScope1() {
        return this.optionalScope1;
    }

    public final PrivacyAgreementConfig getPrivacyAgreementConfig() {
        return this.privacyAgreementConfig;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getState() {
        return this.state;
    }

    public final String getVerifyScope() {
        return this.verifyScope;
    }

    public BdpDouYinOpenAuthRequest(String clientKey, String str, String scope, String str2, String str3, String str4, String str5, boolean z, PrivacyAgreementConfig privacyAgreementConfig) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.clientKey = clientKey;
        this.state = str;
        this.scope = scope;
        this.optionalScope0 = str2;
        this.optionalScope1 = str3;
        this.verifyScope = str4;
        this.commentId = str5;
        this.notSkipConfirm = z;
        this.privacyAgreementConfig = privacyAgreementConfig;
    }
}
