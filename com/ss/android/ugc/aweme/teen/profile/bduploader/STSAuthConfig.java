package com.ss.android.ugc.aweme.teen.profile.bduploader;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class STSAuthConfig extends ModelChecker implements Serializable {

    @SerializedName("access_key_id")
    @Required
    public String accessKeyId;

    @SerializedName("secret_access_key")
    @Required
    public String secretAccessKey;

    @SerializedName("session_token")
    @Required
    public String sessionToken;

    @SerializedName("space_name")
    @Required
    public String spaceName;

    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    public final String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final String getSpaceName() {
        return this.spaceName;
    }

    public final void setAccessKeyId(String str) {
        this.accessKeyId = str;
    }

    public final void setSecretAccessKey(String str) {
        this.secretAccessKey = str;
    }

    public final void setSessionToken(String str) {
        this.sessionToken = str;
    }

    public final void setSpaceName(String str) {
        this.spaceName = str;
    }
}
