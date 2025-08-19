package com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule", f = "LongPressPanelHeaderTipsModule.kt", i = {0}, l = {253}, m = "produceAvatarsBitmaps", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LongPressPanelHeaderTipsModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$1(LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule, Continuation<? super LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$1> continuation) {
        super(continuation);
        this.this$0 = longPressPanelHeaderTipsModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIZ(null, this);
    }
}
