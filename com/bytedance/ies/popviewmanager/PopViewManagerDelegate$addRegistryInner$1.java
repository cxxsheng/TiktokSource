package com.bytedance.ies.popviewmanager;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$addRegistryInner$1", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PopViewManagerDelegate$addRegistryInner$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public PopViewManagerDelegate$addRegistryInner$1(Continuation<? super PopViewManagerDelegate$addRegistryInner$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$addRegistryInner$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
            PopViewManagerDelegate.LJIIZILJ = true;
            PopViewManagerDelegate.LIZ.getClass();
            try {
                Iterator it = ((ArrayList) PopViewManagerDelegate.LJIJJLI).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ((ArrayList) PopViewManagerDelegate.LJIJJLI).clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.PopViewManagerDelegate", "flushDelayTriggers", "java/lang/Exception", ProfileManager.VERSION);
                IExceptionHandlerKt.LIZIZ("flushDelayTriggers failed", e, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
