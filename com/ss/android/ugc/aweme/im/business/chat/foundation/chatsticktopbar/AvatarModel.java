package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AvatarModel {
    public final String avatar_url;
    public final String sec_uid;
    public final String uid;

    public final AvatarModel copy(String str, String str2, String str3) {
        return new AvatarModel(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvatarModel)) {
            return false;
        }
        AvatarModel avatarModel = (AvatarModel) obj;
        return Intrinsics.areEqual(this.uid, avatarModel.uid) && Intrinsics.areEqual(this.sec_uid, avatarModel.sec_uid) && Intrinsics.areEqual(this.avatar_url, avatarModel.avatar_url);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sec_uid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.avatar_url;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarModel(uid=");
        sb.append(this.uid);
        sb.append(", sec_uid=");
        sb.append(this.sec_uid);
        sb.append(", avatar_url=");
        sb.append(this.avatar_url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatar_url() {
        return this.avatar_url;
    }

    public final String getSec_uid() {
        return this.sec_uid;
    }

    public final String getUid() {
        return this.uid;
    }

    public AvatarModel() {
        this(null, null, null);
    }

    public AvatarModel(String str, String str2, String str3) {
        this.uid = str;
        this.sec_uid = str2;
        this.avatar_url = str3;
    }
}
