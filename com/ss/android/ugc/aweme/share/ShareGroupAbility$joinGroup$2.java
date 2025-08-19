package com.ss.android.ugc.aweme.share;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share.ShareGroupAbility", f = "ShareGroupAbility.kt", i = {0, 0, 0}, l = {BalanceExecutionNormalHighType0.ID}, m = "joinGroup", n = {"this", "groupId", "callback"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes44.dex */
public final class ShareGroupAbility$joinGroup$2 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareGroupAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareGroupAbility$joinGroup$2(ShareGroupAbility shareGroupAbility, Continuation<? super ShareGroupAbility$joinGroup$2> continuation) {
        super(continuation);
        this.this$0 = shareGroupAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
