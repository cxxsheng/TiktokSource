package com.bytedance.liko.memoryexplorer.assemble;

import com.bytedance.liko.memoryexplorer.HprofDumper;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.android.AndroidOS;
import com.bytedance.liko.memoryexplorer.report.LeakReporter;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes49.dex */
public class LeakAssembler extends AssemblerProxy<LeakTrace> {
    public final List<String> EXCLUDES_LIST;
    public int mLeakCount;
    public LeakReporter mLeakReporter;
    public static final String[] EXCLUDES = {"androidx.lifecycle.ReportFragment", "com.test.androidspy.inject.TestActivity"};
    public static final String[] CONTAINS = {"android.arch.lifecycle", "ReportFragment"};

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onFinish() {
        if (this.mLeakCount == 0) {
            Logger.i("\n=================== NO MEMORY LEAK ================\n", new Object[0]);
            nothingFound("No Memory leak!");
        }
    }

    private void writeLeakRecord(LeakTrace leakTrace) {
        this.mLeakCount++;
        writeLine("<div class=\"leak_class\">");
        writeLine("<pre class=\"leak_code\">");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<h2> ");
        sb.append(this.mLeakCount);
        sb.append(". ");
        sb.append(leakTrace.getLeakedElement());
        sb.append("</h2>");
        writeLine(StringBuilderCache.release(sb));
        writeLine(leakTrace.format(true));
        writeLine("</pre>");
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onAssemble(LeakTrace leakTrace) {
        if (leakTrace != null && !leakTrace.isEmpty() && leakTrace.getLeakedElement() != null && !this.EXCLUDES_LIST.contains(leakTrace.getLeakedElement().className)) {
            for (String str : CONTAINS) {
                if (leakTrace.getLeakedElement().className.contains(str)) {
                    return;
                }
            }
            this.mLeakReporter.onReport(new LeakInfo(leakTrace));
            if (this.mHtmlAssembler != null) {
                writeLeakRecord(leakTrace);
            }
            writeDivider();
        }
    }

    public LeakAssembler(IAssembler iAssembler, LeakReporter leakReporter, String str) {
        boolean z;
        super(iAssembler);
        this.mLeakReporter = leakReporter;
        writeLine(String.format("<div><h1 align=\"center\">Offline memory tool---Liko MemoryExplorer analysis report %s</h1></div>", str));
        String str2 = AndroidOS.MODEL;
        if (str2 != null && str2.length() > 0) {
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HprofDumper.sDate null ");
            if (HprofDumper.sDate == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            printStream.println(StringBuilderCache.release(sb));
            writeLine(String.format("<div><h6 align=\"center\">(analysis time：%s, %s : Android %s , API %d )</h6></div>", HprofDumper.sDate, AndroidOS.MODEL, AndroidOS.RELEASE, Integer.valueOf(AndroidOS.SDK_INT)));
        }
        writeLine("<div class=\"bigobject_h2\" ><h1 align=\"center\">1、MEMORY LEAK</h1></div>");
        this.EXCLUDES_LIST = Arrays.asList(EXCLUDES);
    }
}
