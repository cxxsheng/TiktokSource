package com.ss.android.ugc.aweme.c2page.impl.viewmodel;

import X.C1BBI;
import X.C1BBR;
import X.C1BC6;
import X.C21629419e5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM$diggAction$2", f = "DislikeVM.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class DislikeVM$diggAction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1BC6 $c2diggParams;
    public final /* synthetic */ C1BBI $ctx;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeVM$diggAction$2(C1BC6 c1bc6, C1BBI c1bbi, Continuation<? super DislikeVM$diggAction$2> continuation) {
        super(2, continuation);
        this.$c2diggParams = c1bc6;
        this.$ctx = c1bbi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DislikeVM$diggAction$2(this.$c2diggParams, this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C2DiggApi c2DiggApi = C2DiggApi.LIZ;
                C1BC6 c1bc6 = this.$c2diggParams;
                this.label = 1;
                if (c2DiggApi.LIZ(c1bc6, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AwemeService.LJIJI().LIZJ(this.$c2diggParams.LIZIZ, this.$c2diggParams.LIZ.getAid());
            EventBusWrapper.post(new C21629419e5(13, this.$c2diggParams.LIZ.getAid()));
            C1BBI ctx = this.$ctx;
            C1BC6 param = this.$c2diggParams;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(param, "param");
            if (param.LIZIZ == 1) {
                strLIZIZ = DiggNotCheckLoginExperiment.LIZJ();
            } else {
                strLIZIZ = DiggNotCheckLoginExperiment.LIZIZ();
            }
            if (!ctx.LJI.LIZ().LIZ.LIZLLL(strLIZIZ, ctx)) {
                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                param.LIZLLL = strLIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
                C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
                eventMapBuilderNewBuilder.appendParam(ctx.LJI.LIZ().LIZ(C2MobEventName.LIKE_ACTION, null));
                TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobLikeAction", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/mob/dispatcher/C2MobLikeExtras;)V", ProfileManager.VERSION);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.vie1.DislikeVM$diggAction$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
