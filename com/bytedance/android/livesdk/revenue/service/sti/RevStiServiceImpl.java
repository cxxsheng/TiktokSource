package com.bytedance.android.livesdk.revenue.service.sti;

import X.C1627430sLK;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1627440sLL;
import X.InterfaceC1627850sM0;
import X.InterfaceC1634610sWu;
import X.InterfaceC1936107bQ;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.thirdrow.ThirdRowContentCount;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevStiServiceImpl extends AsyncService implements InterfaceC1634610sWu {
    public final InterfaceC1936107bQ d;
    public C1627430sLK e;
    public RevStiFrameworkImpl f;
    public ThirdRowContentCount g;

    @Override // X.InterfaceC1634610sWu
    public final InterfaceC1627440sLL GD() {
        C1627430sLK c1627430sLK = this.e;
        Intrinsics.checkNotNull(c1627430sLK);
        return c1627430sLK;
    }

    @Override // X.InterfaceC1634610sWu
    public final InterfaceC1627850sM0 mL0() {
        RevStiFrameworkImpl revStiFrameworkImpl = this.f;
        Intrinsics.checkNotNull(revStiFrameworkImpl);
        return revStiFrameworkImpl;
    }

    @Override // X.InterfaceC1634610sWu
    public final InterfaceC1162204Zt<Integer> bD0() {
        ThirdRowContentCount thirdRowContentCount = this.g;
        if (thirdRowContentCount != null) {
            return thirdRowContentCount.getNormalBannerCount();
        }
        return null;
    }

    @Override // X.InterfaceC1634610sWu
    public final InterfaceC1162204Zt<Integer> bP() {
        ThirdRowContentCount thirdRowContentCount = this.g;
        if (thirdRowContentCount != null) {
            return thirdRowContentCount.getShortTouchCount();
        }
        return null;
    }

    @Override // X.InterfaceC1634610sWu
    public final InterfaceC1162204Zt<Integer> i11() {
        ThirdRowContentCount thirdRowContentCount = this.g;
        if (thirdRowContentCount != null) {
            return thirdRowContentCount.getActivityBannerCount();
        }
        return null;
    }

    @Override // X.InterfaceC1634610sWu
    public final boolean lk0() {
        ThirdRowContentCount thirdRowContentCount = this.g;
        if (thirdRowContentCount != null) {
            return thirdRowContentCount.getEnableThirdExpand();
        }
        return false;
    }

    @Override // com.bytedance.android.live.revenue.core.util.AsyncService, X.C07VH
    public final void onStop() {
        super.onStop();
        this.e = null;
        this.f = null;
    }

    public RevStiServiceImpl(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.d = inst;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0sLK] */
    @Override // com.bytedance.android.live.revenue.core.util.AsyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl$onStartAsync$1
            if (r0 == 0) goto Lae
            r6 = r10
            com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl$onStartAsync$1 r6 = (com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl$onStartAsync$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lae
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r8 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 3
            r3 = 2
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L53
            if (r0 == r2) goto L4b
            if (r0 == r3) goto L3b
            if (r0 != r5) goto Lb5
            java.lang.Object r1 = r6.L$0
            com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl r1 = (com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r8)
        L2d:
            X.0sLH r8 = (X.InterfaceC1627400sLH) r8
            if (r8 == 0) goto L36
            com.bytedance.android.livesdk.revenue.service.sti.RevStiFrameworkImpl r4 = new com.bytedance.android.livesdk.revenue.service.sti.RevStiFrameworkImpl
            r4.<init>(r8)
        L36:
            r1.f = r4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3b:
            java.lang.Object r3 = r6.L$2
            com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl r3 = (com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl) r3
            java.lang.Object r2 = r6.L$1
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r2 = (com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) r2
            java.lang.Object r1 = r6.L$0
            com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl r1 = (com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8e
        L4b:
            java.lang.Object r1 = r6.L$0
            com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl r1 = (com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6a
        L53:
            kotlin.ResultKt.throwOnFailure(r8)
            X.07bQ r0 = r9.d
            X.07bR r1 = r0.LIZ()
            X.07bT<com.bytedance.android.livesdk.chatroom.RoomContext> r0 = X.C1936007bP.LIZ
            r6.L$0 = r9
            r6.label = r2
            java.lang.Object r8 = r1.LIZ(r0, r6)
            if (r8 != r7) goto L69
            return r7
        L69:
            r1 = r9
        L6a:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r8 = (com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) r8
            X.06eo r0 = r8.an1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.thirdrow.ThirdRowContentCount r0 = (com.bytedance.android.livesdkapi.thirdrow.ThirdRowContentCount) r0
            r1.g = r0
            X.06ep r0 = r8.Om1()
            r6.L$0 = r1
            r6.L$1 = r8
            r6.L$2 = r1
            r6.label = r3
            java.lang.Object r0 = X.C1634640sWx.LIZ(r0, r6)
            if (r0 != r7) goto L8b
            return r7
        L8b:
            r2 = r8
            r8 = r0
            r3 = r1
        L8e:
            X.0sLG r8 = (X.InterfaceC1627390sLG) r8
            if (r8 == 0) goto Lac
            X.0sLK r0 = new X.0sLK
            r0.<init>(r8)
        L97:
            r3.e = r0
            X.06ep r0 = r2.Nm1()
            r6.L$0 = r1
            r6.L$1 = r4
            r6.L$2 = r4
            r6.label = r5
            java.lang.Object r8 = X.C1634640sWx.LIZ(r0, r6)
            if (r8 != r7) goto L2d
            return r7
        Lac:
            r0 = r4
            goto L97
        Lae:
            com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl$onStartAsync$1 r6 = new com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl$onStartAsync$1
            r6.<init>(r9, r10)
            goto L12
        Lb5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1634610sWu
    public final void lb0(String taskId, String taskName) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Lazy lazy = ShortTermIndicatorUtils.LIZ;
        MiddlewareLiveLogger.inst().sendLog("short_task_banner_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("task_id", taskId), TuplesKt.to("task_name", taskName), TuplesKt.to("status", LiveAudienceAvatarConfig.DEFAULT)), Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1634610sWu
    public final void t01(String taskId, String taskName) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Lazy lazy = ShortTermIndicatorUtils.LIZ;
        MiddlewareLiveLogger.inst().sendLog("short_task_banner_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("task_id", taskId), TuplesKt.to("task_name", taskName), TuplesKt.to("status", LiveAudienceAvatarConfig.DEFAULT)), Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1634610sWu
    public final void e70(String taskId, long j, String taskName, String strategyId, Map map) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Lazy lazy = ShortTermIndicatorUtils.LIZ;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("task_id", taskId), TuplesKt.to("task_name", taskName), TuplesKt.to("temp_strategy_id", strategyId), TuplesKt.to("temp_show_duration", String.valueOf(j)), TuplesKt.to("status", "temp"));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        MiddlewareLiveLogger.inst().sendLog("short_task_banner_show", mapMutableMapOf, Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1634610sWu
    public final void zr0(String taskId, long j, String taskName, String strategyId, Map map) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Lazy lazy = ShortTermIndicatorUtils.LIZ;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("task_id", taskId), TuplesKt.to("task_name", taskName), TuplesKt.to("temp_strategy_id", strategyId), TuplesKt.to("temp_show_duration", String.valueOf(j)), TuplesKt.to("status", "temp"));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        MiddlewareLiveLogger.inst().sendLog("short_task_banner_click", mapMutableMapOf, Room.class, C274780Aj3.class);
    }
}
