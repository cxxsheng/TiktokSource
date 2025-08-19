package com.ss.android.ugc.aweme.im.sdk.core;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RootMsgReportData {
    public final String con_short_id;
    public final String msg_id;

    public final RootMsgReportData copy(String con_short_id, String str) {
        Intrinsics.checkNotNullParameter(con_short_id, "con_short_id");
        return new RootMsgReportData(con_short_id, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RootMsgReportData)) {
            return false;
        }
        RootMsgReportData rootMsgReportData = (RootMsgReportData) obj;
        return Intrinsics.areEqual(this.con_short_id, rootMsgReportData.con_short_id) && Intrinsics.areEqual(this.msg_id, rootMsgReportData.msg_id);
    }

    public int hashCode() {
        int iHashCode = this.con_short_id.hashCode() * 31;
        String str = this.msg_id;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RootMsgReportData(con_short_id=");
        sb.append(this.con_short_id);
        sb.append(", msg_id=");
        sb.append(this.msg_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCon_short_id() {
        return this.con_short_id;
    }

    public final String getMsg_id() {
        return this.msg_id;
    }

    public RootMsgReportData(String con_short_id, String str) {
        Intrinsics.checkNotNullParameter(con_short_id, "con_short_id");
        this.con_short_id = con_short_id;
        this.msg_id = str;
    }
}
