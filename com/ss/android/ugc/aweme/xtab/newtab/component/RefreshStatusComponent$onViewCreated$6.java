package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C932530aGW;
import X.C933550aIA;
import android.os.SystemClock;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$6", f = "RefreshStatusComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RefreshStatusComponent$onViewCreated$6 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ RefreshStatusComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshStatusComponent$onViewCreated$6(RefreshStatusComponent refreshStatusComponent, Continuation<? super RefreshStatusComponent$onViewCreated$6> continuation) {
        super(2, continuation);
        this.this$0 = refreshStatusComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RefreshStatusComponent$onViewCreated$6 refreshStatusComponent$onViewCreated$6 = new RefreshStatusComponent$onViewCreated$6(this.this$0, continuation);
        refreshStatusComponent$onViewCreated$6.Z$0 = ((Boolean) obj).booleanValue();
        return refreshStatusComponent$onViewCreated$6;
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
                    C932530aGW.LJ(refreshStatusComponent.c, "showLoadingStatusView");
                    DmtStatusView dmtStatusViewLJIJ = refreshStatusComponent.LJIJ(true);
                    if (dmtStatusViewLJIJ != null) {
                        dmtStatusViewLJIJ.setVisibility(0);
                        dmtStatusViewLJIJ.showLoading();
                    }
                }
            } else {
                C933550aIA.LIZ.getClass();
                if (C933550aIA.LJJIJLIJ <= 0) {
                    C933550aIA.LJJIJLIJ = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                }
                RefreshStatusComponent refreshStatusComponent2 = this.this$0;
                refreshStatusComponent2.getClass();
                DmtStatusView dmtStatusViewLJIJ2 = refreshStatusComponent2.LJIJ(true ^ LiveTabPerformanceOptSetting.LIZ(8));
                if (dmtStatusViewLJIJ2 != null) {
                    dmtStatusViewLJIJ2.setVisibility(8);
                    C932530aGW.LJ(refreshStatusComponent2.c, "resetDmtStatusView");
                    dmtStatusViewLJIJ2.reset();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
