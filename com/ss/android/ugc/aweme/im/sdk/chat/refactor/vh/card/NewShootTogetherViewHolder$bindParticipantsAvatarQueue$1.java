package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card;

import X.C0FF8;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1", f = "NewShootTogetherViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $uidList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewShootTogetherViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1(List<String> list, NewShootTogetherViewHolder newShootTogetherViewHolder, Continuation<? super NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1> continuation) {
        super(2, continuation);
        this.$uidList = list;
        this.this$0 = newShootTogetherViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1 newShootTogetherViewHolder$bindParticipantsAvatarQueue$1 = new NewShootTogetherViewHolder$bindParticipantsAvatarQueue$1(this.$uidList, this.this$0, continuation);
        newShootTogetherViewHolder$bindParticipantsAvatarQueue$1.L$0 = obj;
        return newShootTogetherViewHolder$bindParticipantsAvatarQueue$1;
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
            Object obj2 = this.L$0;
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZJ = this.$uidList;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "NewShootTogetherViewHolder-onUserUpdate";
            MapModeKtxKt.runOnUiThread(obj2, 0L, new ALambdaS538S0200000_13((List) IMUserRepository.LJIJ(userRequestParam), (List<? extends IMUser>) this.this$0, (NewShootTogetherViewHolder) 38));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
