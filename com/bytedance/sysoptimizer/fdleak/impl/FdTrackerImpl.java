package com.bytedance.sysoptimizer.fdleak.impl;

import X.C1252560iah;
import X.C1252580iaj;
import X.C1263980it7;
import X.C1264940iuf;
import X.C1265610ivk;
import X.C1265700ivt;
import X.C1265720ivv;
import X.C1266030iwQ;
import X.C1266520ixD;
import X.C1266880ixn;
import X.C442860HIb;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.fdleak.TrackerConfig;
import com.bytedance.sysoptimizer.fdleak.bridge.BackTrace;
import com.bytedance.sysoptimizer.fdleak.bridge.FdJniBridge;
import com.bytedance.sysoptimizer.fdleak.callback.IFdTraceDump;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import org.json.JSONArray;

/* loaded from: classes21.dex */
public class FdTrackerImpl implements IFdTraceDump {
    public Application mApp;
    public TrackerConfig mConfig;
    public File mFdDir;
    public String mFdDirPath;
    public Handler mHandler;
    public boolean mHasStartTrack;
    public boolean mRunning;
    public Timer mTimer;

    public int getFdCount() {
        String[] list;
        File file = this.mFdDir;
        if (file != null && (list = file.list()) != null) {
            return list.length;
        }
        return 0;
    }

