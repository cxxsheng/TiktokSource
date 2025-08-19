package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UploadThemeBgException extends Exception {
    public final Long errorCode;
    public final Integer errorStage;
    public final String from;

    public final UploadThemeBgException copy(Integer num, Long l, String str) {
        return new UploadThemeBgException(num, l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadThemeBgException)) {
            return false;
        }
        UploadThemeBgException uploadThemeBgException = (UploadThemeBgException) obj;
        return Intrinsics.areEqual(this.errorStage, uploadThemeBgException.errorStage) && Intrinsics.areEqual(this.errorCode, uploadThemeBgException.errorCode) && Intrinsics.areEqual(this.from, uploadThemeBgException.from);
    }

    public int hashCode() {
        Integer num = this.errorStage;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.errorCode;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.from;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadThemeBgException(errorStage=");
        sb.append(this.errorStage);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getErrorCode() {
        return this.errorCode;
    }

    public final Integer getErrorStage() {
        return this.errorStage;
    }

    public final String getFrom() {
        return this.from;
    }

    public UploadThemeBgException(Integer num, Long l, String str) {
        this.errorStage = num;
        this.errorCode = l;
        this.from = str;
    }
}
