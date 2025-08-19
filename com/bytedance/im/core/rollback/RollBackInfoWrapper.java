package com.bytedance.im.core.rollback;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RollBackInfoWrapper {

    @SerializedName("rollbackInfo")
    public RollbackInfo LIZ;

    @SerializedName("wait_roll_local")
    public ArrayList<Long> LIZIZ;

    @SerializedName("handle_times")
    public int LIZJ;

    @SerializedName("handle_msg_count")
    public int LIZLLL;

    @SerializedName("handle_conv_count")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RollBackInfoWrapper)) {
            return false;
        }
        RollBackInfoWrapper rollBackInfoWrapper = (RollBackInfoWrapper) obj;
        return Intrinsics.areEqual(this.LIZ, rollBackInfoWrapper.LIZ) && Intrinsics.areEqual(this.LIZIZ, rollBackInfoWrapper.LIZIZ) && this.LIZJ == rollBackInfoWrapper.LIZJ && this.LIZLLL == rollBackInfoWrapper.LIZLLL && this.LJ == rollBackInfoWrapper.LJ;
    }

    public final int hashCode() {
        RollbackInfo rollbackInfo = this.LIZ;
        return ((((((((rollbackInfo == null ? 0 : rollbackInfo.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RollBackInfoWrapper(rollbackInfo=");
        sb.append(this.LIZ);
        sb.append(", waitRollList=");
        sb.append(this.LIZIZ);
        sb.append(", handleTimes=");
        sb.append(this.LIZJ);
        sb.append(", msgCount=");
        sb.append(this.LIZLLL);
        sb.append(", convCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final RollbackInfo LIZLLL() {
        return this.LIZ;
    }

    public final ArrayList<Long> LJ() {
        return this.LIZIZ;
    }

    public RollBackInfoWrapper() {
        this(null, new ArrayList(), 0, 0, 0);
    }

    public final void LJFF(int i) {
        this.LJ = i;
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }

    public final void LJII(int i) {
        this.LIZLLL = i;
    }

    public RollBackInfoWrapper(RollbackInfo rollbackInfo, ArrayList<Long> waitRollList, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(waitRollList, "waitRollList");
        this.LIZ = rollbackInfo;
        this.LIZIZ = waitRollList;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
