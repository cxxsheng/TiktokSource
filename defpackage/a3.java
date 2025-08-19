package defpackage;

import X.C1203220hJ7;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class a3 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(alternate = {"inputPlaceholder"}, value = "input_placeholder")
    public final String LIZIZ;

    @SerializedName(alternate = {"isDefault"}, value = "is_default")
    public final Boolean LIZJ;

    @SerializedName(alternate = {"queryTemplate"}, value = "query_template")
    public final String LIZLLL;

    @SerializedName(alternate = {"requirementList"}, value = "requirement_list")
    public final List<C1203220hJ7> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        return Intrinsics.areEqual(this.LIZ, a3Var.LIZ) && Intrinsics.areEqual(this.LIZIZ, a3Var.LIZIZ) && Intrinsics.areEqual(this.LIZJ, a3Var.LIZJ) && Intrinsics.areEqual(this.LIZLLL, a3Var.LIZLLL) && Intrinsics.areEqual(this.LJ, a3Var.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1203220hJ7> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Genre(title=");
        sb.append(this.LIZ);
        sb.append(", inputPlaceholder=");
        sb.append(this.LIZIZ);
        sb.append(", isDefault=");
        sb.append(this.LIZJ);
        sb.append(", queryTemplate=");
        sb.append(this.LIZLLL);
        sb.append(", requirementList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1203220hJ7> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Boolean LJ() {
        return this.LIZJ;
    }

    public a3() {
        this(null, null, null, null, null);
    }

    public a3(String str, String str2, Boolean bool, String str3, List<C1203220hJ7> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = str3;
        this.LJ = list;
    }
}
