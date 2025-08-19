package com.ss.android.ugc.aweme.qrcode.handler;

import X.C942670aWs;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes16.dex */
public abstract class AbstractScanResultHandler implements IScanResultHandler {
    public final Handler handler;
    public final Thread mCurrentThread;

    public abstract boolean doHandle(ScanResult scanResult);

    public final Thread getMCurrentThread() {
        return this.mCurrentThread;
    }

    public final void park() {
        LockSupport.park();
    }

    public final void unPark() {
        LockSupport.unpark(ThreadMethodProxy.getAttachThread(this.mCurrentThread));
    }

    public AbstractScanResultHandler() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbstractScanResultHandler_<init>_handler");
        this.handler = transmitHandler;
        this.mCurrentThread = ThreadMethodProxy.currentThread();
    }

    public void afterHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public boolean handleResult(final ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass());
        sb.append(" start handle");
        C942670aWs.LIZ(StringBuilderCache.release(sb));
        boolean zDoHandle = doHandle(scanResult);
        if (zDoHandle) {
            C942670aWs.LIZIZ(toString(), "", true);
            this.handler.post(new Runnable() { // from class: X.0aWr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.afterHandle(scanResult);
                }
            });
            return zDoHandle;
        }
        C942670aWs.LIZIZ(toString(), "", false);
        return zDoHandle;
    }
}
