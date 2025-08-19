package com.ss.android.ugc.aweme.legoImp.task;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveUploadInfoRes {

    @SerializedName("DomainName")
    public String domain = "";

    @SerializedName("AccessKeyId")
    public String accessKey = "";

    @SerializedName("SecretAccessKey")
    public String secretKey = "";

    @SerializedName("SpaceName")
    public String spaceName = "";

    @SerializedName("SessionToken")
    public String session = "";

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getSession() {
        return this.session;
    }

    public final String getSpaceName() {
        return this.spaceName;
    }

    public final void setAccessKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessKey = str;
    }

    public final void setDomain(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domain = str;
    }

    public final void setSecretKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secretKey = str;
    }

    public final void setSession(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.session = str;
    }

    public final void setSpaceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.spaceName = str;
    }
}
