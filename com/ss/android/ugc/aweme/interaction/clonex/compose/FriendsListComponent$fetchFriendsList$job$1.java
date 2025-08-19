package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C10D2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.interaction.clonex.service.CloneXApiService;
import com.ss.android.ugc.aweme.interaction.clonex.service.ICloneXApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interaction.clonex.compose.FriendsListComponent$fetchFriendsList$job$1", f = "FriendsListComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FriendsListComponent$fetchFriendsList$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<User> $result;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C10D2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendsListComponent$fetchFriendsList$job$1(C10D2 c10d2, List<User> list, Continuation<? super FriendsListComponent$fetchFriendsList$job$1> continuation) {
        super(2, continuation);
        this.this$0 = c10d2;
        this.$result = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FriendsListComponent$fetchFriendsList$job$1 friendsListComponent$fetchFriendsList$job$1 = new FriendsListComponent$fetchFriendsList$job$1(this.this$0, this.$result, continuation);
        friendsListComponent$fetchFriendsList$job$1.L$0 = obj;
        return friendsListComponent$fetchFriendsList$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean hasMore;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            int i = 0;
            int cursor = 0;
            do {
                try {
                    Lazy lazy = CloneXApiService.LIZ;
                    int i2 = i;
                    SsResponse<FamiliarUserList> ssResponseExecute = ((ICloneXApi) CloneXApiService.LIZ.getValue()).getFamiliarList(cursor, 100, Boxing.boxInt(28), 1, 0, 2, 0, false, true, null).execute();
                    if (!ssResponseExecute.isSuccessful()) {
                        break;
                    }
                    FamiliarUserList familiarUserListBody = ssResponseExecute.body();
                    Intrinsics.checkNotNull(familiarUserListBody, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList");
                    FamiliarUserList familiarUserList = familiarUserListBody;
                    if (familiarUserList.status_code != 0) {
                        break;
                    }
                    cursor = familiarUserList.getCursor();
                    hasMore = familiarUserList.getHasMore();
                    List<User> userList = familiarUserList.getUserList();
                    if (userList != null) {
                        Boxing.boxBoolean(this.$result.addAll(userList));
                    }
                    i = i2 + 1;
                    if (i2 == 2) {
                        break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.FriendsListComponent$fetchFriendsList$job$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    CoroutineScopeKt.cancel(coroutineScope, BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                }
            } while (hasMore);
            this.this$0.Yk1(this.$result);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
