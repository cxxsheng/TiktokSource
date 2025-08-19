package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper", f = "GroupPFPHelper.kt", i = {0, 1}, l = {317, 319}, m = "requestGroupPFPInfoByRecall", n = {"conversationId", "conversationId"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$requestGroupPFPInfoByRecall$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupPFPHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$requestGroupPFPInfoByRecall$1(GroupPFPHelper groupPFPHelper, Continuation<? super GroupPFPHelper$requestGroupPFPInfoByRecall$1> continuation) {
        super(continuation);
        this.this$0 = groupPFPHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIZILJ(0L, null, this);
    }
}
