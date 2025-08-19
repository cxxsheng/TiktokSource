package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2", f = "SkylightTabsComponent.kt", i = {0}, l = {73}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SkylightTabsComponentKt$SkylightTabsComponent$1$1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1(SkylightTabsComponentKt$SkylightTabsComponent$1$1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
