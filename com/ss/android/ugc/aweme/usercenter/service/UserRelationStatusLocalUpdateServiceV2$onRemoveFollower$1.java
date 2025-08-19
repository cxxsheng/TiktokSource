package com.ss.android.ugc.aweme.usercenter.service;

import X.InterfaceC377530EkO;
import X.InterfaceC378570Em4;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1", f = "UserRelationStatusLocalUpdateServiceV2.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1 extends SuspendLambda implements Function3<Class<? extends InterfaceC377530EkO>, InterfaceC378570Em4, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $uid;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1(String str, Continuation<? super UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1> continuation) {
        super(3, continuation);
        this.$uid = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Class<? extends InterfaceC377530EkO> cls, InterfaceC378570Em4 interfaceC378570Em4, Continuation<? super Unit> continuation) {
        UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1 userRelationStatusLocalUpdateServiceV2$onRemoveFollower$1 = new UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1(this.$uid, continuation);
        userRelationStatusLocalUpdateServiceV2$onRemoveFollower$1.L$0 = interfaceC378570Em4;
        return userRelationStatusLocalUpdateServiceV2$onRemoveFollower$1.invokeSuspend(Unit.INSTANCE);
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
            LocalizeRelationModifyScene localizeRelationModifyScene = LocalizeRelationModifyScene.RemoveFollower;
            String str = this.$uid;
            this.label = 1;
            if (interfaceC378570Em4.LJI(localizeRelationModifyScene, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
