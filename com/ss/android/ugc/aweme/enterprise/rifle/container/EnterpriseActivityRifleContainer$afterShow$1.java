package com.ss.android.ugc.aweme.enterprise.rifle.container;

import X.AbstractC1554700qS1;
import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer$afterShow$1", f = "EnterpriseActivityRifleContainer.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes26.dex */
public final class EnterpriseActivityRifleContainer$afterShow$1 extends SuspendLambda implements Function2<AbstractC1554700qS1, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EnterpriseActivityRifleContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseActivityRifleContainer$afterShow$1(EnterpriseActivityRifleContainer enterpriseActivityRifleContainer, Continuation<? super EnterpriseActivityRifleContainer$afterShow$1> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseActivityRifleContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EnterpriseActivityRifleContainer$afterShow$1 enterpriseActivityRifleContainer$afterShow$1 = new EnterpriseActivityRifleContainer$afterShow$1(this.this$0, continuation);
        enterpriseActivityRifleContainer$afterShow$1.L$0 = obj;
        return enterpriseActivityRifleContainer$afterShow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1554700qS1 abstractC1554700qS1, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC1554700qS1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r1 = 1
            if (r0 == 0) goto Lab
            if (r0 != r1) goto Ld6
            java.lang.Object r6 = r14.L$0
            kotlin.ResultKt.throwOnFailure(r15)
        L10:
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            com.bytedance.ies.android.rifle.container.RifleContainerView r0 = r0.l
            if (r0 == 0) goto L19
            r0.dispatchShowLoading()
        L19:
            X.0qS5 r5 = X.C1554740qS5.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r0 == 0) goto L4b
            X.0Vfu r2 = X.C807920Vfv.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterprisePreRenderHybridRealShow_"
            r1.append(r0)
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            java.lang.String r0 = r0.c
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "1"
            r2.LIZIZ(r1, r0)
            com.bytedance.ies.xbridge.event.Event r4 = new com.bytedance.ies.xbridge.event.Event
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 0
            java.lang.String r0 = "enterprisePreRenderHybridRealShow"
            r4.<init>(r0, r1, r3)
            com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r4)
        L4b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r0 != 0) goto L59
            X.0qS3 r0 = X.C1554720qS3.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto La8
        L59:
            java.lang.String r7 = "slider_profile_esc_pre_render_finished"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            java.lang.String r1 = r0.a
            java.lang.String r0 = "url"
            r4.appendParam(r0, r1)
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            long r2 = r0.i
            long r0 = r0.h
            long r2 = r2 - r0
            java.lang.String r0 = "preRenderEarly"
            r4.appendParam(r0, r2)
            long r2 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            long r0 = r0.i
            long r2 = r2 - r0
            java.lang.String r0 = "renderDuration"
            r4.appendParam(r0, r2)
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            long r2 = r0.k
            long r0 = r0.j
            long r2 = r2 - r0
            java.lang.String r0 = "loadDuration"
            r4.appendParam(r0, r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            java.lang.String r0 = "success"
            r4.appendParam(r0, r1)
            java.util.Map r8 = r4.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer"
            java.lang.String r10 = "com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer$afterShow$1"
            java.lang.String r11 = "invokeSuspend"
            java.lang.String r12 = "(Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
        La8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lab:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r6 = r14.L$0
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler r0 = r0.e
            if (r0 == 0) goto La8
            X.0qS4 r0 = X.C1554730qS4.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto Lcb
            r14.L$0 = r6
            r14.label = r1
            r0 = 100
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r14)
            if (r0 != r2) goto L10
            return r2
        Lcb:
            com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer r0 = r14.this$0
            com.bytedance.ies.android.rifle.container.RifleContainerView r0 = r0.l
            if (r0 == 0) goto L19
            r0.dispatchHideLoading()
            goto L19
        Ld6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer$afterShow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
