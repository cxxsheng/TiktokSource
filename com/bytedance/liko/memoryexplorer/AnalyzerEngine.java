package com.bytedance.liko.memoryexplorer;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.AnalyzerEngine;
import com.bytedance.liko.memoryexplorer.analyse.BigObjectAnalyser;
import com.bytedance.liko.memoryexplorer.analyse.BitmapAnalyser;
import com.bytedance.liko.memoryexplorer.analyse.LeakAnalyser;
import com.bytedance.liko.memoryexplorer.analyse.ObjectInstanceAnalyser;
import com.bytedance.liko.memoryexplorer.android.AndroidOS;
import com.bytedance.liko.memoryexplorer.assemble.HtmlAssembler;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.upload.AnalysisUploader;
import com.bytedance.liko.memoryexplorer.util.FileUtils;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.util.HashMap;
import org.eclipse.mat.json.JSONObject;
import org.eclipse.mat.parser.internal.SnapshotFactory;
import org.eclipse.mat.parser.internal.util.ParserRegistry;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.util.ConsoleProgressListener;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes21.dex */
public class AnalyzerEngine {
    private void deleteLeftFiles() {
        File[] fileArrListFiles = FileUtils.getHeapDumpDir().listFiles(new FileFilter() { // from class: X.0jiu
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return AnalyzerEngine.lambda$deleteLeftFiles$0(file);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static /* synthetic */ boolean lambda$deleteLeftFiles$0(File file) {
        return file.getName().endsWith(".index");
    }

    public static /* synthetic */ boolean lambda$deleteLeftFiles$1(File file) {
        return file.getName().endsWith(".index");
    }

    private void deleteLeftFiles(File file) {
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.0jit
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return AnalyzerEngine.lambda$deleteLeftFiles$1(file2);
            }
        });
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public boolean start(AnalyzerArgs analyzerArgs) throws FileNotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (analyzerArgs != null) {
            FileUtils.setProjectDir(analyzerArgs.projectDir);
            FileUtils.clearHeapDumpDir();
            JSONObject json = FileUtils.readJson(analyzerArgs.jsonConfigFile);
            System.out.println(json.toString());
            MemoryConfig.initJsonConfig(json.toString());
            try {
                runAnalysis(analyzerArgs, MemoryConfig.getMemoryConfig());
                Logger.i("Memory Explorer succeed in %ds: please check with file://%s", Long.valueOf((System.currentTimeMillis() - jCurrentTimeMillis) / 1000), FileUtils.getReportDir().getAbsolutePath());
                return true;
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.ana", "st", "java/lang/RuntimeException", ProfileManager.VERSION);
                Logger.i("The analysis failed, please try it again", new Object[0]);
                return true;
            }
        }
        throw new IllegalArgumentException("AnalyzerArgs is null, please check!");
    }

    private void runAnalysis(AnalyzerArgs analyzerArgs, MemoryConfig memoryConfig) throws FileNotFoundException {
        ConsoleProgressListener consoleProgressListener = new ConsoleProgressListener(System.out);
        ISnapshot iSnapshotOpenHprof = openHprof(analyzerArgs.hprofFile, consoleProgressListener);
        if (iSnapshotOpenHprof != null) {
            System.out.println(iSnapshotOpenHprof.getSnapshotInfo());
            AndroidOS.parse(iSnapshotOpenHprof);
            ExplorerAnalysisResult explorerAnalysisResult = new ExplorerAnalysisResult();
            analysisHprof(memoryConfig, iSnapshotOpenHprof, consoleProgressListener, explorerAnalysisResult);
            AnalysisUploader.uploadAnalysis(memoryConfig, explorerAnalysisResult);
            deleteLeftFiles();
            return;
        }
        throw new RuntimeException("The analysis failed, please try it again");
    }

    private ISnapshot openHprof(File file, IProgressListener iProgressListener) throws FileNotFoundException {
        if (file.exists()) {
            if (file.length() != 0) {
                Logger.i("opening hprof, the path is %s", file.getAbsolutePath());
                try {
                    return new SnapshotFactory().openSnapshot(file, new HashMap(), iProgressListener);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.ana", "ophp", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            throw new IllegalStateException(String.format("%s length is 0, please check if your app is debuggable", file.getAbsolutePath()));
        }
        throw new FileNotFoundException(String.format("%s file not found!", file.getAbsolutePath()));
    }

    public void runAnalysis(File file, MemoryConfig memoryConfig) throws FileNotFoundException {
        FileUtils.setProjectDir(file.getAbsoluteFile().getParentFile());
        FileUtils.clearHeapDumpDir();
        ConsoleProgressListener consoleProgressListener = new ConsoleProgressListener(System.out);
        ISnapshot iSnapshotOpenHprof = openHprof(file, consoleProgressListener);
        if (iSnapshotOpenHprof != null) {
            System.out.println(iSnapshotOpenHprof.getSnapshotInfo());
            AndroidOS.parse(iSnapshotOpenHprof);
            ExplorerAnalysisResult explorerAnalysisResult = new ExplorerAnalysisResult();
            analysisHprof(memoryConfig, iSnapshotOpenHprof, consoleProgressListener, explorerAnalysisResult);
            AnalysisUploader.uploadAnalysis(memoryConfig, explorerAnalysisResult);
            deleteLeftFiles(file.getAbsoluteFile().getParentFile());
            if (MemoryConfig.getMemoryConfig().deleteDumpFile) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete:");
                sb.append(file.getAbsolutePath());
                Logger.i(StringBuilderCache.release(sb), new Object[0]);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            return;
        }
        throw new RuntimeException("The analysis failed, please try it again");
    }

    public boolean start(File file, File file2, File file3) {
        return start(new AnalyzerArgs(file, file2, file3));
    }

    private void analysisHprof(MemoryConfig memoryConfig, ISnapshot iSnapshot, IProgressListener iProgressListener, ExplorerAnalysisResult explorerAnalysisResult) {
        ParserRegistry.allParsers().clear();
        boolean zEquals = memoryConfig.channel.equals("local_test");
        HtmlAssembler htmlAssembler = null;
        if (zEquals) {
            try {
                HtmlAssembler htmlAssembler2 = new HtmlAssembler();
                try {
                    htmlAssembler2.onStart();
                    htmlAssembler = htmlAssembler2;
                } catch (Throwable th) {
                    th = th;
                    htmlAssembler = htmlAssembler2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.lik1.mem2.ana", "anahp", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        Logger.i("analysisHprof Throwable：%s", th.toString());
                        if (zEquals) {
                        } else {
                            return;
                        }
                    } finally {
                        if (zEquals) {
                            htmlAssembler.onFinish();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        new LeakAnalyser(memoryConfig, htmlAssembler, explorerAnalysisResult).analysis(iSnapshot, iProgressListener);
        if (memoryConfig.supportBitmapAnalysis) {
            Logger.i("start BitmapAnalyser", new Object[0]);
            new BitmapAnalyser(memoryConfig, htmlAssembler, explorerAnalysisResult).analysis(iSnapshot, iProgressListener);
        }
        new BigObjectAnalyser(memoryConfig, htmlAssembler, explorerAnalysisResult).analysis(iSnapshot, iProgressListener);
        new ObjectInstanceAnalyser(memoryConfig, htmlAssembler, explorerAnalysisResult).analysis(iSnapshot, iProgressListener);
        iSnapshot.dispose();
    }
}
