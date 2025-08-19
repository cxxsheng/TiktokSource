package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class q2 {

    @SerializedName(alternate = {"panelTitle"}, value = "panel_title")
    public final String LIZ;

    @SerializedName(alternate = {"genreList"}, value = "genre_list")
    public final List<a3> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        return Intrinsics.areEqual(this.LIZ, q2Var.LIZ) && Intrinsics.areEqual(this.LIZIZ, q2Var.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<a3> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateInfo(panelTitle=");
        sb.append(this.LIZ);
        sb.append(", genreList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<a3> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public q2() {
        this(null, null);
    }

    public q2(String str, List<a3> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
