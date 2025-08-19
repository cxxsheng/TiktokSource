package com.bytedance.ies.sdk.widgets.inflater;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.core.util.Pools;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes46.dex */
public class PriorityAsyncLayoutInflater implements IAsyncInflater {
    public static volatile boolean ignoreInflateAfterContextDestroy;
    public static final ThreadPoolExecutor sExecutor = new TransmitThreadPoolExecutor(1, Runtime.getRuntime().availableProcessors(), 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new HighPriorityThreadFactory());
    public Handler mHandler;
    public final Handler.Callback mHandlerCallback;
    public LayoutInflater mInflater;
    public final Pools.SynchronizedPool<InflateTask> mTaskPool = new Pools.SynchronizedPool<>(10);

    public static class InflateTask implements Runnable {
        public CallbackRunnable _d_p;
        public InflateRequest mRequest;

        public InflateRequest getRequest() {
            return this.mRequest;
        }

        public void release() {
            this.mRequest.release();
        }

        private void insetAndSendMessage() {
            this.mRequest.getInflater().mHandler.sendMessage(Message.obtain(this.mRequest.getInflater().mHandler, 0, this));
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            InflateRequest inflateRequest = this.mRequest;
            if (inflateRequest != null && inflateRequest.isValid()) {
                try {
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.inflater.PriorityAsyncLayoutInflater$InflateTask", "ru", "java/lang/RuntimeException", ProfileManager.VERSION);
                }
                if (shouldInterceptInflateRequest(this.mRequest)) {
                    PriorityAsyncLayoutInflater inflater = this.mRequest.getInflater();
                    if (inflater != null) {
                        inflater.releaseTask(this);
                        return;
                    }
                    return;
                }
                this.mRequest.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mRequest.getInflater().mInflater, this.mRequest.getResId(), this.mRequest.getParent(), false));
                insetAndSendMessage();
            }
        }

        public static Activity asActivity(Context context) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                return asActivity(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private boolean shouldInterceptInflateRequest(InflateRequest inflateRequest) {
            PriorityAsyncLayoutInflater inflater;
            LayoutInflater layoutInflater;
            Lifecycle lifecycle;
            if (inflateRequest == null || !PriorityAsyncLayoutInflater.ignoreInflateAfterContextDestroy || (inflater = inflateRequest.getInflater()) == null || (layoutInflater = inflater.mInflater) == null) {
                return false;
            }
            Context context = layoutInflater.getContext();
            Activity activityAsActivity = asActivity(context);
            if (activityAsActivity != null && (activityAsActivity.isDestroyed() || activityAsActivity.isFinishing())) {
                return true;
            }
            if (!(context instanceof LifecycleOwner) || (lifecycle = ((LifecycleOwner) context).getLifecycle()) == null || lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                return false;
            }
            return true;
        }

        public InflateTask(PriorityAsyncLayoutInflater priorityAsyncLayoutInflater, int i, ViewGroup viewGroup, AsyncLayoutInflater.OnInflateFinishedListener onInflateFinishedListener) {
            this.mRequest = new InflateRequest(priorityAsyncLayoutInflater, i, viewGroup, onInflateFinishedListener);
        }

        public void reBindRequest(PriorityAsyncLayoutInflater priorityAsyncLayoutInflater, int i, ViewGroup viewGroup, AsyncLayoutInflater.OnInflateFinishedListener onInflateFinishedListener) {
            InflateRequest inflateRequest = this.mRequest;
            if (inflateRequest != null) {
                inflateRequest.reBind(priorityAsyncLayoutInflater, i, viewGroup, onInflateFinishedListener);
            } else {
                this.mRequest = new InflateRequest(priorityAsyncLayoutInflater, i, viewGroup, onInflateFinishedListener);
            }
        }
    }

    public static class BasicInflater extends LayoutInflater {
        public static final String[] sClassPrefixList = {"android.widget.", "android.webkit.", "android.app."};

        public BasicInflater(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new BasicInflater(context);
        }

        @Override // android.view.LayoutInflater
        public View onCreateView(String str, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
            View viewCreateView;
            for (String str2 : sClassPrefixList) {
                try {
                    viewCreateView = createView(str, str2, attributeSet);
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.inflater.PriorityAsyncLayoutInflater$BasicInflater", "ocv", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    public static void setIgnoreInflateAfterContextDestroy(boolean z) {
        ignoreInflateAfterContextDestroy = z;
    }

    public void releaseTask(InflateTask inflateTask) {
        if (inflateTask == null) {
            return;
        }
        inflateTask.release();
        try {
            this.mTaskPool.release(inflateTask);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.inflater.PriorityAsyncLayoutInflater", "releaseTask", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    public PriorityAsyncLayoutInflater(Context context) {
        Handler.Callback callback = new Handler.Callback() { // from class: com.bytedance.ies.sdk.widgets.inflater.PriorityAsyncLayoutInflater.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return com_bytedance_ies_sdk_widgets_inflater_PriorityAsyncLayoutInflater$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public boolean com_bytedance_ies_sdk_widgets_inflater_PriorityAsyncLayoutInflater$1_fork_by_async_handleMessage(Message message) {
                InflateTask inflateTask = (InflateTask) message.obj;
                InflateRequest request = inflateTask.getRequest();
                if (request.getView() == null) {
                    request.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(PriorityAsyncLayoutInflater.this.mInflater, request.getResId(), request.getParent(), false));
                }
                if (request.getCallback() != null) {
                    request.getCallback().onInflateFinished(request.getView(), request.getResId(), request.getParent());
                }
                PriorityAsyncLayoutInflater.this.releaseTask(inflateTask);
                return true;
            }
        };
        this.mHandlerCallback = callback;
        this.mInflater = new BasicInflater(context);
        TransmitHandler transmitHandler = new TransmitHandler(callback);
        QmiHandler.setName2(transmitHandler, "PriorityAsyncLayoutInflater_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    @Override // com.bytedance.ies.sdk.widgets.inflater.IAsyncInflater
    public void inflate(int i, ViewGroup viewGroup, AsyncLayoutInflater.OnInflateFinishedListener onInflateFinishedListener) {
        if (onInflateFinishedListener == null) {
            return;
        }
        sExecutor.submit(obtainTask(i, viewGroup, onInflateFinishedListener));
    }

    private InflateTask obtainTask(int i, ViewGroup viewGroup, AsyncLayoutInflater.OnInflateFinishedListener onInflateFinishedListener) {
        InflateTask inflateTaskAcquire = this.mTaskPool.acquire();
        if (inflateTaskAcquire == null) {
            return new InflateTask(this, i, viewGroup, onInflateFinishedListener);
        }
        inflateTaskAcquire.reBindRequest(this, i, viewGroup, onInflateFinishedListener);
        return inflateTaskAcquire;
    }
}
