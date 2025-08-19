package com.ss.android.ugc.aweme.ml.video.utils;

import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.utils.LVTGuideUtils$showAutoAddLvtEntranceDialog$2", f = "LVTGuideUtils.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTGuideUtils$showAutoAddLvtEntranceDialog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<DuxBasicPanel> $mPanel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTGuideUtils$showAutoAddLvtEntranceDialog$2(Ref.ObjectRef<DuxBasicPanel> objectRef, Continuation<? super LVTGuideUtils$showAutoAddLvtEntranceDialog$2> continuation) {
        super(2, continuation);
        this.$mPanel = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTGuideUtils$showAutoAddLvtEntranceDialog$2(this.$mPanel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            this.label = 1;
            if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DuxBasicPanel duxBasicPanel = this.$mPanel.element;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }
}
