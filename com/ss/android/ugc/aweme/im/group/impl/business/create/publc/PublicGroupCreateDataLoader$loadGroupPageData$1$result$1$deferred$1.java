package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C097D;
import X.C1839270xr0;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1", f = "PublicGroupCreateDataLoader.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C097D>, Object> {
    public final /* synthetic */ Integer $checkSource;
    public final /* synthetic */ Integer $groupType;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1(Integer num, Integer num2, Continuation<? super PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1> continuation) {
        super(2, continuation);
        this.$checkSource = num;
        this.$groupType = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1(this.$checkSource, this.$groupType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C097D> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
                C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
                Integer numBoxInt = Boxing.boxInt(1);
                Integer num = this.$checkSource;
                Integer num2 = this.$groupType;
                this.label = 1;
                obj = c1839270xr0.getGroupActionCheck(numBoxInt, num, num2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (C097D) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }
}
