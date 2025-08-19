package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetStudentUidByAwemeResponse implements Serializable {

    @SerializedName("ep_student_uid")
    public final long epUid;

    @SerializedName("ep_student_uid_str")
    public final String epUidStr;

    public final GetStudentUidByAwemeResponse copy(long j, String str) {
        return new GetStudentUidByAwemeResponse(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetStudentUidByAwemeResponse)) {
            return false;
        }
        GetStudentUidByAwemeResponse getStudentUidByAwemeResponse = (GetStudentUidByAwemeResponse) obj;
        return this.epUid == getStudentUidByAwemeResponse.epUid && Intrinsics.areEqual(this.epUidStr, getStudentUidByAwemeResponse.epUidStr);
    }

    public int hashCode() {
        long j = this.epUid;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.epUidStr;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetStudentUidByAwemeResponse(epUid=");
        sb.append(this.epUid);
        sb.append(", epUidStr=");
        sb.append(this.epUidStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getEpUid() {
        return this.epUid;
    }

    public final String getEpUidStr() {
        return this.epUidStr;
    }

    public GetStudentUidByAwemeResponse() {
        this(0L, "");
    }

    public GetStudentUidByAwemeResponse(long j, String str) {
        this.epUid = j;
        this.epUidStr = str;
    }
}
