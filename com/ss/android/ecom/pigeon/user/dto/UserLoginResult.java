package com.ss.android.ecom.pigeon.user.dto;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UserLoginResult {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserLoginResult)) {
            return false;
        }
        UserLoginResult userLoginResult = (UserLoginResult) obj;
        return Intrinsics.areEqual(this.LIZ, userLoginResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, userLoginResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, userLoginResult.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserLoginResult(pigeonId=");
        sb.append(this.LIZ);
        sb.append(", pigeonShopId=");
        sb.append(this.LIZIZ);
        sb.append(", pigeonServiceEntityID=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPigeonId() {
        return this.LIZ;
    }

    public UserLoginResult(String pigeonId, String str, String str2) {
        Intrinsics.checkNotNullParameter(pigeonId, "pigeonId");
        this.LIZ = pigeonId;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
