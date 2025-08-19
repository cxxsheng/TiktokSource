package com.ss.android.ugc.aweme.memories.cloudalbum.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CloudAlbumAgreementConfig {

    @SerializedName("must_display_content")
    public final String mustDisplayContent;

    @SerializedName("omitted_content")
    public final String omittedContent;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("upload_url")
    public final String uploadUrl;

    private Object[] getObjects() {
        return new Object[]{this.mustDisplayContent, this.omittedContent, this.openUrl, this.uploadUrl};
    }

    public final CloudAlbumAgreementConfig copy(String mustDisplayContent, String omittedContent, String openUrl, String uploadUrl) {
        Intrinsics.checkNotNullParameter(mustDisplayContent, "mustDisplayContent");
        Intrinsics.checkNotNullParameter(omittedContent, "omittedContent");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        return new CloudAlbumAgreementConfig(mustDisplayContent, omittedContent, openUrl, uploadUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudAlbumAgreementConfig) {
            return CheckNpe.checkEqual(((CloudAlbumAgreementConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloudAlbumAgreementConfig:%s,%s,%s,%s", getObjects());
    }

    public final String getMustDisplayContent() {
        return this.mustDisplayContent;
    }

    public final String getOmittedContent() {
        return this.omittedContent;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public CloudAlbumAgreementConfig() {
        this("", "", "", "");
    }

    public CloudAlbumAgreementConfig(String mustDisplayContent, String omittedContent, String openUrl, String uploadUrl) {
        Intrinsics.checkNotNullParameter(mustDisplayContent, "mustDisplayContent");
        Intrinsics.checkNotNullParameter(omittedContent, "omittedContent");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        this.mustDisplayContent = mustDisplayContent;
        this.omittedContent = omittedContent;
        this.openUrl = openUrl;
        this.uploadUrl = uploadUrl;
    }
}
