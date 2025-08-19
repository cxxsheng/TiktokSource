package com.ss.android.ugc.aweme.im.sdk.searchshare;

import X.C0FF8;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1", f = "HuolongguoCreateGroupMemberFragment.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
    public final /* synthetic */ String $injectUid;
    public final /* synthetic */ Map<String, IMUser> $resultMap;
    public int label;
    public final /* synthetic */ HuolongguoCreateGroupMemberFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1(HuolongguoCreateGroupMemberFragment huolongguoCreateGroupMemberFragment, String str, Map<String, IMUser> map, Continuation<? super HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = huolongguoCreateGroupMemberFragment;
        this.$injectUid = str;
        this.$resultMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1(this.this$0, this.$injectUid, this.$resultMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            HuolongguoCreateGroupMemberFragment huolongguoCreateGroupMemberFragment = this.this$0;
            String str = this.$injectUid;
            this.label = 1;
            huolongguoCreateGroupMemberFragment.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "SearchAndInviteGroupMemberFragment-getInjectIMUser";
            IMUserRepository.LJIILJJIL(userRequestParam, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$getInjectIMUser$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                    IMUser iMUser2 = iMUser;
                    Continuation<IMUser> continuation = safeContinuation;
                    Result.m1866constructorimpl(iMUser2);
                    continuation.resumeWith(iMUser2);
                    return Unit.INSTANCE;
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            return this.$resultMap.put(this.$injectUid, obj);
        }
        return null;
    }
}
