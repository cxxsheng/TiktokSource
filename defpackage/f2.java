package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class f2 {

    @SerializedName(alternate = {"agentList"}, value = "agent_list")
    public final List<d2> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f2) && Intrinsics.areEqual(this.LIZ, ((f2) obj).LIZ);
    }

    public final int hashCode() {
        List<d2> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AgentList(agentList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<d2> LIZ() {
        return this.LIZ;
    }

    public f2() {
        this(null);
    }

    public f2(List<d2> list) {
        this.LIZ = list;
    }
}
