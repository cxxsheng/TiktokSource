package com.ss.android.ugc.aweme.account.service;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AccountVerifyInfo {
    public final AccountVerifyType LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountVerifyInfo)) {
            return false;
        }
        AccountVerifyInfo accountVerifyInfo = (AccountVerifyInfo) obj;
        return this.LIZ == accountVerifyInfo.LIZ && this.LIZIZ == accountVerifyInfo.LIZIZ && Intrinsics.areEqual(this.LIZJ, accountVerifyInfo.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountVerifyInfo(verifyType=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", verifyText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getIcon() {
        return this.LIZIZ;
    }

    public final String getVerifyText() {
        return this.LIZJ;
    }

    public AccountVerifyInfo(AccountVerifyType verifyType, int i, String str) {
        Intrinsics.checkNotNullParameter(verifyType, "verifyType");
        this.LIZ = verifyType;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
