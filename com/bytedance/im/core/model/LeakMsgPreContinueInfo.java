package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class LeakMsgPreContinueInfo extends MultiInstanceBaseObject {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public long e;
    public long f;
    public Range g;
    public Range h;
    public RangeList i;
    public RangeList j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7860m;
    public String n;

    public static class ContinueInfoStatusCode {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Info{isFullContinue:");
        sb.append(this.a);
        sb.append(", step:");
        sb.append(this.b);
        sb.append(", originSize:");
        sb.append(this.c);
        sb.append(", continueSize:");
        sb.append(this.d);
        sb.append(", maxIndex:");
        sb.append(this.e);
        sb.append(", baseIndex:");
        sb.append(this.f);
        sb.append(", indexRange:");
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        Range range = this.g;
        iMPerfMonitor.getClass();
        sb.append(IMPerfMonitor.c4(range));
        sb.append(", leakRange:");
        IMPerfMonitor iMPerfMonitor2 = getIMPerfMonitor();
        Range range2 = this.h;
        iMPerfMonitor2.getClass();
        sb.append(IMPerfMonitor.c4(range2));
        sb.append(", continueRange:");
        getIMPerfMonitor().getClass();
        sb.append(IMPerfMonitor.c4(null));
        sb.append(", beforeRepaired:");
        IMPerfMonitor iMPerfMonitor3 = getIMPerfMonitor();
        RangeList rangeList = this.i;
        iMPerfMonitor3.getClass();
        sb.append(IMPerfMonitor.b4(rangeList));
        sb.append(", afterRepaired:");
        IMPerfMonitor iMPerfMonitor4 = getIMPerfMonitor();
        RangeList rangeList2 = this.j;
        iMPerfMonitor4.getClass();
        sb.append(IMPerfMonitor.b4(rangeList2));
        sb.append(", costTime:");
        sb.append(this.k);
        sb.append(", initMsgIdInfoStr:");
        sb.append(this.n);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public LeakMsgPreContinueInfo(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = true;
    }

    public static String g3(List<Message> list) {
        if (list == null) {
            return "nullList";
        }
        if (list.isEmpty()) {
            return "emptyList";
        }
        StringBuilder sb = new StringBuilder();
        if (list.size() > 3) {
            sb.append("_firstMsgId=");
            sb.append(list.get(0).getMsgId());
            sb.append(",_lastMsgId=");
            sb.append(list.get(list.size() - 1).getMsgId());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        } else {
            Iterator<Message> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getMsgId());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }
}
