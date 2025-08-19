package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class LeakMsgRepairToOldInfo {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public IMError LJII;
    public final List<Range> LJIIIIZZ = new ArrayList();
    public final RangeList LJIIIZ = new RangeList();

    public final String toString() {
        String statusMsg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Info{isSuccess:");
        sb.append(this.LIZ);
        sb.append(", reachBase:");
        sb.append(this.LIZIZ);
        sb.append(", reachLocal:");
        sb.append(this.LIZJ);
        sb.append(", pullTimes:");
        sb.append(this.LIZLLL);
        sb.append(", msgCount:");
        sb.append(this.LJ);
        sb.append(", validMsgCount:");
        sb.append(this.LJFF);
        sb.append(", leakMsgCount:");
        sb.append(this.LJI);
        sb.append(", repairedRanges:");
        sb.append(this.LJIIIIZZ);
        sb.append(", repairedMergedRanges:");
        sb.append(this.LJIIIZ);
        sb.append(", errorMsg:");
        IMError iMError = this.LJII;
        String logId = "";
        if (iMError == null) {
            statusMsg = "";
        } else {
            statusMsg = iMError.getStatusMsg();
        }
        sb.append(statusMsg);
        sb.append(", logId:");
        IMError iMError2 = this.LJII;
        if (iMError2 != null) {
            logId = iMError2.getLogId();
        }
        sb.append(logId);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
