package com.lynx.tasm.ui.image;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class ImageRequestJobScheduler extends TransmitHandlerThread {
    public static volatile ImageRequestJobScheduler sInstance;
    public CallbackRunnable _d_p;
    public List<Runnable> mCacheAsyncRunnableList;
    public List<Runnable> mCacheRunnableList;
    public Handler mImageAsyncHandler;
    public Handler mImageBgHandler;

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_lynx_tasm_ui_image_ImageRequestJobScheduler_fork_by_async_onLooperPrepared();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public ImageRequestJobScheduler() {
        super("Lynx_image");
        ThreadMethodProxy.start(this);
    }

    public static ImageRequestJobScheduler instance() {
        if (sInstance == null) {
            synchronized (ImageRequestJobScheduler.class) {
                if (sInstance == null) {
                    sInstance = new ImageRequestJobScheduler();
                }
            }
        }
        return sInstance;
    }

    public void com_lynx_tasm_ui_image_ImageRequestJobScheduler_fork_by_async_onLooperPrepared() {
        super.onLooperPrepared();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImageRequestJobScheduler_com_lynx_tasm_ui_image_ImageRequestJobScheduler_fork_by_async_onLooperPrepared");
        transmitHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.ImageRequestJobScheduler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ImageRequestJobScheduler.this.handleLooperPreparedOnUIThread();
            }
        });
    }

    public void handleLooperPreparedOnUIThread() {
        TransmitHandler transmitHandler = new TransmitHandler(getLooper());
        QmiHandler.setName2(transmitHandler, "ImageRequestJobScheduler_handleLooperPreparedOnUIThread_mImageAsyncHandler");
        this.mImageAsyncHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler2, "ImageRequestJobScheduler_handleLooperPreparedOnUIThread_mImageBgHandler");
        this.mImageBgHandler = transmitHandler2;
        List<Runnable> list = this.mCacheRunnableList;
        if (list != null && !list.isEmpty()) {
            Iterator<Runnable> it = this.mCacheRunnableList.iterator();
            while (it.hasNext()) {
                this.mImageBgHandler.post(it.next());
            }
            this.mCacheRunnableList.clear();
        }
        List<Runnable> list2 = this.mCacheAsyncRunnableList;
        if (list2 != null && !list2.isEmpty()) {
            Iterator<Runnable> it2 = this.mCacheAsyncRunnableList.iterator();
            while (it2.hasNext()) {
                this.mImageAsyncHandler.post(it2.next());
            }
            this.mCacheAsyncRunnableList.clear();
        }
    }

    public void schedule(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            return;
        }
        Handler handler = this.mImageBgHandler;
        if (handler == null) {
            if (this.mCacheRunnableList == null) {
                this.mCacheRunnableList = new LinkedList();
            }
            this.mCacheRunnableList.add(runnable);
            return;
        }
        handler.post(runnable);
    }

    public void scheduleAsync(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            return;
        }
        Handler handler = this.mImageAsyncHandler;
        if (handler == null) {
            if (this.mCacheAsyncRunnableList == null) {
                this.mCacheAsyncRunnableList = new LinkedList();
            }
            this.mCacheAsyncRunnableList.add(runnable);
            return;
        }
        handler.post(runnable);
    }
}
