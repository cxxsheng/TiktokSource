package com.bytedance.liko.memoryexplorer.assemble;

import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.report.BitmapReporter;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class BitmapPathAssembler extends AssemblerProxy<LeakInfo> {
    public BitmapReporter bitmapReporter;
    public int mLeakCount;

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onFinish() {
    }

    private void writeLeakRecord(LeakInfo leakInfo) {
        int i = this.mLeakCount + 1;
        this.mLeakCount = i;
        String str = String.format("Bitmap %d : %d x %d", Integer.valueOf(i), Integer.valueOf(leakInfo.bitmapNode.width), Integer.valueOf(leakInfo.bitmapNode.height));
        writeLine("<div class=\"bigobject_class\">");
        writeLine("<pre class=\"bigobject_code\">");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<h2> ");
        sb.append(str);
        sb.append("</h2>");
        writeLine(StringBuilderCache.release(sb));
        writeLine(" <h3> ---------Big Bitmap references---------：</h3>");
        writeLine(leakInfo.leakTrace.format(true));
        writeLine("</pre>");
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onAssemble(LeakInfo leakInfo) {
        String str = leakInfo.leakTrace.format(false);
        if (!str.contains("android.view.View.mBackground") && !str.contains("com.facebook.imagepipeline.animated") && !str.contains("com.facebook.common") && !str.contains("android.content.res.Resources.sPreloadedDrawables")) {
            BitmapReporter bitmapReporter = this.bitmapReporter;
            if (bitmapReporter != null) {
                bitmapReporter.onReport(leakInfo);
            }
            LeakTrace leakTrace = leakInfo.leakTrace;
            if (leakTrace != null && !leakTrace.isEmpty() && leakInfo.leakTrace.getLeakedElement() != null) {
                Logger.i(leakInfo.leakTrace.format(false), new Object[0]);
                if (this.mHtmlAssembler != null) {
                    writeLeakRecord(leakInfo);
                }
                writeDivider();
            }
        }
    }

    public BitmapPathAssembler(MemoryConfig memoryConfig, IAssembler iAssembler, BitmapReporter bitmapReporter) {
        super(iAssembler);
        this.bitmapReporter = bitmapReporter;
    }
}
