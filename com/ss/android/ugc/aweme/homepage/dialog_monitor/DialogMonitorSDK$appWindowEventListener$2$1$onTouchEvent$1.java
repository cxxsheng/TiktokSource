package com.ss.android.ugc.aweme.homepage.dialog_monitor;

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
import kotlin.jvm.internal.ALambdaS0S0201004_20;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK$appWindowEventListener$2$1$onTouchEvent$1", f = "DialogMonitorSDK.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DialogMonitorSDK$appWindowEventListener$2$1$onTouchEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $action;
    public final /* synthetic */ float $rawX;
    public final /* synthetic */ float $rawY;
    public final /* synthetic */ View $rootView;
    public final /* synthetic */ Window $window;
    public final /* synthetic */ float $x;
    public final /* synthetic */ float $y;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogMonitorSDK$appWindowEventListener$2$1$onTouchEvent$1(float f, float f2, Window window, View view, int i, float f3, float f4, Continuation<? super DialogMonitorSDK$appWindowEventListener$2$1$onTouchEvent$1> continuation) {
        super(2, continuation);
        this.$x = f;
        this.$y = f2;
        this.$window = window;
        this.$rootView = view;
        this.$action = i;
        this.$rawX = f3;
        this.$rawY = f4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DialogMonitorSDK$appWindowEventListener$2$1$onTouchEvent$1(this.$x, this.$y, this.$window, this.$rootView, this.$action, this.$rawX, this.$rawY, continuation);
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
            ALambdaS0S0201004_20 aLambdaS0S0201004_20 = new ALambdaS0S0201004_20(this.$x, this.$y, this.$window, this.$rootView, this.$action, this.$rawX, this.$rawY, 0);
            dialogMonitorSDK.getClass();
            DialogMonitorSDK.LJFF(aLambdaS0S0201004_20);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
