package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.utils;

import X.InterfaceC20437014rF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PigeonImHandler implements IImHandler {
    public final Handler handler;
    public boolean isMainHandler;
    public WeakReference<IHandle> mRef;
    public IHandle mRef2;
    public String name;

    public final Handler getHandler() {
        return this.handler;
    }

    public final WeakReference<IHandle> getMRef() {
        return this.mRef;
    }

    public final IHandle getMRef2() {
        return this.mRef2;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isMainHandler() {
        return this.isMainHandler;
    }

    public final void setMRef(WeakReference<IHandle> weakReference) {
        this.mRef = weakReference;
    }

    public final void setMRef2(IHandle iHandle) {
        this.mRef2 = iHandle;
    }

    public final void setMainHandler(boolean z) {
        this.isMainHandler = z;
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public boolean hasMessages(int i) {
        return QmiHandler.hasMessages2(this.handler, i);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeCallbacksAndMessages(Object obj) {
        QmiHandler.removeCallbacksAndMessages2(this.handler, obj);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeMessages(int i) {
        QmiHandler.removeMessages2(this.handler, i);
    }

    public final void sendEmptyMessage(int i) {
        this.handler.sendEmptyMessage(i);
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public Message obtainMessage(int i) {
        Message messageObtainMessage = this.handler.obtainMessage(i);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        return messageObtainMessage;
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public boolean post(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return this.handler.post(r);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeCallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QmiHandler.removeCallbacks2(this.handler, runnable);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.handler.sendMessage(msg);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessageAtFront(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AsyncStackHandler.sendMessageAtFrontOfQueue(this.handler, msg);
    }

    public PigeonImHandler(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.name = "";
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "PigeonImHandler_<init>_handler");
        this.handler = transmitHandler;
        this.isMainHandler = Intrinsics.areEqual(looper, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public final void sendEmptyMessageDelayed(int i, long j) {
        this.handler.sendEmptyMessageDelayed(i, j);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void postDelayed(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.handler.postDelayed(runnable, j);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeMessages(int i, Object obj) {
        QmiHandler.removeMessages2(this.handler, i, obj);
    }

    public final boolean sendMessageAtTime(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return this.handler.sendMessageAtTime(msg, j);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessageDelayed(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.handler.sendMessageDelayed(msg, j);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PigeonImHandler(Looper looper, IHandle iHandle, InterfaceC20437014rF pigeonExtendContext) {
        this(looper, iHandle, true, pigeonExtendContext);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(pigeonExtendContext, "pigeonExtendContext");
    }

    public PigeonImHandler(final Looper looper, IHandle iHandle, final boolean z, final InterfaceC20437014rF pigeonExtendContext) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(pigeonExtendContext, "pigeonExtendContext");
        this.name = "";
        if (z) {
            this.mRef = new WeakReference<>(iHandle);
        } else {
            this.mRef2 = iHandle;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.14Tx
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final void dispatchMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJII(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(msg, "msg");
                try {
                    super.dispatchMessage(msg);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.ut.PigeonImHandler$1", "com_ss_android_ecom_pigeon_imcloudproxy_impl_multi_imsdk_extend_utils_PigeonImHandler$1_fork_by_async_dispatchMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    pigeonExtendContext.LIZ().alogi("PigeonImHandler", "handleMessageException", thM1869exceptionOrNullimpl);
                }
            }

            public final void LJII(Message msg) {
                IHandle mRef2;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (z) {
                    WeakReference<IHandle> mRef = this.getMRef();
                    if (mRef != null) {
                        mRef2 = mRef.get();
                    } else {
                        return;
                    }
                } else {
                    mRef2 = this.getMRef2();
                }
                if (mRef2 != null) {
                    try {
                        mRef2.handleMsg(msg);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.ut.PigeonImHandler$1", "com_ss_android_ecom_pigeon_imcloudproxy_impl_multi_imsdk_extend_utils_PigeonImHandler$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        pigeonExtendContext.LIZ().alogi("PigeonImHandler", "handleMessageException", thM1869exceptionOrNullimpl);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PigeonImHandler_<init>");
        this.handler = transmitHandler;
        this.isMainHandler = Intrinsics.areEqual(looper, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }
}
