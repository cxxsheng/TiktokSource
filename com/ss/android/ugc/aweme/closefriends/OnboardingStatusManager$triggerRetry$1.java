package com.ss.android.ugc.aweme.closefriends;

import X.C412180FzB;
import X.C414950G8s;
import X.C414960G8t;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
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
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.OnboardingStatusManager$triggerRetry$1", f = "OnboardingStatusManager.kt", i = {}, l = {49, 51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class OnboardingStatusManager$triggerRetry$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public OnboardingStatusManager$triggerRetry$1(Continuation<? super OnboardingStatusManager$triggerRetry$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OnboardingStatusManager$triggerRetry$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.OnboardingStatusManager$triggerRetry$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerRetry error ");
            sb.append(e.getMessage());
            RelationLog.LIZ("OnboardingStatusManager", StringBuilderCache.release(sb));
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.p8(Boxing.boxLong(((CloseFriendSettingApi.GetSettingResponse) obj).LJJLIIIJLJLI()));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            OnboardingStatusManager.LIZIZ++;
            C414960G8t c414960G8t = (C414960G8t) SettingsManager.getInstance().getValueSafely("obd_request_retry_config", C414960G8t.class, C414950G8s.LIZ);
            if (c414960G8t != null) {
                iLIZ = c414960G8t.LIZ();
            } else {
                iLIZ = 5;
            }
            long jRoundToLong = MathKt__MathJVMKt.roundToLong(Math.pow(iLIZ, OnboardingStatusManager.LIZIZ)) * 1000;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("triggerRetry delayTime ");
            sb2.append(jRoundToLong);
            RelationLog.i("OnboardingStatusManager", StringBuilderCache.release(sb2));
            this.label = 1;
            if (DelayKt.delay(jRoundToLong, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CloseFriendSettingApi.LIZ.getClass();
        CloseFriendSettingApi closeFriendSettingApiLIZ = C412180FzB.LIZ();
        this.label = 2;
        obj = closeFriendSettingApiLIZ.getSettings("show_sk2_onboard", this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.p8(Boxing.boxLong(((CloseFriendSettingApi.GetSettingResponse) obj).LJJLIIIJLJLI()));
        return Unit.INSTANCE;
    }
}
