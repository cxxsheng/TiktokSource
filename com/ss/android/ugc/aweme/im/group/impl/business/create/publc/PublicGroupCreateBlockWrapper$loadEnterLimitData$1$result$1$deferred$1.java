package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C0FQE;
import X.C0MS1;
import X.C0MS2;
import X.C1839270xr0;
import X.C522410KUa;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.StringExtKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1", f = "PublicGroupCreateBlockWrapper.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0MS1>, Object> {
    public int label;
    public final /* synthetic */ C0MS2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1(C0MS2 c0ms2, Continuation<? super PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = c0ms2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0MS1> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
                if (StringExtKt.isNotNullOrEmpty(this.this$0.LIZIZ)) {
                    str = this.this$0.LIZIZ;
                } else {
                    str = this.this$0.LIZ;
                }
                C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
                long jLJ = C522410KUa.LJ(C0FQE.LIZ());
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                obj = c1839270xr0.getGroupPanelInfo(jLJ, str, boolBoxBoolean, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (C0MS1) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }
}
