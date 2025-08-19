package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C0GHO;
import X.C0GIK;
import X.C0GJP;
import com.GlobalProxyLancet;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$onCreate$4$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent$onCreate$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitManagerUIComponent$onCreate$4$1(LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super LoraMultiPortraitManagerUIComponent$onCreate$4$1> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitManagerUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitManagerUIComponent$onCreate$4$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String modeIdImpl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = this.this$0;
            this.label = 1;
            loraMultiPortraitManagerUIComponent.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LoraMultiPortraitManagerUIComponent$fetchNewData$2(loraMultiPortraitManagerUIComponent, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) obj;
        if (aiPortraitModelListResponse == null) {
            return Unit.INSTANCE;
        }
        String strLIZLLL = C0GJP.LIZLLL();
        if (strLIZLLL == null || strLIZLLL.length() == 0) {
            AiPortraitModelStruct aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse);
            if (aiPortraitModelStructLIZIZ != null) {
                modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            C0GJP.LJIIIIZZ(modeIdImpl);
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, aiPortraitModelListResponse, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$onCreate$4$1$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$onCreate$4$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AiPortraitModelListResponse $resp;
        public int label;
        public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, AiPortraitModelListResponse aiPortraitModelListResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = loraMultiPortraitManagerUIComponent;
            this.$resp = aiPortraitModelListResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            String str;
            AiPortraitUserModelStruct modelInfoImpl;
            List<AiPortraitModelStruct> modelListImpl;
            Integer dailyRemainingCreateTimesImpl;
            Integer remainingCreateTimesImpl;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = this.this$0;
                AiPortraitModelListResponse aiPortraitModelListResponse = this.$resp;
                AiPortraitUserModelStruct modelInfoImpl2 = aiPortraitModelListResponse.getModelInfoImpl();
                int iIntValue2 = -1;
                if (modelInfoImpl2 != null && (remainingCreateTimesImpl = modelInfoImpl2.getRemainingCreateTimesImpl()) != null) {
                    iIntValue = remainingCreateTimesImpl.intValue();
                } else {
                    iIntValue = -1;
                }
                AiPortraitUserModelStruct modelInfoImpl3 = this.$resp.getModelInfoImpl();
                if (modelInfoImpl3 != null && (dailyRemainingCreateTimesImpl = modelInfoImpl3.getDailyRemainingCreateTimesImpl()) != null) {
                    iIntValue2 = dailyRemainingCreateTimesImpl.intValue();
                }
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = this.this$0.t0();
                if (aICreationLoraPortraitManageParamsT0 == null || (str = aICreationLoraPortraitManageParamsT0.d) == null) {
                    str = "";
                }
                loraMultiPortraitManagerUIComponent.iv0(aiPortraitModelListResponse, iIntValue, iIntValue2, str, null);
                LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent2 = this.this$0;
                AiPortraitModelListResponse aiPortraitModelListResponse2 = this.$resp;
                loraMultiPortraitManagerUIComponent2.getClass();
                loraMultiPortraitManagerUIComponent2.setState(new ALambdaS893S0100000_9(aiPortraitModelListResponse2, 1098));
                LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUISceneU0 = loraMultiPortraitManagerUIComponent2.u0();
                if (aiPortraitModelListResponse2 != null && (modelInfoImpl = aiPortraitModelListResponse2.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
                    loraMultiPortraitManagerUISceneU0.getClass();
                    SceneExtensionsKt.LIZJ(loraMultiPortraitManagerUISceneU0, new LoraMultiPortraitManagerUIScene$setPortraitData$2(loraMultiPortraitManagerUISceneU0, modelListImpl));
                } else {
                    loraMultiPortraitManagerUISceneU0.LLJJJIL();
                    ToolsLogUtil.i(C0GIK.LIZIZ, "MultiLoraPortraitManagerUIScene", "setPortraitData is null");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
