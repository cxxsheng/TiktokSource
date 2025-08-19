package com.ss.android.ugc.aweme.compliance.protection.timingclose;

import X.AbstractC1138030fby;
import X.C1109160erP;
import X.C11EK;
import X.InterfaceC19822612aL;
import X.InterfaceC856540Xc9;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TimingCloseForceTrigger implements ForceTrigger {
    public final Lifecycle LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.force.ForceTrigger
    public final InterfaceC19822612aL registry() {
        return new InterfaceC19822612aL(this) { // from class: com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseForceTrigger.registry.1
            public final C1109160erP LIZ;

            @Override // X.InterfaceC19822612aL
            public final String getId() {
                return "dialog_timing_close";
            }

            @Override // X.InterfaceC19822612aL
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19822612aL
            public final InterfaceC856540Xc9 getTask() {
                return this.LIZ;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0erP] */
            {
                this.LIZ = new AbstractC1138030fby() { // from class: X.0erP
                    @Override // X.AbstractC1138030fby, X.AbstractC19821912aE
                    public final void dismiss() {
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, final C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        if (this.LIZ.getCurrentState() != Lifecycle.State.DESTROYED) {
                            this.LIZ.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0erM
                                @Override // androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    if (event == Lifecycle.Event.ON_DESTROY) {
                                        onDestroy();
                                    }
                                }

                                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                public final void onDestroy() {
                                    wrapper.LIZIZ();
                                }
                            });
                        } else {
                            wrapper.LIZJ();
                        }
                    }
                };
            }
        };
    }

    public TimingCloseForceTrigger(Lifecycle lifeCycle) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.LIZ = lifeCycle;
        this.LIZIZ = "trigger_timing_close";
    }
}