    public FdTrackerImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FdTrackerImpl_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mFdDirPath = "proc/" + Process.myPid() + "/fd";
        this.mFdDir = new File(this.mFdDirPath);
        FdJniBridge.registOnDump(this);
    }

    private void startTimerTask() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
        this.mTimer = new PthreadTimer("FdTrackerImpl");
        this.mTimer.schedule(new TransmitTimerTask() { // from class: com.bytedance.sysoptimizer.fdleak.impl.FdTrackerImpl.1
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_bytedance_sysoptimizer_fdleak_impl_FdTrackerImpl$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_bytedance_sysoptimizer_fdleak_impl_FdTrackerImpl$1_fork_by_async_run() {
                int fdCount = FdTrackerImpl.this.getFdCount();
                FdTrackerImpl fdTrackerImpl = FdTrackerImpl.this;
                if (!fdTrackerImpl.mHasStartTrack && fdCount > fdTrackerImpl.mConfig.threshold) {
                    fdTrackerImpl.mHandler.post(new Runnable() { // from class: com.bytedance.sysoptimizer.fdleak.impl.FdTrackerImpl.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            FdTrackerImpl fdTrackerImpl2 = FdTrackerImpl.this;
                            FdJniBridge.startTrack(fdTrackerImpl2.mApp, fdTrackerImpl2.mConfig);
                        }
                    });
                    FdTrackerImpl.this.mHasStartTrack = true;
                }
                FdTrackerImpl fdTrackerImpl2 = FdTrackerImpl.this;
                if (fdTrackerImpl2.mRunning && fdCount > fdTrackerImpl2.mConfig.maxFdThreshold) {
                    fdTrackerImpl2.stop();
                    FdJniBridge.account(FdTrackerImpl.this.mApp);
                }
            }
        }, 0L, this.mConfig.timenterval);
    }

    private void uploadAlog() throws Throwable {
        C1266880ixn.LIZ().getClass();
        C1264940iuf.LIZIZ();
        C1266880ixn c1266880ixnLIZ = C1266880ixn.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZ = C442860HIb.LIZ();
        C1265720ivv.LIZIZ();
        c1266880ixnLIZ.getClass();
        List<String> listLIZ = C1264940iuf.LIZ(jCurrentTimeMillis, strLIZ);
        if (listLIZ != null) {
            uploadAlog(listLIZ, C442860HIb.LIZ());
        }
    }

    public void stop() {
        ALog.i("FdTrackerImpl", "stop fdleak");
        synchronized (FdTrackerImpl.class) {
            if (this.mRunning) {
                Timer timer = this.mTimer;
                if (timer != null) {
                    timer.cancel();
                    this.mTimer = null;
                }
                FdJniBridge.stopTrack(this.mApp);
                this.mHasStartTrack = false;
                this.mRunning = false;
            }
        }
    }

    private BackTrace findMostTrace(ArrayList<BackTrace> arrayList) {
        if (arrayList.size() > 0) {
            return arrayList.get(0);
        }
        return null;
    }

    @Override // com.bytedance.sysoptimizer.fdleak.callback.IFdTraceDump
    public void onPublish(ArrayList<BackTrace> arrayList) throws Throwable {
        stop();
        if (arrayList != null) {
            upload(arrayList);
        }
    }

    public void updateConfig(TrackerConfig trackerConfig) {
        this.mConfig = trackerConfig;
        if (this.mRunning) {
            startTimerTask();
        }
    }

    public static boolean checkParamsForUploadRequest(C1266520ixD c1266520ixD) {
        List<String> list;
        if (!TextUtils.isEmpty(c1266520ixD.LIZIZ) && !TextUtils.isEmpty(c1266520ixD.LIZ) && !TextUtils.isEmpty(c1266520ixD.LIZJ) && (list = c1266520ixD.LIZLLL) != null && list.size() != 0) {
            return true;
        }
        return false;
    }

    public static JSONArray getJsonArrayFromFile(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            bufferedReader = new BufferedReader(new FileReader(str));
            try {
                try {
                    File file = new File(str);
                    if (file.length() > 512000) {
                        bufferedReader.skip(file.length() - 512000);
                    }
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            jSONArray.put(line);
                        } else {
                            C1266030iwQ.LIZ(bufferedReader);
                            return jSONArray;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.sys2.fdleak.im.FdTrackerImpl", "getJsonArrayFromFile", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C1266030iwQ.LIZ(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                C1266030iwQ.LIZ(bufferedReader2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            C1266030iwQ.LIZ(bufferedReader2);
            throw th;
        }
    }

    private String compatibleBuildID(String str) {
        String str2 = new String();
        if (str.length() >= 16) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str.charAt(6));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str.charAt(7));
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(str.charAt(4));
            String strRelease3 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            sb4.append(str.charAt(5));
            String strRelease4 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease4);
            sb5.append(str.charAt(2));
            String strRelease5 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease5);
            sb6.append(str.charAt(3));
            String strRelease6 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease6);
            sb7.append(str.charAt(0));
            String strRelease7 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease7);
            sb8.append(str.charAt(1));
            String strRelease8 = StringBuilderCache.release(sb8);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(strRelease8);
            sb9.append(str.charAt(10));
            String strRelease9 = StringBuilderCache.release(sb9);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(strRelease9);
            sb10.append(str.charAt(11));
            String strRelease10 = StringBuilderCache.release(sb10);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(strRelease10);
            sb11.append(str.charAt(8));
            String strRelease11 = StringBuilderCache.release(sb11);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(strRelease11);
            sb12.append(str.charAt(9));
            String strRelease12 = StringBuilderCache.release(sb12);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(strRelease12);
            sb13.append(str.charAt(14));
            String strRelease13 = StringBuilderCache.release(sb13);
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(strRelease13);
            sb14.append(str.charAt(15));
            String strRelease14 = StringBuilderCache.release(sb14);
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(strRelease14);
            sb15.append(str.charAt(12));
            String strRelease15 = StringBuilderCache.release(sb15);
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append(strRelease15);
            sb16.append(str.charAt(13));
            String strRelease16 = StringBuilderCache.release(sb16);
            if (str.length() >= 32) {
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append(strRelease16);
                sb17.append(str.substring(16, 32));
                String strRelease17 = StringBuilderCache.release(sb17);
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(strRelease17);
                sb18.append('0');
                str = StringBuilderCache.release(sb18);
            } else {
                str = strRelease16;
            }
        }
        return str.toUpperCase();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0209 A[EXC_TOP_SPLITTER, PHI: r1
      0x0209: PHI (r1v6 java.io.FileOutputStream) = (r1v27 java.io.FileOutputStream), (r1v28 java.io.FileOutputStream) binds: [B:72:0x0207, B:64:0x01f7] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017b A[Catch: Exception -> 0x01ff, all -> 0x03bf, TryCatch #19 {Exception -> 0x01ff, all -> 0x03bf, blocks: (B:52:0x0175, B:54:0x017b, B:55:0x0185), top: B:148:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b5 A[Catch: Exception -> 0x01fd, all -> 0x03b0, TRY_LEAVE, TryCatch #10 {all -> 0x03b0, blocks: (B:56:0x018a, B:57:0x01af, B:59:0x01b5, B:60:0x01ca, B:61:0x01d7, B:71:0x0201, B:64:0x01f7), top: B:136:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c1 A[LOOP:1: B:90:0x02bb->B:92:0x02c1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02d8  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.bytedance.crash.entity.CrashBody] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0itV] */
    /* JADX WARN: Type inference failed for: r1v31, types: [X.0itV] */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void upload(java.util.ArrayList<com.bytedance.sysoptimizer.fdleak.bridge.BackTrace> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.fdleak.impl.FdTrackerImpl.upload(java.util.ArrayList):void");
    }

    public void start(Application application, TrackerConfig trackerConfig) {
        synchronized (FdTrackerImpl.class) {
            ByteHook.init();
            if (!this.mRunning) {
                this.mApp = application;
                this.mRunning = true;
                this.mConfig = trackerConfig;
                startTimerTask();
            }
        }
    }

    public static C1266520ixD buildUploadRequest(List<String> list, String str) {
        C1266520ixD c1266520ixD = new C1266520ixD();
        C1265720ivv.LIZ().getClass();
        C1265610ivk.LIZ();
        c1266520ixD.LIZIZ = String.valueOf(8848);
        c1266520ixD.LIZ = C1265720ivv.LIZJ().LIZ();
        c1266520ixD.LIZJ = str;
        c1266520ixD.LIZLLL = list;
        return c1266520ixD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void copyFile(File file, File file2) throws Throwable {
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
        FileInputStream fileInputStream;
        FileChannel fileChannel;
        FileChannel channel = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
                    try {
                        channel = fileInputStream.getChannel();
                        channel.transferTo(0L, channel.size(), fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                        C1266030iwQ.LIZ(fileOutputStream);
                        C1266030iwQ.LIZ(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                        C1266030iwQ.LIZ(fileInputStream);
                        C1266030iwQ.LIZ(channel);
                    } catch (IOException e) {
                        e = e;
                        fileChannel = channel;
                        channel = fileOutputStream;
                        try {
                            CatcherTrace.reportThrowable(e, "c.b.sys2.fdleak.im.FdTrackerImpl", "copfi", "java/io/IOException", ProfileManager.VERSION);
                            C1266030iwQ.LIZ(channel);
                            C1266030iwQ.LIZ(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                            C1266030iwQ.LIZ(fileInputStream);
                            C1266030iwQ.LIZ(fileChannel);
                        } catch (Throwable th) {
                            th = th;
                            C1266030iwQ.LIZ(channel);
                            C1266030iwQ.LIZ(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                            C1266030iwQ.LIZ(fileInputStream);
                            C1266030iwQ.LIZ(fileChannel);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileChannel = channel;
                        channel = fileOutputStream;
                        C1266030iwQ.LIZ(channel);
                        C1266030iwQ.LIZ(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                        C1266030iwQ.LIZ(fileInputStream);
                        C1266030iwQ.LIZ(fileChannel);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                    channel = fileOutputStream;
                    fileChannel = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                    channel = fileOutputStream;
                    fileChannel = null;
                }
            } catch (IOException e3) {
                e = e3;
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                fileInputStream = null;
                channel = fileOutputStream;
                fileChannel = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                CatcherTrace.reportThrowable(e, "c.b.sys2.fdleak.im.FdTrackerImpl", "copfi", "java/io/IOException", ProfileManager.VERSION);
                C1266030iwQ.LIZ(channel);
                C1266030iwQ.LIZ(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                C1266030iwQ.LIZ(fileInputStream);
                C1266030iwQ.LIZ(fileChannel);
            } catch (Throwable th4) {
                th = th4;
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                fileInputStream = null;
                channel = fileOutputStream;
                fileChannel = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                C1266030iwQ.LIZ(channel);
                C1266030iwQ.LIZ(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                C1266030iwQ.LIZ(fileInputStream);
                C1266030iwQ.LIZ(fileChannel);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            fileInputStream = null;
        }
    }

    public static void uploadAlog(List<String> list, String str) {
        Objects.toString(list);
        try {
            final C1266520ixD c1266520ixDBuildUploadRequest = buildUploadRequest(list, str);
            if (!checkParamsForUploadRequest(c1266520ixDBuildUploadRequest)) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: com.bytedance.sysoptimizer.fdleak.impl.FdTrackerImpl.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (C1265700ivt.LIZ == null) {
                        C1265700ivt.LIZ = new C1265700ivt();
                    }
                    C1265700ivt c1265700ivt = C1265700ivt.LIZ;
                    C1266520ixD c1266520ixD = c1266520ixDBuildUploadRequest;
                    String str2 = c1266520ixD.LIZIZ;
                    String str3 = c1266520ixD.LIZ;
                    String str4 = c1266520ixD.LIZJ;
                    List<String> list2 = c1266520ixD.LIZLLL;
                    c1265700ivt.getClass();
                    C1265700ivt.LIZ(str2, str3, str4, list2);
                }
            };
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                try {
                    C1252560iah c1252560iahLIZ = C1252580iaj.LIZ();
                    c1252560iahLIZ.LIZ(Message.obtain(c1252560iahLIZ.LIZLLL, runnable), 0L);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sys2.fdleak.im.FdTrackerImpl", "upalo", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            runnable.run();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sys2.fdleak.im.FdTrackerImpl", "upalo", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.getInstance().getClass();
            C1263980it7.LIZJ("NPTH_CATCH", th2);
        }
    }
}
