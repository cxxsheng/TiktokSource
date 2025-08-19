package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig;

import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager$storeSharePanelFeedGuideShown$1", f = "LPPConfigManager.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LPPConfigManager$storeSharePanelFeedGuideShown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LPPConfigManager$storeSharePanelFeedGuideShown$1(Continuation<? super LPPConfigManager$storeSharePanelFeedGuideShown$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPConfigManager$storeSharePanelFeedGuideShown$1(continuation);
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
            LPPConfigTipsRepo lPPConfigTipsRepoLIZ = LPPConfigManager.LIZ();
            this.label = 1;
            int i2 = lPPConfigTipsRepoLIZ.LIZJ().getInt("lpp_sp_feed_guide_times", 0) + 1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            lPPConfigTipsRepoLIZ.LIZJ().storeInt("lpp_sp_feed_guide_times", i2);
            lPPConfigTipsRepoLIZ.LIZJ().storeLong("lpp_sp_feed_guide_last_time", jCurrentTimeMillis);
            if (Unit.INSTANCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
