package com.bytedance.liko.memoryexplorer.analyse;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTraceTracker;
import com.bytedance.liko.memoryexplorer.android.AndroidOS;
import com.bytedance.liko.memoryexplorer.assemble.BitmapAssembler;
import com.bytedance.liko.memoryexplorer.assemble.BitmapPathAssembler;
import com.bytedance.liko.memoryexplorer.assemble.IAssembler;
import com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder;
import com.bytedance.liko.memoryexplorer.bitmap.HprofBitmapProvider;
import com.bytedance.liko.memoryexplorer.report.BitmapReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.CollectionsUtil;
import com.bytedance.liko.memoryexplorer.util.FileUtils;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.liko.memoryexplorer.util.MemorySizeFormat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Collection;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import org.eclipse.mat.parser.model.PrimitiveArrayImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class BitmapAnalyser implements HprofAnalyser {
    public static final String[] BITMAP_CLASS = {"android.graphics.Bitmap"};
    public final BitmapPathAssembler mBitmapPathAssembler;
    public final BitmapAssembler mHprofReport;
    public MemoryConfig mMemoryConfig;

    public static File getDumpImagesDir() {
        File reportDir = FileUtils.getReportDir();
        StringBuilder sb = StringBuilderCache.get();
        String str = File.separator;
        sb.append(str);
        sb.append("images");
        sb.append(str);
        File file = new File(reportDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private void dumpBitmap(ISnapshot iSnapshot, int i) throws Throwable {
        try {
            IObject object = iSnapshot.getObject(i);
            LeakTrace leakTraceFindLeakTrace = new LeakTraceTracker().findLeakTrace(iSnapshot, object, this.mMemoryConfig.excludedRefs);
            Logger.i(leakTraceFindLeakTrace.format(false), new Object[0]);
            String hexString = Long.toHexString(iSnapshot.mapIdToAddress(i));
            int iIntValue = ((Integer) object.resolveValue("mWidth")).intValue();
            int iIntValue2 = ((Integer) object.resolveValue("mHeight")).intValue();
            saveBitmapToPNG(leakTraceFindLeakTrace, hexString, iIntValue, iIntValue2, readBitmapBytes(object, iIntValue, iIntValue2, hexString));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.BitmapAnalyser", "dumpBitmap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void findBitmapPath(ISnapshot iSnapshot, IObject iObject) {
        try {
            int iIntValue = ((Integer) iObject.resolveValue("mWidth")).intValue();
            int iIntValue2 = ((Integer) iObject.resolveValue("mHeight")).intValue();
            if (iIntValue * iIntValue2 > this.mMemoryConfig.bitmapLatitude || iObject.getRetainedHeapSize() > this.mMemoryConfig.bitmapLatitude) {
                LeakTrace leakTraceFindLeakTrace = new LeakTraceTracker().findLeakTrace(iSnapshot, iObject, this.mMemoryConfig.excludedRefs);
                ExplorerAnalysisResult.ResultBitmapNode resultBitmapNode = new ExplorerAnalysisResult.ResultBitmapNode();
                resultBitmapNode.height = iIntValue2;
                resultBitmapNode.width = iIntValue;
                resultBitmapNode.url = "";
                this.mBitmapPathAssembler.onAssemble(new LeakInfo(leakTraceFindLeakTrace, resultBitmapNode));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.BitmapAnalyser", "findBitmapPath", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.liko.memoryexplorer.analyse.HprofAnalyser
    public void analysis(ISnapshot iSnapshot, IProgressListener iProgressListener) {
        FileUtils.clearDir(getDumpImagesDir());
        try {
            try {
                for (String str : BITMAP_CLASS) {
                    Collection<IClass> classesByName = iSnapshot.getClassesByName(str, false);
                    if (!CollectionsUtil.isEmpty(classesByName)) {
                        IClass next = classesByName.iterator().next();
                        int[] objectIds = next.getObjectIds();
                        long minRetainedSize = iSnapshot.getMinRetainedSize(objectIds, iProgressListener);
                        Logger.i("\n=================== BITMAP INSTANCE SUMMARY ================\n", new Object[0]);
                        Logger.i("Detected %d %s instances, retained size : %s \n", Integer.valueOf(objectIds.length), next.getName(), MemorySizeFormat.format(minRetainedSize));
                        for (int i = 0; i < objectIds.length; i++) {
                            IObject object = iSnapshot.getObject(objectIds[i]);
                            if (object != null) {
                                if (AndroidOS.SDK_INT < 26 && !"local_test".equals(this.mMemoryConfig.channel)) {
                                    if (object.getRetainedHeapSize() > this.mMemoryConfig.bitmapLatitude) {
                                        dumpBitmap(iSnapshot, objectIds[i]);
                                    }
                                } else {
                                    findBitmapPath(iSnapshot, object);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.BitmapAnalyser", "ana", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mHprofReport.onFinish();
        }
    }

    public BitmapAnalyser(MemoryConfig memoryConfig, IAssembler iAssembler, ExplorerAnalysisResult explorerAnalysisResult) {
        BitmapReporter bitmapReporter = new BitmapReporter(explorerAnalysisResult);
        this.mHprofReport = new BitmapAssembler(memoryConfig, iAssembler, bitmapReporter);
        this.mBitmapPathAssembler = new BitmapPathAssembler(memoryConfig, iAssembler, bitmapReporter);
        this.mMemoryConfig = memoryConfig;
    }

    public static byte[] readBitmapBytes(IObject iObject, int i, int i2, String str) {
        if (i2 > 0 && i > 0) {
            PrimitiveArrayImpl primitiveArrayImpl = (PrimitiveArrayImpl) iObject.resolveValue("mBuffer");
            if (primitiveArrayImpl == null) {
                return null;
            }
            return (byte[]) primitiveArrayImpl.getValueArray();
        }
        Logger.i("Bitmap address=%s has bad height %d or width %d!", str, Integer.valueOf(i2), Integer.valueOf(i));
        return null;
    }

    private void saveBitmapToPNG(LeakTrace leakTrace, String str, int i, int i2, byte[] bArr) throws Throwable {
        ImageOutputStream imageOutputStream;
        if (bArr == null) {
            return;
        }
        File dumpImagesDir = getDumpImagesDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bitmap_0x");
        sb.append(str);
        sb.append("_");
        sb.append(bArr.length);
        sb.append("_bytes.png");
        File file = new File(dumpImagesDir, StringBuilderCache.release(sb));
        HprofBitmapProvider hprofBitmapProvider = new HprofBitmapProvider(leakTrace, bArr, i, i2, file);
        BufferedImage bufferedImageDecode = BitmapDecoder.decode(hprofBitmapProvider);
        ImageOutputStream imageOutputStreamCreateImageOutputStream = null;
        try {
            ImageOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ImageWriter imageWriter = (ImageWriter) ImageIO.getImageWritersByFormatName("png").next();
                imageOutputStreamCreateImageOutputStream = ImageIO.createImageOutputStream(fileOutputStream);
                imageWriter.setOutput(imageOutputStreamCreateImageOutputStream);
                imageWriter.write(bufferedImageDecode);
                Logger.i("address = 0x%s, %d x %d, size= %s", str, Integer.valueOf(i), Integer.valueOf(i2), MemorySizeFormat.format(bArr.length));
                this.mHprofReport.onAssemble(hprofBitmapProvider);
                FileUtils.closeQuietly(fileOutputStream);
                FileUtils.closeQuietly(imageOutputStreamCreateImageOutputStream);
            } catch (Exception e) {
                e = e;
                imageOutputStream = imageOutputStreamCreateImageOutputStream;
                imageOutputStreamCreateImageOutputStream = fileOutputStream;
                try {
                    CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.BitmapAnalyser", "saveBitmapToPNG", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    FileUtils.closeQuietly(imageOutputStreamCreateImageOutputStream);
                    FileUtils.closeQuietly(imageOutputStream);
                } catch (Throwable th) {
                    th = th;
                    FileUtils.closeQuietly(imageOutputStreamCreateImageOutputStream);
                    FileUtils.closeQuietly(imageOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                imageOutputStream = imageOutputStreamCreateImageOutputStream;
                imageOutputStreamCreateImageOutputStream = fileOutputStream;
                FileUtils.closeQuietly(imageOutputStreamCreateImageOutputStream);
                FileUtils.closeQuietly(imageOutputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            imageOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            imageOutputStream = null;
        }
    }
}
