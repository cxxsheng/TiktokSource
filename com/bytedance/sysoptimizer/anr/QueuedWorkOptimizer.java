package com.bytedance.sysoptimizer.anr;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.java.ReflectionUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes43.dex */
public class QueuedWorkOptimizer {
    public static IAsyncWorker sAsyncWorker;
    public static IErrorListener sErrorListener;

    public interface IAsyncWorker {
        void run(Runnable runnable);
    }

    public interface IErrorListener {
        void onError(Throwable th);
    }

    public interface IQueuedWorkOptimizerHandler {
        void optimize();
    }

    /* loaded from: classes3.dex */
    public static class ProxyConcurrentLinkedQueue<T> extends ConcurrentLinkedQueue<T> {
        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
        public boolean add(T t2) {
            return true;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return true;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return true;
        }
    }

    public static class QueuedWorkOptimizerAboveO implements IQueuedWorkOptimizerHandler {

        public static class EmptyLinkedList<T> extends LinkedList<T> {
            @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
            public boolean add(T t2) {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public boolean isEmpty() {
                return true;
            }

            @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
            public boolean remove(Object obj) {
                return true;
            }

            @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
            public int size() {
                return 0;
            }

            public EmptyLinkedList() {
            }

            @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public void clear() {
                super.clear();
            }
        }

        public static class MyLinkedList extends LinkedList<Runnable> {
            public MyLinkedList() {
            }

            @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
            public boolean add(Runnable runnable) {
                return super.add((MyLinkedList) new MyRunnable(runnable));
            }
        }

        public QueuedWorkOptimizerAboveO() {
        }

        public static class MyRunnable implements Runnable {
            public CallbackRunnable _d_p;
            public final Runnable run;

            @Override // java.lang.Runnable
            public void run() {
                IAsyncWorker iAsyncWorker = QueuedWorkOptimizer.sAsyncWorker;
                if (iAsyncWorker != null) {
                    iAsyncWorker.run(this.run);
                }
            }

            public MyRunnable(Runnable runnable) {
                this.run = runnable;
            }
        }

        @Override // com.bytedance.sysoptimizer.anr.QueuedWorkOptimizer.IQueuedWorkOptimizerHandler
        public void optimize() {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.QueuedWork");
                Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sFinishers");
                ReflectionUtils.removeFinal(declaredField);
                declaredField.setAccessible(true);
                declaredField.set(null, new EmptyLinkedList());
                if (QueuedWorkOptimizer.sAsyncWorker != null) {
                    Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sWork");
                    ReflectionUtils.removeFinal(declaredField2);
                    declaredField2.setAccessible(true);
                    declaredField2.set(null, new MyLinkedList());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.anr1.QueuedWorkOptimizer$QueuedWorkOptimizerAboveO", "optimize", "java/lang/Throwable", ProfileManager.VERSION);
                IErrorListener iErrorListener = QueuedWorkOptimizer.sErrorListener;
                if (iErrorListener != null) {
                    iErrorListener.onError(th);
                }
            }
        }
    }

    public static class QueuedWorkOptimizerBelowO implements IQueuedWorkOptimizerHandler {
        public QueuedWorkOptimizerBelowO() {
        }

        @Override // com.bytedance.sysoptimizer.anr.QueuedWorkOptimizer.IQueuedWorkOptimizerHandler
        public void optimize() {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.QueuedWork").getDeclaredField("sPendingWorkFinishers");
                declaredField.setAccessible(true);
                ReflectionUtils.removeFinal(declaredField);
                declaredField.set(null, new ProxyConcurrentLinkedQueue());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.anr1.QueuedWorkOptimizer$QueuedWorkOptimizerBelowO", "optimize", "java/lang/Throwable", ProfileManager.VERSION);
                IErrorListener iErrorListener = QueuedWorkOptimizer.sErrorListener;
                if (iErrorListener != null) {
                    iErrorListener.onError(th);
                }
            }
        }
    }

    public static IQueuedWorkOptimizerHandler getOptimizer() {
        if (Build.VERSION.SDK_INT < 26) {
            return new QueuedWorkOptimizerBelowO();
        }
        return new QueuedWorkOptimizerAboveO();
    }

    public static void optimize() {
        if (Build.VERSION.SDK_INT < 26) {
            IQueuedWorkOptimizerHandler optimizer = getOptimizer();
            if (optimizer != null) {
                optimizer.optimize();
                return;
            }
            return;
        }
        takeOverQueuedWorkHandler();
    }

    /* loaded from: classes3.dex */
    public static class QueuedWorkCallback implements Handler.Callback {
        public static LinkedList<Runnable> sWork;
        public Handler.Callback originCallBack;
        public Handler queuedWorkHandler;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return com_bytedance_sysoptimizer_anr_QueuedWorkOptimizer$QueuedWorkCallback_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        private void processPendingWork() {
            LinkedList<Runnable> linkedList;
            if (this.queuedWorkHandler != null && (linkedList = sWork) != null) {
                LinkedList linkedList2 = (LinkedList) linkedList.clone();
                sWork.clear();
                QmiHandler.removeMessages2(this.queuedWorkHandler, 1);
                if (linkedList2.size() > 0) {
                    Iterator it = linkedList2.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            }
        }

        public boolean com_bytedance_sysoptimizer_anr_QueuedWorkOptimizer$QueuedWorkCallback_fork_by_async_handleMessage(Message message) {
            if (message.what == 1) {
                processPendingWork();
            }
            Handler.Callback callback = this.originCallBack;
            if (callback != null) {
                callback.handleMessage(message);
            }
            return true;
        }

        public QueuedWorkCallback(Handler handler, Handler.Callback callback, LinkedList<Runnable> linkedList) {
            this.queuedWorkHandler = handler;
            this.originCallBack = callback;
            sWork = linkedList;
        }
    }

    public static void takeOverQueuedWorkHandler() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.QueuedWork");
            Handler handler = (Handler) ReflectionUtils.invokeStaticMethod((Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getHandler");
            LinkedList linkedList = (LinkedList) ReflectionUtils.getStaticFieldObject("sWork", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            if (handler != null && linkedList != null) {
                ReflectionUtils.setFieldObject(handler, "mCallback", new QueuedWorkCallback(handler, (Handler.Callback) ReflectionUtils.getFieldObject("android.os.Handler", "mCallback", handler), linkedList));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.anr1.QueuedWorkOptimizer", "takeOverQueuedWorkHandler", "java/lang/Throwable", ProfileManager.VERSION);
            IErrorListener iErrorListener = sErrorListener;
            if (iErrorListener != null) {
                iErrorListener.onError(th);
            }
        }
    }

    public static void injectAsyncWorker(IAsyncWorker iAsyncWorker) {
        sAsyncWorker = iAsyncWorker;
    }

    public static void setErrorListener(IErrorListener iErrorListener) {
        sErrorListener = iErrorListener;
    }
}
