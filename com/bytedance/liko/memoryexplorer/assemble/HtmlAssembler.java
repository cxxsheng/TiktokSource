package com.bytedance.liko.memoryexplorer.assemble;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.HprofDumper;
import com.bytedance.liko.memoryexplorer.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes21.dex */
public class HtmlAssembler implements IAssembler<String> {
    public static DateFormat TIME_FORMATTER;
    public BufferedWriter mAssembleWriter;
    public volatile boolean mIsHeaderWrote;

    public HtmlAssembler() {
        TIME_FORMATTER = new SimpleDateFormat(HprofDumper.sDate);
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onFinish() {
        onAssemble("</body></html>");
        FileUtils.closeQuietly(this.mAssembleWriter);
    }

    public static String getCssStyle() throws IOException {
        InputStream resourceAsStream = null;
        try {
            try {
                resourceAsStream = HtmlAssembler.class.getClassLoader().getResourceAsStream("report.css");
                return FileUtils.read(resourceAsStream);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.ass18.HtmlAssembler", "getCssStyle", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                FileUtils.closeQuietly(resourceAsStream);
                return "";
            }
        } finally {
            FileUtils.closeQuietly(resourceAsStream);
        }
    }

    public File generateReportFile() throws IOException {
        File reportDir = FileUtils.getReportDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liko-memory-explorer-report-");
        sb.append(TIME_FORMATTER.format(new Date()));
        sb.append(".html");
        File file = new File(reportDir, StringBuilderCache.release(sb));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return file;
        }
        file.createNewFile();
        return file;
    }

    public void onStart() throws IOException {
        try {
            this.mAssembleWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(generateReportFile()), "UTF-8"));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.ass18.HtmlAssembler", "ost", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        writeHtmlHeadersIfNeed();
    }

    public void writeHtmlHeadersIfNeed() throws IOException {
        if (this.mIsHeaderWrote) {
            return;
        }
        this.mIsHeaderWrote = true;
        onAssemble("<!DOCTYPE html>");
        onAssemble("<html>");
        onAssemble("<head>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("    ");
        sb.append(getCssStyle());
        onAssemble(StringBuilderCache.release(sb));
        onAssemble("    <meta charset=\"utf-8\">");
        onAssemble("    <title>Hprof Analysis Report</title>");
        onAssemble("</head>");
        onAssemble("<body>");
    }

    @Override // com.bytedance.liko.memoryexplorer.assemble.IAssembler
    public void onAssemble(String str) throws IOException {
        BufferedWriter bufferedWriter = this.mAssembleWriter;
        if (bufferedWriter != null) {
            try {
                bufferedWriter.write(str);
                this.mAssembleWriter.write("\n");
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.ass18.HtmlAssembler", "onAssemble", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
