package com.ss.android.ecom.pigeon.base.init.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.conv.dto.LinkInfo;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonSessionInfo {
    public final LinkInfo LIZ;
    public final UserLoginResult LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PigeonSessionInfo)) {
            return false;
        }
        PigeonSessionInfo pigeonSessionInfo = (PigeonSessionInfo) obj;
        return Intrinsics.areEqual(this.LIZ, pigeonSessionInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, pigeonSessionInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, pigeonSessionInfo.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final LinkInfo getLinkInfo() {
        return this.LIZ;
    }

    public final UserLoginResult getUserInfo() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginState(linkInfo=");
        sb.append(this.LIZ);
        sb.append(", userInfo=");
        sb.append(this.LIZIZ);
        sb.append(", pigeonBizType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PigeonSessionInfo(LinkInfo linkInfo, UserLoginResult userInfo, String pigeonBizType) {
        Intrinsics.checkNotNullParameter(linkInfo, "linkInfo");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        this.LIZ = linkInfo;
        this.LIZIZ = userInfo;
        this.LIZJ = pigeonBizType;
    }
}
