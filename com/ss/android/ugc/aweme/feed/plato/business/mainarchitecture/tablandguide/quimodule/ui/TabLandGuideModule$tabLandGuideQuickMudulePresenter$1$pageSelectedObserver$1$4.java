package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui;

import X.C1D5G;
import android.view.ViewGroup;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4", f = "TabLandGuideModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TabLandGuideModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4(TabLandGuideModule tabLandGuideModule, Continuation<? super TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4(this.this$0, continuation);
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
            ViewGroup viewGroupLJIL = this.this$0.LJIL();
            Intrinsics.checkNotNullExpressionValue(viewGroupLJIL, "access$getItemViewContainer(...)");
            CJPayViewExtensionsKt.viewGone(viewGroupLJIL);
            C1D5G c1d5g = (C1D5G) this.this$0.n.getValue();
            if (c1d5g != null) {
                String str = this.this$0.q;
                if (str == null) {
                    str = "homepage_mall";
                }
                c1d5g.Bh1(str);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
