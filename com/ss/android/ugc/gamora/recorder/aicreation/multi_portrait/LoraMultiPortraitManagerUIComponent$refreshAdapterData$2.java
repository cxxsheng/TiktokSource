package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$refreshAdapterData$2", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {452, 473, 484}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent$refreshAdapterData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ boolean $isSetDefault;
    public int label;
    public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitManagerUIComponent$refreshAdapterData$2(LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, String str, boolean z, Continuation<? super LoraMultiPortraitManagerUIComponent$refreshAdapterData$2> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitManagerUIComponent;
        this.$eventType = str;
        this.$isSetDefault = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitManagerUIComponent$refreshAdapterData$2(this.this$0, this.$eventType, this.$isSetDefault, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$refreshAdapterData$2$3", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$refreshAdapterData$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = loraMultiPortraitManagerUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            String str;
            int iIntValue;
            AiProfileModelResponse aiProfileModelResponse;
            Integer remainingTimes;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = this.this$0;
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = loraMultiPortraitManagerUIComponent.t0();
                if (aICreationLoraPortraitManageParamsT0 == null || (str = aICreationLoraPortraitManageParamsT0.d) == null) {
                    str = "";
                }
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT02 = this.this$0.t0();
                if (aICreationLoraPortraitManageParamsT02 != null && (aiProfileModelResponse = aICreationLoraPortraitManageParamsT02.a) != null && (remainingTimes = aiProfileModelResponse.getRemainingTimes()) != null) {
                    iIntValue = remainingTimes.intValue();
                } else {
                    iIntValue = -1;
                }
                loraMultiPortraitManagerUIComponent.A0(iIntValue, -1, str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$refreshAdapterData$2$2", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$refreshAdapterData$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AiPortraitUserModelStruct $model;
        public final /* synthetic */ AiPortraitModelListResponse $resp;
        public int label;
        public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, AiPortraitModelListResponse aiPortraitModelListResponse, AiPortraitUserModelStruct aiPortraitUserModelStruct, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = loraMultiPortraitManagerUIComponent;
            this.$resp = aiPortraitModelListResponse;
            this.$model = aiPortraitUserModelStruct;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$resp, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = this.this$0;
                AiPortraitModelListResponse aiPortraitModelListResponse = this.$resp;
                Integer remainingCreateTimesImpl = this.$model.getRemainingCreateTimesImpl();
                int iIntValue2 = -1;
                if (remainingCreateTimesImpl != null) {
                    iIntValue = remainingCreateTimesImpl.intValue();
                } else {
                    iIntValue = -1;
                }
                Integer dailyRemainingCreateTimesImpl = this.$model.getDailyRemainingCreateTimesImpl();
                if (dailyRemainingCreateTimesImpl != null) {
                    iIntValue2 = dailyRemainingCreateTimesImpl.intValue();
                }
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = this.this$0.t0();
                if (aICreationLoraPortraitManageParamsT0 == null || (str = aICreationLoraPortraitManageParamsT0.d) == null) {
                    str = "";
                }
                loraMultiPortraitManagerUIComponent.iv0(aiPortraitModelListResponse, iIntValue, iIntValue2, str, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$refreshAdapterData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
