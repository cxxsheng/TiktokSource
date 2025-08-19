package com.bytedance.android.shopping.slice.action;

import X.C327070ClC;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPDrillHandler extends CommonActionHandler<Map<String, ? extends Object>> {
    public static final C327070ClC Companion = new Object() { // from class: X.0ClC
    };

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public CheckParamResult<Map<String, ? extends Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CheckParamResult.Companion.normalResult(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:3:0x000a, B:6:0x0012, B:8:0x001b, B:10:0x0023, B:12:0x002b, B:13:0x002d, B:21:0x0063, B:15:0x0042, B:17:0x004a, B:18:0x004c, B:20:0x005d, B:19:0x0057), top: B:28:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r6, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r9) {
        /*
            r5 = this;
            java.lang.String r0 = "actionContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getECOM_PDP_DRILL_ENABLE()     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L57
            if (r8 == 0) goto L57
            java.lang.String r0 = "event_name"
            java.lang.Object r1 = r8.get(r0)     // Catch: java.lang.Throwable -> L69
            r3 = 0
            if (r1 == 0) goto L42
            java.lang.String r0 = "PdpDrill"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L42
            java.lang.Class<com.ss.android.drill.IPublishDrill> r0 = com.ss.android.drill.IPublishDrill.class
            java.lang.Object r2 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r3)     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L63
            com.ss.android.drill.IPublishDrill r2 = (com.ss.android.drill.IPublishDrill) r2     // Catch: java.lang.Throwable -> L69
        L2d:
            android.app.Activity r1 = r6.getActivity()     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "params"
            java.lang.Object r0 = r8.get(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = X.C337620D5h.LJIJJ(r0)     // Catch: java.lang.Throwable -> L69
            r2.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L69
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L57
        L42:
            java.lang.Class<com.ss.android.drill.IPublishDrill> r0 = com.ss.android.drill.IPublishDrill.class
            java.lang.Object r2 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r3)     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L5d
            com.ss.android.drill.IPublishDrill r2 = (com.ss.android.drill.IPublishDrill) r2     // Catch: java.lang.Throwable -> L69
        L4c:
            android.app.Activity r1 = r6.getActivity()     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = X.C337620D5h.LJIJJ(r8)     // Catch: java.lang.Throwable -> L69
            r2.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L69
        L57:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L69
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L69
            goto L7c
        L5d:
            com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillWrapper r2 = new com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillWrapper     // Catch: java.lang.Throwable -> L69
            r2.<init>()     // Catch: java.lang.Throwable -> L69
            goto L4c
        L63:
            com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillWrapper r2 = new com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillWrapper     // Catch: java.lang.Throwable -> L69
            r2.<init>()     // Catch: java.lang.Throwable -> L69
            goto L2d
        L69:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sl.act1.pdp26"
            java.lang.String r2 = "oh"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L7c:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L85
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.slice.action.PDPDrillHandler.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.util.Map, com.bytedance.android.ecom.arch.slice.action.ActionUIContext):void");
    }
}
