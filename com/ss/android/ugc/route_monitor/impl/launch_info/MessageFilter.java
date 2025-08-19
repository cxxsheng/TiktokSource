package com.ss.android.ugc.route_monitor.impl.launch_info;

import X.C1249830iWI;
import X.C1250890iY0;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.route_monitor.ComponentType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class MessageFilter {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ss.android.ugc.route_monitor.ComponentType] */
    @JvmStatic
    public static final C1249830iWI LIZ() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ComponentType.UNKNOWN;
        ALambdaS911S0100000_27 aLambdaS911S0100000_27 = new ALambdaS911S0100000_27(objectRef, 80);
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        MessageQueue queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
        if (queue != null) {
            for (Message message = (Message) C1250890iY0.LIZJ(queue, "mMessages"); message != null; message = (Message) C1250890iY0.LIZJ(message, "next")) {
                if (((Boolean) aLambdaS911S0100000_27.invoke(message)).booleanValue()) {
                    return new C1249830iWI(message, (ComponentType) objectRef.element);
                }
            }
        }
        return null;
    }
}
