package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MatchKeepAliveRequest {
    public final int ack;
    public final int biz_type;
    public final String session_id;

    private Object[] getObjects() {
        return new Object[]{this.session_id, Integer.valueOf(this.biz_type), Integer.valueOf(this.ack)};
    }

    public final MatchKeepAliveRequest copy(String session_id, int i, int i2) {
        Intrinsics.checkNotNullParameter(session_id, "session_id");
        return new MatchKeepAliveRequest(session_id, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MatchKeepAliveRequest) {
            return CheckNpe.checkEqual(((MatchKeepAliveRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MatchKeepAliveRequest:%s,%s,%s", getObjects());
    }

    public final int getAck() {
        return this.ack;
    }

    public final int getBiz_type() {
        return this.biz_type;
    }

    public final String getSession_id() {
        return this.session_id;
    }

    public MatchKeepAliveRequest(String session_id, int i, int i2) {
        Intrinsics.checkNotNullParameter(session_id, "session_id");
        this.session_id = session_id;
        this.biz_type = i;
        this.ack = i2;
    }
}
