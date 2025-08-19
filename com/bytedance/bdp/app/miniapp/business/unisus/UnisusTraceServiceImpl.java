package com.bytedance.bdp.app.miniapp.business.unisus;

import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.unisus.uniservice.trace.UnisusTraceService;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusTraceServiceImpl extends UnisusTraceService {
    @Override // com.bytedance.unisus.uniservice.trace.UnisusTraceService
    public void onTaskEnd() {
        BdpTrace.endSection();
    }

    @Override // com.bytedance.unisus.uniservice.trace.UnisusTraceService
    public Object getTraceContext() {
        LinkedList<TracePoint> linkedListCopyTraceList = BdpTrace.copyTraceList();
        if (linkedListCopyTraceList == null) {
            linkedListCopyTraceList = new LinkedList<>();
        }
        TracePoint tracePoint = new TracePoint("Unisus_Sch", "", 3);
        BdpTrace.addNewPointToList(linkedListCopyTraceList, tracePoint);
        BdpTrace.sectionPoint(tracePoint);
        return linkedListCopyTraceList;
    }

    @Override // com.bytedance.unisus.uniservice.trace.UnisusTraceService
    public void onTaskBegin(String name, Object obj) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedList linkedList = (LinkedList) obj;
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        BdpTrace.beginSection(name, linkedList);
    }
}
