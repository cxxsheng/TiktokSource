package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker;

import X.C0MRR;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberCustomizedTagDataSource extends C0MRR<TagApplication> {
    public final String LIZ;

    public GroupMemberCustomizedTagDataSource(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    @Override // X.C0MRR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication>>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource$onLoad$1
            if (r0 == 0) goto Lb6
            r4 = r7
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource$onLoad$1 r4 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource$onLoad$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb6
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L66
            if (r0 != r2) goto Lc1
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            com.ss.android.ugc.aweme.im.sdk.group.model.GetTagApplicationListResponse r1 = (com.ss.android.ugc.aweme.im.sdk.group.model.GetTagApplicationListResponse) r1
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r1 == 0) goto Lbd
            java.util.List r0 = r1.getList()
            if (r0 == 0) goto Lbd
            java.util.Iterator r4 = r0.iterator()
        L35:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r3 = r4.next()
            com.ss.android.ugc.aweme.im.sdk.group.model.TagApplicationSegment r3 = (com.ss.android.ugc.aweme.im.sdk.group.model.TagApplicationSegment) r3
            java.util.List r0 = r3.getApplications()
            if (r0 == 0) goto L35
            java.util.Iterator r2 = r0.iterator()
        L4b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication r1 = (com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication) r1
            java.lang.String r0 = r3.getCategory()
            if (r0 != 0) goto L5f
            java.lang.String r0 = ""
        L5f:
            r1.setHeadId(r0)
            r5.add(r1)
            goto L4b
        L66:
            kotlin.ResultKt.throwOnFailure(r1)
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.LIZ
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            r4.label = r2
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r3.<init>(r0)
            com.ss.android.ugc.aweme.im.sdk.group.tag.ImGroupMemberTagApi$Companion r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.ImGroupMemberTagApi.LIZ
            r0.getClass()
            kotlin.Lazy<com.ss.android.ugc.aweme.im.sdk.group.tag.ImGroupMemberTagApi> r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.ImGroupMemberTagApi.Companion.LIZIZ
            java.lang.Object r2 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.im.sdk.group.tag.ImGroupMemberTagApi r2 = (com.ss.android.ugc.aweme.im.sdk.group.tag.ImGroupMemberTagApi) r2
            if (r1 == 0) goto Lb3
            long r0 = r1.getConversationShortId()
        L96:
            io.reactivex.Observable r2 = r2.getGroupTagApplicationList(r0)
            X.0uxP r1 = new X.0uxP
            r1.<init>()
            r0 = 0
            X.C1831510xeU.LIZJ(r2, r1, r0)
            java.lang.Object r1 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lb0
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        Lb0:
            if (r1 != r5) goto L22
            return r5
        Lb3:
            r0 = 0
            goto L96
        Lb6:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource$onLoad$1 r4 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource$onLoad$1
            r4.<init>(r6, r7)
            goto L12
        Lbd:
            kotlin.Result.m1866constructorimpl(r5)
            return r5
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
