package com.bytedance.timon_monitor_impl.call.stastics;

import X.C1244610iNs;
import X.C1244620iNt;
import X.C1244770iO8;
import X.C1244790iOA;
import X.HandlerC1244670iNy;
import X.InterfaceC1244680iNz;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon_monitor_impl.call.consumer.ApiCallApplogConsumer;
import com.bytedance.timon_monitor_impl.call.stastics.ActionSender;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class ActionSender {
    public static final HandlerC1244670iNy LIZ;
    public static final List<InterfaceC1244680iNz> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new ApiCallApplogConsumer());

    static {
        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("timon_action_collect", 0, 1);
        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
        final Looper looper = handlerThreadObtainReuseHandlerThreadForASM.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "thread.looper");
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0iNy
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                super.handleMessage(message);
                try {
                    Object obj = message.obj;
                    if (obj instanceof C1244770iO8) {
                        Iterator<T> it = ActionSender.LIZIZ.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1244680iNz) it.next()).LIZ((C1244770iO8) obj);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.call.stastics.ActionSender$ConsumerHandler", "com_bytedance_timon_monitor_impl_call_stastics_ActionSender$ConsumerHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    C1243720iMR.LIZLLL("Timon.ActionSender", "Action Data Consumer Crashed", th);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ActionSender_<clinit>");
        LIZ = (HandlerC1244670iNy) transmitHandler;
    }

    public static C1244770iO8 LIZ(C1244790iOA c1244790iOA, String str) {
        C1244770iO8 c1244770iO8;
        Long lLIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null) {
            c1244770iO8 = new C1244770iO8(str, "privacy_api_call", c1244790iOA, jCurrentTimeMillis);
        } else {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
            c1244770iO8 = new C1244770iO8(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null), "privacy_api_call", c1244790iOA, jCurrentTimeMillis);
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(c1244790iOA, 350));
        C1244610iNs c1244610iNs = C1244620iNt.LIZ;
        if (c1244610iNs != null && (lLIZIZ = c1244610iNs.LIZIZ()) != null && Intrinsics.areEqual(lazy.getValue(), Boolean.TRUE)) {
            Lazy lazy2 = TMThreadUtils.LIZ;
            TMThreadUtils.LJ(lLIZIZ.longValue(), new ALambdaS552S0200000_27(c1244790iOA, c1244770iO8, 25));
            return c1244770iO8;
        }
        HandlerC1244670iNy handlerC1244670iNy = LIZ;
        Message messageObtainMessage = handlerC1244670iNy.obtainMessage();
        messageObtainMessage.obj = c1244770iO8;
        handlerC1244670iNy.sendMessage(messageObtainMessage);
        return c1244770iO8;
    }
}
