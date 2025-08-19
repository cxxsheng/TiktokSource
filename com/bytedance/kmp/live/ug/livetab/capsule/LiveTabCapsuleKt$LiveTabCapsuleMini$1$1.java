package com.bytedance.kmp.live.ug.livetab.capsule;

import X.C384150Ev4;
import com.bytedance.kmp.live.ug.livetab.capsule.feedup.FeedFollowUpVisitData;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleMini$1$1", f = "LiveTabCapsule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabCapsuleKt$LiveTabCapsuleMini$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C384150Ev4 $uiState;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabCapsuleKt$LiveTabCapsuleMini$1$1(C384150Ev4 c384150Ev4, Continuation<? super LiveTabCapsuleKt$LiveTabCapsuleMini$1$1> continuation) {
        super(2, continuation);
        this.$uiState = c384150Ev4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabCapsuleKt$LiveTabCapsuleMini$1$1(this.$uiState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FeedFollowUpVisitData feedFollowUpVisitData = this.$uiState.LIZIZ;
            if (feedFollowUpVisitData != null) {
                int i = feedFollowUpVisitData.LIZJ;
                HashMap map = new HashMap();
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() >= 0) {
                    map.put("revisit_type", String.valueOf(numValueOf.intValue()));
                }
                KMPLiveTabMobHelper.LJIIJ("livesdk_tablive_guide_components_show", map);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
