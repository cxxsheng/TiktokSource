package com.ss.android.excitingvideo.reward;

import X.C21431818nJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.IPromise;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.exception.NextRewardInfoException;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.excitingvideo.reward.RewardOneMoreManager$requestNextRewardInfo$1", f = "RewardOneMoreManager.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class RewardOneMoreManager$requestNextRewardInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AdJs2NativeParams $nativeParams;
    public final /* synthetic */ IPromise $promiseCall;
    public final /* synthetic */ VideoCacheModel $videoCacheModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardOneMoreManager$requestNextRewardInfo$1(VideoCacheModel videoCacheModel, AdJs2NativeParams adJs2NativeParams, IPromise iPromise, Continuation<? super RewardOneMoreManager$requestNextRewardInfo$1> continuation) {
        super(2, continuation);
        this.$videoCacheModel = videoCacheModel;
        this.$nativeParams = adJs2NativeParams;
        this.$promiseCall = iPromise;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardOneMoreManager$requestNextRewardInfo$1(this.$videoCacheModel, this.$nativeParams, this.$promiseCall, continuation);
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
                AbsNextRewardInfoStrategy absNextRewardInfoStrategyLIZ = C21431818nJ.LIZ(this.$nativeParams, this.$videoCacheModel);
                this.label = 1;
                obj = absNextRewardInfoStrategyLIZ.LIZIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RewardOneMoreManager.LJIIIZ(this.$promiseCall, (INextRewardListener.ResultParams) obj);
        } catch (NextRewardInfoException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.reward.RewardOneMoreManager$requestNextRewardInfo$1", "invokeSuspend", "com/ss/android/excitingvideo/exception/NextRewardInfoException", ProfileManager.VERSION);
            this.$promiseCall.reject(e.getErrorCode(), e.getErrorCode());
            RewardLogUtils.error("requestNextRewardInfo business runtime error.", e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.exc.reward.RewardOneMoreManager$requestNextRewardInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.$promiseCall.reject(GeckoXAdapter.INVALID_BUCKET_ID, e2.getMessage());
            RewardLogUtils.error("requestNextRewardInfo unexpected error.", e2);
        }
        return Unit.INSTANCE;
    }
}
