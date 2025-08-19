package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender", f = "PublicGroupInviteButtonCellRender.kt", i = {0}, l = {277}, m = "onBeforeLoadData", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PublicGroupInviteButtonCellRender$onBeforeLoadData$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PublicGroupInviteButtonCellRender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupInviteButtonCellRender$onBeforeLoadData$1(PublicGroupInviteButtonCellRender publicGroupInviteButtonCellRender, Continuation<? super PublicGroupInviteButtonCellRender$onBeforeLoadData$1> continuation) {
        super(continuation);
        this.this$0 = publicGroupInviteButtonCellRender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(this);
    }
}
