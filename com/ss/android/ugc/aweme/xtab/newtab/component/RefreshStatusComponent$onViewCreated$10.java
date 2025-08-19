package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C932530aGW;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$10", f = "RefreshStatusComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RefreshStatusComponent$onViewCreated$10 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ RefreshStatusComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshStatusComponent$onViewCreated$10(RefreshStatusComponent refreshStatusComponent, Continuation<? super RefreshStatusComponent$onViewCreated$10> continuation) {
        super(2, continuation);
        this.this$0 = refreshStatusComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RefreshStatusComponent$onViewCreated$10 refreshStatusComponent$onViewCreated$10 = new RefreshStatusComponent$onViewCreated$10(this.this$0, continuation);
        refreshStatusComponent$onViewCreated$10.Z$0 = ((Boolean) obj).booleanValue();
        return refreshStatusComponent$onViewCreated$10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                RefreshStatusComponent refreshStatusComponent = this.this$0;
                if (!refreshStatusComponent.f) {
                    C932530aGW.LJ(refreshStatusComponent.c, "showEmptyStatusView");
                    DmtStatusView dmtStatusViewLJIJ = refreshStatusComponent.LJIJ(true);
                    if (dmtStatusViewLJIJ != null) {
                        dmtStatusViewLJIJ.showEmpty();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
