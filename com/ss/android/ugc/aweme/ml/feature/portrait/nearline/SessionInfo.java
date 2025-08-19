package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SessionInfo implements Serializable {

    @SerializedName("info_map")
    public final HashMap<String, String> infoMap;

    @SerializedName("session_id")
    public final String sessionId;

    public final Object[] LIZ() {
        return new Object[]{this.sessionId, this.infoMap};
    }

    public final SessionInfo copy(String sessionId, HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        return new SessionInfo(sessionId, infoMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SessionInfo) {
            return CheckNpe.checkEqual(((SessionInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SessionInfo:%s,%s", LIZ());
    }

    public final HashMap<String, String> getInfoMap() {
        return this.infoMap;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public SessionInfo(String sessionId, HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        this.sessionId = sessionId;
        this.infoMap = infoMap;
    }
}
