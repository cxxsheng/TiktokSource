package com.ss.cast.discovery.mdns;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes30.dex */
public class DiscoveryTimer {
    public Handler handler;
    public final OnTimeoutListener mOnTimeoutListener;
    public long seconds;

    public interface OnTimeoutListener {
        void onNsdDiscoveryTimeout();
    }

    public void cancel() {
        QmiHandler.removeMessages2(this.handler, 0);
    }

    public void destroy() {
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public void reset() {
        QmiHandler.removeMessages2(this.handler, 0);
        this.handler.sendEmptyMessageDelayed(0, this.seconds);
    }

    public void start() {
        this.handler.sendEmptyMessageDelayed(0, this.seconds);
    }

    public void timeout(long j) {
        this.seconds = j;
        QmiHandler.removeMessages2(this.handler, 0);
    }

    public DiscoveryTimer(OnTimeoutListener onTimeoutListener, long j) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.ss.cast.discovery.mdns.DiscoveryTimer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_ss_cast_discovery_mdns_DiscoveryTimer$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_ss_cast_discovery_mdns_DiscoveryTimer$1_fork_by_async_handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    DiscoveryTimer.this.mOnTimeoutListener.onNsdDiscoveryTimeout();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DiscoveryTimer_<init>_handler");
        this.handler = transmitHandler;
        this.mOnTimeoutListener = onTimeoutListener;
        this.seconds = j;
    }
}
