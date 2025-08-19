package com.bytedance.liko.memoryexplorer.assemble;

import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.report.BigObjectReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.liko.memoryexplorer.util.MemorySizeFormat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes49.dex */
public class BigObjectAssembler extends AssemblerProxy<LeakInfo> {
    public int mLeakCount;
    public BigObjectReporter mLeakReporter;

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onFinish() {
        if (this.mLeakCount == 0) {
            Logger.i("\n=================== NO MEMORY LEAK ================\n", new Object[0]);
            nothingFound("No Memory leak!");
        }
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onAssemble(LeakInfo leakInfo) {
        BigObjectReporter bigObjectReporter = this.mLeakReporter;
        if (bigObjectReporter != null) {
            bigObjectReporter.onReport(leakInfo);
        }
        LeakTrace leakTrace = leakInfo.leakTrace;
        if (leakTrace != null && !leakTrace.isEmpty() && leakInfo.leakTrace.getLeakedElement() != null) {
            if (this.mHtmlAssembler != null) {
                writeLeakRecord(leakInfo);
            }
            writeDivider();
        }
    }

    private void writeLeakRecord(LeakInfo leakInfo) {
        this.mLeakCount++;
        writeLine("<div class=\"bigobject_class\">");
        writeLine("<pre class=\"bigobject_code\">");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<h2> ");
        sb.append(this.mLeakCount);
        sb.append(". ");
        sb.append(leakInfo.leakTrace.getLeakedElement());
        sb.append("</h2>");
        writeLine(StringBuilderCache.release(sb));
        writeLine(" <h3> ---------Big Object In references---------：</h3>");
        writeLine(leakInfo.leakTrace.format(true));
        writeLine(" <h3 > ---------Big Object Out references---------：</h3>");
        writeObjectRefs(leakInfo.bigObjectNode.object_ref.object_refs);
        writeLine("</pre>");
    }

    private void writeObjectRefs(List<ExplorerAnalysisResult.ObjectRefs> list) {
        if (list != null && list.size() >= 1) {
            writeLine("<ul>");
            for (ExplorerAnalysisResult.ObjectRefs objectRefs : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<li>");
                sb.append(objectRefs.ref_class);
                sb.append(" Size ");
                sb.append(MemorySizeFormat.formatMBFromByte((long) objectRefs.retained_heap_size));
                sb.append("</li>");
                writeLine(StringBuilderCache.release(sb));
                writeObjectRefs(objectRefs.object_refs);
            }
            writeLine("</ul>");
        }
    }

    public BigObjectAssembler(IAssembler iAssembler, BigObjectReporter bigObjectReporter, String str) {
        super(iAssembler);
        this.mLeakReporter = bigObjectReporter;
        writeLine("<div class=\"bigobject_h2\" ><h1 align=\"center\">3、Big Object</h1></div>");
    }
}
