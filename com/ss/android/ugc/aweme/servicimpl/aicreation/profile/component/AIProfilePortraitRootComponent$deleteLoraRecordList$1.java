package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$deleteLoraRecordList$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$deleteLoraRecordList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ List<AigcGenerationStruct> $deletedList;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$deleteLoraRecordList$1(AIProfilePortraitRootComponent aIProfilePortraitRootComponent, List<AigcGenerationStruct> list, Continuation<? super AIProfilePortraitRootComponent$deleteLoraRecordList$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitRootComponent;
        this.$deletedList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$deleteLoraRecordList$1(this.this$0, this.$deletedList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            LoraRecordRepo loraRecordRepo = (LoraRecordRepo) this.this$0.f12257t.getValue();
            List<AigcGenerationStruct> list = this.$deletedList;
            this.label = 1;
            obj = loraRecordRepo.LJIIJ(list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AIProfilePortraitRootComponent aIProfilePortraitRootComponent = this.this$0;
        List<AigcGenerationStruct> list2 = this.$deletedList;
        if (((Boolean) obj).booleanValue()) {
            aIProfilePortraitRootComponent.x0(list2);
        }
        return obj;
    }
}
