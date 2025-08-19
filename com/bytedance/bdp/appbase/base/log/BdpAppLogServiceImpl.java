package com.bytedance.bdp.appbase.base.log;

import X.C19724411zb;
import X.C1HCJ;
import X.C1HCQ;
import X.C1HCS;
import X.C2268761DkN;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpAppLogServiceImpl;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes48.dex */
public class BdpAppLogServiceImpl implements BdpAppLogService {
    public static int c = 0;
    public static boolean d = true;
    public static String e = "";
    public static final BdpHandler f;
    public static final AtomicReference<StringBuilder> g;
    public C2268761DkN a;
    public final C19724411zb b = new ThreadLocal<Integer>() { // from class: X.11zb
        @Override // java.lang.ThreadLocal
        public final Integer initialValue() {
            return Integer.valueOf(Process.myTid());
        }
    };

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final boolean isLocalTest() {
        return "local_test".equals(LIZLLL());
    }

    public static BdpLogService LJ() {
        BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
        bdpLogService.isEnabled(d);
        return bdpLogService;
    }

    public static boolean LJFF() {
        if (!BdpManager.getInst().isDebugMode() && !"local_test".equals(LIZLLL())) {
            return false;
        }
        return true;
    }

    static {
        BdpHandler bdpHandler = new BdpHandler(HandlerThreadUtil.getDefaultHandlerThread().getLooper());
        QmiHandler.setName2(bdpHandler, "BdpAppLogServiceImpl_<clinit>_DEFAULT_HANDLER");
        f = bdpHandler;
        g = new AtomicReference<>(new StringBuilder());
    }

