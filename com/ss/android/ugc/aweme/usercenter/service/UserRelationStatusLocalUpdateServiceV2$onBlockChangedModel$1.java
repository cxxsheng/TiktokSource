package com.ss.android.ugc.aweme.usercenter.service;

import X.C1050920dLT;
import X.C376670Ej0;
import X.C377720Ekh;
import X.C377860Ekv;
import X.InterfaceC377530EkO;
import X.InterfaceC378570Em4;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1", f = "UserRelationStatusLocalUpdateServiceV2.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1 extends SuspendLambda implements Function3<Class<? extends InterfaceC377530EkO>, InterfaceC378570Em4, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1050920dLT $model;
    public final /* synthetic */ String $uid;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1(String str, C1050920dLT c1050920dLT, Continuation<? super UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1> continuation) {
        super(3, continuation);
        this.$uid = str;
        this.$model = c1050920dLT;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Class<? extends InterfaceC377530EkO> cls, InterfaceC378570Em4 interfaceC378570Em4, Continuation<? super Unit> continuation) {
        UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1 userRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1 = new UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1(this.$uid, this.$model, continuation);
        userRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1.L$0 = cls;
        userRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1.L$1 = interfaceC378570Em4;
        return userRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1.invokeSuspend(Unit.INSTANCE);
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
            Class cls = (Class) this.L$0;
            InterfaceC378570Em4 interfaceC378570Em4 = (InterfaceC378570Em4) this.L$1;
            if (interfaceC378570Em4.LJ()) {
                C377860Ekv c377860Ekv = new C377860Ekv(LocalizeRelationModifyScene.Block.getSceneValue());
                Intrinsics.checkNotNullParameter(cls, "<this>");
                C377720Ekh.LIZIZ.LIZ(cls).LIZLLL(c377860Ekv, new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(this.$uid))).commit();
            }
            LocalizeRelationModifyScene localizeRelationModifyScene = LocalizeRelationModifyScene.Block;
            this.L$0 = null;
            this.label = 1;
            if (interfaceC378570Em4.LJII() == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
