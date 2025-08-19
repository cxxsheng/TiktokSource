package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveGoodsShelvesController implements Serializable {
    public final String label;

    public final LiveGoodsShelvesController copy(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new LiveGoodsShelvesController(label);
    }

    public final String getLabel() {
        return this.label;
    }

    public LiveGoodsShelvesController() {
        this("");
    }

    public int hashCode() {
        return Objects.hash(this.label);
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveGoodsShelvesController:%s", this.label);
    }

    public LiveGoodsShelvesController(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveGoodsShelvesController)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((LiveGoodsShelvesController) obj).label}, new Object[]{this.label});
    }
}
