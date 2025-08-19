package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo", f = "LPPConfigTipsRepo.kt", i = {0, 0}, l = {133}, m = "storeShownTips", n = {"tipsId", "tipsModel"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class LPPConfigTipsRepo$storeShownTips$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LPPConfigTipsRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPConfigTipsRepo$storeShownTips$1(LPPConfigTipsRepo lPPConfigTipsRepo, Continuation<? super LPPConfigTipsRepo$storeShownTips$1> continuation) {
        super(continuation);
        this.this$0 = lPPConfigTipsRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILJJIL(null, this);
    }
}
