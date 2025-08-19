package com.ss.android.ugc.aweme.relation.mate.operate;

import X.C1383900m0X;
import X.C19311410a5;
import X.C19311510a6;
import X.C19312810aJ;
import X.C205139158s;
import X.C556160Lkp;
import X.C845903Cc;
import X.InterfaceC19311910aA;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addOrAcceptMate$1$3$6", f = "MateOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class MateOperator$addOrAcceptMate$1$3$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC19311910aA<AddMateResponse> $callback;
    public final /* synthetic */ Integer $formerFollowerRequestStatus;
    public final /* synthetic */ boolean $isBeforeStoryNotSee;
    public final /* synthetic */ boolean $isBeforeStoryNotShow;
    public final /* synthetic */ AddMateResponse $it;
    public final /* synthetic */ C19311510a6 $userParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$addOrAcceptMate$1$3$6(AddMateResponse addMateResponse, Integer num, C19311510a6 c19311510a6, boolean z, boolean z2, InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA, Continuation<? super MateOperator$addOrAcceptMate$1$3$6> continuation) {
        super(2, continuation);
        this.$it = addMateResponse;
        this.$formerFollowerRequestStatus = num;
        this.$userParams = c19311510a6;
        this.$isBeforeStoryNotShow = z;
        this.$isBeforeStoryNotSee = z2;
        this.$callback = interfaceC19311910aA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$addOrAcceptMate$1$3$6(this.$it, this.$formerFollowerRequestStatus, this.$userParams, this.$isBeforeStoryNotShow, this.$isBeforeStoryNotSee, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MateRelationStructData mateInfo;
        Integer followerRequestStatus;
        Integer followerStatus;
        String secUid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Integer followStatus = this.$it.getFollowStatus();
            if (followStatus != null) {
                C19311510a6 c19311510a6 = this.$userParams;
                AddMateResponse addMateResponse = this.$it;
                int iIntValue = followStatus.intValue();
                IUserService iUserService = C556160Lkp.LIZ;
                FollowStatus followStatus2 = new FollowStatus(c19311510a6.LIZ, iIntValue);
                Integer followerStatus2 = addMateResponse.getFollowerStatus();
                if (followerStatus2 != null) {
                    followStatus2.setFollowerStatus(followerStatus2.intValue());
                }
                iUserService.LJJII(followStatus2);
            }
            Integer followerStatus3 = this.$it.getFollowerStatus();
            String str = "";
            if (followerStatus3 != null) {
                C19311510a6 c19311510a62 = this.$userParams;
                int iIntValue2 = followerStatus3.intValue();
                IUserService iUserService2 = C556160Lkp.LIZ;
                String str2 = c19311510a62.LIZ;
                User user = c19311510a62.LIZIZ;
                if (user == null || (secUid = user.getSecUid()) == null) {
                    secUid = "";
                }
                iUserService2.LJJ(new C19312810aJ(str2, secUid, iIntValue2, 0, 24));
            }
            Integer num = this.$formerFollowerRequestStatus;
            if (num != null && num.intValue() == 1 && (followerRequestStatus = this.$it.getFollowerRequestStatus()) != null && followerRequestStatus.intValue() == 0 && (followerStatus = this.$it.getFollowerStatus()) != null && followerStatus.intValue() == 1) {
                IUserService iUserService3 = C556160Lkp.LIZ;
                String str3 = this.$userParams.LIZ;
                String uid = AccountProxyService.userService().getCurUser().getUid();
                if (uid == null) {
                    uid = "";
                }
                iUserService3.LJJIIJZLJL(new C1383900m0X(str3, uid, 1));
                C205139158s.LIZIZ.LJIIIZ(this.$userParams.LIZ);
            }
            AddMateResponse addMateResponse2 = this.$it;
            User user2 = this.$userParams.LIZIZ;
            boolean z = this.$isBeforeStoryNotShow;
            boolean z2 = this.$isBeforeStoryNotSee;
            if (SettingsManager.getInstance().getBooleanValue("notify_story_privacy_disable_after_add_mate", true) && user2 != null) {
                String uid2 = user2.getUid();
                if (uid2 != null) {
                    str = uid2;
                }
                if (addMateResponse2 != null && (mateInfo = addMateResponse2.getMateInfo()) != null && mateInfo.getMateStatus() == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notifyStoryPrivacyStoryChange after approve mate, story_not_show:");
                    sb.append(z);
                    sb.append(", story_not_see:");
                    sb.append(z2);
                    RelationLog.i("mate_relation", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("notifyPrivacyStoryChange: user ");
                    sb2.append(str);
                    sb2.append(" is mate, story_not_show=");
                    sb2.append(z);
                    sb2.append(", story_not_see=");
                    sb2.append(z2);
                    RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                    if (z) {
                        C556160Lkp.LIZ.LJJJJJL(new C845903Cc(str, 0));
                    }
                    if (z2) {
                        C556160Lkp.LIZ.LJJIIZ(new C845903Cc(str, 0));
                    }
                }
            }
            EventBusWrapper.post(new ApplyMateEvent(CollectionsKt__CollectionsJVMKt.listOf(new C19311410a5(this.$userParams.LIZ, 1, this.$it.getMateInfo(), this.$it.getFollowStatus()))));
            InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA = this.$callback;
            if (interfaceC19311910aA == null) {
                return null;
            }
            interfaceC19311910aA.LIZ(this.$it);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
