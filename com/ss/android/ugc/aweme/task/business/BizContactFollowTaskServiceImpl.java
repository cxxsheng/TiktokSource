package com.ss.android.ugc.aweme.task.business;

import X.C1103980ej3;
import X.C1104320ejb;
import X.C1104920ekZ;
import X.C1105090ekq;
import X.C1105510elW;
import X.InterfaceC1103990ej4;
import Y.AObjectS316S0100000_25;
import Y.AObjectS744S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler;
import com.ss.android.ugc.aweme.task.request.ContactFollowTaskRequest;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class BizContactFollowTaskServiceImpl implements IBizContactFollowTaskService {
    public static volatile BizContactFollowTaskServiceImpl LJ;
    public final String LIZ = "BizContactFollowTaskServiceImpl";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(499));
    public C1104920ekZ LIZJ;
    public boolean LIZLLL;

    public static BizContactFollowTaskServiceImpl LIZLLL() {
        if (LJ == null) {
            synchronized (BizContactFollowTaskServiceImpl.class) {
                if (LJ == null) {
                    LJ = new BizContactFollowTaskServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.task.business.IBizContactFollowTaskService
    public final boolean LIZIZ() {
        boolean zHasIncentiveContactTask;
        UGBizTaskManagerHandler uGBizTaskManagerHandler;
        InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ("biz_task_manager");
        if ((interfaceC1103990ej4LIZ instanceof UGBizTaskManagerHandler) && (uGBizTaskManagerHandler = (UGBizTaskManagerHandler) interfaceC1103990ej4LIZ) != null) {
            zHasIncentiveContactTask = uGBizTaskManagerHandler.hasIncentiveContactTask();
        } else {
            zHasIncentiveContactTask = false;
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has incentive contact task ");
        sb.append(zHasIncentiveContactTask);
        ALog.i(str, StringBuilderCache.release(sb));
        return zHasIncentiveContactTask;
    }

    @Override // com.ss.android.ugc.aweme.task.business.IBizContactFollowTaskService
    public final void LIZ(AObjectS316S0100000_25 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(this, (BizContactFollowTaskServiceImpl) block, (Function1<? super C1105510elW, Unit>) 48);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public final void LJ(Function1<? super C1105510elW, Unit> function1) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", "query_task_request_start");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobQueryTaskRequestStart", "()V", "0");
        ContactFollowTaskRequest.API api = ContactFollowTaskRequest.LIZ;
        ContactFollowTaskRequest.LIZ(new ALambdaS498S0200000_25(this, (BizContactFollowTaskServiceImpl) function1, (Function1<? super C1105510elW, Unit>) 50));
    }

    public final void LJFF(final C1104920ekZ c1104920ekZ) {
        if (c1104920ekZ.LJIIIZ() == 2) {
            if (!this.LIZLLL) {
                ALog.i(this.LIZ, "task finish but not award, re award");
                new C1104320ejb().LIZ(new IEventTask(c1104920ekZ) { // from class: X.0ekm
                    public int LIZ;
                    public C1104920ekZ LIZIZ;
                    public InterfaceC1104900ekX LIZJ;

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final void pause() {
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final void start() {
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final void stop() {
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final InterfaceC1104900ekX getMEventDelegate() {
                        return this.LIZJ;
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final C1104920ekZ getMModel() {
                        return this.LIZIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final int getMState() {
                        return this.LIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final void setMEventDelegate(InterfaceC1104900ekX interfaceC1104900ekX) {
                        this.LIZJ = interfaceC1104900ekX;
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final void setMModel(C1104920ekZ c1104920ekZ2) {
                        this.LIZIZ = c1104920ekZ2;
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                    public final void setMState(int i) {
                        this.LIZ = i;
                    }

                    {
                        this.LIZIZ = c1104920ekZ;
                    }
                }, null);
                this.LIZLLL = true;
            } else {
                ALog.i(this.LIZ, "has award this time");
            }
            String strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            C1105090ekq.LIZIZ(1, 0, "", strLJIIIIZZ, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.task.business.IBizContactFollowTaskService
    public final void LIZJ(String uid, AObjectS744S0100000_25 block) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(block, "block");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS153S1200000_25 aLambdaS153S1200000_25 = new ALambdaS153S1200000_25(this, (BizContactFollowTaskServiceImpl) uid, (String) block, (Function2<? super Boolean, ? super C1105510elW, Unit>) 9);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS153S1200000_25);
    }
}
