package com.bytedance.qmi.handler.base;

import X.C1252250iaC;
import X.C660402b9;
import X.C660502bA;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.monitor.IMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class QmiHandler extends Handler {
    public boolean mAsynchronous;
    public int mLevel;
    public boolean mMainHandler;
    public String mName;

    public void enableAsynchronous() {
        this.mAsynchronous = true;
    }

    public static C1252250iaC getWatchDog() {
        return C660402b9.LIZLLL;
    }

    public final int getLevel() {
        return this.mLevel;
    }

    public final String getName() {
        return this.mName;
    }

    public final boolean mainHandler() {
        return this.mMainHandler;
    }

    @Override // android.os.Handler
    public String toString() {
        if (C660502bA.LIZ) {
            return this.mName;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler (");
        sb.append(this.mName);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(getClass().getName());
        sb.append(") {");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public QmiHandler() {
        this.mName = "Qmi";
        this.mLevel = 30;
        init(null);
    }

    public void preEnqueueMessage(Message message) {
        message.setTarget(this);
    }

    public final void setLevel(int i) {
        this.mLevel = i;
    }

    private void init(String str) {
        boolean z;
        if (getLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        this.mMainHandler = z;
        setName(str, 0);
    }

    public QmiHandler(String str) {
        this.mName = "Qmi";
        this.mLevel = 30;
        init(str);
    }

    public static Handler createAsync2(Looper looper) {
        if (!C660502bA.LIZIZ) {
            return Handler.createAsync(looper);
        }
        QmiHandler qmiHandler = new QmiHandler(looper);
        qmiHandler.enableAsynchronous();
        return qmiHandler;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        C1252250iaC watchDog = getWatchDog();
        if (watchDog.LJ > 0) {
            if (getLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                Iterator it = ((ArrayList) watchDog.LIZJ).iterator();
                while (it.hasNext()) {
                    ((IMonitor) it.next()).LJFF(this, message);
                }
            } else if (watchDog.LIZLLL > 0) {
                Iterator it2 = ((ArrayList) watchDog.LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((IMonitor) it2.next()).LJFF(this, message);
                }
            }
        }
        try {
            super.dispatchMessage(message);
        } finally {
            getWatchDog().LIZJ(this, message);
        }
    }

    public QmiHandler(Looper looper) {
        super(looper);
        this.mName = "Qmi";
        this.mLevel = 30;
        init(null);
    }

    public QmiHandler(Handler.Callback callback) {
        super(callback);
        this.mName = "Qmi";
        this.mLevel = 30;
        init(null);
    }

    public final void setName(String str, int i) {
        if (str == null) {
            return;
        }
        this.mName = str;
    }

    public boolean superSendMessageAtTime(Message message, long j) {
        return super.sendMessageAtTime(message, j);
    }

    public QmiHandler(Looper looper, String str) {
        super(looper);
        this.mName = "Qmi";
        this.mLevel = 30;
        init(str);
    }

    public static boolean postAtFrontOfQueue2(Handler handler, Runnable runnable) {
        return sendMessageAtFrontOfQueue2(handler, Message.obtain(handler, runnable));
    }

    public static <T extends Handler> T setLevel2(T t2, int i) {
        if (t2 instanceof QmiHandler) {
            ((QmiHandler) t2).setLevel(i);
        }
        return t2;
    }

    public static void setName1(Handler handler, String str) {
        if (handler instanceof QmiHandler) {
            ((QmiHandler) handler).setName(str, 1);
        }
    }

    public static <T extends Handler> T setName2(T t2, String str) {
        if (t2 instanceof QmiHandler) {
            ((QmiHandler) t2).setName(str, 2);
        }
        return t2;
    }

    public static Handler createAsync2(Looper looper, Handler.Callback callback) {
        if (!C660502bA.LIZIZ) {
            return Handler.createAsync(looper, callback);
        }
        QmiHandler qmiHandler = new QmiHandler(looper, callback);
        qmiHandler.enableAsynchronous();
        return qmiHandler;
    }

    public static boolean hasCallbacks2(Handler handler, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (!C660502bA.LIZIZ) {
                return handler.hasCallbacks(runnable);
            }
            if ((handler instanceof QmiHandler) && getWatchDog().LJ(3, (QmiHandler) handler, 0, runnable, null)) {
                return true;
            }
            return handler.hasCallbacks(runnable);
        }
        return false;
    }

    public static void removeCallbacksAndMessages2(Handler handler, Object obj) {
        getWatchDog().LIZLLL(5, handler, 0, null, obj);
        if (!C660502bA.LIZIZ) {
            HandlerMethodProxy.removeCallbacksAndMessages(handler, obj);
        } else {
            if ((handler instanceof QmiHandler) && getWatchDog().LJI(5, (QmiHandler) handler, 0, null, obj)) {
                return;
            }
            HandlerMethodProxy.removeCallbacksAndMessages(handler, obj);
        }
    }

    public static boolean sendMessageAtFrontOfQueue2(Handler handler, Message message) {
        getWatchDog().LIZIZ(handler, message, 0L);
        if (!C660502bA.LIZIZ) {
            return handler.sendMessageAtFrontOfQueue(message);
        }
        if (handler instanceof QmiHandler) {
            QmiHandler qmiHandler = (QmiHandler) handler;
            if (qmiHandler.mAsynchronous) {
                message.setAsynchronous(true);
            }
            if (getWatchDog().LIZ(qmiHandler, message, 0L)) {
                return true;
            }
        }
        return handler.sendMessageAtFrontOfQueue(message);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        getWatchDog().LIZIZ(this, message, j);
        if (!C660502bA.LIZIZ) {
            return superSendMessageAtTime(message, j);
        }
        if (this.mAsynchronous) {
            message.setAsynchronous(true);
        }
        if (getWatchDog().LIZ(this, message, j)) {
            return true;
        }
        return superSendMessageAtTime(message, j);
    }

    public static boolean hasMessages2(Handler handler, int i) {
        if (!C660502bA.LIZIZ) {
            return HandlerMethodProxy.hasMessages(handler, i);
        }
        if ((handler instanceof QmiHandler) && getWatchDog().LJ(1, (QmiHandler) handler, i, null, null)) {
            return true;
        }
        return HandlerMethodProxy.hasMessages(handler, i);
    }

    public static void removeCallbacks2(Handler handler, Runnable runnable) {
        getWatchDog().LIZLLL(3, handler, 0, runnable, null);
        if (!C660502bA.LIZIZ) {
            HandlerMethodProxy.removeCallbacks(handler, runnable);
        } else {
            if ((handler instanceof QmiHandler) && getWatchDog().LJI(3, (QmiHandler) handler, 0, runnable, null)) {
                return;
            }
            HandlerMethodProxy.removeCallbacks(handler, runnable);
        }
    }

    public static void removeMessages2(Handler handler, int i) {
        getWatchDog().LIZLLL(1, handler, i, null, null);
        if (!C660502bA.LIZIZ) {
            HandlerMethodProxy.removeMessages(handler, i);
        } else {
            if ((handler instanceof QmiHandler) && getWatchDog().LJI(1, (QmiHandler) handler, i, null, null)) {
                return;
            }
            HandlerMethodProxy.removeMessages(handler, i);
        }
    }

    public QmiHandler(Handler.Callback callback, String str) {
        super(callback);
        this.mName = "Qmi";
        this.mLevel = 30;
        init(null);
    }

    public QmiHandler(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.mName = "Qmi";
        this.mLevel = 30;
        init(null);
    }

    public QmiHandler(Looper looper, Handler.Callback callback, String str) {
        super(looper, callback);
        this.mName = "Qmi";
        this.mLevel = 30;
        init(str);
    }

    public static boolean hasMessages2(Handler handler, int i, Object obj) {
        if (!C660502bA.LIZIZ) {
            return HandlerMethodProxy.hasMessages(handler, i, obj);
        }
        if ((handler instanceof QmiHandler) && getWatchDog().LJ(2, (QmiHandler) handler, i, null, obj)) {
            return true;
        }
        return HandlerMethodProxy.hasMessages(handler, i, obj);
    }

    public static void removeCallbacks2(Handler handler, Runnable runnable, Object obj) {
        getWatchDog().LIZLLL(4, handler, 0, runnable, obj);
        if (!C660502bA.LIZIZ) {
            HandlerMethodProxy.removeCallbacks(handler, runnable, obj);
        } else {
            if ((handler instanceof QmiHandler) && getWatchDog().LJI(4, (QmiHandler) handler, 0, runnable, obj)) {
                return;
            }
            HandlerMethodProxy.removeCallbacks(handler, runnable, obj);
        }
    }

    public static void removeMessages2(Handler handler, int i, Object obj) {
        getWatchDog().LIZLLL(2, handler, i, null, obj);
        if (!C660502bA.LIZIZ) {
            HandlerMethodProxy.removeMessages(handler, i, obj);
        } else {
            if ((handler instanceof QmiHandler) && getWatchDog().LJI(2, (QmiHandler) handler, i, null, obj)) {
                return;
            }
            HandlerMethodProxy.removeMessages(handler, i, obj);
        }
    }
}
