package com.ss.android.ugc.aweme.usercenter.service;

import X.C377480EkJ;
import X.C378490Elw;
import X.InterfaceC378530Em0;
import X.InterfaceC378570Em4;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2$onFriendStatusChange$1", f = "UserRelationStatusLocalUpdateServiceV2.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2$onFriendStatusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isAdd;
    public final /* synthetic */ Function0<Unit> $onFinish;
    public final /* synthetic */ String $uid;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationStatusLocalUpdateServiceV2$onFriendStatusChange$1(Function0<Unit> function0, String str, boolean z, Continuation<? super UserRelationStatusLocalUpdateServiceV2$onFriendStatusChange$1> continuation) {
        super(2, continuation);
        this.$onFinish = function0;
        this.$uid = str;
        this.$isAdd = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserRelationStatusLocalUpdateServiceV2$onFriendStatusChange$1(this.$onFinish, this.$uid, this.$isAdd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                z = this.Z$0;
                it = (Iterator) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<ILocalizeTableDefineService> listLIZ = C378490Elw.LIZIZ.LIZ();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = listLIZ.iterator();
            while (it2.hasNext()) {
                InterfaceC378530Em0 interfaceC378530Em0LIZ = C377480EkJ.LIZ((ILocalizeTableDefineService) it2.next());
                if (interfaceC378530Em0LIZ != null) {
                    arrayList.add(interfaceC378530Em0LIZ);
                }
            }
            str = this.$uid;
            z = this.$isAdd;
            it = arrayList.iterator();
        }
        while (it.hasNext()) {
            InterfaceC378570Em4 interfaceC378570Em4LIZJ = ((InterfaceC378530Em0) it.next()).LIZJ();
            if (interfaceC378570Em4LIZJ != null) {
                LocalizeRelationModifyScene localizeRelationModifyScene = LocalizeRelationModifyScene.MarkFriend;
                this.L$0 = str;
                this.L$1 = it;
                this.Z$0 = z;
                this.label = 1;
                if (interfaceC378570Em4LIZJ.LJFF(localizeRelationModifyScene, str, z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.$onFinish.invoke();
        return Unit.INSTANCE;
    }
}
