package com.bytedance.push.notification;

import X.C451280Hg3;
import X.InterfaceC451330Hg8;
import X.RunnableC451290Hg4;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.AsyncImageDownloader;
import com.bytedance.android.service.manager.push.notification.ImageDownloadCallback;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes3.dex */
public class AsyncImageDownloadWrapper implements AsyncImageDownloader, Handler.Callback {
    public Handler mHandler;
    public final InterfaceC451330Hg8 mImageDownloader;

    public boolean com_bytedance_push_notification_AsyncImageDownloadWrapper_fork_by_async_handleMessage(Message message) {
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_push_notification_AsyncImageDownloadWrapper_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public AsyncImageDownloadWrapper(InterfaceC451330Hg8 interfaceC451330Hg8) {
        this.mImageDownloader = interfaceC451330Hg8;
    }

    @Override // com.bytedance.android.service.manager.push.notification.AsyncImageDownloader, X.InterfaceC451330Hg8
    public Bitmap downloadImage(C451280Hg3 c451280Hg3) {
        return this.mImageDownloader.downloadImage(c451280Hg3);
    }

    @Override // com.bytedance.android.service.manager.push.notification.AsyncImageDownloader
    public void asyncDownloadImage(C451280Hg3 c451280Hg3, ImageDownloadCallback imageDownloadCallback) {
        if (this.mHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(transmitHandler, "AsyncImageDownloadWrapper_asyncDownloadImage_mHandler");
            this.mHandler = transmitHandler;
        }
        ThreadPlus.submitRunnable(new RunnableC451290Hg4(this, c451280Hg3, imageDownloadCallback));
    }
}
