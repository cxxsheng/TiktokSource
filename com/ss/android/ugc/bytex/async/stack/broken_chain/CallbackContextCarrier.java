package com.ss.android.ugc.bytex.async.stack.broken_chain;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.event.EventReporter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import java.lang.reflect.Field;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CallbackContextCarrier {
    public static final CallbackContextCarrier INSTANCE = new CallbackContextCarrier();

    public final AsyncContext capture() {
        return AsyncContextManager.capture();
    }

    @JvmStatic
    public static final void restore(boolean z) {
        if (z) {
            AsyncContextManager.restore();
        }
    }

    @JvmStatic
    public static final boolean replay(AsyncContext asyncContext) {
        if (asyncContext == null) {
            return false;
        }
        return AsyncContextManager.replay(asyncContext);
    }

    @JvmStatic
    public static final void captureAndSet(Object obj) {
        if (obj != null) {
            AsyncContext asyncContextCapture = INSTANCE.capture();
            try {
                Field field = obj.getClass().getField("_async_context");
                Intrinsics.checkExpressionValueIsNotNull(field, "thisOrClass.javaClass.getField(\"_async_context\")");
                field.set(obj, asyncContextCapture);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.asy.stack.broken_chain.CallbackContextCarrier", "captureAndSet", "java/lang/Throwable", ProfileManager.VERSION);
                if (ConfigCenter.isLocalTest) {
                    EventReporter.INSTANCE.reportException(th, O.C("CallbackContextCarrier.captureAndSet error: ", th.getMessage(), ", thisOrClass = ", obj.getClass().getName(), ", fieldName = _async_context"), MapsKt__MapsKt.emptyMap());
                }
            }
        }
    }
}
