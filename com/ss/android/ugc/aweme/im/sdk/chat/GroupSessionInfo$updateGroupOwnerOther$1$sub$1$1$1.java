package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C0FF8;
import X.C0FQE;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1", f = "GroupSessionInfo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $uid;
    public int label;
    public final /* synthetic */ GroupSessionInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1(String str, GroupSessionInfo groupSessionInfo, Continuation<? super GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.this$0 = groupSessionInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1(this.$uid, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "group-sessionInfo";
            userRequestParam.LIZ = this.$uid;
            userRequestParam.LJFF = true;
            String groupOwnerSecId = this.this$0.getGroupOwnerSecId();
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LIZIZ = groupOwnerSecId;
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam2);
            if (iMUserLJJ != null) {
                IMUserRepository.LJJJJIZL("group-sessionInfo", C0FQE.LIZ(), "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJ));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
