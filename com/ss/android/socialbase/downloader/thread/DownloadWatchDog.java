package com.ss.android.socialbase.downloader.thread;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes35.dex */
public final class DownloadWatchDog implements Handler.Callback {
    public volatile Handler handler;

    public interface IWatcher {
        long onScheduleWatch();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_socialbase_downloader_thread_DownloadWatchDog_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static Looper getThreadLooper() {
        return Holder.LOOPER;
    }

    public void release() {
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        this.handler = null;
        QmiHandler.removeCallbacksAndMessages2(handler, null);
    }

    public static class Holder {
        public static final Looper LOOPER;

        static {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DownloadWatchDog");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            LOOPER = pthreadHandlerThreadV2.getLooper();
        }
    }

    public DownloadWatchDog() {
        TransmitHandler transmitHandler = new TransmitHandler(Holder.LOOPER, this);
        QmiHandler.setName2(transmitHandler, "DownloadWatchDog_<init>_handler");
        this.handler = transmitHandler;
    }

    public void removeWatcher(IWatcher iWatcher) {
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        QmiHandler.removeMessages2(handler, 0, iWatcher);
    }

    public boolean com_ss_android_socialbase_downloader_thread_DownloadWatchDog_fork_by_async_handleMessage(Message message) {
        if (message.what == 0) {
            try {
                IWatcher iWatcher = (IWatcher) message.obj;
                long jOnScheduleWatch = iWatcher.onScheduleWatch();
                if (jOnScheduleWatch > 0) {
                    addWatcher(iWatcher, jOnScheduleWatch);
                    return true;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.thr2.DownloadWatchDog", "com_ss_android_socialbase_downloader_thread_DownloadWatchDog_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return true;
            }
        }
        return true;
    }

    public void addWatcher(IWatcher iWatcher, long j) {
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = iWatcher;
        handler.sendMessageDelayed(messageObtain, j);
    }
}
