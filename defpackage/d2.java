package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class d2 {

    @SerializedName(alternate = {"agentName"}, value = "agent_name")
    public final String LIZ;

    @SerializedName(alternate = {"agentIcon"}, value = "agent_icon")
    public final String LIZIZ;

    @SerializedName(alternate = {"agentIconBlack"}, value = "agent_icon_black")
    public final String LIZJ;

    @SerializedName(alternate = {"agentMethod"}, value = "agent_method")
    public final String LIZLLL;

    @SerializedName(alternate = {"agentAction"}, value = "agent_action")
    public final e2 LJ;
    public boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return Intrinsics.areEqual(this.LIZ, d2Var.LIZ) && Intrinsics.areEqual(this.LIZIZ, d2Var.LIZIZ) && Intrinsics.areEqual(this.LIZJ, d2Var.LIZJ) && Intrinsics.areEqual(this.LIZLLL, d2Var.LIZLLL) && Intrinsics.areEqual(this.LJ, d2Var.LJ) && this.LJFF == d2Var.LJFF && this.LJI == d2Var.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        e2 e2Var = this.LJ;
        return ((((iHashCode4 + (e2Var != null ? e2Var.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Agent(agentName=");
        sb.append(this.LIZ);
        sb.append(", agentIcon=");
        sb.append(this.LIZIZ);
        sb.append(", agentIconBlack=");
        sb.append(this.LIZJ);
        sb.append(", agentMethod=");
        sb.append(this.LIZLLL);
        sb.append(", agentAction=");
        sb.append(this.LJ);
        sb.append(", hasShown=");
        sb.append(this.LJFF);
        sb.append(", shouldHighlight=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final e2 LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public d2() {
        this(null, null, null, null, null, false, false);
    }

    public d2(String str, String str2, String str3, String str4, e2 e2Var, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = e2Var;
        this.LJFF = z;
        this.LJI = z2;
    }
}
