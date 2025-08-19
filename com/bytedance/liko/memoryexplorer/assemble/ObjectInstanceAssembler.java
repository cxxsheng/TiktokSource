package com.bytedance.liko.memoryexplorer.assemble;

import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.report.ObjectInstanceReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.MemorySizeFormat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes49.dex */
public class ObjectInstanceAssembler extends AssemblerProxy<ExplorerAnalysisResult.ResultClassNode> {
    public int mLeakCount;
    public ObjectInstanceReporter mLeakReporter;

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onFinish() {
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onAssemble(ExplorerAnalysisResult.ResultClassNode resultClassNode) {
        if (resultClassNode == null) {
            return;
        }
        LeakInfo leakInfo = new LeakInfo(resultClassNode);
        ObjectInstanceReporter objectInstanceReporter = this.mLeakReporter;
        if (objectInstanceReporter != null) {
            objectInstanceReporter.onReport(leakInfo);
        }
        if (this.mHtmlAssembler != null) {
            writeLeakRecord(resultClassNode);
        }
        writeDivider();
    }

    private void writeLeakClassNodeList(List<ExplorerAnalysisResult.InstanceTraces> list) {
        if (list != null && list.size() >= 1) {
            writeLine("<ul>");
            for (ExplorerAnalysisResult.InstanceTraces instanceTraces : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<li>");
                sb.append(instanceTraces.object_class);
                sb.append(" count ");
                sb.append(instanceTraces.instance_count);
                sb.append(" size ");
                sb.append(MemorySizeFormat.formatMBFromByte((long) instanceTraces.retained_heap_size));
                sb.append("</li>");
                writeLine(StringBuilderCache.release(sb));
                writeLeakClassNodeList(instanceTraces.instance_traces);
            }
            writeLine("</ul>");
        }
    }

    private void writeLeakRecord(ExplorerAnalysisResult.ResultClassNode resultClassNode) {
        this.mLeakCount++;
        writeLine("<div class=\"bigobject_class\">");
        writeLine("<pre class=\"bigobject_code\">");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<h2> ");
        sb.append(this.mLeakCount);
        sb.append(". ");
        sb.append(resultClassNode.object_class);
        sb.append(" use ");
        sb.append(MemorySizeFormat.formatMBFromByte((long) resultClassNode.retained_heap_size));
        sb.append(" In total ");
        sb.append(resultClassNode.instance_count);
        sb.append("objects</h2>");
        writeLine(StringBuilderCache.release(sb));
        writeLeakClassNodeList(resultClassNode.instance_traces);
        writeLine("</pre>");
    }

    public ObjectInstanceAssembler(IAssembler iAssembler, ObjectInstanceReporter objectInstanceReporter, String str) {
        super(iAssembler);
        this.mLeakReporter = objectInstanceReporter;
        writeLine("<div class=\"bigobject_h2\" ><h1 align=\"center\">4、Large number of classes</h1></div>");
    }
}
