package com.bytedance.liko.memoryexplorer.assemble;

import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.android.AndroidOS;
import com.bytedance.liko.memoryexplorer.bitmap.HprofBitmapProvider;
import com.bytedance.liko.memoryexplorer.report.BitmapReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.MemorySizeFormat;
import com.bytedance.memoryx.StringBuilderCache;
import java.awt.Dimension;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes49.dex */
public class BitmapAssembler extends AssemblerProxy<HprofBitmapProvider> {
    public List<HprofBitmapProvider> mBitmapRecords;
    public BitmapReporter mBitmapReporter;
    public final MemoryConfig mMemoryConfig;

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onFinish() {
        if (this.mBitmapRecords.size() == 0) {
            if (AndroidOS.SDK_INT >= 26) {
                nothingFound("Can't read bitmap data in java heap on Android 8.0 and above!");
                return;
            } else {
                nothingFound("No Bitmap found!");
                return;
            }
        }
        Collections.sort(this.mBitmapRecords, new Comparator<HprofBitmapProvider>() { // from class: com.bytedance.liko.memoryexplorer.assemble.BitmapAssembler.1
            @Override // java.util.Comparator
            public int compare(HprofBitmapProvider hprofBitmapProvider, HprofBitmapProvider hprofBitmapProvider2) {
                return hprofBitmapProvider2.getPixelBytes().length - hprofBitmapProvider.getPixelBytes().length;
            }
        });
        for (int i = 0; i < this.mBitmapRecords.size(); i++) {
            HprofBitmapProvider hprofBitmapProvider = this.mBitmapRecords.get(i);
            writeBitmapRecord(hprofBitmapProvider, i);
            reportBitmapRecord(hprofBitmapProvider);
        }
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onAssemble(HprofBitmapProvider hprofBitmapProvider) {
        if (hprofBitmapProvider != null && hprofBitmapProvider.getPixelBytes().length > 0) {
            this.mBitmapRecords.add(hprofBitmapProvider);
        }
    }

    private int[] calcImageSize(Dimension dimension) {
        if (dimension.width <= 1000 && dimension.height <= 1000) {
            return new int[]{dimension.width, dimension.height};
        }
        return new int[]{dimension.width / 2, dimension.height / 2};
    }

    private void reportBitmapRecord(HprofBitmapProvider hprofBitmapProvider) {
        ExplorerAnalysisResult.ResultBitmapNode resultBitmapNode = new ExplorerAnalysisResult.ResultBitmapNode();
        resultBitmapNode.height = hprofBitmapProvider.getDimension().height;
        resultBitmapNode.width = hprofBitmapProvider.getDimension().width;
        resultBitmapNode.url = hprofBitmapProvider.getImageFile().getPath();
        this.mBitmapReporter.onReport(new LeakInfo(hprofBitmapProvider.getLeakTrace(), resultBitmapNode));
    }

    private void writeBitmapRecord(HprofBitmapProvider hprofBitmapProvider, int i) {
        Dimension dimension = hprofBitmapProvider.getDimension();
        String mb = MemorySizeFormat.formatMB(hprofBitmapProvider.getPixelBytes().length);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("images");
        sb.append(File.separator);
        sb.append(hprofBitmapProvider.getImageFile().getName());
        String strRelease = StringBuilderCache.release(sb);
        String str = String.format("Bitmap %d : %d x %d,  size= %s. File : %s", Integer.valueOf(i + 1), Integer.valueOf(dimension.width), Integer.valueOf(dimension.height), mb, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("<h3>");
        sb2.append(str);
        sb2.append("</h3>");
        writeLine(StringBuilderCache.release(sb2));
        if (hprofBitmapProvider.getLeakTrace() != null) {
            writeLine("<pre class=\"bitmap_code\">");
            writeLine(hprofBitmapProvider.getLeakTrace().format(true));
            writeLine("</pre>");
        }
        int[] iArrCalcImageSize = calcImageSize(dimension);
        writeLine(String.format("<img src=\"%s\" width=\"%d\" height=\"%d\"></img>", strRelease, Integer.valueOf(iArrCalcImageSize[0]), Integer.valueOf(iArrCalcImageSize[1])));
        writeDivider();
    }

    public BitmapAssembler(MemoryConfig memoryConfig, IAssembler iAssembler, BitmapReporter bitmapReporter) {
        super(iAssembler);
        this.mBitmapRecords = new LinkedList();
        this.mBitmapReporter = bitmapReporter;
        this.mMemoryConfig = memoryConfig;
        writeLine("<div class=\"bitmap_h2\" ><h1 align=\"center\">2、Bitmap</h1></div>");
    }
}
