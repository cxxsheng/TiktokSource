package com.bytedance.ies.logic.model.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviUserConfigureModel implements Serializable {

    @SerializedName("avatar_id")
    public String avatarId;

    @SerializedName("avatar_data")
    public String config;

    @SerializedName("emotion_data")
    public String emotionData;

    @SerializedName("uid")
    public Long uid;

    public final ProfileNaviUserConfigureModel copy(Long l, String str, String str2, String str3) {
        return new ProfileNaviUserConfigureModel(l, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviUserConfigureModel)) {
            return false;
        }
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) obj;
        return Intrinsics.areEqual(this.uid, profileNaviUserConfigureModel.uid) && Intrinsics.areEqual(this.avatarId, profileNaviUserConfigureModel.avatarId) && Intrinsics.areEqual(this.config, profileNaviUserConfigureModel.config) && Intrinsics.areEqual(this.emotionData, profileNaviUserConfigureModel.emotionData);
    }

    public int hashCode() {
        Long l = this.uid;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.avatarId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.config;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.emotionData;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviUserConfigureModel(uid=");
        sb.append(this.uid);
        sb.append(", avatarId=");
        sb.append(this.avatarId);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(", emotionData=");
        sb.append(this.emotionData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarId() {
        return this.avatarId;
    }

    public final String getConfig() {
        return this.config;
    }

    public final String getEmotionData() {
        return this.emotionData;
    }

    public final Long getUid() {
        return this.uid;
    }

    public ProfileNaviUserConfigureModel() {
        this(null, null, null, null);
    }

    public final void setAvatarId(String str) {
        this.avatarId = str;
    }

    public final void setConfig(String str) {
        this.config = str;
    }

    public final void setEmotionData(String str) {
        this.emotionData = str;
    }

    public final void setUid(Long l) {
        this.uid = l;
    }

    public ProfileNaviUserConfigureModel(Long l, String str, String str2, String str3) {
        this.uid = l;
        this.avatarId = str;
        this.config = str2;
        this.emotionData = str3;
    }
}
