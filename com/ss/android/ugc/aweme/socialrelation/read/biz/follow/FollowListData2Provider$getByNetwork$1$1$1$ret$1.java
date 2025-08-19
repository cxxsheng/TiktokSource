package com.ss.android.ugc.aweme.socialrelation.read.biz.follow;

import X.C381870ErO;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialrelation.read.biz.follow.FollowListData2Provider$getByNetwork$1$1$1$ret$1", f = "FollowListData2Provider.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FollowListData2Provider$getByNetwork$1$1$1$ret$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends User>>, Object> {
    public final /* synthetic */ C381870ErO $param;
    public final /* synthetic */ FamiliarUserList $resp;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowListData2Provider$getByNetwork$1$1$1$ret$1(C381870ErO c381870ErO, FamiliarUserList familiarUserList, Continuation<? super FollowListData2Provider$getByNetwork$1$1$1$ret$1> continuation) {
        super(2, continuation);
        this.$param = c381870ErO;
        this.$resp = familiarUserList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowListData2Provider$getByNetwork$1$1$1$ret$1(this.$param, this.$resp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends User>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws LocalizeException {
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
            FollowListData2Provider followListData2Provider = FollowListData2Provider.LIZ;
            C381870ErO c381870ErO = this.$param;
            FamiliarUserList familiarUserList = this.$resp;
            Intrinsics.checkNotNull(familiarUserList);
            this.label = 1;
            obj = followListData2Provider.LJI(c381870ErO, familiarUserList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
