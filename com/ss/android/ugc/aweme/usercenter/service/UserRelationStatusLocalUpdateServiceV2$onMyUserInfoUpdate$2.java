package com.ss.android.ugc.aweme.usercenter.service;

import X.C378780EmP;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.ContactMigrateUCSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$2", f = "UserRelationStatusLocalUpdateServiceV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ User $user;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$2(User user, Continuation<? super UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$2> continuation) {
        super(1, continuation);
        this.$user = user;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$2(this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (((C378780EmP) ContactMigrateUCSettings.LIZJ.getValue()).LIZJ()) {
                UserRelationStatusLocalUpdateServiceV2.LJII(this.$user.getUid(), LocalizeRelationModifyScene.MyUserInfoUpdate);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
