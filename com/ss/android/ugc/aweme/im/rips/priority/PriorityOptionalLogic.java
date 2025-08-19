package com.ss.android.ugc.aweme.im.rips.priority;

import X.C1713150uZa;
import X.C559630LqQ;
import X.InterfaceC1713170uZc;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicPriorityLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class PriorityOptionalLogic<State extends InterfaceC1713170uZc> extends BasicPriorityLogic<State> {
    public final boolean blockCheck;
    public boolean checkPriorityAfterHide;
    public boolean forceClosed;
    public boolean tempHide;
    public boolean waitingData;

    public static /* synthetic */ void getTAG$annotations() {
    }

    public abstract State copyStateForVisible(C1713150uZa c1713150uZa);

    public abstract String getTAG();

    public abstract boolean isDataValid();

    public abstract boolean isEnable();

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public final boolean canBlockCheck() {
        return this.blockCheck;
    }

    private final boolean isWaitingData() {
        C559630LqQ.LIZ();
        return this.waitingData;
    }

    private final void doPerformShow() {
        setState(new ALambdaS918S0100000_34(this, 766));
        onShow();
    }

    public final boolean isShowing() {
        return getRequireState().LIZJ().LIZ;
    }

    public final State getRequireState() {
        State state = (State) getState();
        if (state != null) {
            return state;
        }
        throw new RuntimeException("state is required");
    }

    public void onHide() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTAG());
        sb.append(" onHide");
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public void onShow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTAG());
        sb.append(" onShow");
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public final void notifyDataReady() {
        C559630LqQ.LIZ();
        if (!this.waitingData) {
            C559630LqQ.LJFF("notifyDataReady call too much time", false, false, false, 14);
            return;
        }
        this.waitingData = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTAG());
        sb.append(" data ready");
        IMLog.LIZ(StringBuilderCache.release(sb));
        requestCheckPriority();
    }

    public final void onHideDone() {
        if (this.checkPriorityAfterHide) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTAG());
            sb.append(" requestCheckPriority after hide");
            IMLog.LIZ(StringBuilderCache.release(sb));
            this.checkPriorityAfterHide = false;
            requestCheckPriority();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public final void performHide() {
        if (!isShowing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTAG());
            sb.append(" ignore for not showing");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getTAG());
        sb2.append(" do performHide");
        IMLog.LIZ(StringBuilderCache.release(sb2));
        doPerformHide$default(this, false, null, 3, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public final void performShow() {
        if (isShowing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTAG());
            sb.append(" ignore for already showing");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getTAG());
        sb2.append(" do performShow");
        IMLog.LIZ(StringBuilderCache.release(sb2));
        doPerformShow();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public final int checkPriorityState() {
        if (!this.forceClosed && !this.tempHide && isEnable()) {
            if (isWaitingData()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getTAG());
                sb.append(" PRIORITY_STATE_UNREADY");
                IMLog.LIZ(StringBuilderCache.release(sb));
                return -1;
            }
            if (isDataValid()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getTAG());
                sb2.append(" PRIORITY_STATE_VISIBLE");
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return 1;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(getTAG());
            sb3.append(" PRIORITY_STATE_GONE data invalid");
            IMLog.LIZ(StringBuilderCache.release(sb3));
            return 0;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(getTAG());
        sb4.append(" PRIORITY_STATE_GONE forceClosed:");
        sb4.append(this.forceClosed);
        sb4.append(" tempHide:");
        sb4.append(this.tempHide);
        IMLog.LIZ(StringBuilderCache.release(sb4));
        return 0;
    }

    public final void enableTempHide(boolean z) {
        if (this.tempHide == z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTAG());
            sb.append(" ignore enable temp hide");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getTAG());
        sb2.append(" do enableTempHide isEnable:");
        sb2.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        this.tempHide = z;
        if (!z) {
            requestCheckPriority();
        } else {
            if (!isShowing()) {
                return;
            }
            doPerformHide$default(this, true, null, 2, null);
        }
    }

    public final void performClose(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.forceClosed) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTAG());
            sb.append(" ignore performClose");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getTAG());
        sb2.append(" do performClose reason:");
        sb2.append(reason);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        this.forceClosed = true;
        if (isShowing()) {
            doPerformHide(true, reason);
        }
    }

    public void doPerformHide(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.checkPriorityAfterHide = z;
        setState(new ALambdaS918S0100000_34(this, 765));
        onHide();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriorityOptionalLogic(InjectionAware injectionAware, boolean z, boolean z2) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.blockCheck = z2;
        this.waitingData = z;
    }

    public static /* synthetic */ void doPerformHide$default(PriorityOptionalLogic priorityOptionalLogic, boolean z, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                str = "";
            }
            priorityOptionalLogic.doPerformHide(z, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPerformHide");
    }
}
