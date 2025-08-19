package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BatchHandler<T> extends IMBaseHandler<T> {
    public CountDownLatch d;

    public final void F3(Function0<Unit> doPostRequest) {
        Intrinsics.checkNotNullParameter(doPostRequest, "doPostRequest");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            this.d = countDownLatch;
            doPostRequest.invoke();
            countDownLatch.await(20L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.con3.BatchHandler", "processSingleBatch", "java/lang/Throwable", ProfileManager.VERSION);
            countDownLatch.countDown();
            loge("processSingleBatch_cmd=" + this.a, th);
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void h3(RequestItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.h3(item);
        try {
            CountDownLatch countDownLatch = this.d;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            this.d = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.con3.BatchHandler", "beforeResponse", "java/lang/Throwable", ProfileManager.VERSION);
            loge("beforeResponse_cmd=" + this.a, th);
        }
    }

    public BatchHandler(int i, IMSdkContext iMSdkContext, IRequestListener<T> iRequestListener) {
        super(i, iMSdkContext, iRequestListener);
    }
}
