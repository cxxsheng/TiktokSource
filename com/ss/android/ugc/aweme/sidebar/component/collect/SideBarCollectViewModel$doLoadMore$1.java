package com.ss.android.ugc.aweme.sidebar.component.collect;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel", f = "SideBarCollectViewModel.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "doLoadMore", n = {"this"}, s = {"L$0"})
/* loaded from: classes42.dex */
public final class SideBarCollectViewModel$doLoadMore$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SideBarCollectViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarCollectViewModel$doLoadMore$1(SideBarCollectViewModel sideBarCollectViewModel, Continuation<? super SideBarCollectViewModel$doLoadMore$1> continuation) {
        super(continuation);
        this.this$0 = sideBarCollectViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g7(this);
    }
}