    public static String LIZLLL() {
        if (TextUtils.isEmpty(e)) {
            e = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getChannel();
        }
        return e;
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void flush() {
        if (BlockALog.getBlockALogDur() > 0) {
            BdpTask.Builder builderNewBuilder = BlockALog.LJII.newBuilder();
            builderNewBuilder.runnable(AFLambdaS307S0000000_11.get$arr$(184));
            builderNewBuilder.start();
            return;
        }
        LJI(new Runnable() { // from class: X.1HCR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppLogServiceImpl.LJ().flush();
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void updateBdpLogEnabled(boolean z) {
        d = z;
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final List<String> getBdpLoggerFiles(long j) {
        return LJ().getALogFiles(j);
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void printStacktrace(Throwable th) {
        if (LJFF()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static Object[] LIZ(Object... objArr) {
        int length;
        if (objArr != null && (length = objArr.length) > 0) {
            int i = 0;
            do {
                Object obj = objArr[i];
                if (!(obj instanceof String) && !(obj instanceof Throwable)) {
                    objArr[i] = String.valueOf(obj);
                }
                i++;
            } while (i < length);
        }
        return objArr;
    }

    public static String LIZJ(String str) {
        if (str == null) {
            return "tma";
        }
        if (!str.startsWith("tma_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tma_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1DkN] */
    public final void LJI(Runnable runnable) {
        if (this.a == null) {
            this.a = new BdpPoolUtils.BdpTaskQueueProxy() { // from class: X.1DkN
                @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils.BdpTaskQueueProxy
                public final long getWaitingMs() {
                    return 1L;
                }

                @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils.BdpTaskQueueProxy
                public final void onExecute(Runnable runnable2) {
                    BdpAppLogServiceImpl.f.post(runnable2);
                }
            };
        }
        offerTask(runnable);
    }

    public static String LIZIZ(Object[] objArr) {
        String strValueOf;
        int lineNumber;
        String methodName;
        String fileName;
        StackTraceElement stackTraceElement;
        StringBuilder andSet = g.getAndSet(null);
        if (andSet == null) {
            andSet = new StringBuilder();
        } else {
            andSet.setLength(0);
        }
        if (BdpManager.getInst().isDebugMode()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 3 && (stackTraceElement = stackTrace[3]) != null) {
                methodName = stackTraceElement.getMethodName();
                lineNumber = stackTraceElement.getLineNumber();
                fileName = stackTraceElement.getFileName();
            } else {
                lineNumber = -1;
                methodName = "unknown";
                fileName = "";
            }
            andSet.append(fileName);
            andSet.append(" (");
            if (c <= 0) {
                c = Process.myPid();
            }
            andSet.append(c);
            andSet.append(") [");
            andSet.append(methodName);
            andSet.append(':');
            andSet.append(lineNumber);
            andSet.append(']');
        }
        for (Object obj : objArr) {
            andSet.append(' ');
            if (obj instanceof Throwable) {
                strValueOf = Log.getStackTraceString((Throwable) obj);
            } else {
                strValueOf = String.valueOf(obj);
            }
            if (!DebugUtil.debug() && andSet.length() + strValueOf.length() > 4096) {
                andSet.append((CharSequence) strValueOf, 0, Math.min(strValueOf.length(), Math.max(0, 4096 - andSet.length())));
                return andSet.toString();
            }
            andSet.append(strValueOf);
        }
        String string = andSet.toString();
        if (andSet.length() > 0 && andSet.length() <= 4096) {
            g.set(andSet);
        }
        return string;
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void d(String str, Object... objArr) {
        if (LJFF()) {
            String strLIZJ = LIZJ(str);
            String strLIZIZ = LIZIZ(objArr);
            LJII(strLIZIZ, new C1HCS() { // from class: X.1HCW
                @Override // X.C1HCS
                public final void LIZ() {
                }
            });
            LJ().d(strLIZJ, strLIZIZ);
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void e(final String str, final Object... objArr) {
        LIZ(objArr);
        final C1HCJ c1hcj = new C1HCJ(this);
        if (LJFF()) {
            String strLIZJ = LIZJ(str);
            String strLIZIZ = LIZIZ(objArr);
            c1hcj.LIZJ = strLIZJ;
            c1hcj.LIZLLL = strLIZIZ;
            LJII(strLIZIZ, new C1HCS() { // from class: X.1HCV
                @Override // X.C1HCS
                public final void LIZ() {
                }
            });
        }
        if (BlockALog.getBlockALogDur() > 0) {
            BlockALog.LIZIZ(new C1HCQ(6, str, c1hcj, objArr));
        } else {
            LJI(new Runnable() { // from class: X.1HCN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ2 = c1hcj.LIZJ;
                    if (strLIZJ2 == null) {
                        strLIZJ2 = BdpAppLogServiceImpl.LIZJ(str);
                    }
                    String strLIZIZ2 = c1hcj.LIZLLL;
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = BdpAppLogServiceImpl.LIZIZ(objArr);
                    }
                    BdpLogService bdpLogServiceLJ = BdpAppLogServiceImpl.LJ();
                    C1HCJ c1hcj2 = c1hcj;
                    bdpLogServiceLJ.writeAsyncLog(6, strLIZJ2, strLIZIZ2, c1hcj2.LIZ, c1hcj2.LIZIZ);
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void i(final String str, final Object... objArr) {
        LIZ(objArr);
        final C1HCJ c1hcj = new C1HCJ(this);
        if (LJFF()) {
            String strLIZJ = LIZJ(str);
            String strLIZIZ = LIZIZ(objArr);
            c1hcj.LIZJ = strLIZJ;
            c1hcj.LIZLLL = strLIZIZ;
            LJII(strLIZIZ, new C1HCS() { // from class: X.1HCY
                @Override // X.C1HCS
                public final void LIZ() {
                }
            });
        }
        if (BlockALog.getBlockALogDur() > 0) {
            BlockALog.LIZIZ(new C1HCQ(4, str, c1hcj, objArr));
        } else {
            LJI(new Runnable() { // from class: X.1HCP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ2 = c1hcj.LIZJ;
                    if (strLIZJ2 == null) {
                        strLIZJ2 = BdpAppLogServiceImpl.LIZJ(str);
                    }
                    String strLIZIZ2 = c1hcj.LIZLLL;
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = BdpAppLogServiceImpl.LIZIZ(objArr);
                    }
                    BdpLogService bdpLogServiceLJ = BdpAppLogServiceImpl.LJ();
                    C1HCJ c1hcj2 = c1hcj;
                    bdpLogServiceLJ.writeAsyncLog(4, strLIZJ2, strLIZIZ2, c1hcj2.LIZ, c1hcj2.LIZIZ);
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void w(final String str, final Object... objArr) {
        LIZ(objArr);
        final C1HCJ c1hcj = new C1HCJ(this);
        if (LJFF()) {
            String strLIZJ = LIZJ(str);
            String strLIZIZ = LIZIZ(objArr);
            c1hcj.LIZJ = strLIZJ;
            c1hcj.LIZLLL = strLIZIZ;
            LJII(strLIZIZ, new C1HCS() { // from class: X.1HCX
                @Override // X.C1HCS
                public final void LIZ() {
                }
            });
        }
        if (BlockALog.getBlockALogDur() > 0) {
            BlockALog.LIZIZ(new C1HCQ(5, str, c1hcj, objArr));
        } else {
            LJI(new Runnable() { // from class: X.1HCO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ2 = c1hcj.LIZJ;
                    if (strLIZJ2 == null) {
                        strLIZJ2 = BdpAppLogServiceImpl.LIZJ(str);
                    }
                    String strLIZIZ2 = c1hcj.LIZLLL;
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = BdpAppLogServiceImpl.LIZIZ(objArr);
                    }
                    BdpLogService bdpLogServiceLJ = BdpAppLogServiceImpl.LJ();
                    C1HCJ c1hcj2 = c1hcj;
                    bdpLogServiceLJ.writeAsyncLog(5, strLIZJ2, strLIZIZ2, c1hcj2.LIZ, c1hcj2.LIZIZ);
                }
            });
        }
    }

    public static void LJII(String str, C1HCS c1hcs) {
        int length = str.length();
        if (length <= 3800) {
            c1hcs.LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<continue_");
        sb.append((System.nanoTime() / 100) % 100000);
        sb.append(">");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = new StringBuilder((strRelease.length() * 2) + 3800);
        ArrayList arrayList = new ArrayList((length / 3800) + 1);
        int i = 0;
        do {
            sb2.setLength(0);
            if (i > 0) {
                sb2.append(strRelease);
            }
            int i2 = i + 3800;
            if (i2 >= length) {
                sb2.append((CharSequence) str, i, length);
            } else {
                sb2.append((CharSequence) str, i, i2);
                sb2.append(strRelease);
            }
            arrayList.add(sb2.toString());
            i = i2;
        } while (i < length);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
            c1hcs.LIZ();
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void logOrThrow(final String str, final Object... objArr) {
        LIZ(objArr);
        final C1HCJ c1hcj = new C1HCJ(this);
        if (LJFF()) {
            String strLIZJ = LIZJ(str);
            String strLIZIZ = LIZIZ(objArr);
            c1hcj.LIZJ = strLIZJ;
            c1hcj.LIZLLL = strLIZIZ;
            LJII(strLIZIZ, new C1HCS() { // from class: X.1HCU
                @Override // X.C1HCS
                public final void LIZ() {
                }
            });
        }
        if (BlockALog.getBlockALogDur() > 0) {
            BlockALog.LIZIZ(new C1HCQ(6, str, c1hcj, objArr));
        } else {
            LJI(new Runnable() { // from class: X.1HCM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ2 = c1hcj.LIZJ;
                    if (strLIZJ2 == null) {
                        strLIZJ2 = BdpAppLogServiceImpl.LIZJ(str);
                    }
                    String strLIZIZ2 = c1hcj.LIZLLL;
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = BdpAppLogServiceImpl.LIZIZ(objArr);
                    }
                    BdpLogService bdpLogServiceLJ = BdpAppLogServiceImpl.LJ();
                    C1HCJ c1hcj2 = c1hcj;
                    bdpLogServiceLJ.writeAsyncLog(6, strLIZJ2, strLIZIZ2, c1hcj2.LIZ, c1hcj2.LIZIZ);
                }
            });
        }
        if (isLocalTest() && objArr != null && objArr.length > 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new RuntimeException(th);
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.base.log.BdpAppLogService
    public final void logOrToast(final String str, final Object... objArr) {
        LIZ(objArr);
        final C1HCJ c1hcj = new C1HCJ(this);
        boolean zLJFF = LJFF();
        if (zLJFF) {
            String strLIZJ = LIZJ(str);
            String strLIZIZ = LIZIZ(objArr);
            c1hcj.LIZJ = strLIZJ;
            c1hcj.LIZLLL = strLIZIZ;
            LJII(strLIZIZ, new C1HCS() { // from class: X.1HCT
                @Override // X.C1HCS
                public final void LIZ() {
                }
            });
        }
        if (BlockALog.getBlockALogDur() > 0) {
            BlockALog.LIZIZ(new C1HCQ(6, str, c1hcj, objArr));
        } else {
            LJI(new Runnable() { // from class: X.1HCL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ2 = c1hcj.LIZJ;
                    if (strLIZJ2 == null) {
                        strLIZJ2 = BdpAppLogServiceImpl.LIZJ(str);
                    }
                    String strLIZIZ2 = c1hcj.LIZLLL;
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = BdpAppLogServiceImpl.LIZIZ(objArr);
                    }
                    BdpLogService bdpLogServiceLJ = BdpAppLogServiceImpl.LJ();
                    C1HCJ c1hcj2 = c1hcj;
                    bdpLogServiceLJ.writeAsyncLog(6, strLIZJ2, strLIZIZ2, c1hcj2.LIZ, c1hcj2.LIZIZ);
                }
            });
        }
        if (zLJFF) {
            String strLIZIZ2 = c1hcj.LIZLLL;
            if (strLIZIZ2 == null) {
                strLIZIZ2 = LIZIZ(objArr);
            }
            c1hcj.LIZLLL = strLIZIZ2;
            ToastUtils.INSTANCE.showToast(BdpBaseApp.getApplication(), c1hcj.LIZLLL, 1);
        }
    }
}
