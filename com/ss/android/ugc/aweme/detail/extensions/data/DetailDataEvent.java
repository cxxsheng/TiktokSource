package com.ss.android.ugc.aweme.detail.extensions.data;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailDataEvent {
    public final List<Aweme> LIZ;
    public final DetailRequestType LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DetailDataEvent) {
            return CheckNpe.checkEqual(((DetailDataEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailDataEvent:%s,%s,%s,%s", LIZ());
    }

    public final List<Aweme> getData() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DetailDataEvent(List<? extends Aweme> data, DetailRequestType requestType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = data;
        this.LIZIZ = requestType;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
