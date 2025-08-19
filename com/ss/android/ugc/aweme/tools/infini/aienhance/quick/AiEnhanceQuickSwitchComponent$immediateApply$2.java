package com.ss.android.ugc.aweme.tools.infini.aienhance.quick;

import X.C1374450llI;
import X.C2268221DjV;
import X.InterfaceC1374430llG;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.quick.AiEnhanceQuickSwitchComponent$immediateApply$2", f = "AiEnhanceQuickSwitchComponent.kt", i = {}, l = {108, 110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AiEnhanceQuickSwitchComponent$immediateApply$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Rect $surfaceRect;
    public int label;
    public final /* synthetic */ AiEnhanceQuickSwitchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhanceQuickSwitchComponent$immediateApply$2(AiEnhanceQuickSwitchComponent aiEnhanceQuickSwitchComponent, Rect rect, Continuation<? super AiEnhanceQuickSwitchComponent$immediateApply$2> continuation) {
        super(2, continuation);
        this.this$0 = aiEnhanceQuickSwitchComponent;
        this.$surfaceRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiEnhanceQuickSwitchComponent$immediateApply$2(this.this$0, this.$surfaceRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strPq;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            AIEnhancePerfHelper.LIZ("immediateApply2", null);
            InterfaceC1374430llG interfaceC1374430llGX0 = this.this$0.x0();
            if (interfaceC1374430llGX0 != null && (strPq = interfaceC1374430llGX0.pq()) != null) {
                AIEnhancePerfHelper.LIZ("immediateApply3", null);
                AiEnhanceQuickSwitchComponent aiEnhanceQuickSwitchComponent = this.this$0;
                String str = (String) ((LinkedHashMap) aiEnhanceQuickSwitchComponent.l).get(new C1374450llI(strPq, aiEnhanceQuickSwitchComponent.k));
                if (str != null) {
                    AiEnhanceQuickSwitchComponent aiEnhanceQuickSwitchComponent2 = this.this$0;
                    Rect rect = this.$surfaceRect;
                    Intrinsics.checkNotNull(rect);
                    this.label = 1;
                    if (aiEnhanceQuickSwitchComponent2.s0(str, rect, strPq, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    AiEnhanceQuickSwitchComponent aiEnhanceQuickSwitchComponent3 = this.this$0;
                    Rect rect2 = this.$surfaceRect;
                    Intrinsics.checkNotNull(rect2);
                    this.label = 2;
                    if (aiEnhanceQuickSwitchComponent3.t0(rect2, strPq, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        CreationData creationData = this.this$0.getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniEditPageMobKt.LIZJ(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, creationData), false);
        return Unit.INSTANCE;
    }
}
