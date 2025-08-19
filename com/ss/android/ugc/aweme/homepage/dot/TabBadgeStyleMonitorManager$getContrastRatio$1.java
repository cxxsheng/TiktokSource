package com.ss.android.ugc.aweme.homepage.dot;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager", f = "TabBadgeStyleMonitorManager.kt", i = {0}, l = {124}, m = "getContrastRatio", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class TabBadgeStyleMonitorManager$getContrastRatio$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TabBadgeStyleMonitorManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBadgeStyleMonitorManager$getContrastRatio$1(TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager, Continuation<? super TabBadgeStyleMonitorManager$getContrastRatio$1> continuation) {
        super(continuation);
        this.this$0 = tabBadgeStyleMonitorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
