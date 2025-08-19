package com.ss.android.ugc.aweme.closefriends;

import X.C412180FzB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.CloseFriendSettingApi;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.CloseFriendUserChangeListener$fetchFamiliarSetting$1", f = "CloseFriendsRelationManager.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CloseFriendUserChangeListener$fetchFamiliarSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public CloseFriendUserChangeListener$fetchFamiliarSetting$1(Continuation<? super CloseFriendUserChangeListener$fetchFamiliarSetting$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloseFriendUserChangeListener$fetchFamiliarSetting$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CloseFriendSettingApi.LIZ.getClass();
                CloseFriendSettingApi closeFriendSettingApiLIZ = C412180FzB.LIZ();
                this.label = 1;
                obj = closeFriendSettingApiLIZ.getSettings("show_sk2_onboard", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.p8(Boxing.boxLong(((CloseFriendSettingApi.GetSettingResponse) obj).LJJLIIIJLJLI()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.CloseFriendUserChangeListener$fetchFamiliarSetting$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch get settings error ");
            sb.append(e.getMessage());
            RelationLog.LIZ("OnboardingStatusManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
