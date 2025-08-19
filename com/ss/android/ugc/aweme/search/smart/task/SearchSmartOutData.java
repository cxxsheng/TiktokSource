package com.ss.android.ugc.aweme.search.smart.task;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchSmartOutData {
    public final boolean LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSmartOutData)) {
            return false;
        }
        SearchSmartOutData searchSmartOutData = (SearchSmartOutData) obj;
        return this.LIZ == searchSmartOutData.LIZ && this.LIZIZ == searchSmartOutData.LIZIZ && Intrinsics.areEqual(this.LIZJ, searchSmartOutData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, searchSmartOutData.LIZLLL) && Intrinsics.areEqual(this.LJ, searchSmartOutData.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String getErrorMsg() {
        return this.LIZLLL;
    }

    public final Integer getPtyErrorCode() {
        return this.LIZJ;
    }

    public final JSONObject getResultData() {
        return this.LJ;
    }

    public final boolean getSuccess() {
        return this.LIZ;
    }

    public String toString() {
        if (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchSmartOutData(success, resultData:");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchSmartOutData(error, searchErrorCode:");
        sb2.append(this.LIZIZ);
        sb2.append(" ptyErrorCode:");
        sb2.append(this.LIZJ);
        sb2.append(" errorMsg:");
        sb2.append(this.LIZLLL);
        sb2.append(')');
        return StringBuilderCache.release(sb2);
    }

    public SearchSmartOutData(boolean z, int i, Integer num, String str, JSONObject jSONObject) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = jSONObject;
    }
}
