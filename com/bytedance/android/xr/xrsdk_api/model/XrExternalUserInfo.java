package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrExternalUserInfo {
    public String avatar;
    public String nickName;

    public final XrExternalUserInfo copy(String str, String str2) {
        return new XrExternalUserInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrExternalUserInfo)) {
            return false;
        }
        XrExternalUserInfo xrExternalUserInfo = (XrExternalUserInfo) obj;
        return Intrinsics.areEqual(this.nickName, xrExternalUserInfo.nickName) && Intrinsics.areEqual(this.avatar, xrExternalUserInfo.avatar);
    }

    public int hashCode() {
        String str = this.nickName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.avatar;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nickName = ");
        sb.append(this.nickName);
        sb.append(", avatar = ");
        sb.append(this.avatar);
        return StringBuilderCache.release(sb);
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public XrExternalUserInfo(String str, String str2) {
        this.nickName = str;
        this.avatar = str2;
    }
}
