package com.ss.android.ugc.aweme.sidebar.component.playlet;

import X.C1BQX;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.playlet.SideBarPlayletEntranceComponent$playStateListener$2$1$onPlayComplete$1", f = "SideBarPlayletEntranceComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SideBarPlayletEntranceComponent$playStateListener$2$1$onPlayComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SideBarPlayletEntranceComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarPlayletEntranceComponent$playStateListener$2$1$onPlayComplete$1(SideBarPlayletEntranceComponent sideBarPlayletEntranceComponent, Continuation<? super SideBarPlayletEntranceComponent$playStateListener$2$1$onPlayComplete$1> continuation) {
        super(2, continuation);
        this.this$0 = sideBarPlayletEntranceComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SideBarPlayletEntranceComponent$playStateListener$2$1$onPlayComplete$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strZk1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SideBarPlayletEntranceComponent sideBarPlayletEntranceComponent = this.this$0;
            if (sideBarPlayletEntranceComponent.f == null || (strZk1 = HomeSideBarDataViewModel.Zk1(sideBarPlayletEntranceComponent.a.LIZIZ)) == null) {
                strZk1 = "";
            }
            if (!TextUtils.isEmpty(strZk1)) {
                SideBarPlayletEntranceComponent sideBarPlayletEntranceComponent2 = this.this$0;
                if (sideBarPlayletEntranceComponent2.g != null) {
                    HomeSideBarPlayletViewModel.Zk1(strZk1, new ALambdaS904S0100000_20(sideBarPlayletEntranceComponent2, 321));
                }
            } else {
                C1BQX.LIZIZ.LJIIIIZZ("SideBarPlayletEntrance", "playlet str data is null");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
