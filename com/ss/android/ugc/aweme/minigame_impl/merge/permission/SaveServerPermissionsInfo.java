package com.ss.android.ugc.aweme.minigame_impl.merge.permission;

import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SaveServerPermissionsInfo {

    @SerializedName("auth_entity")
    public final String authEntity;

    @SerializedName("auth_records")
    public final Collection<MglServerPermissionAuthModel> authScopes;

    @SerializedName("auth_source")
    public final String authSource;

    @SerializedName(Constants.APP_ID)
    public final String mpId;

    public final SaveServerPermissionsInfo copy(String str, Collection<MglServerPermissionAuthModel> authScopes, String str2, String str3) {
        Intrinsics.checkNotNullParameter(authScopes, "authScopes");
        return new SaveServerPermissionsInfo(str, authScopes, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaveServerPermissionsInfo)) {
            return false;
        }
        SaveServerPermissionsInfo saveServerPermissionsInfo = (SaveServerPermissionsInfo) obj;
        return Intrinsics.areEqual(this.mpId, saveServerPermissionsInfo.mpId) && Intrinsics.areEqual(this.authScopes, saveServerPermissionsInfo.authScopes) && Intrinsics.areEqual(this.authSource, saveServerPermissionsInfo.authSource) && Intrinsics.areEqual(this.authEntity, saveServerPermissionsInfo.authEntity);
    }

    public int hashCode() {
        String str = this.mpId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.authScopes.hashCode()) * 31;
        String str2 = this.authSource;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authEntity;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveServerPermissionsInfo(mpId=");
        sb.append(this.mpId);
        sb.append(", authScopes=");
        sb.append(this.authScopes);
        sb.append(", authSource=");
        sb.append(this.authSource);
        sb.append(", authEntity=");
        sb.append(this.authEntity);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthEntity() {
        return this.authEntity;
    }

    public final Collection<MglServerPermissionAuthModel> getAuthScopes() {
        return this.authScopes;
    }

    public final String getAuthSource() {
        return this.authSource;
    }

    public final String getMpId() {
        return this.mpId;
    }

    public SaveServerPermissionsInfo(String str, Collection<MglServerPermissionAuthModel> authScopes, String str2, String str3) {
        Intrinsics.checkNotNullParameter(authScopes, "authScopes");
        this.mpId = str;
        this.authScopes = authScopes;
        this.authSource = str2;
        this.authEntity = str3;
    }
}
