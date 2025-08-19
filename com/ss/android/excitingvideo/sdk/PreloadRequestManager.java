package com.ss.android.excitingvideo.sdk;

import X.AbstractC547850LTw;
import X.C18O4;
import X.C21434218nh;
import X.C21451118qQ;
import X.InterfaceC547880LTz;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.exception.RequestException;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PreloadRequestManager {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    public static final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final MutableSharedFlow<AbstractC547850LTw> LIZLLL = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    public static Object LIZ(final ExcitingAdParamsModel excitingAdParamsModel, C18O4 c18o4, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final C21451118qQ c21451118qQ = new C21451118qQ(new BaseRequestModel(excitingAdParamsModel), c18o4);
        c21451118qQ.setAdRequestListener(new IAdRequestListener() { // from class: X.18qP
            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void success(List<BaseAd> list, Response response) {
                C18O6 oneStageModel = C21451418qT.LIZ(c21451118qQ, excitingAdParamsModel, list, null, response).getOneStageModel();
                CancellableContinuation<C18O6> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(oneStageModel);
                cancellableContinuation.resumeWith(oneStageModel);
            }

            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void error(int i, String str, JSONObject jSONObject, Response response) {
                CancellableContinuation<C18O6> cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(new RequestException.PreloadNGRequestException(i, str));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }
        });
        c21451118qQ.execute();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LIZIZ(ExcitingAdParamsModel paramsModel, InterfaceC547880LTz preloadRewardAdListener, C18O4 requestPreloadParams) {
        C21434218nh inspireAdPreloadModel;
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
        Intrinsics.checkNotNullParameter(preloadRewardAdListener, "preloadRewardAdListener");
        Intrinsics.checkNotNullParameter(requestPreloadParams, "requestPreloadParams");
        paramsModel.changeIsPreloadInner();
        paramsModel.setNeedOneStageAmount(requestPreloadParams.LIZJ);
        VideoCacheModel videoCacheModel = InnerVideoAd.inst().getVideoCacheModel(paramsModel.getAdFrom(), paramsModel.getCreatorId());
        if (videoCacheModel != null && (inspireAdPreloadModel = videoCacheModel.getInspireAdPreloadModel()) != null && inspireAdPreloadModel.LIZ()) {
            preloadRewardAdListener.LIZ(videoCacheModel.getOneStageModel());
        } else {
            BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new PreloadRequestManager$preloadRewardVideoNG$1(preloadRewardAdListener, ExtensionsKt.getCacheKey(paramsModel), paramsModel, requestPreloadParams, null), 3, null);
        }
    }
}
