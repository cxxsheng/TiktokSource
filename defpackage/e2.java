package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class e2 {

    @SerializedName(alternate = {"actionType"}, value = "action_type")
    public final Integer LIZ;

    @SerializedName(alternate = {"createInfo"}, value = "create_info")
    public final q2 LIZIZ;

    @SerializedName(alternate = {"sendQuery"}, value = "send_query")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return Intrinsics.areEqual(this.LIZ, e2Var.LIZ) && Intrinsics.areEqual(this.LIZIZ, e2Var.LIZIZ) && Intrinsics.areEqual(this.LIZJ, e2Var.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        q2 q2Var = this.LIZIZ;
        int iHashCode2 = (iHashCode + (q2Var == null ? 0 : q2Var.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AgentAction(actionType=");
        sb.append(this.LIZ);
        sb.append(", createInfo=");
        sb.append(this.LIZIZ);
        sb.append(", sendQuery=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final q2 LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public e2() {
        this(null, null, null);
    }

    public e2(Integer num, q2 q2Var, String str) {
        this.LIZ = num;
        this.LIZIZ = q2Var;
        this.LIZJ = str;
    }
}
