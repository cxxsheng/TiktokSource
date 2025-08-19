package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether;

import X.C0FF8;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB$bindBannerContent$3$user$1", f = "STFinishNoticeBannerNB.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class STFinishNoticeBannerNB$bindBannerContent$3$user$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
    public final /* synthetic */ long $peerUid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STFinishNoticeBannerNB$bindBannerContent$3$user$1(long j, Continuation<? super STFinishNoticeBannerNB$bindBannerContent$3$user$1> continuation) {
        super(2, continuation);
        this.$peerUid = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STFinishNoticeBannerNB$bindBannerContent$3$user$1(this.$peerUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(this.$peerUid);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "ImInnerPushManager-buildImAssembleNotificationContent";
            return IMUserRepository.LJJ(userRequestParam);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
