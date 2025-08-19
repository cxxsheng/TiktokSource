package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.AbstractC19822712aM;
import X.C112J;
import X.C856600XcF;
import X.InterfaceC19823112aQ;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushAccessPopViewMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushTriggerManager {
    public static final InnerPushTriggerManager INSTANCE = new InnerPushTriggerManager();
    public static volatile boolean isWaitingForPopViewManager;

    public final boolean getIsWaitingForPopViewManager() {
        return isWaitingForPopViewManager;
    }

    public final void setIsWaitingForPopViewManager(boolean z) {
        isWaitingForPopViewManager = z;
    }

    public final void dismiss(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        InnerPushHandleCenter.INSTANCE.hideShowingInnerPushById(id);
    }

    public final void triggerShow(boolean z, C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            InnerPushHighTrigger trigger = InnerPushHighTrigger.INSTANCE;
            InterfaceC19823112aQ interfaceC19823112aQ = new InterfaceC19823112aQ() { // from class: com.ss.android.ugc.aweme.innerpush.manager.trigger.InnerPushTriggerManager.triggerShow.1
                @Override // X.InterfaceC19823112aQ
                public void onTriggerStart() {
                }

                @Override // X.InterfaceC19823112aQ
                public void onTriggerEnd(AbstractC19822712aM endReason) {
                    Intrinsics.checkNotNullParameter(endReason, "endReason");
                    InnerPushAccessPopViewMonitor.INSTANCE.report(false, true, endReason.LIZIZ);
                }
            };
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            PopViewManagerDelegate.LJJ(context, trigger, interfaceC19823112aQ);
            return;
        }
        isWaitingForPopViewManager = true;
        PopViewManager.LJIIL(context, InnerPushLowTrigger.INSTANCE, new InterfaceC19823112aQ() { // from class: com.ss.android.ugc.aweme.innerpush.manager.trigger.InnerPushTriggerManager.triggerShow.2
            @Override // X.InterfaceC19823112aQ
            public void onTriggerStart() {
            }

            @Override // X.InterfaceC19823112aQ
            public void onTriggerEnd(AbstractC19822712aM endReason) {
                Intrinsics.checkNotNullParameter(endReason, "endReason");
                InnerPushTriggerManager.isWaitingForPopViewManager = false;
                InnerPushAccessPopViewMonitor.INSTANCE.report(false, false, endReason.LIZIZ);
            }
        });
    }

    public final void show(boolean z, String id, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        InnerPushHandleCenter.INSTANCE.showCurrentPush(z, id, wrapper);
    }
}
