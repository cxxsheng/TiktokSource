package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow;

import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.SearchAiSevenSplitUIModule$onSlide$1", f = "SearchAiSevenSplitUIModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class SearchAiSevenSplitUIModule$onSlide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ float $slideOffset;
    public int label;
    public final /* synthetic */ SearchAiSevenSplitUIModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiSevenSplitUIModule$onSlide$1(SearchAiSevenSplitUIModule searchAiSevenSplitUIModule, float f, Continuation<? super SearchAiSevenSplitUIModule$onSlide$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAiSevenSplitUIModule;
        this.$slideOffset = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiSevenSplitUIModule$onSlide$1(this.this$0, this.$slideOffset, continuation);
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
            float windowContentHeight = ScreenUtils.getWindowContentHeight(this.this$0.LIZ);
            SearchAiSevenSplitUIModule searchAiSevenSplitUIModule = this.this$0;
            searchAiSevenSplitUIModule.LJIIIIZZ("onPanelSlideOffsetChanged", MapsKt__MapsKt.mapOf(TuplesKt.to("show_height", Boxing.boxFloat(windowContentHeight * searchAiSevenSplitUIModule.LIZJ * (1 + this.$slideOffset))), TuplesKt.to("total_height", Boxing.boxFloat(this.this$0.LIZ(0.0f)))));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
