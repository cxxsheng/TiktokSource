package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK$appWindowEventListener$2$1$onKeyEvent$1", f = "DialogMonitorSDK.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DialogMonitorSDK$appWindowEventListener$2$1$onKeyEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ KeyEvent $event;
    public final /* synthetic */ View $rootView;
    public final /* synthetic */ Window $window;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogMonitorSDK$appWindowEventListener$2$1$onKeyEvent$1(Window window, View view, KeyEvent keyEvent, Continuation<? super DialogMonitorSDK$appWindowEventListener$2$1$onKeyEvent$1> continuation) {
        super(2, continuation);
        this.$window = window;
        this.$rootView = view;
        this.$event = keyEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DialogMonitorSDK$appWindowEventListener$2$1$onKeyEvent$1(this.$window, this.$rootView, this.$event, continuation);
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
            DialogMonitorSDK dialogMonitorSDK = DialogMonitorSDK.INSTANCE;
            ALambdaS294S0300000_20 aLambdaS294S0300000_20 = new ALambdaS294S0300000_20(this.$window, this.$rootView, this.$event, 15);
            dialogMonitorSDK.getClass();
            DialogMonitorSDK.LJFF(aLambdaS294S0300000_20);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
