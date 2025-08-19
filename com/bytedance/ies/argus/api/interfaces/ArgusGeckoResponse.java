package com.bytedance.ies.argus.api.interfaces;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ArgusGeckoResponse {
    public boolean LIZ;
    public InputStream LIZIZ;
    public JSONObject LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArgusGeckoResponse)) {
            return false;
        }
        ArgusGeckoResponse argusGeckoResponse = (ArgusGeckoResponse) obj;
        return this.LIZ == argusGeckoResponse.LIZ && Intrinsics.areEqual(this.LIZIZ, argusGeckoResponse.LIZIZ) && Intrinsics.areEqual(this.LIZJ, argusGeckoResponse.LIZJ) && Intrinsics.areEqual(this.LIZLLL, argusGeckoResponse.LIZLLL) && Intrinsics.areEqual(this.LJ, argusGeckoResponse.LJ) && Intrinsics.areEqual(this.LJFF, argusGeckoResponse.LJFF) && Intrinsics.areEqual(this.LJI, argusGeckoResponse.LJI) && this.LJII == argusGeckoResponse.LJII && Intrinsics.areEqual(this.LJIIIIZZ, argusGeckoResponse.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        InputStream inputStream = this.LIZIZ;
        int iHashCode = (i + (inputStream == null ? 0 : inputStream.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArgusGeckoResponse(isSucceed=");
        sb.append(this.LIZ);
        sb.append(", response=");
        sb.append(this.LIZIZ);
        sb.append(", jsonResponse=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(", geckoVersion=");
        sb.append(this.LJ);
        sb.append(", fetchUrl=");
        sb.append(this.LJFF);
        sb.append(", requestLogId=");
        sb.append(this.LJI);
        sb.append(", fromRetry=");
        sb.append(this.LJII);
        sb.append(", networkLogicVersion=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public enum GeckoVersionId {
        UNSET("-2"),
        PKG_NOT_FOUND(GeckoXAdapter.INVALID_BUCKET_ID);

        public final String string;

        public final String getString() {
            return this.string;
        }

        GeckoVersionId(String str) {
            this.string = str;
        }
    }

    public ArgusGeckoResponse(boolean z, String str, String str2, int i) {
        String string;
        str = (i & 8) != 0 ? null : str;
        if ((i & 16) != 0) {
            string = GeckoVersionId.UNSET.getString();
        } else {
            string = null;
        }
        str2 = (i & 256) != 0 ? null : str2;
        this.LIZ = z;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = str;
        this.LJ = string;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = false;
        this.LJIIIIZZ = str2;
    }
}
