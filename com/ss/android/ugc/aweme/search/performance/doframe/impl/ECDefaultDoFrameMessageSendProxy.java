package com.ss.android.ugc.aweme.search.performance.doframe.impl;

import X.AbstractC653802a5;
import X.InterfaceC1185530gqa;
import X.InterfaceC1185540gqb;
import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.gfx.DoFrameController;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECDefaultDoFrameMessageSendProxy implements DoFrameController.DoFrameMessageSendProxy {
    public InterfaceC1185540gqb LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECDefaultDoFrameMessageSendProxy$doFrameMessageProcessor$2) new Function0<AbstractC653802a5>() { // from class: com.ss.android.ugc.aweme.search.performance.doframe.impl.ECDefaultDoFrameMessageSendProxy$doFrameMessageProcessor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AbstractC653802a5 invoke() {
            try {
                Object field = DoubleReflector.readField(Choreographer.getInstance(), "mHandler");
                if (field instanceof Handler) {
                    Handler handler = (Handler) field;
                    if (handler != null) {
                        return new AbstractC653802a5(handler) { // from class: X.02QE
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(handler);
                                Intrinsics.checkNotNullParameter(handler, "frameHandler");
                            }
                        };
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.pe.dof.im.ECDefaultDoFrameMessageSendProxy$doFrameMessageProcessor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return new AbstractC653802a5() { // from class: X.02Dc
                {
                    QmiHandler.setName2(new TransmitHandler() { // from class: X.02Db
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
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.pe.dof.im.DefaultDoFrameMessageProcessor$DefaultHandler", "com_ss_android_ugc_aweme_search_performance_doframe_impl_DefaultDoFrameMessageProcessor$DefaultHandler_fork_by_async_dispatchMessage", "java/lang/Throwable", ProfileManager.VERSION);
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
        InterfaceC1185540gqb interfaceC1185540gqb;
        if (handler == null || message == null || message.getCallback() == null || (interfaceC1185540gqb = this.LIZ) == null) {
            return false;
        }
        interfaceC1185540gqb.LIZ(j);
        return ((InterfaceC1185530gqa) this.LIZIZ.getValue()).LIZIZ(message, j);
    }
}
