package com.bytedance.common.wschannel.server;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.SocketHandler;
import com.bytedance.common.wschannel.client.AbsWsClientService;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class ClientMsgSender {
    public final ISender mSender;
    public final Class<? extends AbsWsClientService> mTargetServiceClass;

    public interface ISender {
        void sendMsg(Intent intent);

        void tryResendMsg();
    }

    public void tryResendMsg() {
        this.mSender.tryResendMsg();
    }

    public class OSender implements ISender {
        public final Context mContext;
        public Messenger service;
        public ServiceConnection serviceConnection;
        public final LinkedBlockingDeque<Intent> mServiceHolderQueue = new LinkedBlockingDeque<>();
        public boolean mBinding = false;
        public final Object mLock = new Object();
        public final Runnable mBindServiceTimeoutRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.server.ClientMsgSender.OSender.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (OSender.this.mLock) {
                    OSender oSender = OSender.this;
                    if (oSender.mBinding) {
                        oSender.mBinding = false;
                    }
                }
            }
        };
        public final Runnable mDisconnectRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.server.ClientMsgSender.OSender.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                OSender oSender;
                synchronized (OSender.this.mLock) {
                    try {
                        oSender = OSender.this;
                    } finally {
                        OSender oSender2 = OSender.this;
                        oSender2.serviceConnection = null;
                        oSender2.service = null;
                    }
                    if (oSender.serviceConnection != null && Utils.isServiceRunning(oSender.mContext, ClientMsgSender.this.mTargetServiceClass)) {
                        OSender oSender3 = OSender.this;
                        oSender3.mContext.unbindService(oSender3.serviceConnection);
                        OSender oSender22 = OSender.this;
                        oSender22.serviceConnection = null;
                        oSender22.service = null;
                    } else {
                        OSender oSender222 = OSender.this;
                        oSender222.serviceConnection = null;
                        oSender222.service = null;
                    }
                }
            }
        };
        public final AtomicInteger mMsgCount = new AtomicInteger(0);

        public void removeSendBindServiceTimeout() {
            QmiHandler.removeCallbacks2(SocketHandler.inst().getHandler(), this.mBindServiceTimeoutRunnable);
        }

        private void sendBindServiceTimeout() {
            removeSendBindServiceTimeout();
            SocketHandler.inst().getHandler().postDelayed(this.mBindServiceTimeoutRunnable, TimeUnit.SECONDS.toMillis(7L));
        }

        private synchronized void sendTimeout() {
            removeTimeout();
            SocketHandler.inst().getHandler().postDelayed(this.mDisconnectRunnable, TimeUnit.SECONDS.toMillis(10L));
        }

        public void removeTimeout() {
            try {
                QmiHandler.removeCallbacks2(SocketHandler.inst().getHandler(), this.mDisconnectRunnable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.ClientMsgSender$OSender", "removeTimeout", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @Override // com.bytedance.common.wschannel.server.ClientMsgSender.ISender
        public void tryResendMsg() {
            if (this.mServiceHolderQueue.size() > 0 && this.service == null) {
                synchronized (this.mLock) {
                    if (this.mServiceHolderQueue.size() > 0 && this.service == null) {
                        doBindService();
                    }
                }
            }
        }

        private void doBindService() {
            Logger.debug();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.mContext, new Intent(this.mContext, ClientMsgSender.this.mTargetServiceClass));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ClientMsgSender$OSender", "doBindService", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                this.serviceConnection = new MessengerServiceConnection();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.mContext, new Intent(this.mContext, ClientMsgSender.this.mTargetServiceClass), this.serviceConnection, 1);
                sendBindServiceTimeout();
                this.mBinding = true;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ser4.ClientMsgSender$OSender", "doBindService", "java/lang/Throwable", ProfileManager.VERSION);
                removeSendBindServiceTimeout();
                this.mBinding = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }

        public void onServiceConnected() {
            while (this.mServiceHolderQueue.peek() != null) {
                try {
                    Intent intentPoll = this.mServiceHolderQueue.poll();
                    if (intentPoll != null) {
                        try {
                            send(intentPoll);
                        } catch (DeadObjectException e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.ClientMsgSender$OSender", "onServiceConnected", "android/os/DeadObjectException", ProfileManager.VERSION);
                            this.service = null;
                            this.mServiceHolderQueue.offerFirst(intentPoll);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ClientMsgSender$OSender", "onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ser4.ClientMsgSender$OSender", "onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    return;
                }
            }
            sendTimeout();
        }

        public class MessengerServiceConnection implements ServiceConnection {
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_common_wschannel_server_ClientMsgSender$OSender$MessengerServiceConnection_fork_by_transmit_onServiceConnected(componentName, iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public MessengerServiceConnection() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Logger.debug();
                synchronized (OSender.this.mLock) {
                    if (componentName == null) {
                        return;
                    }
                    OSender oSender = OSender.this;
                    oSender.service = null;
                    oSender.serviceConnection = null;
                    oSender.mBinding = false;
                    oSender.removeTimeout();
                    OSender.this.removeSendBindServiceTimeout();
                }
            }

            public void com_bytedance_common_wschannel_server_ClientMsgSender$OSender$MessengerServiceConnection_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Logger.debug();
                synchronized (OSender.this.mLock) {
                    OSender.this.removeSendBindServiceTimeout();
                    if (componentName != null && iBinder != null) {
                        try {
                            OSender.this.service = new Messenger(iBinder);
                            OSender.this.onServiceConnected();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ClientMsgSender$OSender$MessengerServiceConnection", "com_bytedance_common_wschannel_server_ClientMsgSender$OSender$MessengerServiceConnection_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        OSender.this.mBinding = false;
                    }
                }
            }
        }

        private void send(Intent intent) throws RemoteException {
            if (intent == null) {
                return;
            }
            Logger.debug();
            Messenger messenger = this.service;
            Message message = new Message();
            message.what = 10123;
            message.getData().putParcelable("DATA_INTENT", intent);
            if (messenger == null) {
                return;
            }
            AsyncStackHandler.send(messenger, message);
        }

        @Override // com.bytedance.common.wschannel.server.ClientMsgSender.ISender
        public void sendMsg(Intent intent) {
            if (intent == null) {
                return;
            }
            if (Logger.debug()) {
                intent.putExtra("msg_count", this.mMsgCount.addAndGet(1));
            }
            synchronized (this.mLock) {
                removeTimeout();
                this.mServiceHolderQueue.offer(intent);
                if (this.service == null) {
                    if (this.mBinding) {
                    } else {
                        doBindService();
                    }
                } else {
                    onServiceConnected();
                }
            }
        }

        public OSender(Context context) {
            this.mContext = context;
        }
    }

    public void sendMsg(Intent intent) {
        this.mSender.sendMsg(intent);
    }

    public class DefaultSender implements ISender {
        public final Context mContext;

        @Override // com.bytedance.common.wschannel.server.ClientMsgSender.ISender
        public void tryResendMsg() {
        }

        @Override // com.bytedance.common.wschannel.server.ClientMsgSender.ISender
        public void sendMsg(Intent intent) {
            try {
                intent.setComponent(new ComponentName(this.mContext, ClientMsgSender.this.mTargetServiceClass));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.mContext, intent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ClientMsgSender$DefaultSender", "senms", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public DefaultSender(Context context) {
            this.mContext = context;
        }
    }

    public ClientMsgSender(Context context, Class<? extends AbsWsClientService> cls) {
        if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26) {
            this.mSender = new OSender(context);
        } else {
            this.mSender = new DefaultSender(context);
        }
        this.mTargetServiceClass = cls;
    }
}
