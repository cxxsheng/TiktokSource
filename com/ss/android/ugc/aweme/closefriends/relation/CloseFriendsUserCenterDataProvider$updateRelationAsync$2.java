package com.ss.android.ugc.aweme.closefriends.relation;

import X.C2396831IlS;
import X.C379460EnV;
import X.C379630Enm;
import X.C381700Er7;
import X.C381730ErA;
import X.C381740ErB;
import X.InterfaceC378990Emk;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsUserCenterDataProvider$updateRelationAsync$2", f = "CloseFriendsUserCenterDataProvider.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CloseFriendsUserCenterDataProvider$updateRelationAsync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $callback;
    public final /* synthetic */ List<C381740ErB> $items;
    public final /* synthetic */ C379460EnV $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsUserCenterDataProvider$updateRelationAsync$2(C379460EnV c379460EnV, List<C381740ErB> list, Function0<Unit> function0, Continuation<? super CloseFriendsUserCenterDataProvider$updateRelationAsync$2> continuation) {
        super(2, continuation);
        this.$param = c379460EnV;
        this.$items = list;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloseFriendsUserCenterDataProvider$updateRelationAsync$2(this.$param, this.$items, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            InterfaceC378990Emk<UserCenterResponse<List<C379630Enm>>> interfaceC378990EmkLIZJ = C381700Er7.LIZIZ.LIZJ(ApiTable.CloseFriend, this.$param);
            this.label = 1;
            obj = interfaceC378990EmkLIZJ.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C381740ErB> list = this.$items;
        List listEmptyList = (List) ((UserCenterResponse) obj).getResult();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C2396831IlS.LIZIZ.LJI().LIZ(C381730ErA.LIZIZ(list, listEmptyList));
        Function0<Unit> function0 = this.$callback;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
