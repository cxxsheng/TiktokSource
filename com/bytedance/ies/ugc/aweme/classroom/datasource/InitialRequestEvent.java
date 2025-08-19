package com.bytedance.ies.ugc.aweme.classroom.datasource;

import X.AbstractC844520Wxr;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class InitialRequestEvent implements Serializable {
    public final AbstractC844520Wxr type;

    public final InitialRequestEvent copy(AbstractC844520Wxr type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InitialRequestEvent(type);
    }

    public final AbstractC844520Wxr getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.type);
    }

    public String toString() {
        return CheckNpe.toStringFormat("InitialRequestEvent:%s", this.type);
    }

    public InitialRequestEvent(AbstractC844520Wxr type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitialRequestEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((InitialRequestEvent) obj).type}, new Object[]{this.type});
    }
}
