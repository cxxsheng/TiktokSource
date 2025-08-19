package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C419180GOz;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitHomepageUIComponent$mobEnterHomepage$1", f = "AIProfilePortraitHomepageUIComponent.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitHomepageUIComponent$mobEnterHomepage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AIProfilePortraitHomepageUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitHomepageUIComponent$mobEnterHomepage$1(AIProfilePortraitHomepageUIComponent aIProfilePortraitHomepageUIComponent, Continuation<? super AIProfilePortraitHomepageUIComponent$mobEnterHomepage$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitHomepageUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitHomepageUIComponent$mobEnterHomepage$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum;
        List<AigcGenerationStruct> listLJI;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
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
        Object first = null;
        if (c419180GOz != null && (listLJI = c419180GOz.LJI()) != null && !listLJI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        boolean z3 = !z;
        String str = this.this$0.t0().LIZ;
        Pair pair = (Pair) this.this$0.u0().NQ0().getValue();
        if (pair != null) {
            first = pair.getFirst();
        }
        if (first != AiPortraitTaskStatusEnum.AiPortraitFinished) {
            z2 = false;
        }
        int i2 = ObjectExtKt.toInt(z2);
        Pair pair2 = (Pair) this.this$0.u0().NQ0().getValue();
        if (pair2 == null || (aiPortraitTaskStatusEnum = (AiPortraitTaskStatusEnum) pair2.getFirst()) == null) {
            aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitFailed;
        }
        AIProfilePortraitMobUtils.LIZLLL(i2, str, AIProfilePortraitMobUtils.LIZ(aiPortraitTaskStatusEnum, z3));
        return Unit.INSTANCE;
    }
}
