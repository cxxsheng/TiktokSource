package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C0APH;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent$observeData$4", f = "LiveMultiTabComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveMultiTabComponent$observeData$4 extends SuspendLambda implements Function2<C0APH, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveMultiTabComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMultiTabComponent$observeData$4(LiveMultiTabComponent liveMultiTabComponent, Continuation<? super LiveMultiTabComponent$observeData$4> continuation) {
        super(2, continuation);
        this.this$0 = liveMultiTabComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveMultiTabComponent$observeData$4 liveMultiTabComponent$observeData$4 = new LiveMultiTabComponent$observeData$4(this.this$0, continuation);
        liveMultiTabComponent$observeData$4.L$0 = obj;
        return liveMultiTabComponent$observeData$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0APH c0aph, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0aph, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<C0APH> mutableLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0APH c0aph = (C0APH) this.L$0;
            if (c0aph == null) {
                return Unit.INSTANCE;
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.this$0.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f13753m) != null) {
                mutableLiveData.setValue(c0aph);
            }
            LiveChannelMultiTabView liveChannelMultiTabView = this.this$0.h;
            if (liveChannelMultiTabView != null) {
                liveChannelMultiTabView.LJ(c0aph);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
