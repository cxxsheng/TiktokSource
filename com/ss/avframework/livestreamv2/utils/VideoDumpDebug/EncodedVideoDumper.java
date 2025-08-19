package com.ss.avframework.livestreamv2.utils.VideoDumpDebug;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class EncodedVideoDumper extends Transport {
    public long frameCount;
    public FileOutputStream mOutputStream;
    public TEBundle mParameters;

    @Override // com.ss.avframework.engine.Transport
    public void registerFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
    }

    @Override // com.ss.avframework.engine.Transport
    public void unRegisterFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
    }

    public EncodedVideoDumper() {
        AVLog.iod("EncodedVideoDumper", "<init>");
    }

    @Override // com.ss.avframework.engine.Transport
    public TEBundle getParameter() {
        if (this.mParameters == null) {
            this.mParameters = new TEBundle();
        }
        return this.mParameters;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        AVLog.iod("EncodedVideoDumper", BuildConfig.BUILD_TYPE);
        stop();
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void finalize() {
        AVLog.iod("EncodedVideoDumper", "finalize");
        stop();
        try {
            super.finalize();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.ut.vid3.EncodedVideoDumper", "fin10", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public synchronized void stop() {
        AVLog.iod("EncodedVideoDumper", "stop");
        FileOutputStream fileOutputStream = this.mOutputStream;
        this.mOutputStream = null;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.EncodedVideoDumper", "sto", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi("EncodedVideoDumper", "input frame count " + this.frameCount);
        this.frameCount = 0L;
        onEvent(7, 0, 0L, null);
    }

    @Override // com.ss.avframework.engine.Transport
    public void sendPacket(Transport.MediaPacket mediaPacket) throws IOException {
        FileOutputStream fileOutputStream;
        if (mediaPacket != null && mediaPacket.isVideo && (fileOutputStream = this.mOutputStream) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).write(mediaPacket.buffer);
                if ((mediaPacket.flags & 1) == 0) {
                    this.frameCount++;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.EncodedVideoDumper", "sendPacket", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.avframework.engine.Transport
    public boolean setupUrl(String str) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetupUri(");
        sb.append(str);
        sb.append(")");
        AVLog.iod("EncodedVideoDumper", StringBuilderCache.release(sb));
        onEvent(0, 0, 0L, null);
        try {
            File file = new File(str);
            String parent = file.getParent();
            File file2 = new File(parent);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file2.exists()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(parent);
                sb2.append(" doesn't exist.");
                AVLog.ioe("EncodedVideoDumper", StringBuilderCache.release(sb2));
            }
            if (!file2.canWrite()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(parent);
                sb3.append(" is forbidden to write.");
                AVLog.ioe("EncodedVideoDumper", StringBuilderCache.release(sb3));
            }
            if (file.exists() && file.isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            this.mOutputStream = new FileOutputStream(file, false);
            onEvent(1, 0, 0L, null);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.EncodedVideoDumper", "setupUrl", "java/lang/Exception", ProfileManager.VERSION);
            FileOutputStream fileOutputStream = this.mOutputStream;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.vid3.EncodedVideoDumper", "setupUrl", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                this.mOutputStream = null;
            }
            onEvent(3, -1, 0L, e.getMessage());
            return false;
        }
    }
}
