package com.ss.android.image;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.cache.common.CacheEvent;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.common.CacheKey;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Iterator;

/* loaded from: classes48.dex */
public class TTCacheEventListener implements CacheEventListener, WeakHandler.IHandler {
    public static TTCacheEventListener sInstance;
    public WeakContainer<OnDiskCacheListener> mContainer = new WeakContainer<>();
    public WeakHandler mHandler;

    public interface OnDiskCacheListener {
        void onWriteException(CacheKey cacheKey);

        void onWriteSuccess(CacheKey cacheKey);
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onCleared() {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onEviction(CacheEvent cacheEvent) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onHit(CacheEvent cacheEvent) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onMiss(CacheEvent cacheEvent) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onReadException(CacheEvent cacheEvent) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onWriteAttempt(CacheEvent cacheEvent) {
    }

    public static synchronized TTCacheEventListener getInstance() {
        if (sInstance == null) {
            sInstance = new TTCacheEventListener();
        }
        return sInstance;
    }

    public TTCacheEventListener() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Image-Sync-HandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        WeakHandler weakHandler = new WeakHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(weakHandler, "TTCacheEventListener_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    public void registerOnDiskCacheListener(OnDiskCacheListener onDiskCacheListener) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, onDiskCacheListener));
    }

    public void unregisterOnDiskCacheListener(OnDiskCacheListener onDiskCacheListener) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, onDiskCacheListener));
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onWriteException(CacheEvent cacheEvent) {
        CacheKey cacheKey;
        WeakHandler weakHandler = this.mHandler;
        if (cacheEvent != null) {
            cacheKey = cacheEvent.getCacheKey();
        } else {
            cacheKey = null;
        }
        this.mHandler.sendMessage(weakHandler.obtainMessage(4, cacheKey));
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void onWriteSuccess(CacheEvent cacheEvent) {
        CacheKey cacheKey;
        WeakHandler weakHandler = this.mHandler;
        if (cacheEvent != null) {
            cacheKey = cacheEvent.getCacheKey();
        } else {
            cacheKey = null;
        }
        this.mHandler.sendMessage(weakHandler.obtainMessage(3, cacheKey));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        WeakContainer<OnDiskCacheListener> weakContainer;
        int i = message.what;
        if (i == 1) {
            if (this.mContainer == null) {
                this.mContainer = new WeakContainer<>();
            }
            Object obj = message.obj;
            if ((obj instanceof OnDiskCacheListener) && !this.mContainer.contains(obj)) {
                this.mContainer.add(message.obj);
                return;
            }
            return;
        }
        if (i == 2) {
            if (this.mContainer == null) {
                this.mContainer = new WeakContainer<>();
            }
            Object obj2 = message.obj;
            if (!(obj2 instanceof OnDiskCacheListener)) {
                return;
            }
            this.mContainer.remove(obj2);
            return;
        }
        if (i == 3) {
            WeakContainer<OnDiskCacheListener> weakContainer2 = this.mContainer;
            if (weakContainer2 == null || !(message.obj instanceof CacheKey)) {
                return;
            }
            Iterator<OnDiskCacheListener> it = weakContainer2.iterator();
            while (it.hasNext()) {
                OnDiskCacheListener next = it.next();
                if (next != null) {
                    next.onWriteSuccess((CacheKey) message.obj);
                }
            }
            return;
        }
        if (i != 4 || (weakContainer = this.mContainer) == null || !(message.obj instanceof CacheKey)) {
            return;
        }
        Iterator<OnDiskCacheListener> it2 = weakContainer.iterator();
        while (it2.hasNext()) {
            OnDiskCacheListener next2 = it2.next();
            if (next2 != null) {
                next2.onWriteException((CacheKey) message.obj);
            }
        }
    }
}
