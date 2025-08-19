package com.ss.android.ugc.aweme.memories.serviceimpl;

import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl$startEditPage$2$1$1", f = "MemoriesLaunchServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoriesLaunchServiceImpl$startEditPage$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LaunchConfig $config;
    public final /* synthetic */ boolean $initiative;
    public final /* synthetic */ boolean $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesLaunchServiceImpl$startEditPage$2$1$1(boolean z, LaunchConfig launchConfig, boolean z2, Continuation<? super MemoriesLaunchServiceImpl$startEditPage$2$1$1> continuation) {
        super(2, continuation);
        this.$initiative = z;
        this.$config = launchConfig;
        this.$result = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesLaunchServiceImpl$startEditPage$2$1$1(this.$initiative, this.$config, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String enterFrom;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$initiative) {
                LaunchConfig launchConfig = this.$config;
                boolean z = this.$result;
                Mob mob = launchConfig.getMob();
                if (mob == null || (enterFrom = mob.getEnterFrom()) == null) {
                    enterFrom = "schema";
                }
                this.$config.getScene();
                MemoriesPlayerMob.LJI(z, enterFrom, launchConfig);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
