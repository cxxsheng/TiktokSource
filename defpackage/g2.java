package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class g2 {

    @SerializedName("data")
    public final f2 LIZ;

    @SerializedName(alternate = {"statusCode"}, value = "status_code")
    public final Integer LIZIZ;

    @SerializedName(alternate = {"statusMsg"}, value = "status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return Intrinsics.areEqual(this.LIZ, g2Var.LIZ) && Intrinsics.areEqual(this.LIZIZ, g2Var.LIZIZ) && Intrinsics.areEqual(this.LIZJ, g2Var.LIZJ);
    }

    public final int hashCode() {
        f2 f2Var = this.LIZ;
        int iHashCode = (f2Var == null ? 0 : f2Var.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AgentListResponse(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final f2 LIZ() {
        return this.LIZ;
    }

    public g2() {
        this(null, null, null);
    }

    public g2(f2 f2Var, Integer num, String str) {
        this.LIZ = f2Var;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
