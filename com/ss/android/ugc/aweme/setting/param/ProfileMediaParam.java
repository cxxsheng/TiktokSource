package com.ss.android.ugc.aweme.setting.param;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileMediaParam implements Serializable {
    public final String curMixId;
    public final String enterFrom;
    public final boolean hasMix;
    public final boolean hasPlaylet;
    public final boolean isVerifySeriesUser;
    public final String secUid;
    public final String uid;

    public final ProfileMediaParam copy(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4) {
        return new ProfileMediaParam(str, str2, str3, z, z2, z3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileMediaParam)) {
            return false;
        }
        ProfileMediaParam profileMediaParam = (ProfileMediaParam) obj;
        return Intrinsics.areEqual(this.uid, profileMediaParam.uid) && Intrinsics.areEqual(this.secUid, profileMediaParam.secUid) && Intrinsics.areEqual(this.enterFrom, profileMediaParam.enterFrom) && this.hasMix == profileMediaParam.hasMix && this.hasPlaylet == profileMediaParam.hasPlaylet && this.isVerifySeriesUser == profileMediaParam.isVerifySeriesUser && Intrinsics.areEqual(this.curMixId, profileMediaParam.curMixId);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.hasMix ? 1231 : 1237)) * 31) + (this.hasPlaylet ? 1231 : 1237)) * 31) + (this.isVerifySeriesUser ? 1231 : 1237)) * 31;
        String str4 = this.curMixId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileMediaParam(uid=");
        sb.append(this.uid);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", hasMix=");
        sb.append(this.hasMix);
        sb.append(", hasPlaylet=");
        sb.append(this.hasPlaylet);
        sb.append(", isVerifySeriesUser=");
        sb.append(this.isVerifySeriesUser);
        sb.append(", curMixId=");
        sb.append(this.curMixId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCurMixId() {
        return this.curMixId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getHasMix() {
        return this.hasMix;
    }

    public final boolean getHasPlaylet() {
        return this.hasPlaylet;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public final boolean isVerifySeriesUser() {
        return this.isVerifySeriesUser;
    }

    public ProfileMediaParam() {
        this(null, null, null, true, false, false, null);
    }

    public ProfileMediaParam(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4) {
        this.uid = str;
        this.secUid = str2;
        this.enterFrom = str3;
        this.hasMix = z;
        this.hasPlaylet = z2;
        this.isVerifySeriesUser = z3;
        this.curMixId = str4;
    }
}
