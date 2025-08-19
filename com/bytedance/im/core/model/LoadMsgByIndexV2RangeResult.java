package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class LoadMsgByIndexV2RangeResult {
    public final int LIZ;
    public boolean LIZIZ;
    public final Range LIZJ;
    public final Range LIZLLL;
    public final Range LJ;
    public final List<Message> LJFF;
    public IMError LJI;

    public LoadMsgByIndexV2RangeResult() {
    }

    public final String toString() {
        String logId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result{direction=");
        sb.append(this.LIZ);
        sb.append(", origin=");
        sb.append(this.LIZJ);
        sb.append(", toCheck=");
        sb.append(this.LIZLLL);
        sb.append(", checked=");
        sb.append(this.LJ);
        sb.append(", success=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(((ArrayList) this.LJFF).size());
        sb.append(", logId=");
        IMError iMError = this.LJI;
        if (iMError != null) {
            logId = iMError.getLogId();
        } else {
            logId = null;
        }
        sb.append(logId);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public LoadMsgByIndexV2RangeResult(long j, long j2, int i) {
        this.LIZ = i;
        this.LIZJ = new Range(j, j2);
        this.LIZLLL = new Range(j, j2);
        this.LJ = new Range();
        this.LJFF = new ArrayList();
    }
}
