package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1749540vWH;
import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GetGroupMemberTagEngine$start$1", f = "GetGroupMemberTagEngine.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16, 52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GetGroupMemberTagEngine$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C1749540vWH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetGroupMemberTagEngine$start$1(C1749540vWH c1749540vWH, Continuation<? super GetGroupMemberTagEngine$start$1> continuation) {
        super(2, continuation);
        this.this$0 = c1749540vWH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetGroupMemberTagEngine$start$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L34
            if (r0 == r2) goto Ld8
            if (r0 != r3) goto Ld0
            java.lang.Object r2 = r6.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r6.L$0
            X.0vWH r5 = (X.C1749540vWH) r5
            kotlin.ResultKt.throwOnFailure(r7)
        L19:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r1 = r2.next()
            X.0vWF r1 = (X.InterfaceC1749520vWF) r1
            X.0vWD r0 = r5.LIZ
            r6.L$0 = r5
            r6.L$1 = r2
            r6.label = r3
            java.lang.Object r0 = r1.LIZ(r0, r6)
            if (r0 != r4) goto L19
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0vWH r0 = r6.this$0
            X.0vWD r0 = r0.LIZ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams r0 = r0.LIZIZ
            com.bytedance.im.core.model.Conversation r0 = r0.LIZLLL
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJLLIL(r0)
            if (r0 != 0) goto L5e
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MEMBER_TAG
            java.lang.String r0 = "not support group member tag"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain r1 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain
            r1.<init>()
            X.0vWH r0 = r6.this$0
            X.0vWD r0 = r0.LIZ
            r6.label = r2
            java.lang.Object r0 = r1.LIZ(r0, r6)
            if (r0 != r4) goto Ldb
            return r4
        L5e:
            X.0vWH r0 = r6.this$0
            r0.getClass()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            X.0vWD r0 = r0.LIZ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams r5 = r0.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$ResultType r1 = r5.LJIIIIZZ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$ResultType r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams.ResultType.MEMBER
            if (r1 != r0) goto L7a
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberChain
            r0.<init>()
            r2.add(r0)
        L7a:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$Type r1 = r5.LIZ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$Type r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams.Type.NET
            if (r1 != r0) goto Lb7
            boolean r0 = r5.LIZIZ()
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagScanChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagScanChain
            r0.<init>()
            r2.add(r0)
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFullUpdateDBChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFullUpdateDBChain
            r0.<init>()
            r2.add(r0)
        L96:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain
            r0.<init>()
            r2.add(r0)
            X.0vWH r5 = r6.this$0
            java.util.Iterator r2 = r2.iterator()
            goto L19
        La6:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagGetChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagGetChain
            r0.<init>()
            r2.add(r0)
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagIncrementalUpdateDBChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagIncrementalUpdateDBChain
            r0.<init>()
            r2.add(r0)
            goto L96
        Lb7:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$Type r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams.Type.CACHE_DB
            if (r1 != r0) goto Lc4
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFromCacheDBChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFromCacheDBChain
            r0.<init>()
            r2.add(r0)
            goto L96
        Lc4:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFromDbChain r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFromDbChain
            r0.<init>()
            r2.add(r0)
            goto L96
        Lcd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld8:
            kotlin.ResultKt.throwOnFailure(r7)
        Ldb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.tag.GetGroupMemberTagEngine$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
