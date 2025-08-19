package com.ss.android.ugc.aweme.legoImp.task;

import X.C464000I1j;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.interaction.game.api.preload.IGamePreloadService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import java.util.concurrent.TimeUnit;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.legoImp.task.MiniAppInitTask$preloadGame$1", f = "MiniAppInitTask.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MiniAppInitTask$preloadGame$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ MiniAppInitTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppInitTask$preloadGame$1(MiniAppInitTask miniAppInitTask, Context context, Continuation<? super MiniAppInitTask$preloadGame$1> continuation) {
        super(2, continuation);
        this.this$0 = miniAppInitTask;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MiniAppInitTask$preloadGame$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int intValue;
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
            int intValue2 = ABManager.getInstance().getIntValue(true, "mini_game_init", 31744, 1);
            this.this$0.getClass();
            if (3 == intValue2 || (2 == intValue2 && !C464000I1j.LIZIZ())) {
                int intValue3 = ABManager.getInstance().getIntValue(true, "mini_game_init_day_used", 31744, 7);
                if ((intValue3 <= 0 || System.currentTimeMillis() - MiniAppLaunchSpUtil.getLastGameLaunchTime(this.$context) < TimeUnit.DAYS.toMillis(intValue3)) && (intValue = ABManager.getInstance().getIntValue(true, "mini_game_init_delay_millis", 31744, 100000)) > 0) {
                    this.label = 1;
                    if (DelayKt.delay(intValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        MiniAppServiceProxy.inst().getService().initMiniApp(InitType.MINI_GAME, "boot_finish");
        IGamePreloadService iGamePreloadService = (IGamePreloadService) InteractionServiceManager.INSTANCE.getService(IGamePreloadService.class);
        if (iGamePreloadService != null) {
            iGamePreloadService.preloadSocialGameMetas();
        }
        return Unit.INSTANCE;
    }
}
