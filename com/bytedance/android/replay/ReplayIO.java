package com.bytedance.android.replay;

import X.InterfaceC851870XNe;
import android.app.Application;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReplayIO extends TransmitHandlerThread {
    public static final AtomicBoolean b;
    public static final Lazy c;
    public static File d;
    public static final SimpleDateFormat e;
    public static final ReplayIO f;
    public CallbackRunnable _d_p;

    public ReplayIO() {
        super("ReplayWriter");
    }

    public static boolean LIZLLL() {
        File fileLJFF = LJFF();
        if (fileLJFF == null || fileLJFF.getFreeSpace() <= 5242880) {
            return false;
        }
        return true;
    }

    static {
        ReplayIO replayIO = new ReplayIO();
        f = replayIO;
        b = new AtomicBoolean(false);
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(21));
        e = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS");
        ThreadMethodProxy.start(replayIO);
        LJFF();
    }

    public static File LJFF() {
        File file;
        File dataDir;
        String absolutePath;
        String strConcat;
        if (d == null) {
            try {
                Application application = ReplayContext.LIZ;
                if (application != null && (dataDir = ContextCompat.getDataDir(application)) != null && (absolutePath = dataDir.getAbsolutePath()) != null && (strConcat = absolutePath.concat("/files/replay/")) != null) {
                    file = new File(strConcat);
                } else {
                    file = null;
                }
                d = file;
            } catch (FileNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.rep2.rep11", "getRoot", "java/io/FileNotFoundException", ProfileManager.VERSION);
                ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", "ReplayIO getRoot failed");
            }
        }
        File file2 = d;
        if (file2 != null) {
            file2.mkdirs();
        }
        return d;
    }

    public static boolean LJ(InterfaceC851870XNe interfaceC851870XNe) {
        File fileLJFF = LJFF();
        if (fileLJFF != null) {
            File file = new File(fileLJFF, interfaceC851870XNe.getTag());
            if (!file.exists()) {
                file.mkdirs();
            }
            long jLIZIZ = interfaceC851870XNe.LIZIZ() * 1024 * 1024;
            int iLIZ = interfaceC851870XNe.LIZ();
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    List<File> listSortedWith = ArraysKt___ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: X.02QJ
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                        }
                    });
                    Iterator it = listSortedWith.iterator();
                    long length = 0;
                    while (it.hasNext()) {
                        length += ((File) it.next()).length();
                    }
                    if (listSortedWith.size() <= iLIZ && length <= jLIZIZ) {
                        return true;
                    }
                    ArrayList arrayList = new ArrayList();
                    int size = listSortedWith.size();
                    for (File file2 : listSortedWith) {
                        if (size < iLIZ && length <= jLIZIZ) {
                            break;
                        }
                        Intrinsics.checkNotNullExpressionValue(file2, "file");
                        arrayList.add(file2);
                        length -= file2.length();
                        size--;
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it2.next());
                    }
                }
                return true;
            } catch (SecurityException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.rep2.rep11", "checkFilesSize", "java/lang/SecurityException", ProfileManager.VERSION);
                Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Replay checkFiles failed because of ");
                sb.append(e2.getMessage());
                function3.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb));
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x025b A[Catch: Exception -> 0x0344, ErrnoException -> 0x0346, SecurityException -> 0x0348, IOException -> 0x034b, all -> 0x04c1, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a4 A[Catch: Exception -> 0x02e8, ErrnoException -> 0x02ed, SecurityException -> 0x02f3, IOException -> 0x02f9, all -> 0x04c1, TRY_LEAVE, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02dc A[Catch: Exception -> 0x02ea, ErrnoException -> 0x02ef, SecurityException -> 0x02f5, IOException -> 0x02fb, all -> 0x04c1, TRY_LEAVE, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x036b A[Catch: all -> 0x04c1, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c0 A[Catch: all -> 0x04c1, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0415 A[Catch: all -> 0x04c1, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0469 A[Catch: all -> 0x04c1, TryCatch #12 {all -> 0x04c1, blocks: (B:11:0x006f, B:13:0x0093, B:15:0x00a2, B:17:0x00c9, B:20:0x00db, B:22:0x00e5, B:24:0x00f4, B:26:0x011b, B:29:0x012d, B:47:0x0153, B:49:0x0160, B:56:0x016e, B:57:0x0172, B:58:0x0174, B:59:0x017a, B:96:0x0240, B:98:0x024b, B:107:0x025b, B:111:0x0274, B:112:0x0277, B:114:0x02a4, B:115:0x02af, B:200:0x035c, B:202:0x036b, B:203:0x0390, B:230:0x04ad, B:208:0x03b1, B:210:0x03c0, B:211:0x03e5, B:216:0x0406, B:218:0x0415, B:219:0x043a, B:224:0x045a, B:226:0x0469, B:227:0x048e, B:117:0x02dc, B:162:0x032c, B:163:0x032f, B:92:0x01d7, B:93:0x01e3, B:94:0x022b, B:95:0x022e, B:38:0x0145, B:39:0x0148), top: B:244:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x024b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C0XNS r21, X.InterfaceC851860XNd r22) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.replay.ReplayIO.LJI(X.0XNS, X.0XNd):void");
    }
}
