package com.ss.android.ugc.push.permission_dialog.jsb;

import X.C15EZ;
import X.InterfaceC1761330vpI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.jsb.NotifyPushPermissionGuideOption$openAllSceneSwitch$1", f = "NotifyPushPermissionGuideOption.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NotifyPushPermissionGuideOption$openAllSceneSwitch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1761330vpI $callback;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyPushPermissionGuideOption$openAllSceneSwitch$1(InterfaceC1761330vpI interfaceC1761330vpI, Continuation<? super NotifyPushPermissionGuideOption$openAllSceneSwitch$1> continuation) {
        super(2, continuation);
        this.$callback = interfaceC1761330vpI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotifyPushPermissionGuideOption$openAllSceneSwitch$1(this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
                this.label = 1;
                if (PushPermissionDialogPuller.LIZIZ(1, "receive_push_range", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.js.NotifyPushPermissionGuideOption$openAllSceneSwitch$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        InterfaceC1761330vpI interfaceC1761330vpI = this.$callback;
        C15EZ c15ez = new C15EZ();
        c15ez.LIZIZ = ProfileManager.VERSION;
        interfaceC1761330vpI.LIZ(c15ez, "");
        return Unit.INSTANCE;
    }
}
