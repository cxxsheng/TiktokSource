package com.bytedance.android.monitorV2.event;

import com.bytedance.android.monitorV2.event.HybridEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class EventInfo {
    public final String LIZ;
    public final HybridEvent.State LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventInfo) {
            return CheckNpe.checkEqual(((EventInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventInfo:%s,%s,%s,%s", LIZ());
    }

    public final String getEventType() {
        return this.LIZ;
    }

    public final JSONObject getInfo() {
        return this.LIZLLL;
    }

    public EventInfo(String eventType, HybridEvent.State state, String eventId, JSONObject info) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = eventType;
        this.LIZIZ = state;
        this.LIZJ = eventId;
        this.LIZLLL = info;
    }
}
