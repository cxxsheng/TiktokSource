package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent", f = "PublishTitleTemplateComponent.kt", i = {0, 0, 1}, l = {129, 166}, m = "scanAssets", n = {"this", "result", "result"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes54.dex */
public final class PublishTitleTemplateComponent$scanAssets$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PublishTitleTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishTitleTemplateComponent$scanAssets$1(PublishTitleTemplateComponent publishTitleTemplateComponent, Continuation<? super PublishTitleTemplateComponent$scanAssets$1> continuation) {
        super(continuation);
        this.this$0 = publishTitleTemplateComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t0(this);
    }
}
