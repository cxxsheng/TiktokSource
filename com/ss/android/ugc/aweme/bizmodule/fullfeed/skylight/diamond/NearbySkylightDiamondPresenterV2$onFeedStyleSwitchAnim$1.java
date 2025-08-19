package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond;

import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1", f = "NearbySkylightDiamondPresenterV2.kt", i = {}, l = {836}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyFeedStyleAnimEvent $event;
    public int label;
    public final /* synthetic */ NearbySkylightDiamondPresenterV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1(NearbyFeedStyleAnimEvent nearbyFeedStyleAnimEvent, NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2, Continuation<? super NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1> continuation) {
        super(2, continuation);
        this.$event = nearbyFeedStyleAnimEvent;
        this.this$0 = nearbySkylightDiamondPresenterV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1(this.$event, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:14:0x002a, B:15:0x002d, B:17:0x0033, B:18:0x003a, B:20:0x0047, B:22:0x004d, B:26:0x0065, B:28:0x007e, B:29:0x0081, B:30:0x0086, B:27:0x0070, B:31:0x0087, B:32:0x008c, B:9:0x0017, B:11:0x001f), top: B:37:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r10 = 1
            if (r0 == 0) goto L14
            if (r0 != r10) goto Lc
            goto L2a
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L14:
            kotlin.ResultKt.throwOnFailure(r12)
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent r0 = r11.$event     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent$Action r1 = r0.LIZIZ     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent$Action r0 = com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent.Action.SHOW     // Catch: java.lang.Exception -> L8d
            if (r1 != r0) goto L3a
            r11.label = r10     // Catch: java.lang.Exception -> L8d
            r0 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r11)     // Catch: java.lang.Exception -> L8d
            if (r0 != r2) goto L2d
            return r2
        L2a:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L8d
        L2d:
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = r11.this$0     // Catch: java.lang.Exception -> L8d
            X.0bmC r1 = r0.LJIILJJIL     // Catch: java.lang.Exception -> L8d
            if (r1 == 0) goto L3a
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent r0 = r11.$event     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent$AnimStyle r0 = r0.LIZ     // Catch: java.lang.Exception -> L8d
            r1.Zk1(r0)     // Catch: java.lang.Exception -> L8d
        L3a:
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r9 = r11.this$0     // Catch: java.lang.Exception -> L8d
            android.util.SparseArray<com.bytedance.ies.bullet.ui.common.BulletContainerView> r8 = r9.LJIIJ     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent r7 = r11.$event     // Catch: java.lang.Exception -> L8d
            int r6 = r8.size()     // Catch: java.lang.Exception -> L8d
            r5 = 0
        L45:
            if (r5 >= r6) goto L99
            int r0 = r8.size()     // Catch: java.lang.Exception -> L8d
            if (r6 != r0) goto L87
            r8.keyAt(r5)     // Catch: java.lang.Exception -> L8d
            java.lang.Object r4 = r8.valueAt(r5)     // Catch: java.lang.Exception -> L8d
            com.bytedance.ies.bullet.ui.common.BulletContainerView r4 = (com.bytedance.ies.bullet.ui.common.BulletContainerView) r4     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent$Action r0 = r7.LIZIZ     // Catch: java.lang.Exception -> L8d
            int[] r1 = X.C987500bhB.LIZ     // Catch: java.lang.Exception -> L8d
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L8d
            r1 = r1[r0]     // Catch: java.lang.Exception -> L8d
            if (r1 == r10) goto L70
            r0 = 2
            if (r1 != r0) goto L81
            X.0blP r1 = new X.0blP     // Catch: java.lang.Exception -> L8d
            boolean r0 = r7.LIZLLL     // Catch: java.lang.Exception -> L8d
            r1.<init>(r0)     // Catch: java.lang.Exception -> L8d
            r4.onEvent(r1)     // Catch: java.lang.Exception -> L8d
            goto L7e
        L70:
            X.0bmE r3 = new X.0bmE     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent$AnimStyle r2 = r7.LIZ     // Catch: java.lang.Exception -> L8d
            boolean r1 = r7.LIZJ     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r9.LJJIJLIJ     // Catch: java.lang.Exception -> L8d
            r3.<init>(r2, r1, r0)     // Catch: java.lang.Exception -> L8d
            r4.onEvent(r3)     // Catch: java.lang.Exception -> L8d
        L7e:
            int r5 = r5 + 1
            goto L45
        L81:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L8d
            r0.<init>()     // Catch: java.lang.Exception -> L8d
            throw r0     // Catch: java.lang.Exception -> L8d
        L87:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException     // Catch: java.lang.Exception -> L8d
            r0.<init>()     // Catch: java.lang.Exception -> L8d
            throw r0     // Catch: java.lang.Exception -> L8d
        L8d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.fu.sky.dia.NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2$onFeedStyleSwitchAnim$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
