package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TokenCmdDetail implements Serializable {

    @SerializedName("token")
    public final String token;

    @SerializedName("token_command_template")
    public final String tokenCommandTemplate;

    public final TokenCmdDetail copy(String str, String str2) {
        return new TokenCmdDetail(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenCmdDetail)) {
            return false;
        }
        TokenCmdDetail tokenCmdDetail = (TokenCmdDetail) obj;
        return Intrinsics.areEqual(this.token, tokenCmdDetail.token) && Intrinsics.areEqual(this.tokenCommandTemplate, tokenCmdDetail.tokenCommandTemplate);
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tokenCommandTemplate;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenCmdDetail(token=");
        sb.append(this.token);
        sb.append(", tokenCommandTemplate=");
        sb.append(this.tokenCommandTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenCommandTemplate() {
        return this.tokenCommandTemplate;
    }

    public TokenCmdDetail() {
        this(null, null);
    }

    public TokenCmdDetail(String str, String str2) {
        this.token = str;
        this.tokenCommandTemplate = str2;
    }
}
