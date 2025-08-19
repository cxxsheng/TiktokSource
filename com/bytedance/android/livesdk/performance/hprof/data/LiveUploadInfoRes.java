package com.bytedance.android.livesdk.performance.hprof.data;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveUploadInfoRes {

    @SerializedName("AccessKeyId")
    public final String accessKey;

    @SerializedName("DomainName")
    public final String domain;

    @SerializedName("SecretAccessKey")
    public final String secretKey;

    @SerializedName("SessionToken")
    public final String session;

    @SerializedName("SpaceName")
    public final String spaceName;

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

    public LiveUploadInfoRes() {
        this("", "", "", "", "");
    }

    public LiveUploadInfoRes(String domain, String accessKey, String secretKey, String spaceName, String session) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(session, "session");
        this.domain = domain;
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.spaceName = spaceName;
        this.session = session;
    }
}
