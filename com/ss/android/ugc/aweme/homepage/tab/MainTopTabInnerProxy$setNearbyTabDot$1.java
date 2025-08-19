package com.ss.android.ugc.aweme.homepage.tab;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy", f = "MainTopTabInnerProxy.kt", i = {}, l = {BaseNotice.CREATOR, 64}, m = "setNearbyTabDot", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MainTopTabInnerProxy$setNearbyTabDot$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MainTopTabInnerProxy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTopTabInnerProxy$setNearbyTabDot$1(MainTopTabInnerProxy mainTopTabInnerProxy, Continuation<? super MainTopTabInnerProxy$setNearbyTabDot$1> continuation) {
        super(continuation);
        this.this$0 = mainTopTabInnerProxy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.pj(null, null, null, this);
    }
}
