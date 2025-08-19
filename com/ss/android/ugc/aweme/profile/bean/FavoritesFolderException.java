package com.ss.android.ugc.aweme.profile.bean;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FavoritesFolderException extends Exception {
    public final Integer errorCode;
    public final String errorMsg;
    public final String logId;

    public final FavoritesFolderException copy(Integer num, String str, String str2) {
        return new FavoritesFolderException(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FavoritesFolderException)) {
            return false;
        }
        FavoritesFolderException favoritesFolderException = (FavoritesFolderException) obj;
        return Intrinsics.areEqual(this.errorCode, favoritesFolderException.errorCode) && Intrinsics.areEqual(this.errorMsg, favoritesFolderException.errorMsg) && Intrinsics.areEqual(this.logId, favoritesFolderException.logId);
    }

    public int hashCode() {
        Integer num = this.errorCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.logId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavoritesFolderException(errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getLogId() {
        return this.logId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FavoritesFolderException(Integer num, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(num);
        sb.append(':');
        sb.append(str);
        super(StringBuilderCache.release(sb));
        this.errorCode = num;
        this.errorMsg = str;
        this.logId = str2;
    }
}
