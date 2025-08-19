package com.ss.android.ugc.aweme.usercenter.service;

import X.InterfaceC377530EkO;
import X.InterfaceC378570Em4;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1", f = "UserRelationStatusLocalUpdateServiceV2.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1 extends SuspendLambda implements Function3<Class<? extends InterfaceC377530EkO>, InterfaceC378570Em4, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FollowStatus $model;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1(FollowStatus followStatus, Continuation<? super UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1> continuation) {
        super(3, continuation);
        this.$model = followStatus;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Class<? extends InterfaceC377530EkO> cls, InterfaceC378570Em4 interfaceC378570Em4, Continuation<? super Unit> continuation) {
        UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1 userRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1 = new UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1(this.$model, continuation);
        userRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1.L$0 = interfaceC378570Em4;
        return userRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1.invokeSuspend(Unit.INSTANCE);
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
            InterfaceC378570Em4 interfaceC378570Em4 = (InterfaceC378570Em4) this.L$0;
            LocalizeRelationModifyScene localizeRelationModifyScene = LocalizeRelationModifyScene.Follow;
            FollowStatus followStatus = this.$model;
            this.label = 1;
            if (interfaceC378570Em4.LIZIZ(localizeRelationModifyScene, followStatus, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
