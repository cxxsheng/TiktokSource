package com.bytedance.android.xr.fusion.feedshare.together;

import X.C1824350xSw;
import androidx.drawerlayout.widget.DrawerLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.xr.fusion.feedshare.together.FeedShareSpreadGuideLandScapeDialog$initSlideView$4", f = "FeedShareSpreadGuideLandScapeDialog.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FeedShareSpreadGuideLandScapeDialog$initSlideView$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1824350xSw this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareSpreadGuideLandScapeDialog$initSlideView$4(C1824350xSw c1824350xSw, Continuation<? super FeedShareSpreadGuideLandScapeDialog$initSlideView$4> continuation) {
        super(2, continuation);
        this.this$0 = c1824350xSw;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedShareSpreadGuideLandScapeDialog$initSlideView$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DrawerLayout drawerLayout = this.this$0.c;
        if (drawerLayout != null) {
            drawerLayout.openDrawer(8388613);
        }
        return Unit.INSTANCE;
    }
}
