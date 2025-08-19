package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class h2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("duration")
    public final int LIZIZ;

    @SerializedName("bid")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.LIZ == h2Var.LIZ && this.LIZIZ == h2Var.LIZIZ && Intrinsics.areEqual(this.LIZJ, h2Var.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarStyleConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", lifeMallChannelBid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public h2() {
        this(false, 10000, null);
    }

    public h2(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
