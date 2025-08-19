package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentMediaMobParam {
    public final String finished;
    public final long loadDuration;
    public final Integer loadErrorCode;
    public final String loadResult;
    public final String mediaDuration;
    public final String size;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentMediaMobParam)) {
            return false;
        }
        CommentMediaMobParam commentMediaMobParam = (CommentMediaMobParam) obj;
        return Intrinsics.areEqual(this.loadResult, commentMediaMobParam.loadResult) && Intrinsics.areEqual(this.loadErrorCode, commentMediaMobParam.loadErrorCode) && Intrinsics.areEqual(this.mediaDuration, commentMediaMobParam.mediaDuration) && Intrinsics.areEqual(this.size, commentMediaMobParam.size) && this.loadDuration == commentMediaMobParam.loadDuration && Intrinsics.areEqual(this.finished, commentMediaMobParam.finished);
    }

    public final int hashCode() {
        String str = this.loadResult;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.loadErrorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.mediaDuration;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.size;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.loadDuration;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.finished;
        return i + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentMediaMobParam(loadResult=");
        sb.append(this.loadResult);
        sb.append(", loadErrorCode=");
        sb.append(this.loadErrorCode);
        sb.append(", mediaDuration=");
        sb.append(this.mediaDuration);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", loadDuration=");
        sb.append(this.loadDuration);
        sb.append(", finished=");
        sb.append(this.finished);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.loadDuration;
    }

    public final Integer LIZIZ() {
        return this.loadErrorCode;
    }

    public final String LIZJ() {
        return this.loadResult;
    }

    public final String LIZLLL() {
        return this.size;
    }

    public CommentMediaMobParam(String str, Integer num, String str2, String str3, long j, String str4) {
        this.loadResult = str;
        this.loadErrorCode = num;
        this.mediaDuration = str2;
        this.size = str3;
        this.loadDuration = j;
        this.finished = str4;
    }
}
