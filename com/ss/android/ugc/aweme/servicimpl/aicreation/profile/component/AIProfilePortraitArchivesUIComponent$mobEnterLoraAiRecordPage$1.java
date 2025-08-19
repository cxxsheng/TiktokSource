package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C419170GOy;
import X.C419180GOz;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1", f = "AIProfilePortraitArchivesUIComponent.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterFrom;
    public int label;
    public final /* synthetic */ C419170GOy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1(C419170GOy c419170GOy, String str, Continuation<? super AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1> continuation) {
        super(2, continuation);
        this.this$0 = c419170GOy;
        this.$enterFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1(this.this$0, this.$enterFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<AigcGenerationStruct> listEmptyList;
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C419180GOz c419180GOz = (C419180GOz) this.this$0.u0().getRecordList().getValue();
        if (c419180GOz == null || (listEmptyList = c419180GOz.LJI()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String str = this.$enterFrom;
        Pair pair = (Pair) this.this$0.u0().NQ0().getValue();
        if (pair == null || (aiPortraitTaskStatusEnum = (AiPortraitTaskStatusEnum) pair.getFirst()) == null) {
            aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitFailed;
        }
        AIProfilePortraitMobUtils.LJ(listEmptyList.size(), str, AIProfilePortraitMobUtils.LIZ(aiPortraitTaskStatusEnum, !listEmptyList.isEmpty()), true ^ listEmptyList.isEmpty());
        return Unit.INSTANCE;
    }
}
