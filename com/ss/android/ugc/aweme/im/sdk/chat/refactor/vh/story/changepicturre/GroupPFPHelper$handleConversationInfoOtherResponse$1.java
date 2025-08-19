package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$handleConversationInfoOtherResponse$1", f = "GroupPFPHelper.kt", i = {0, 0}, l = {439}, m = "invokeSuspend", n = {"serverTime", "index$iv"}, s = {"J$0", "I$0"})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$handleConversationInfoOtherResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ GroupPFPBatchResponse $groupPFPInfo;
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$handleConversationInfoOtherResponse$1(String str, GroupPFPBatchResponse groupPFPBatchResponse, Continuation<? super GroupPFPHelper$handleConversationInfoOtherResponse$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$groupPFPInfo = groupPFPBatchResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$handleConversationInfoOtherResponse$1(this.$conversationId, this.$groupPFPInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0053 -> B:6:0x001f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$handleConversationInfoOtherResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
