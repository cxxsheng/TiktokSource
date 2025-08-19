package com.ss.android.ugc.aweme.dsp.luna.install.session;

import X.C12OY;
import X.C12PB;
import X.C12PO;
import X.C5621020y;
import X.C684750Qmk;
import android.content.IntentSender;
import android.content.pm.PackageInstaller;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS87S0100100_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class LunaInstallSessionManager extends AbsDownloadListener {
    public static final LunaInstallSessionManager a = new LunaInstallSessionManager();
    public static final List<Pair<Long, Integer>> b = Collections.synchronizedList(new ArrayList());
    public static C12PB c;
    public static final int d;
    public static TransmitThreadPoolExecutor e;
    public static ThreadPoolExecutor f;
    public static volatile boolean g;
    public static final Object h;

    public final void LIZLLL() throws JSONException, IOException {
        Pair pairLIZJ = LIZJ();
        c = new C12PB(((Number) pairLIZJ.getFirst()).intValue(), (PackageInstaller.Session) pairLIZJ.getSecond());
    }

    static {
        Pair pairLIZJ = LIZJ();
        c = new C12PB(((Number) pairLIZJ.getFirst()).intValue(), (PackageInstaller.Session) pairLIZJ.getSecond());
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() / 2;
        if (iAvailableProcessors == 0) {
            iAvailableProcessors = 6;
        }
        d = iAvailableProcessors;
        e = new TransmitThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        h = new Object();
    }

    public static Pair LIZJ() throws JSONException, IOException {
        b.clear();
        PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        PackageInstaller packageInstaller = appContextManager.getApplicationContext().getPackageManager().getPackageInstaller();
        Intrinsics.checkNotNullExpressionValue(packageInstaller, "getPackageInstaller(...)");
        C5621020y c5621020y = C5621020y.LJ;
        int iIntValue = c5621020y.LIZJ().intValue();
        if (iIntValue != 0) {
            try {
                C12PO c12po = C12PO.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SessionInstall, abandonSession:");
                sb.append(iIntValue);
                c12po.d(StringBuilderCache.release(sb), null);
                appContextManager.getApplicationContext().getPackageManager().getPackageInstaller().abandonSession(iIntValue);
                c5621020y.LJ(0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.LunaInstallSessionManager", "abandonLastSession", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        int iCreateSession = packageInstaller.createSession(sessionParams);
        C12PO c12po2 = C12PO.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SessionInstall-Manager,SessionInstall, createSession:");
        sb2.append(iCreateSession);
        c12po2.d(StringBuilderCache.release(sb2), null);
        C5621020y.LJ.LJ(Integer.valueOf(iCreateSession));
        return TuplesKt.to(Integer.valueOf(iCreateSession), packageInstaller.openSession(iCreateSession));
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException, IOException {
        super.onCanceled(downloadInfo);
        if (!e.isShutdown()) {
            e.shutdownNow();
            ThreadPoolExecutor threadPoolExecutor = f;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdownNow();
            }
            LIZLLL();
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        super.onStart(downloadInfo);
        if (e.isShutdown()) {
            int i = d;
            e = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
        super.onSuccessed(downloadInfo);
        int i = d;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        if (!e.isShutdown()) {
            e.getQueue().clear();
            e.shutdown();
            while (!e.isTerminated()) {
            }
            C12PO c12po = C12PO.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SessionInstall-Manager,session");
            sb.append(c.LIZ);
            sb.append(" 分块写入线程完成,blockSize: ");
            sb.append(b.size());
            c12po.d(StringBuilderCache.release(sb), null);
            if (downloadInfo != null) {
                LunaInstallSessionManager lunaInstallSessionManager = a;
                long totalBytes = downloadInfo.getTotalBytes();
                lunaInstallSessionManager.getClass();
                LJ(c.LIZIZ, transmitThreadPoolExecutor, new File(downloadInfo.getSavePath(), downloadInfo.getName()), LIZIZ(totalBytes));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    public static List LIZIZ(long j) {
        ArrayList<Pair> arrayListEmptyList;
        List<Pair<Long, Integer>> receivedBlocks = b;
        Intrinsics.checkNotNullExpressionValue(receivedBlocks, "receivedBlocks");
        if (receivedBlocks.isEmpty()) {
            arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(receivedBlocks, new Comparator() { // from class: X.02Bs
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t2).getFirst(), (Long) ((Pair) t3).getFirst());
                }
            });
            ArrayList arrayList = new ArrayList();
            Pair pair = (Pair) listSortedWith.get(0);
            long jLongValue = ((Number) pair.getFirst()).longValue();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            int size = listSortedWith.size();
            for (int i = 1; i < size; i++) {
                Pair pair2 = (Pair) listSortedWith.get(i);
                long jLongValue2 = ((Number) pair2.getFirst()).longValue();
                int iIntValue2 = ((Number) pair2.getSecond()).intValue();
                long j2 = iIntValue + jLongValue;
                if (jLongValue2 <= j2) {
                    iIntValue = (int) (Math.max(j2, jLongValue2 + iIntValue2) - jLongValue);
                } else {
                    arrayList.add(TuplesKt.to(Long.valueOf(jLongValue), Integer.valueOf(iIntValue)));
                    iIntValue = iIntValue2;
                    jLongValue = jLongValue2;
                }
            }
            arrayList.add(TuplesKt.to(Long.valueOf(jLongValue), Integer.valueOf(iIntValue)));
            arrayListEmptyList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (Pair pair3 : arrayListEmptyList) {
            long jLongValue3 = ((Number) pair3.getFirst()).longValue();
            int iIntValue3 = ((Number) pair3.getSecond()).intValue();
            if (jLongValue3 > j3) {
                arrayList2.add(TuplesKt.to(Long.valueOf(j3), Integer.valueOf((int) (jLongValue3 - j3))));
            }
            j3 = iIntValue3 + jLongValue3;
        }
        if (j3 < j) {
            arrayList2.add(TuplesKt.to(Long.valueOf(j3), Integer.valueOf((int) (j - j3))));
        }
        return arrayList2;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException, IOException {
        super.onFailed(downloadInfo, baseException);
        if (!e.isShutdown()) {
            e.shutdownNow();
            ThreadPoolExecutor threadPoolExecutor = f;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdownNow();
            }
            LIZLLL();
        }
    }

    public final void LIZ(IntentSender sender, File downloadFile, long j) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(downloadFile, "downloadFile");
        int i = d;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        if (!e.isShutdown()) {
            e.getQueue().clear();
            e.shutdown();
        }
        while (!e.isTerminated()) {
        }
        LJ(c.LIZIZ, transmitThreadPoolExecutor, downloadFile, LIZIZ(j));
        c.LIZIZ.commit(sender);
        c.LIZIZ.close();
        C5621020y.LJ.LJ(0);
        if (C684750Qmk.LIZ().LJIIIIZZ() || C12OY.LIZ().LIZ()) {
            LIZLLL();
            AwemeAdRankUtilsKt.LIZJ(new ALambdaS87S0100100_39(downloadFile, j, 0));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener
    public final void onReceiveSegmentData(DownloadInfo downloadInfo, final long j, byte[] bArr, final int i) {
        Integer numValueOf;
        Integer numValueOf2;
        super.onReceiveSegmentData(downloadInfo, j, bArr, i);
        final byte[] bArrCopyOfRange = null;
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        DownloadInfo downloadInfoLJFF = LunaDownloadUtils.LJFF();
        if (downloadInfoLJFF != null) {
            numValueOf2 = Integer.valueOf(downloadInfoLJFF.getId());
        } else {
            numValueOf2 = null;
        }
        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
            final PackageInstaller.Session session = c.LIZIZ;
            if (bArr != null) {
                bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(bArr, 0, i);
            }
            try {
                e.submit(new Runnable() { // from class: X.0jHI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        OutputStream outputStreamOpenWrite = session.openWrite("base", j, i);
                        outputStreamOpenWrite.write(bArrCopyOfRange);
                        session.fsync(outputStreamOpenWrite);
                        outputStreamOpenWrite.close();
                        LunaInstallSessionManager.b.add(TuplesKt.to(Long.valueOf(j), Integer.valueOf(i)));
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.LunaInstallSessionManager", "writeFileToSessionByData", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public static void LJ(final PackageInstaller.Session session, TransmitThreadPoolExecutor transmitThreadPoolExecutor, final File file, List list) {
        synchronized (h) {
            boolean z = false;
            while (g) {
                transmitThreadPoolExecutor.shutdownNow();
                h.wait();
                z = true;
            }
            if (z) {
                return;
            }
            g = true;
            f = transmitThreadPoolExecutor;
            C12PO c12po = C12PO.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SessionInstall-Manager,session");
            sb.append(c.LIZ);
            sb.append(" 文件写入线程开始,blockSize: ");
            sb.append(list.size());
            c12po.d(StringBuilderCache.release(sb), null);
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    final Pair pair = (Pair) it.next();
                    transmitThreadPoolExecutor.submit(new Runnable() { // from class: X.0jHH
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:43:0x00c9 A[Catch: all -> 0x00d2, TryCatch #2 {all -> 0x00d2, blocks: (B:41:0x00c4, B:43:0x00c9, B:44:0x00ce), top: B:50:0x00c4 }] */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws java.lang.Throwable {
                            /*
                                r18 = this;
                                java.lang.String r5 = "java/lang/Throwable"
                                java.lang.String r4 = "1"
                                java.lang.String r3 = "ru"
                                java.lang.String r2 = "c.s.a.u.aw.ds.lun.ins.ses.LunaInstallSessionManager$writeFileToSessionByFile$2$1"
                                r11 = 0
                                java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L96
                                r7 = r18
                                java.io.File r0 = r1     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L96
                                r6.<init>(r0)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L96
                                java.nio.channels.FileChannel r8 = r6.getChannel()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                kotlin.Pair<java.lang.Long, java.lang.Integer> r0 = r2     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                long r0 = r0.longValue()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                r8.position(r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                kotlin.Pair<java.lang.Long, java.lang.Integer> r0 = r2     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                int r9 = r0.intValue()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                android.content.pm.PackageInstaller$Session r12 = r3     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.String r13 = "base"
                                kotlin.Pair<java.lang.Long, java.lang.Integer> r0 = r2     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                long r14 = r0.longValue()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                kotlin.Pair<java.lang.Long, java.lang.Integer> r0 = r2     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                int r0 = r0.intValue()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                long r0 = (long) r0     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                                r16 = r0
                                java.io.OutputStream r8 = r12.openWrite(r13, r14, r16)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbe
                            L54:
                                if (r9 > 0) goto L57
                                goto L73
                            L57:
                                r0 = 8192(0x2000, float:1.14794E-41)
                                int r0 = java.lang.Math.min(r9, r0)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                int r10 = r6.read(r0)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                if (r10 <= 0) goto L57
                                byte[] r1 = java.util.Arrays.copyOf(r0, r10)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                java.lang.String r0 = "copyOf(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                r8.write(r1)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                int r9 = r9 - r10
                                goto L54
                            L73:
                                android.content.pm.PackageInstaller$Session r0 = r3     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                r0.fsync(r8)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                java.util.List<kotlin.Pair<java.lang.Long, java.lang.Integer>> r1 = com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager.b     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                kotlin.Pair<java.lang.Long, java.lang.Integer> r0 = r2     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                r1.add(r0)     // Catch: java.lang.Exception -> L8d java.lang.Throwable -> Lbc
                                if (r8 == 0) goto L84
                                r8.close()     // Catch: java.lang.Throwable -> Lb0
                            L84:
                                r6.close()     // Catch: java.lang.Throwable -> Lb0
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb0
                                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb0
                                return
                            L8d:
                                r1 = move-exception
                                goto L99
                            L8f:
                                r1 = move-exception
                                r8 = r11
                                goto L99
                            L92:
                                r1 = move-exception
                                r6 = r11
                                r8 = r11
                                goto Lc0
                            L96:
                                r1 = move-exception
                                r6 = r11
                                r8 = r11
                            L99:
                                java.lang.String r0 = "java/lang/Exception"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> Lbc
                                com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager r0 = com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager.a
                                if (r8 == 0) goto La5
                                r8.close()     // Catch: java.lang.Throwable -> Lb0
                            La5:
                                if (r6 == 0) goto Lac
                                r6.close()     // Catch: java.lang.Throwable -> Lb0
                                kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb0
                            Lac:
                                kotlin.Result.m1866constructorimpl(r11)     // Catch: java.lang.Throwable -> Lb0
                                return
                            Lb0:
                                r0 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                                java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                                kotlin.Result.m1866constructorimpl(r0)
                                return
                            Lbc:
                                r1 = move-exception
                                goto Lc0
                            Lbe:
                                r1 = move-exception
                                r8 = r11
                            Lc0:
                                com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager r0 = com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager.a
                                if (r8 == 0) goto Lc7
                                r8.close()     // Catch: java.lang.Throwable -> Ld2
                            Lc7:
                                if (r6 == 0) goto Lce
                                r6.close()     // Catch: java.lang.Throwable -> Ld2
                                kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Ld2
                            Lce:
                                kotlin.Result.m1866constructorimpl(r11)     // Catch: java.lang.Throwable -> Ld2
                                throw r1
                            Ld2:
                                r0 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                                java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                                kotlin.Result.m1866constructorimpl(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1278960jHH.run():void");
                        }
                    });
                }
                transmitThreadPoolExecutor.shutdown();
                C12PO c12po2 = C12PO.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SessionInstall-Manager,session");
                sb2.append(c.LIZ);
                sb2.append(" 文件写入线程结束,blockSize: ");
                sb2.append(list.size());
                c12po2.d(StringBuilderCache.release(sb2), null);
                try {
                    if (!transmitThreadPoolExecutor.awaitTermination(5L, TimeUnit.MINUTES)) {
                        c12po2.d("SessionInstall-Manager,线程池任务在 5 分钟内未完成", null);
                    }
                } catch (InterruptedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.ins.ses.LunaInstallSessionManager", "writeFileToSessionByFile", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                    C12PO c12po3 = C12PO.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SessionInstall-Manager,等待线程池任务完成时被中断: ");
                    sb3.append(e2.getMessage());
                    c12po3.d(StringBuilderCache.release(sb3), null);
                }
                Object obj = h;
                synchronized (obj) {
                    f = null;
                    g = false;
                    obj.notifyAll();
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.LunaInstallSessionManager", "writeFileToSessionByFile", "java/lang/Throwable", ProfileManager.VERSION);
                    transmitThreadPoolExecutor.shutdownNow();
                    session.abandon();
                    throw th;
                } catch (Throwable th2) {
                    Object obj2 = h;
                    synchronized (obj2) {
                        f = null;
                        g = false;
                        obj2.notifyAll();
                        throw th2;
                    }
                }
            }
        }
    }
}
