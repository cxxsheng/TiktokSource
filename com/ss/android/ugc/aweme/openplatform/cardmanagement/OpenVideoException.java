package com.ss.android.ugc.aweme.openplatform.cardmanagement;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OpenVideoException extends Exception {
    public final int errCode;
    public final String errMsg;
    public final boolean isPrivate;
    public final String showTips;
    public final String title;

    public final OpenVideoException copy(int i, String str, String str2, String str3, boolean z) {
        return new OpenVideoException(i, str, str2, str3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenVideoException)) {
            return false;
        }
        OpenVideoException openVideoException = (OpenVideoException) obj;
        return this.errCode == openVideoException.errCode && Intrinsics.areEqual(this.errMsg, openVideoException.errMsg) && Intrinsics.areEqual(this.title, openVideoException.title) && Intrinsics.areEqual(this.showTips, openVideoException.showTips) && this.isPrivate == openVideoException.isPrivate;
    }

    public int hashCode() {
        int i = this.errCode * 31;
        String str = this.errMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showTips;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.isPrivate ? 1231 : 1237);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenVideoException(errCode=");
        sb.append(this.errCode);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", showTips=");
        sb.append(this.showTips);
        sb.append(", isPrivate=");
        sb.append(this.isPrivate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getShowTips() {
        return this.showTips;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public OpenVideoException(int i, String str, String str2, String str3, boolean z) {
        this.errCode = i;
        this.errMsg = str;
        this.title = str2;
        this.showTips = str3;
        this.isPrivate = z;
    }
}
