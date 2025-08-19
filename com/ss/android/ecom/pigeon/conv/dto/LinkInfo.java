package com.ss.android.ecom.pigeon.conv.dto;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LinkInfo {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public LinkInfo() {
        this((String) null, (Boolean) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkInfo)) {
            return false;
        }
        LinkInfo linkInfo = (LinkInfo) obj;
        return Intrinsics.areEqual(this.LIZ, linkInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, linkInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, linkInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, linkInfo.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkInfo(token=");
        sb.append(this.LIZ);
        sb.append(", isFusionUser=");
        sb.append(this.LIZIZ);
        sb.append(", isIMChainUser=");
        sb.append(this.LIZJ);
        sb.append(", pigeonSign=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPigeonSign() {
        return this.LIZLLL;
    }

    public final String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token", this.LIZ);
        jSONObject.put("isFusionUser", this.LIZIZ);
        jSONObject.put("isImChainUser", this.LIZJ);
        jSONObject.put("pigeon_sign", this.LIZLLL);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObj.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public LinkInfo(String token, Boolean bool, Boolean bool2, String pigeonSign) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(pigeonSign, "pigeonSign");
        this.LIZ = token;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = pigeonSign;
    }

    public /* synthetic */ LinkInfo(String str, Boolean bool, Boolean bool2, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) == 0 ? null : "");
    }
}
