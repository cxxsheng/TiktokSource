package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C0APH;
import X.C932160aFv;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$6", f = "FullScreenTopToolBarComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class FullScreenTopToolBarComponent$observeData$6 extends SuspendLambda implements Function2<C0APH, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C932160aFv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenTopToolBarComponent$observeData$6(C932160aFv c932160aFv, Continuation<? super FullScreenTopToolBarComponent$observeData$6> continuation) {
        super(2, continuation);
        this.this$0 = c932160aFv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullScreenTopToolBarComponent$observeData$6 fullScreenTopToolBarComponent$observeData$6 = new FullScreenTopToolBarComponent$observeData$6(this.this$0, continuation);
        fullScreenTopToolBarComponent$observeData$6.L$0 = obj;
        return fullScreenTopToolBarComponent$observeData$6;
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
            C932160aFv c932160aFv = this.this$0;
            int i = c932160aFv.g;
            int i2 = c0aph.LIZ;
            if (i == i2) {
                return Unit.INSTANCE;
            }
            c932160aFv.g = i2;
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = c932160aFv.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f13753m) != null) {
                mutableLiveData.setValue(c0aph);
            }
            LiveChannelMultiTabView liveChannelMultiTabView = this.this$0.k;
            if (liveChannelMultiTabView != null) {
                liveChannelMultiTabView.LJ(c0aph);
            }
            this.this$0.LJIJI();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
