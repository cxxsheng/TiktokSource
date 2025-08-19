package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home;

import X.C037U;
import X.C037V;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initNewSession$2", f = "HomeController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HomeController$initNewSession$2 extends SuspendLambda implements Function2<C037V, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HomeController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeController$initNewSession$2(HomeController homeController, Continuation<? super HomeController$initNewSession$2> continuation) {
        super(2, continuation);
        this.this$0 = homeController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeController$initNewSession$2 homeController$initNewSession$2 = new HomeController$initNewSession$2(this.this$0, continuation);
        homeController$initNewSession$2.L$0 = obj;
        return homeController$initNewSession$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C037V c037v, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c037v, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolLIZ;
        int i;
        C037U c037uLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C037V c037v = (C037V) this.L$0;
            AppCompatImageView appCompatImageView = this.this$0.LJIIL;
            if (appCompatImageView != null) {
                if (c037v != null && (c037uLIZ = c037v.LIZ()) != null) {
                    boolLIZ = c037uLIZ.LIZ();
                } else {
                    boolLIZ = null;
                }
                if (Intrinsics.areEqual(boolLIZ, Boolean.TRUE)) {
                    i = 8;
                } else {
                    i = 0;
                }
                appCompatImageView.setVisibility(i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
