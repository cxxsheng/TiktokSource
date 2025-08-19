package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.AbstractC1022380cbR;
import X.C112J;
import X.C549160LYx;
import X.C856600XcF;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushLowPopViewTask extends AbstractC1022380cbR {
    @Override // X.InterfaceC1022390cbS
    public boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022400cbT
    public boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "InnerPushLowPopViewTask canShowBySync", null);
        boolean zCanCurrentPushShow = InnerPushHandleCenter.INSTANCE.canCurrentPushShow();
        if (!zCanCurrentPushShow) {
            InnerPushTriggerManager.INSTANCE.setIsWaitingForPopViewManager(false);
            InnerPushLog2.discard("InnerPushLowPopViewTask canShowBySync check failed", null);
        }
        return zCanCurrentPushShow;
    }

    @Override // X.InterfaceC19820312Zy
    public void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "InnerPushLowPopViewTask showPopView", null);
        InnerPushTriggerManager.INSTANCE.show(false, "", wrapper);
    }

    @Override // X.AbstractC856610XcG
    public void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_FAILED || toState == PopViewState.ON_IGNORED) {
            InnerPushTriggerManager.INSTANCE.setIsWaitingForPopViewManager(false);
            InnerPushLog2.discard("InnerPushLowPopViewTask onPopViewStateChanged failed", null);
        }
    }
}
