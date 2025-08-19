package com.ss.android.ugc.aweme.im.sdk.group;

import X.C1748690vUu;
import X.C1754620veT;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMember2$2", f = "GroupMemberManager.kt", i = {0}, l = {1092, 1097}, m = "invokeSuspend", n = {"userJob"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class GroupMemberManager$getGroupMember2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ Ref.LongRef $fetchImUserCostTime;
    public final /* synthetic */ Ref.LongRef $fetchMemberCostTime;
    public final /* synthetic */ String $fromUid;
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ String $mapCacheKey;
    public final /* synthetic */ Ref.ObjectRef<IMMember> $result;
    public final /* synthetic */ String $source;
    public final /* synthetic */ long $st;
    public final /* synthetic */ long $uid;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberManager$getGroupMember2$2(Ref.ObjectRef<IMMember> objectRef, Ref.LongRef longRef, Ref.LongRef longRef2, String str, String str2, long j, long j2, boolean z, String str3, String str4, Continuation<? super GroupMemberManager$getGroupMember2$2> continuation) {
        super(2, continuation);
        this.$result = objectRef;
        this.$fetchMemberCostTime = longRef;
        this.$fetchImUserCostTime = longRef2;
        this.$conversationId = str;
        this.$source = str2;
        this.$st = j;
        this.$uid = j2;
        this.$isMainThread = z;
        this.$fromUid = str3;
        this.$mapCacheKey = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupMemberManager$getGroupMember2$2 groupMemberManager$getGroupMember2$2 = new GroupMemberManager$getGroupMember2$2(this.$result, this.$fetchMemberCostTime, this.$fetchImUserCostTime, this.$conversationId, this.$source, this.$st, this.$uid, this.$isMainThread, this.$fromUid, this.$mapCacheKey, continuation);
        groupMemberManager$getGroupMember2$2.L$0 = obj;
        return groupMemberManager$getGroupMember2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMember2$2$2", f = "GroupMemberManager.kt", i = {}, l = {1088}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMember2$2$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends IMUser, ? extends Long>>, Object> {
        public final /* synthetic */ long $uid;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uid = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends IMUser, ? extends Long>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends IMUser, Long>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends IMUser, Long>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                long j = this.$uid;
                this.label = 1;
                obj = groupMemberManager.LJIJI(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMember2$2$1", f = "GroupMemberManager.kt", i = {}, l = {1082}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMember2$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Member, ? extends Long>>, Object> {
        public final /* synthetic */ String $conversationId;
        public final /* synthetic */ long $uid;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$conversationId = str;
            this.$uid = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$conversationId, this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Member, ? extends Long>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends Member, Long>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Member, Long>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [X.0Eh2, com.bytedance.im.core.client.callback.IRequestListener] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                final String str = this.$conversationId;
                long j = this.$uid;
                this.label = 1;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
                String uid = String.valueOf(j);
                ?? r7 = new IRequestListener<Member>() { // from class: X.0Eh2
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        Continuation<Pair<? extends Member, Long>> continuation = safeContinuation;
                        Pair pair = new Pair(null, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        Result.m1866constructorimpl(pair);
                        continuation.resumeWith(pair);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Member member) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getGroupMember cost time: ");
                        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                        sb.append(", ");
                        sb.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
                        sb.append(", conId: ");
                        sb.append(str);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        Continuation<Pair<? extends Member, Long>> continuation = safeContinuation;
                        Pair pair = new Pair(member, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        Result.m1866constructorimpl(pair);
                        continuation.resumeWith(pair);
                    }
                };
                Intrinsics.checkNotNullParameter(uid, "uid");
                long jLJFF = C1748690vUu.LJFF(uid, r7);
                if (jLJFF > 0) {
                    conversationModelImplLIZ.LJIJJ().LJLLILLLL(conversationModelImplLIZ.LIZIZ, String.valueOf(jLJFF), r7);
                }
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMember2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
