package com.bytedance.ott.cast.entity.trace;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class TraceNode {
    public final String LIZ;
    public final GroupType LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public final Object LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TraceNode) {
            return CheckNpe.checkEqual(((TraceNode) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceNode:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final Object getDebugInfo() {
        return this.LJ;
    }

    public final String getEventType() {
        return this.LIZ;
    }

    public final GroupType getGroup() {
        return this.LIZIZ;
    }

    public final JSONObject getParam() {
        return this.LIZJ;
    }

    public TraceNode(String str, GroupType groupType, JSONObject jSONObject, String str2, Object obj, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        jSONObject = (i & 4) != 0 ? null : jSONObject;
        str2 = (i & 8) != 0 ? null : str2;
        obj = (i & 16) != 0 ? null : obj;
        z = (i & 32) != 0 ? true : z;
        this.LIZ = str;
        this.LIZIZ = groupType;
        this.LIZJ = jSONObject;
        this.LIZLLL = str2;
        this.LJ = obj;
        this.LJFF = z;
    }
}
