package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C0APH;
import X.C932160aFv;
import X.C932530aGW;
import X.C932900aH7;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$4", f = "FullScreenTopToolBarComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class FullScreenTopToolBarComponent$observeData$4 extends SuspendLambda implements Function2<C932900aH7, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C932160aFv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenTopToolBarComponent$observeData$4(C932160aFv c932160aFv, Continuation<? super FullScreenTopToolBarComponent$observeData$4> continuation) {
        super(2, continuation);
        this.this$0 = c932160aFv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullScreenTopToolBarComponent$observeData$4 fullScreenTopToolBarComponent$observeData$4 = new FullScreenTopToolBarComponent$observeData$4(this.this$0, continuation);
        fullScreenTopToolBarComponent$observeData$4.L$0 = obj;
        return fullScreenTopToolBarComponent$observeData$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C932900aH7 c932900aH7, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c932900aH7, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        LiveChannelMultiTabView liveChannelMultiTabView;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C932900aH7 c932900aH7 = (C932900aH7) this.L$0;
            if (c932900aH7 != null) {
                if (c932900aH7.LIZIZ) {
                    C932530aGW.LJ(this.this$0.d, "tab data consumed, return");
                    return Unit.INSTANCE;
                }
                List<C0APH> list = c932900aH7.LIZ;
                if (list != null) {
                    C932160aFv c932160aFv = this.this$0;
                    ((ArrayList) c932160aFv.f).clear();
                    Boxing.boxBoolean(((ArrayList) c932160aFv.f).addAll(list));
                }
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.this$0.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && (value = mutableLiveData.getValue()) != null) {
                C932160aFv c932160aFv2 = this.this$0;
                if (value.booleanValue() && (liveChannelMultiTabView = c932160aFv2.k) != null) {
                    List<C0APH> list2 = c932160aFv2.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c932160aFv2.d);
                    sb.append(" % observeData");
                    liveChannelMultiTabView.LIZ(StringBuilderCache.release(sb), list2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
