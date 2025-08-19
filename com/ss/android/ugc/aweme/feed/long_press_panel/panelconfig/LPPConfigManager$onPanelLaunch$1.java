package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager$onPanelLaunch$1", f = "LPPConfigManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class LPPConfigManager$onPanelLaunch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LongPressPanelParams $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPConfigManager$onPanelLaunch$1(LongPressPanelParams longPressPanelParams, Continuation<? super LPPConfigManager$onPanelLaunch$1> continuation) {
        super(2, continuation);
        this.$params = longPressPanelParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPConfigManager$onPanelLaunch$1(this.$params, continuation);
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
            LPPConfigModuleFactory lPPConfigModuleFactory = LPPConfigModuleFactory.LIZ;
            LongPressPanelParams params = this.$params;
            lPPConfigModuleFactory.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            Set<ILPPConfigModuleFactory> set = (Set) LPPConfigModuleFactory.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(set, "<get-lppModuleFactories>(...)");
            for (ILPPConfigModuleFactory iLPPConfigModuleFactory : set) {
                LPPConfigModuleFactory lPPConfigModuleFactory2 = LPPConfigModuleFactory.LIZ;
                Intrinsics.checkNotNull(iLPPConfigModuleFactory);
                lPPConfigModuleFactory2.getClass();
                if (LPPConfigModuleFactory.LIZ(iLPPConfigModuleFactory, params)) {
                    ((ConcurrentHashMap) LPPConfigModuleFactory.LIZJ.getValue()).put(iLPPConfigModuleFactory.LIZ(params).getId(), iLPPConfigModuleFactory.module());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
