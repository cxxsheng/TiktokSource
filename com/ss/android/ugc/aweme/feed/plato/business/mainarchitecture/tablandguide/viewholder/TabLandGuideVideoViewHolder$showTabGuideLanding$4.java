package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder;

import android.view.ViewGroup;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$showTabGuideLanding$4", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class TabLandGuideVideoViewHolder$showTabGuideLanding$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TabLandGuideVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideVideoViewHolder$showTabGuideLanding$4(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, Continuation<? super TabLandGuideVideoViewHolder$showTabGuideLanding$4> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideVideoViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideVideoViewHolder$showTabGuideLanding$4(this.this$0, continuation);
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
            ViewGroup viewGroup = this.this$0.o4;
            Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getItemViewContainer$p(...)");
            CJPayViewExtensionsKt.viewGone(viewGroup);
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.this$0.q4;
            if (penetrateTouchRelativeLayout != null) {
                CJPayViewExtensionsKt.viewVisible(penetrateTouchRelativeLayout);
            }
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.this$0;
            if (tabLandGuideVideoViewHolder.J4) {
                tabLandGuideVideoViewHolder.openCleanMode(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
