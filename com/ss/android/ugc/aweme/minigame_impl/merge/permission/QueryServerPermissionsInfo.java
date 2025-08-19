package com.ss.android.ugc.aweme.minigame_impl.merge.permission;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class QueryServerPermissionsInfo {

    @SerializedName("auth_source")
    public final String authSource;

    @SerializedName(Constants.APP_ID)
    public final String mpId;

    @SerializedName("scope_abbreviations")
    public final Collection<String> scopes;

    public final QueryServerPermissionsInfo copy(String str, Collection<String> collection, String str2) {
        return new QueryServerPermissionsInfo(str, collection, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryServerPermissionsInfo)) {
            return false;
        }
        QueryServerPermissionsInfo queryServerPermissionsInfo = (QueryServerPermissionsInfo) obj;
        return Intrinsics.areEqual(this.mpId, queryServerPermissionsInfo.mpId) && Intrinsics.areEqual(this.scopes, queryServerPermissionsInfo.scopes) && Intrinsics.areEqual(this.authSource, queryServerPermissionsInfo.authSource);
    }

    public int hashCode() {
        String str = this.mpId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Collection<String> collection = this.scopes;
        int iHashCode2 = (iHashCode + (collection == null ? 0 : collection.hashCode())) * 31;
        String str2 = this.authSource;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryServerPermissionsInfo(mpId=");
        sb.append(this.mpId);
        sb.append(", scopes=");
        sb.append(this.scopes);
        sb.append(", authSource=");
        sb.append(this.authSource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthSource() {
        return this.authSource;
    }

    public final String getMpId() {
        return this.mpId;
    }

    public final Collection<String> getScopes() {
        return this.scopes;
    }

    public QueryServerPermissionsInfo(String str, Collection<String> collection, String str2) {
        this.mpId = str;
        this.scopes = collection;
        this.authSource = str2;
    }
}
