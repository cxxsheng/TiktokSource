package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import X.C0GFA;
import X.C0GHO;
import X.C0GJP;
import X.C0MDL;
import X.C417000GGp;
import bytekn.foundation.logger.Log;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.Iterator;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraMultiPortraitList$1", f = "LoraPortraitFetcher.kt", i = {0, 1}, l = {105, 108, 114}, m = "invokeSuspend", n = {"startTime", "startTime"}, s = {"J$0", "J$0"})
/* loaded from: classes2.dex */
public final class LoraPortraitFetcherKt$loadLoraMultiPortraitList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GFA $callback;
    public final /* synthetic */ String $scene;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraPortraitFetcherKt$loadLoraMultiPortraitList$1(String str, C0GFA c0gfa, Continuation<? super LoraPortraitFetcherKt$loadLoraMultiPortraitList$1> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.$callback = c0gfa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraPortraitFetcherKt$loadLoraMultiPortraitList$1(this.$scene, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraMultiPortraitList$1$1", f = "LoraPortraitFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraMultiPortraitList$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GFA $callback;
        public final /* synthetic */ AiPortraitModelListResponse $multiPortraitModelList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiPortraitModelListResponse aiPortraitModelListResponse, C0GFA c0gfa, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$multiPortraitModelList = aiPortraitModelListResponse;
            this.$callback = c0gfa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$multiPortraitModelList, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            AiPortraitUserModelStruct modelInfoImpl;
            List<AiPortraitModelStruct> modelListImpl;
            List<AiPortraitModelStruct> modelListImpl2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Log.INSTANCE.d("lora_portrait", "loadLoraPortrait: generated portrait success");
                AiPortraitModelStruct aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(this.$multiPortraitModelList);
                AiPortraitUserModelStruct modelInfoImpl2 = this.$multiPortraitModelList.getModelInfoImpl();
                String modeIdImpl = null;
                if (modelInfoImpl2 != null && (modelListImpl2 = modelInfoImpl2.getModelListImpl()) != null) {
                    Iterator<T> it = modelListImpl2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((AiPortraitModelStruct) next).getModeIdImpl(), C0GJP.LIZLLL())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                } else {
                    next = null;
                }
                String strLIZLLL = C0GJP.LIZLLL();
                int size = 0;
                if (strLIZLLL == null || strLIZLLL.length() == 0 || next == null) {
                    if (aiPortraitModelStructLIZIZ != null) {
                        modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl();
                    }
                    C0GJP.LJIIIIZZ(modeIdImpl);
                }
                AiPortraitModelListResponse aiPortraitModelListResponse = this.$multiPortraitModelList;
                if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
                    size = modelListImpl.size();
                }
                C0GJP.LJII(size);
                this.$callback.onGetLoraMultiPortraitListSuccess(this.$multiPortraitModelList);
                this.$callback.onGetUserSwitchPortraitModel(new AiProfileModelResponse(0, null, C0GHO.LJ(this.$multiPortraitModelList), -1), this.$multiPortraitModelList);
                this.$callback.onGetDefaultPortraitModel(new AiProfileModelResponse(0, null, aiPortraitModelStructLIZIZ, -1));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Integer numBoxInt;
        String modeIdImpl;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        Object objLIZJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(objLIZJ);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(objLIZJ);
                C417000GGp.LIZ(jCurrentTimeMillis, false, -1, Boxing.boxInt(-1), -1);
                return Unit.INSTANCE;
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objLIZJ);
        } else {
            ResultKt.throwOnFailure(objLIZJ);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLIZJ = AigcLoraBusinessServerImpl.LIZJ(this);
            if (objLIZJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) objLIZJ;
        AIGCMobUtils aIGCMobUtils = AIGCMobUtils.LIZ;
        if (aiPortraitModelListResponse != null) {
            numBoxInt = Boxing.boxInt(aiPortraitModelListResponse.getStatusCodeImpl());
        } else {
            numBoxInt = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (aiPortraitModelListResponse == null || (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse)) == null || (modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl()) == null) {
            modeIdImpl = "";
        }
        aIGCMobUtils.LIZJ("query", numBoxInt, jCurrentTimeMillis2, modeIdImpl, this.$scene);
        if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getStatusCodeImpl() == 0 && aiPortraitModelListResponse.getModelInfoImpl() != null) {
            HandlerDispatcher handlerDispatcher = C0MDL.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(aiPortraitModelListResponse, this.$callback, null);
            this.label = 3;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        C0GFA c0gfa = this.$callback;
        this.J$0 = jCurrentTimeMillis;
        this.label = 2;
        Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new LoraPortraitFetcherKt$loadLoraMultiPortraitList$handleFailed$2(c0gfa, null, null), this);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objWithContext = Unit.INSTANCE;
        }
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        C417000GGp.LIZ(jCurrentTimeMillis, false, -1, Boxing.boxInt(-1), -1);
        return Unit.INSTANCE;
    }
}
