package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;
import java.io.Serializable;

/* loaded from: classes5.dex */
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

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("STSAuthConfig{accessKeyId='");
        sb.append(this.accessKeyId);
        sb.append("', secretAccessKey='");
        sb.append(this.secretAccessKey);
        sb.append("', sessionToken='");
        sb.append(this.sessionToken);
        sb.append("', spaceName='");
        sb.append(this.spaceName);
        sb.append("'}");
        return StringBuilderCache.release(sb);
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
