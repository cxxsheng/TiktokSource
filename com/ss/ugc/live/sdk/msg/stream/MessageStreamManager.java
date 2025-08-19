package com.ss.ugc.live.sdk.msg.stream;

import X.BlockingQueueC1281610jLY;
import X.C1281620jLZ;
import X.C1281630jLa;
import X.C1DHL;
import X.C667850Q1k;
import X.DelayedC1611340rvN;
import X.HandlerC1234290i7E;
import X.InterfaceC1234300i7F;
import X.InterfaceC1611350rvO;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IComposeStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageManager;
import com.ss.ugc.live.sdk.msg.utils.LoggerUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;

/* loaded from: classes27.dex */
public class MessageStreamManager implements IStreamMessageManager, InterfaceC1234300i7F, OnMessageListener {
    public final HandlerC1234290i7E a;
    public final IMessageManager b;
    public C1281630jLa d;
    public InterfaceC1611350rvO i;
    public final ILogger j;
    public final BlockingQueueC1281610jLY<DelayedC1611340rvN> c = new BlockingQueueC1281610jLY<>();
    public final SparseArray<Set<IStreamMessageListener>> e = new SparseArray<>();
    public final HashMap<String, Set<IStreamMessageListener>> f = new HashMap<>();
    public volatile long g = 0;
    public volatile long h = 0;

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void release() {
        HandlerC1234290i7E handlerC1234290i7E = this.a;
        if (handlerC1234290i7E != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1234290i7E, null);
        }
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C1281630jLa c1281630jLa = this.d;
        if (c1281630jLa != null) {
            c1281630jLa.interrupt();
        }
        this.e.clear();
        this.f.clear();
        this.c.clear();
        this.g = 0L;
    }

    @Override // X.InterfaceC1234300i7F
    public final void handleMsg(Message message) {
        if (message.what == 7968) {
            Object obj = message.obj;
            if (obj instanceof IStreamMessage) {
                LIZJ((IStreamMessage) obj);
            }
        }
    }

    public MessageStreamManager(IMessageManager iMessageManager) {
        C1DHL messageConfig;
        ILogger logger;
        HandlerC1234290i7E handlerC1234290i7E = new HandlerC1234290i7E(this);
        QmiHandler.setName2(handlerC1234290i7E, "MessageStreamManager_<init>_mHandler");
        this.a = handlerC1234290i7E;
        this.b = iMessageManager;
        Lazy lazy = LoggerUtils.LIZ;
        IMessageManagerV2 iMessageManagerV2 = (IMessageManagerV2) (iMessageManager instanceof IMessageManagerV2 ? iMessageManager : null);
        this.j = (iMessageManagerV2 == null || (messageConfig = iMessageManagerV2.getMessageConfig()) == null || (logger = messageConfig.getLogger()) == null) ? (ILogger) LoggerUtils.LIZ.getValue() : logger;
    }

    public final void LIZJ(IStreamMessage iStreamMessage) {
        InterfaceC1611350rvO interfaceC1611350rvO = this.i;
        if (interfaceC1611350rvO != null) {
            interfaceC1611350rvO.LIZJ(iStreamMessage);
        }
        Set<IStreamMessageListener> set = this.e.get(iStreamMessage.getIntType());
        if (set != null && !set.isEmpty()) {
            Iterator<IStreamMessageListener> it = set.iterator();
            while (it.hasNext()) {
                it.next().onConsumeMessage(iStreamMessage);
            }
        }
        Set<IStreamMessageListener> set2 = this.f.get(iStreamMessage.getMessageMethod());
        if (set2 != null && !set2.isEmpty()) {
            Iterator<IStreamMessageListener> it2 = set2.iterator();
            while (it2.hasNext()) {
                it2.next().onConsumeMessage(iStreamMessage);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void updateStreamDelay(long j) {
        this.h = j;
        if (j > 0) {
            this.g = C667850Q1k.LIZ() - j;
        }
        ILogger iLogger = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update stream delay: ");
        sb.append(this.g);
        sb.append(" sei: ");
        sb.append(this.h);
        iLogger.log("MessageStreamManager", StringBuilderCache.release(sb));
        Object it = this.c.iterator();
        while (true) {
            C1281620jLZ c1281620jLZ = (C1281620jLZ) it;
            if (c1281620jLZ.hasNext()) {
                DelayedC1611340rvN delayedC1611340rvN = (DelayedC1611340rvN) c1281620jLZ.next();
                delayedC1611340rvN.c = this.g;
                delayedC1611340rvN.d = this.h;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0jLa, java.lang.Thread] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof IStreamMessage) {
            if (this.d == null) {
                final BlockingQueueC1281610jLY<DelayedC1611340rvN> blockingQueueC1281610jLY = this.c;
                final HandlerC1234290i7E handlerC1234290i7E = this.a;
                ?? r2 = new TransmitThread(blockingQueueC1281610jLY, handlerC1234290i7E) { // from class: X.0jLa
                    public CallbackRunnable _d_p;
                    public final BlockingQueueC1281610jLY<DelayedC1611340rvN> u;
                    public final Handler v;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            while (!isInterrupted()) {
                                try {
                                    DelayedC1611340rvN delayedC1611340rvN = (DelayedC1611340rvN) this.u.take();
                                    Handler handler = this.v;
                                    handler.sendMessage(handler.obtainMessage(7968, delayedC1611340rvN.a));
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.str7.str69", "com_ss_ugc_live_sdk_msg_stream_StreamMessageDelayThread_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }

                    {
                        this.u = blockingQueueC1281610jLY;
                        this.v = handlerC1234290i7E;
                    }
                };
                this.d = r2;
                ThreadMethodProxy.start(r2);
            }
            IStreamMessage iStreamMessage = (IStreamMessage) iMessage;
            if (iStreamMessage != null) {
                if (iStreamMessage.ignoreCondition()) {
                    InterfaceC1611350rvO interfaceC1611350rvO = this.i;
                    if (interfaceC1611350rvO != null) {
                        interfaceC1611350rvO.LIZ(iStreamMessage);
                        return;
                    }
                    return;
                }
                InterfaceC1611350rvO interfaceC1611350rvO2 = this.i;
                if (interfaceC1611350rvO2 != null) {
                    interfaceC1611350rvO2.LIZIZ(iStreamMessage, this.g, this.h);
                }
                if (!iStreamMessage.isStreamMessage()) {
                    LIZJ(iStreamMessage);
                    return;
                }
                if (iStreamMessage instanceof IComposeStreamMessage) {
                    for (IStreamMessage iStreamMessage2 : ((IComposeStreamMessage) iStreamMessage).getStreamMessageList()) {
                        if (iStreamMessage2.getProcessAtSeiTs() > 0) {
                            this.c.LIZ(new DelayedC1611340rvN(iStreamMessage2, this.g, iStreamMessage2.getProcessAtSeiTs(), this.j));
                        } else {
                            this.c.LIZ(new DelayedC1611340rvN(iStreamMessage2, this.g, this.j));
                        }
                    }
                    return;
                }
                DelayedC1611340rvN delayedC1611340rvN = new DelayedC1611340rvN(iStreamMessage, this.g, this.j);
                delayedC1611340rvN.d = this.h;
                this.c.LIZ(delayedC1611340rvN);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void removeMessageListener(int i, IStreamMessageListener iStreamMessageListener) {
        if (iStreamMessageListener != null) {
            IMessageManager iMessageManager = this.b;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(i, this);
            }
            Set<IStreamMessageListener> set = this.e.get(i);
            if (set != null && !set.isEmpty()) {
                set.remove(iStreamMessageListener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public void addMessageListener(String str, IStreamMessageListener iStreamMessageListener) {
        if (iStreamMessageListener != null) {
            IMessageManager iMessageManager = this.b;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(str, this);
            }
            Set<IStreamMessageListener> copyOnWriteArraySet = this.f.get(str);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                this.f.put(str, copyOnWriteArraySet);
            }
            copyOnWriteArraySet.add(iStreamMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void removeMessageListener(String str, IStreamMessageListener iStreamMessageListener) {
        if (iStreamMessageListener != null) {
            IMessageManager iMessageManager = this.b;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(str, this);
            }
            Set<IStreamMessageListener> set = this.f.get(str);
            if (set != null && !set.isEmpty()) {
                set.remove(iStreamMessageListener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void addMessageListener(int i, IStreamMessageListener iStreamMessageListener) {
        if (iStreamMessageListener != null) {
            IMessageManager iMessageManager = this.b;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(i, this);
            }
            Set<IStreamMessageListener> copyOnWriteArraySet = this.e.get(i);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                this.e.put(i, copyOnWriteArraySet);
            }
            copyOnWriteArraySet.add(iStreamMessageListener);
        }
    }
}
