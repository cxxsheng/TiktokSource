package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class InitiativeLoad implements Serializable {
    public final long triggerTime;
    public final InitiativeLoadType type;

    public final Object[] LIZ() {
        return new Object[]{this.type, Long.valueOf(this.triggerTime)};
    }

    public final InitiativeLoad copy(InitiativeLoadType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InitiativeLoad(type, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InitiativeLoad) {
            return CheckNpe.checkEqual(((InitiativeLoad) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InitiativeLoad:%s,%s", LIZ());
    }

    public final long getTriggerTime() {
        return this.triggerTime;
    }

    public final InitiativeLoadType getType() {
        return this.type;
    }

    public InitiativeLoad(InitiativeLoadType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.triggerTime = j;
    }
}
