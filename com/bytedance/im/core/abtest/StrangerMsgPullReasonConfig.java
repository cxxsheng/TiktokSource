package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrangerMsgPullReasonConfig {

    @SerializedName("enable_all_reasons")
    public final boolean LIZ;

    @SerializedName("pull_reasons")
    public final ArrayList<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrangerMsgPullReasonConfig) {
            return CheckNpe.checkEqual(((StrangerMsgPullReasonConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrangerMsgPullReasonConfig:%s,%s", LIZ());
    }

    public StrangerMsgPullReasonConfig() {
        this(false, CollectionsKt__CollectionsKt.arrayListOf(0, 3, 4));
    }

    public final boolean LIZIZ(int i) {
        if (!this.LIZ) {
            Iterator<Integer> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                if (next.intValue() == i) {
                    if (next == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public StrangerMsgPullReasonConfig(boolean z, ArrayList<Integer> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        this.LIZ = z;
        this.LIZIZ = reasons;
    }
}
