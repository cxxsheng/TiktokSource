package com.ss.android.ugc.aweme.xtab.newtab.component;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent$observeData$4", f = "KMPRevisitComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class KMPRevisitComponent$observeData$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ KMPRevisitComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMPRevisitComponent$observeData$4(KMPRevisitComponent kMPRevisitComponent, Continuation<? super KMPRevisitComponent$observeData$4> continuation) {
        super(2, continuation);
        this.this$0 = kMPRevisitComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KMPRevisitComponent$observeData$4 kMPRevisitComponent$observeData$4 = new KMPRevisitComponent$observeData$4(this.this$0, continuation);
        kMPRevisitComponent$observeData$4.Z$0 = ((Boolean) obj).booleanValue();
        return kMPRevisitComponent$observeData$4;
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
                View view = this.this$0.i;
                if (view != null && view.getVisibility() != 0) {
                    view.setVisibility(0);
                }
                final KMPRevisitComponent kMPRevisitComponent = this.this$0;
                Boxing.boxBoolean(kMPRevisitComponent.b.post(new Runnable() { // from class: X.0FYV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
                        MutableLiveData<Boolean> mutableLiveData;
                        KMPRevisitComponent kMPRevisitComponent2 = kMPRevisitComponent;
                        if (kMPRevisitComponent2.v && (liveTabFeedCommonViewModelLIZLLL = kMPRevisitComponent2.LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                            KMPRevisitComponent kMPRevisitComponent3 = kMPRevisitComponent;
                            kMPRevisitComponent3.v = false;
                            kMPRevisitComponent3.LJJIIJZLJL();
                        }
                    }
                }));
            } else {
                View view2 = this.this$0.i;
                if (view2 != null && view2.getVisibility() != 4) {
                    view2.setVisibility(4);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
