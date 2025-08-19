package com.ss.mediakit.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes49.dex */
public class AVMDLDNSParserBridge implements AVMDLDNSParserListener {
    public static boolean v2Usable = true;
    public String host;
    public String ipList;
    public boolean isFinish;
    public Lock lock = new ReentrantLock();
    public long handle = 0;

    public static native void _notifyParserResult(long j, String str, String str2, long j2, String str3);

    public static native void _notifyParserResultV2(long j, String str, String str2, long j2, String str3, int i);

    public boolean isFinish() {
        return this.isFinish;
    }

    public static /* synthetic */ String lambda$parserResult$1() {
        return String.format(Locale.US, "cache has expired need try call but not need listener", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$4() {
        return String.format(Locale.US, "----start release:%s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$6() {
        return String.format(Locale.US, "****end call release:%s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$5() {
        return String.format(Locale.US, "remove host:%s", this.host);
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.ipList;
            this.lock.unlock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("****get result:");
            sb.append(str);
            AVMDLLog.d("AVMDLDNSParserBridge", StringBuilderCache.release(sb));
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void release() {
        AVMDLLog.d("AVMDLDNSParserBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyk
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$release$4();
            }
        });
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d("AVMDLDNSParserBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyl
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$release$5();
                }
            });
            AVMDLDNSParser.getInstance().removeHost(this.host, this);
            AVMDLLog.d("AVMDLDNSParserBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyn
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$release$6();
                }
            });
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public static /* synthetic */ String lambda$parserResult$2(AVMDLDNSParserListener aVMDLDNSParserListener) {
        return String.format(Locale.US, "call add host to parser listener:%s", aVMDLDNSParserListener);
    }

    public static /* synthetic */ String lambda$parserResult$3(AVMDLDNSParserListener aVMDLDNSParserListener) {
        return String.format(Locale.US, "****call start end, listener:%s", aVMDLDNSParserListener);
    }

    public String getBackUp(String str) {
        String str2;
        AVMDLDNSInfo backUpIp;
        if (AVMDLDNSParser.getIntValue(5) == 1 && (backUpIp = IPCache.getInstance().getBackUpIp(str)) != null) {
            str2 = backUpIp.mIpList;
        } else {
            str2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("****get backup ip result:");
        sb.append(str2);
        AVMDLLog.d("AVMDLDNSParserBridge", StringBuilderCache.release(sb));
        return str2;
    }

    public static /* synthetic */ String lambda$parserResult$0(AVMDLDNSInfo aVMDLDNSInfo, long j) {
        return String.format(Locale.US, "get result from cache expiredT:%d curT:%d ", Long.valueOf(aVMDLDNSInfo.mExpiredTime), Long.valueOf(j));
    }

    public static /* synthetic */ String lambda$parserResult$8(String str, int i) {
        return String.format(Locale.US, "get backup ip, result:%s type:%d", str, Integer.valueOf(i));
    }

    public int start(long j, String str) {
        int i;
        if (v2Usable && (i = parserResult(j, str, 2, -1, -1)) > 0) {
            return i;
        }
        return parserResult(j, str, 1, -1, -1);
    }

    public void triggerRefresh(long j, String str, int i) {
        AVMDLDNSParser.getInstance().postDNSInfoRefreshMsg(str, i);
    }

    public static /* synthetic */ String lambda$parserResult$9(int i, String str, long j) {
        return String.format(Locale.US, "has finished not nedd cur completion code:%d result:%s expiredTime:%d", Integer.valueOf(i), str, Long.valueOf(j));
    }

    public int start(long j, String str, int i) {
        int i2;
        if (v2Usable && (i2 = parserResult(j, str, 2, i, -1)) > 0) {
            return i2;
        }
        return parserResult(j, str, 1, i, -1);
    }

    public static /* synthetic */ String lambda$parserResult$7(int i, boolean z, String str, int i2) {
        Locale locale = Locale.US;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i);
        if (z) {
            str = "null";
        }
        objArr[1] = str;
        objArr[2] = Integer.valueOf(i2);
        return String.format(locale, "receive completion code:%d result:%s type:%d", objArr);
    }

