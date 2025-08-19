package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C1749290vVs;
import X.C375840Ehf;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$loadFirstPage$1$memberListJob$1", f = "AllRemovableMembersRepository.kt", i = {}, l = {72, 81, 84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AllRemovableMembersRepository$loadFirstPage$1$memberListJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMMember>>, Object> {
    public final /* synthetic */ boolean $canShowMemberActive;
    public final /* synthetic */ Conversation $conversation;
    public int label;
    public final /* synthetic */ AllRemovableMembersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllRemovableMembersRepository$loadFirstPage$1$memberListJob$1(Conversation conversation, AllRemovableMembersRepository allRemovableMembersRepository, boolean z, Continuation<? super AllRemovableMembersRepository$loadFirstPage$1$memberListJob$1> continuation) {
        super(2, continuation);
        this.$conversation = conversation;
        this.this$0 = allRemovableMembersRepository;
        this.$canShowMemberActive = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AllRemovableMembersRepository$loadFirstPage$1$memberListJob$1(this.$conversation, this.this$0, this.$canShowMemberActive, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMMember>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            return ((C375840Ehf) obj).LIZ;
        }
        ResultKt.throwOnFailure(obj);
        if (ConversationExtKt.LLJLLIL(this.$conversation)) {
            Lazy lazy = GroupMemberTagManager.LIZ;
            C1749290vVs c1749290vVs = new C1749290vVs();
            c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.DB);
            c1749290vVs.LIZ(this.this$0.c);
            c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
            this.label = 1;
            obj = GroupMemberTagManager.LIZIZ(groupMemberTagRequestParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return ((C375840Ehf) obj).LIZ;
        }
        if (this.$canShowMemberActive) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "AllRemovableMembersRepository getGroupMemberListWithTag start", null);
            String str = this.this$0.c;
            this.label = 2;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            GroupMemberTagComponent2 groupMemberTagComponent2 = new GroupMemberTagComponent2(str);
            groupMemberTagComponent2.onCreate();
            groupMemberTagComponent2.onStart();
            groupMemberTagComponent2.onResume();
            groupMemberTagComponent2.LJJ(str, true, 14, new Function2<List<? extends IMMember>, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$getGroupMemberListWithTag$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list, String str2) {
                    List<? extends IMMember> list2 = list;
                    Continuation<List<? extends IMMember>> continuation = safeContinuation;
                    Result.m1866constructorimpl(list2);
                    continuation.resumeWith(list2);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "AllRemovableMembersRepository getGroupMemberListWithTag end", null);
                    return Unit.INSTANCE;
                }
            });
            groupMemberTagComponent2.onPause();
            groupMemberTagComponent2.onStop();
            groupMemberTagComponent2.onDestroy();
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "AllRemovableMembersRepository getGroupMemberList start", null);
            String str2 = this.this$0.c;
            this.label = 3;
            final SafeContinuation safeContinuation2 = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIJJI(str2, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$getGroupMemberList$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                    List<? extends IMMember> list2 = list;
                    Continuation<List<? extends IMMember>> continuation = safeContinuation2;
                    Result.m1866constructorimpl(list2);
                    continuation.resumeWith(list2);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "AllRemovableMembersRepository getGroupMemberList end", null);
                    return Unit.INSTANCE;
                }
            }, true);
            obj = safeContinuation2.getOrThrow();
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
