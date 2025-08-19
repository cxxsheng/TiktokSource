package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FF8;
import android.text.TextUtils;
import com.bytedance.im.core.model.Member;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager$subscribe$1$1$1$3$1", f = "SecUidOfIMUserManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SecUidOfIMUserManager$subscribe$1$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $fromUid;
    public final /* synthetic */ Member $member;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecUidOfIMUserManager$subscribe$1$1$1$3$1(Member member, String str, Continuation<? super SecUidOfIMUserManager$subscribe$1$1$1$3$1> continuation) {
        super(2, continuation);
        this.$member = member;
        this.$fromUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SecUidOfIMUserManager$subscribe$1$1$1$3$1(this.$member, this.$fromUid, continuation);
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
            c0ff8.LIZ.LIZ = String.valueOf(this.$member.getUid());
            c0ff8.LIZ.LIZIZ = this.$member.getSecUid();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "SecUidOfIMUserManager";
            userRequestParam.LJFF = true;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ != null && TextUtils.isEmpty(iMUserLJJ.getSecUid())) {
                iMUserLJJ.setSecUid(this.$member.getSecUid());
                IMUserRepository.LJJJJIZL("SecUidOfIMUserManager", this.$fromUid, "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJ));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