    public int start(long j, String str, int i, int i2) {
        int i3;
        if (v2Usable && (i3 = parserResult(j, str, 2, i, i2)) > 0) {
            return i3;
        }
        return parserResult(j, str, 1, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0091 A[Catch: UnsatisfiedLinkError -> 0x00f2, all -> 0x0143, TryCatch #0 {UnsatisfiedLinkError -> 0x00f2, blocks: (B:18:0x0089, B:20:0x0091, B:22:0x00be, B:23:0x00d6), top: B:42:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parserResult(long r25, java.lang.String r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLDNSParserBridge.parserResult(long, java.lang.String, int, int, int):int");
    }

    @Override // com.ss.mediakit.net.AVMDLDNSParserListener
    public void onCompletion(int i, String str, String str2, long j, String str3, int i2) {
        if (!this.isFinish && v2Usable) {
            parserResult(i, str, str2, j, str3, i2, 2);
        }
        if (!this.isFinish) {
            parserResult(i, str, str2, j, str3, i2, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parserResult(final int r16, java.lang.String r17, java.lang.String r18, long r19, java.lang.String r21, int r22, int r23) {
        /*
            r15 = this;
            r14 = r22
            r11 = r19
            r2 = r18
            java.lang.String r6 = "AVMDLDNSParserBridge"
            java.util.concurrent.locks.Lock r0 = r15.lock
            r0.lock()
            r5 = 0
            boolean r0 = r15.isFinish     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            r1 = 1
            r4 = r16
            if (r0 != 0) goto L7b
            boolean r0 = com.ss.mediakit.medialoader.AVMDLLog.isLogLevelEnabled(r1)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            if (r0 == 0) goto L27
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            X.1Hyd r0 = new X.1Hyd     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            r0.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            com.ss.mediakit.medialoader.AVMDLLog.d(r6, r0)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            r3 = 0
            r9 = r17
            if (r0 == 0) goto L5d
            r0 = 5
            int r0 = com.ss.mediakit.net.AVMDLDNSParser.getIntValue(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            if (r0 != r1) goto L5d
            java.lang.String r0 = "pare result is null, try get backupip"
            com.ss.mediakit.medialoader.AVMDLLog.d(r6, r0)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            com.ss.mediakit.net.IPCache r0 = com.ss.mediakit.net.IPCache.getInstance()     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            com.ss.mediakit.net.AVMDLDNSInfo r0 = r0.getBackUpIp(r9)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            if (r0 == 0) goto L5d
            java.lang.String r2 = r0.mIpList     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            int r14 = r0.mType     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            boolean r0 = com.ss.mediakit.medialoader.AVMDLLog.isLogLevelEnabled(r1)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            if (r0 == 0) goto L59
            X.1Hyf r0 = new X.1Hyf     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            r0.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            com.ss.mediakit.medialoader.AVMDLLog.d(r6, r0)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
        L59:
            r10 = r2
            r11 = 0
            goto L5e
        L5d:
            r10 = r2
        L5e:
            r15.ipList = r2     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            r15.isFinish = r1     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            long r7 = r15.handle     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 == 0) goto La5
            r0 = 2
            r2 = r23
            r13 = r21
            if (r2 != r0) goto L75
            com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable = r1     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            _notifyParserResultV2(r7, r9, r10, r11, r13, r14)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            goto La5
        L75:
            com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable = r5     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            _notifyParserResult(r7, r9, r10, r11, r13)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            goto La5
        L7b:
            boolean r0 = com.ss.mediakit.medialoader.AVMDLLog.isLogLevelEnabled(r1)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            if (r0 == 0) goto La5
            X.1Hyi r0 = new X.1Hyi     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            r0.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            com.ss.mediakit.medialoader.AVMDLLog.d(r6, r0)     // Catch: java.lang.UnsatisfiedLinkError -> L8a java.lang.Throwable -> Lab
            goto La5
        L8a:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.ne.AVMDLDNSParserBridge"
            java.lang.String r2 = "parserResult"
            java.lang.String r1 = "java/lang/UnsatisfiedLinkError"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> Lab
            com.ss.mediakit.medialoader.AVMDLLog.d(r6, r0)     // Catch: java.lang.Throwable -> Lab
            boolean r0 = com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto La3
            com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable = r5     // Catch: java.lang.Throwable -> Lab
        La3:
            r15.isFinish = r5     // Catch: java.lang.Throwable -> Lab
        La5:
            java.util.concurrent.locks.Lock r0 = r15.lock
            r0.unlock()
            return
        Lab:
            r1 = move-exception
            java.util.concurrent.locks.Lock r0 = r15.lock
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLDNSParserBridge.parserResult(int, java.lang.String, java.lang.String, long, java.lang.String, int, int):void");
    }
}
