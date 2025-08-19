package com.bytedance.common.jato.gfx;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Printer;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.jato.util.UnsafeProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public class DoFrameController {
    public static long[] frameArray;
    public static InterceptDoFrameListener interceptDoFrameListener;
    public static volatile boolean isInited;
    public static Printer mPrinter;
    public static final ProxyFrameHandler mProxyFrameHandler;
    public static ArrayList<OnDoFrameListener> onDoFrameListeners;
    public static DoFrameMessageSendProxy sDoFrameMessageSendProxy;
    public static Object sFrameDisplayEventReceiver;
    public static Handler sFrameHandler;
    public static volatile int sSendMode;

    /* loaded from: classes20.dex */
    public interface DoFrameMessageSendProxy {
        boolean sendDoFrameMessageAtTime(Handler handler, Message message, long j);
    }

    public interface ErrorReporter {
        void onError(Throwable th);
    }

    public interface InterceptDoFrameListener {
        boolean onInterceptDoframe(Handler handler, Message message, long j);
    }

    public interface OnDoFrameListener {
        void onDoframe(Message message, long j);
    }

    public static int getCurrentSendMode() {
        return sSendMode;
    }

    public static InterceptDoFrameListener getInterceptDoFrameListener() {
        return interceptDoFrameListener;
    }

    static {
        ProxyFrameHandler proxyFrameHandler = new ProxyFrameHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(proxyFrameHandler, "DoFrameController_<clinit>_mProxyFrameHandler");
        mProxyFrameHandler = proxyFrameHandler;
        sFrameDisplayEventReceiver = null;
    }

    public static long getVsyncTime() {
        if (frameArray != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                return frameArray[3];
            }
            return frameArray[2];
        }
        return 0L;
    }

    public static void setInterceptDoFrameListener(InterceptDoFrameListener interceptDoFrameListener2) {
        interceptDoFrameListener = interceptDoFrameListener2;
    }

    public static void setSendMode(int i) {
        sSendMode = i;
    }

    public static class ProxyFrameHandler extends TransmitHandler {
        public String beginStr;
        public String endStr;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_bytedance_common_jato_gfx_DoFrameController$ProxyFrameHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_bytedance_common_jato_gfx_DoFrameController$ProxyFrameHandler_fork_by_async_handleMessage(Message message) {
            DoFrameController.sFrameHandler.handleMessage(message);
        }

        public ProxyFrameHandler(Looper looper) {
            super(looper);
            this.beginStr = "<";
            this.endStr = ">";
        }

        public void fillStr(Object obj) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(">>>>> Dispatching to ");
            sb.append(toString());
            sb.append(" ");
            sb.append(obj);
            sb.append(": 0");
            this.beginStr = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<<<<< Finished to ");
            sb2.append(toString());
            sb2.append(" ");
            sb2.append(obj);
            this.endStr = StringBuilderCache.release(sb2);
        }

        private boolean dispatchDoframe(Message message, long j) {
            if (DoFrameController.onDoFrameListeners != null) {
                for (int i = 0; i < DoFrameController.onDoFrameListeners.size(); i++) {
                    DoFrameController.onDoFrameListeners.get(i).onDoframe(message, j);
                }
            }
            InterceptDoFrameListener interceptDoFrameListener = DoFrameController.interceptDoFrameListener;
            if (interceptDoFrameListener == null) {
                return false;
            }
            return interceptDoFrameListener.onInterceptDoframe(DoFrameController.sFrameHandler, message, j);
        }

        private void dispatchMessageNow(Message message, boolean z) {
            message.setTarget(this);
            Printer printer = DoFrameController.mPrinter;
            if (printer != null) {
                if (z) {
                    ProxyFrameHandler proxyFrameHandler = DoFrameController.mProxyFrameHandler;
                    printer.println(proxyFrameHandler.beginStr);
                    dispatchMessage(message);
                    DoFrameController.mPrinter.println(proxyFrameHandler.endStr);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(">>>>> Dispatching to ");
                    sb.append(message.getTarget());
                    sb.append(" ");
                    sb.append(message.getCallback());
                    sb.append(": ");
                    sb.append(message.what);
                    printer.println(StringBuilderCache.release(sb));
                    dispatchMessage(message);
                    Printer printer2 = DoFrameController.mPrinter;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("<<<<< Finished to ");
                    sb2.append(message.getTarget());
                    sb2.append(" ");
                    sb2.append(message.getCallback());
                    printer2.println(StringBuilderCache.release(sb2));
                }
            } else {
                dispatchMessage(message);
            }
            message.recycle();
        }

        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) throws NoSuchFieldException, SecurityException {
            boolean zSendDoFrameMessageAtTime;
            if (message.getCallback() == DoFrameController.sFrameDisplayEventReceiver) {
                if (dispatchDoframe(message, j)) {
                    return true;
                }
                switch (DoFrameController.sSendMode) {
                    case 1:
                        return super.sendMessageAtTime(message, 0L);
                    case 2:
                        DoFrameController.sSendMode = 0;
                        return super.sendMessageAtTime(message, 0L);
                    case 3:
                        Message messageObject = LooperUtil.getMessageObject(LooperUtil.getMainMessageQueue());
                        if (messageObject == null) {
                            return super.sendMessageAtTime(message, 0L);
                        }
                        return super.sendMessageAtTime(message, Math.min(messageObject.getWhen(), j));
                    case 4:
                        dispatchMessageNow(message, false);
                        return true;
                    case 5:
                        dispatchMessageNow(message, true);
                        return true;
                    case 6:
                        return super.sendMessageAtTime(message, j + 500);
                    case 7:
                        DoFrameMessageSendProxy doFrameMessageSendProxy = DoFrameController.sDoFrameMessageSendProxy;
                        if (doFrameMessageSendProxy == null || !(zSendDoFrameMessageAtTime = doFrameMessageSendProxy.sendDoFrameMessageAtTime(this, message, j))) {
                            return super.sendMessageAtTime(message, j);
                        }
                        return zSendDoFrameMessageAtTime;
                    default:
                        return super.sendMessageAtTime(message, j);
                }
            }
            return super.sendMessageAtTime(message, j);
        }
    }

    public static synchronized void init(ErrorReporter errorReporter) {
        init(Choreographer.getInstance(), errorReporter);
    }

    public static void removeOnDoframeListener(OnDoFrameListener onDoFrameListener) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ArrayList<OnDoFrameListener> arrayList = onDoFrameListeners;
            if (arrayList == null) {
                return;
            }
            arrayList.remove(onDoFrameListener);
            return;
        }
        throw new IllegalStateException("must call in main thread");
    }

    public static void setDoFrameMessageSendProxy(DoFrameMessageSendProxy doFrameMessageSendProxy) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            sDoFrameMessageSendProxy = doFrameMessageSendProxy;
            return;
        }
        throw new IllegalStateException("must call in main thread");
    }

    public static void addOnDoframeListener(OnDoFrameListener onDoFrameListener) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (onDoFrameListeners == null) {
                onDoFrameListeners = new ArrayList<>();
            }
            onDoFrameListeners.add(onDoFrameListener);
            return;
        }
        throw new IllegalStateException("must call in main thread");
    }

    public static synchronized void init(Choreographer choreographer, ErrorReporter errorReporter) {
        if (isInited) {
            return;
        }
        try {
            sFrameHandler = (Handler) DoubleReflector.readField(choreographer, "mHandler");
            sFrameDisplayEventReceiver = DoubleReflector.readField(choreographer, "mDisplayEventReceiver");
            mPrinter = (Printer) DoubleReflector.readField(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), "mLogging");
            long jObjectFieldOffset = UnsafeProxy.objectFieldOffset(DoubleReflector.getField(Choreographer.class, "mHandler"));
            ProxyFrameHandler proxyFrameHandler = mProxyFrameHandler;
            UnsafeProxy.putObject(choreographer, jObjectFieldOffset, proxyFrameHandler);
            proxyFrameHandler.fillStr(sFrameDisplayEventReceiver);
            Object field = DoubleReflector.readField(choreographer, "mFrameInfo");
            if (field != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    frameArray = (long[]) DoubleReflector.readField(field, "frameInfo");
                } else {
                    frameArray = (long[]) DoubleReflector.readField(field, "mFrameInfo");
                }
                if (frameArray == null) {
                    errorReporter.onError(new IllegalStateException("frameArray"));
                }
            }
            isInited = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.gfx.DoFrameController", "in", "java/lang/Throwable", ProfileManager.VERSION);
            if (errorReporter != null) {
                errorReporter.onError(th);
            }
        }
    }
}
