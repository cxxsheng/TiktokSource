package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig;

import X.C1091220eOT;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager$storeTipsAction$1", f = "LPPConfigManager.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class LPPConfigManager$storeTipsAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $action;
    public final /* synthetic */ LPPModuleStruct $configTips;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPConfigManager$storeTipsAction$1(LPPModuleStruct lPPModuleStruct, int i, Continuation<? super LPPConfigManager$storeTipsAction$1> continuation) {
        super(2, continuation);
        this.$configTips = lPPModuleStruct;
        this.$action = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPConfigManager$storeTipsAction$1(this.$configTips, this.$action, continuation);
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
            LPPModuleStruct lPPModuleStruct = this.$configTips;
            int i2 = this.$action;
            this.label = 1;
            lPPConfigTipsRepoLIZ.getClass();
            String moduleId = lPPModuleStruct.getModuleId();
            if (moduleId == null) {
                moduleId = "";
            }
            C1091220eOT c1091220eOTLJIIJJI = lPPConfigTipsRepoLIZ.LJIIJJI(moduleId);
            if (i2 != 0) {
                if (i2 == 1) {
                    c1091220eOTLJIIJJI.LIZIZ = true;
                }
            } else {
                c1091220eOTLJIIJJI.LIZJ = true;
                c1091220eOTLJIIJJI.LIZLLL = true;
            }
            Object objLJIILL = lPPConfigTipsRepoLIZ.LJIILL(c1091220eOTLJIIJJI, this);
            if (objLJIILL != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objLJIILL = Unit.INSTANCE;
            }
            if (objLJIILL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
