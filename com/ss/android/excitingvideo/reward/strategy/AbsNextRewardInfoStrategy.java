package com.ss.android.excitingvideo.reward.strategy;

import X.C18O4;
import X.C18O6;
import X.C18P5;
import X.C18P7;
import X.C21431718nI;
import X.C21433118nW;
import X.C21451418qT;
import X.InterfaceC21432118nM;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.exception.NextRewardInfoException;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes40.dex */
public abstract class AbsNextRewardInfoStrategy {
    public final C21431718nI LIZ;

    public abstract Object LJ(Continuation<? super INextRewardListener.ResultParams> continuation);

    public AbsNextRewardInfoStrategy(C21431718nI config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public void LIZ(INextRewardListener.ResultParams result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C21433118nW c21433118nW = this.LIZ.LIZJ;
        c21433118nW.getClass();
        c21433118nW.LIZLLL(result.LJ);
        c21433118nW.LJIIJ = result.LJFF;
        if (!TextUtils.isEmpty(null)) {
            ((ConcurrentHashMap) c21433118nW.LIZ).put("coin_stage_extra", null);
        }
        this.LIZ.LIZ.getFollowingNextRewardContext().getClass();
    }

    public final Object LJFF(ContinuationImpl continuationImpl) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        C21431718nI c21431718nI = this.LIZ;
        c21431718nI.LIZIZ.requestNextRewardInfo(c21431718nI.LIZLLL, new INextRewardListener.IRewardInfoCallback() { // from class: X.18P4
            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRewardInfoCallback
            public final void onSuccess(INextRewardListener.ResultParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                CancellableContinuation<INextRewardListener.ResultParams> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(params);
                cancellableContinuation.resumeWith(params);
            }

            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRewardInfoCallback
            public final void onError(String errorCode, String str) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                CancellableContinuation<INextRewardListener.ResultParams> cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(new NextRewardInfoException.RequestHostPreRewardInfoError(errorCode, str));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy$execute$1
            if (r0 == 0) goto L3c
            r4 = r6
            com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy$execute$1 r4 = (com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy$execute$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2c
            if (r1 != r0) goto L42
            java.lang.Object r0 = r4.L$0
            com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy r0 = (com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            com.ss.android.excitingvideo.morereward.INextRewardListener$ResultParams r3 = (com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams) r3
            r0.LIZ(r3)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            java.lang.Object r3 = r5.LJ(r4)
            if (r3 != r2) goto L3a
            return r2
        L3a:
            r0 = r5
            goto L26
        L3c:
            com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy$execute$1 r4 = new com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy$execute$1
            r4.<init>(r5, r6)
            goto L12
        L42:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.18T9] */
    public final Object LIZLLL(C18O4 c18o4, Continuation<? super C18O6> continuation) {
        boolean z;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C21431718nI c21431718nI = this.LIZ;
        VideoCacheModel videoCacheModel = c21431718nI.LIZ;
        C21433118nW c21433118nW = c21431718nI.LIZJ;
        final ?? r3 = new InterfaceC21432118nM() { // from class: X.18T9
            @Override // X.InterfaceC21432118nM
            public final void LIZ(VideoCacheModel videoCacheModel2) {
                Intrinsics.checkNotNullParameter(videoCacheModel2, "videoCacheModel");
                C18O6 oneStageModel = videoCacheModel2.getOneStageModel();
                if (oneStageModel != null) {
                    CancellableContinuation<C18O6> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(oneStageModel);
                    cancellableContinuation.resumeWith(oneStageModel);
                } else {
                    CancellableContinuation<C18O6> cancellableContinuation2 = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(new NextRewardInfoException.NullableCheckException("inspireAdPreloadModel"));
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation2.resumeWith(objCreateFailure);
                }
            }

            @Override // X.InterfaceC21432118nM
            public final void onError(int i, String str) {
                CancellableContinuation<C18O6> cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(new NextRewardInfoException.RequestNextRewardAdError(String.valueOf(i), str));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }
        };
        if (videoCacheModel != null && c21433118nW != null) {
            try {
                if (c21433118nW.LJII.LIZ > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    c21433118nW.LJ();
                    ExcitingAdParamsModel.Builder builderLJ = RewardOneMoreManager.LJ(c21433118nW, videoCacheModel);
                    builderLJ.setIsPreload(true);
                    builderLJ.setCreatorScene(ProfileManager.VERSION);
                    builderLJ.setNeedOneStageAmount(c18o4.LIZJ);
                    ExcitingAdParamsModel adParamsModel = builderLJ.build();
                    Intrinsics.checkNotNullExpressionValue(adParamsModel, "adParamsModel");
                    C21451418qT.LIZIZ(new BaseRequestModel(adParamsModel), videoCacheModel, new InterfaceC21432118nM() { // from class: X.18nL
                        @Override // X.InterfaceC21432118nM
                        public final void LIZ(VideoCacheModel videoCacheModel2) {
                            Intrinsics.checkNotNullParameter(videoCacheModel2, "videoCacheModel");
                            r3.LIZ(videoCacheModel2);
                        }

                        @Override // X.InterfaceC21432118nM
                        public final void onError(int i, String str) {
                            r3.onError(i, str);
                        }
                    }, c21433118nW.LJFF, c18o4);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.reward.RewardOneMoreManager", "requestPreloadRewardAdNG", "java/lang/Exception", ProfileManager.VERSION);
                RewardLogUtils.debug(e.getMessage());
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object LIZJ(C18O6 c18o6, C18P7 c18p7, ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        c18p7.LIZ(c18o6, this.LIZ.LIZLLL, new C18P5(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }
}
