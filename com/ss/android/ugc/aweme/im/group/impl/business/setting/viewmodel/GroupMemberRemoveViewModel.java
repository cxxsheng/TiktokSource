package com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel;

import X.C0FEA;
import X.C375160EgZ;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class GroupMemberRemoveViewModel implements CoroutineScope {
    public final String a;
    public final CoroutineContext b;
    public final LinkedHashMap<String, IMContact> c;
    public final MutableStateFlow<C375160EgZ> d;
    public final MutableSharedFlow<IMContact> e;
    public final MutableSharedFlow<Unit> f;
    public final MutableStateFlow<List<IMContact>> g;
    public final MutableStateFlow<Boolean> h;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    public final void LIZ(List contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new GroupMemberRemoveViewModel$contactsSelectChanged$1(this, contacts, null), 3, null);
    }

    public GroupMemberRemoveViewModel(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = conversationId;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.c = new LinkedHashMap<>();
        this.d = StateFlowKt.MutableStateFlow(new C375160EgZ(C0FEA.LIZ(R.string.__res_0x7f1141d8), false));
        this.e = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.g = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this.h = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    public final void LIZLLL(Function1<? super List<? extends IMError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Collection<IMContact> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (IMContact iMContact : collectionValues) {
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
            IMMember iMMember = (IMMember) iMContact;
            if (iMMember.isAI()) {
                arrayList.add(Long.valueOf(Long.parseLong(iMMember.getSingleId())));
            } else {
                arrayList2.add(Long.valueOf(Long.parseLong(iMMember.getSingleId())));
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new GroupMemberRemoveViewModel$removeSelectedMembers$2(this, callback, arrayList, arrayList2, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.List<java.lang.Long> r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.bytedance.im.core.model.IMError>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeMemberList$1
            if (r0 == 0) goto L6c
            r5 = r8
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeMemberList$1 r5 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeMemberList$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L72
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r0 = r2.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            r5.L$0 = r6
            r5.L$1 = r7
            r5.label = r0
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r3.<init>(r0)
            boolean r0 = r7.isEmpty()
            r2 = 0
            if (r0 == 0) goto L5f
            kotlin.Result.m1866constructorimpl(r2)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r2)
            kotlin.Result.m1866constructorimpl(r0)
            r3.resumeWith(r0)
        L4f:
            java.lang.Object r2 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L5c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L5c:
            if (r2 != r4) goto L22
            return r4
        L5f:
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            java.lang.String r1 = r6.a
            X.0Ega r0 = new X.0Ega
            r0.<init>()
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJJIFFI(r1, r7, r2, r0)
            goto L4f
        L6c:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeMemberList$1 r5 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeMemberList$1
            r5.<init>(r6, r8)
            goto L12
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel.LIZJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.Long> r8, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.bytedance.im.core.model.IMError>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeAiList$1
            if (r0 == 0) goto L7e
            r4 = r9
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeAiList$1 r4 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeAiList$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L84
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r0 = r2.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            r4.L$0 = r7
            r4.L$1 = r8
            r4.label = r0
            kotlin.coroutines.SafeContinuation r6 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r6.<init>(r0)
            boolean r0 = r8.isEmpty()
            r3 = 0
            if (r0 == 0) goto L5f
            kotlin.Result.m1866constructorimpl(r3)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r3)
            kotlin.Result.m1866constructorimpl(r0)
            r6.resumeWith(r0)
        L4f:
            java.lang.Object r2 = r6.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L5c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L5c:
            if (r2 != r5) goto L22
            return r5
        L5f:
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r7.a
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            java.lang.String r2 = r7.a
            if (r0 == 0) goto L75
            long r0 = r0.getConversationShortId()
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
        L75:
            X.0Egb r0 = new X.0Egb
            r0.<init>()
            X.C398040FcN.LIZIZ(r2, r3, r8, r0)
            goto L4f
        L7e:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeAiList$1 r4 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeAiList$1
            r4.<init>(r7, r9)
            goto L12
        L84:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
