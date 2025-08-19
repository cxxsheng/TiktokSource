package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper", f = "GroupPFPHelper.kt", i = {0, 0}, l = {731}, m = "notifyGroupPFPInfoChange", n = {"key", "groupPFPMsgInfo"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$notifyGroupPFPInfoChange$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupPFPHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$notifyGroupPFPInfoChange$1(GroupPFPHelper groupPFPHelper, Continuation<? super GroupPFPHelper$notifyGroupPFPInfoChange$1> continuation) {
        super(continuation);
        this.this$0 = groupPFPHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, null, null, this);
    }
}
