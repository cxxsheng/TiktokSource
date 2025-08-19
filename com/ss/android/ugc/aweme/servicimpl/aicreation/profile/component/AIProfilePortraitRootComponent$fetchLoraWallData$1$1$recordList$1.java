package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C417310GHu;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$fetchLoraWallData$1$1$recordList$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$fetchLoraWallData$1$1$recordList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AigcGenerationStruct>>, Object> {
    public final /* synthetic */ List<String> $defaultPortraitModelId;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$fetchLoraWallData$1$1$recordList$1(AIProfilePortraitRootComponent aIProfilePortraitRootComponent, List<String> list, Continuation<? super AIProfilePortraitRootComponent$fetchLoraWallData$1$1$recordList$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitRootComponent;
        this.$defaultPortraitModelId = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$fetchLoraWallData$1$1$recordList$1(this.this$0, this.$defaultPortraitModelId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AigcGenerationStruct>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<AigcGenerationStruct>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AigcGenerationStruct>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            LoraRecordRepo loraRecordRepo = (LoraRecordRepo) this.this$0.v.getValue();
            List<String> list = this.$defaultPortraitModelId;
            this.label = 1;
            obj = loraRecordRepo.LIZLLL(list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List listLIZ = C417310GHu.LIZ("lora_wall", (List) obj);
        return listLIZ.subList(0, RangesKt___RangesKt.coerceAtMost(listLIZ.size(), 3));
    }
}
