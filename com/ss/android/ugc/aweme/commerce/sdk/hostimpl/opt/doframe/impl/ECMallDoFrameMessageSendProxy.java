package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.impl;

import X.AbstractC653702a4;
import X.InterfaceC19526311Kw;
import X.InterfaceC19526611Kz;
import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.gfx.DoFrameController;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ECMallDoFrameMessageSendProxy implements DoFrameController.DoFrameMessageSendProxy {
    public InterfaceC19526611Kz LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECMallDoFrameMessageSendProxy$doFrameMessageProcessor$2) new Function0<AbstractC653702a4>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.impl.ECMallDoFrameMessageSendProxy$doFrameMessageProcessor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AbstractC653702a4 invoke() {
            try {
                Object field = DoubleReflector.readField(Choreographer.getInstance(), "mHandler");
                if (field instanceof Handler) {
                    Handler handler = (Handler) field;
                    if (handler != null) {
                        return new AbstractC653702a4(handler) { // from class: X.02QD
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(handler);
                                Intrinsics.checkNotNullParameter(handler, "frameHandler");
                            }
                        };
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.op.dof.im.ECMallDoFrameMessageSendProxy$doFrameMessageProcessor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("ECMallDoFrameMessageSendProxy", "get frame handler failed", th);
            }
            return new AbstractC653702a4() { // from class: X.02DZ
                {
                    QmiHandler.setName2(new TransmitHandler() { // from class: X.02DY
                        {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                        }

                        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                        public final void dispatchMessage(Message msg) {
                            try {
                                StackCarrier.replay(msg);
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                try {
                                    super.dispatchMessage(msg);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.hos1.op.dof.im.DefaultDoFrameMessageProcessor$DefaultHandler", "com_ss_android_ugc_aweme_commerce_sdk_hostimpl_opt_doframe_impl_DefaultDoFrameMessageProcessor$DefaultHandler_fork_by_async_dispatchMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                                }
                            } finally {
                                StackCarrier.restore();
                            }
                        }
                    }, "DefaultDoFrameMessageProcessor_<init>");
                }
            };
        }
    });

    @Override // com.bytedance.common.jato.gfx.DoFrameController.DoFrameMessageSendProxy
    public final boolean sendDoFrameMessageAtTime(Handler handler, Message message, long j) {
        InterfaceC19526611Kz interfaceC19526611Kz;
        if (handler == null || message == null || message.getCallback() == null || (interfaceC19526611Kz = this.LIZ) == null) {
            return false;
        }
        interfaceC19526611Kz.LIZ(j);
        return ((InterfaceC19526311Kw) this.LIZIZ.getValue()).LIZIZ(message, j);
    }
}
