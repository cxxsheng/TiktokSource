package com.ss.android.ugc.aweme.sidebar.entrance;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel", f = "HomeSideBarContainerViewModel.kt", i = {3, 3, 3, 3, 3, 3}, l = {256, 264, 273, 279, 287, 304, 319, 323}, m = "isBusinessInSideBarSuspendInner", n = {"this", "businessId", "callback", "needCheckFirstPage", "mainActivity", "sideBarFrag"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes14.dex */
public final class HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HomeSideBarContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$1(HomeSideBarContainerViewModel homeSideBarContainerViewModel, Continuation<? super HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$1> continuation) {
        super(continuation);
        this.this$0 = homeSideBarContainerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.jl1(null, null, this);
    }
}
