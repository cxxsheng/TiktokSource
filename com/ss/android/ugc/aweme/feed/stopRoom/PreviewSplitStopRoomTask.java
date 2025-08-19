package com.ss.android.ugc.aweme.feed.stopRoom;

import X.InterfaceC282640Avj;
import X.InterfaceC927000a7b;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewSplitStopRoomTask implements InterfaceC927000a7b {
    public InterfaceC282640Avj LIZ;
    public String LIZIZ = "init";
    public final Function0<Unit> LIZJ = new ALambdaS853S0100000_22(this, 675);
    public final Function0<Unit> LIZLLL = new ALambdaS853S0100000_22(this, 676);

    @Override // X.InterfaceC927000a7b
    public final void LIZ() {
        this.LIZ = null;
        this.LIZIZ = "init";
    }

    @Override // X.InterfaceC927000a7b
    public final void LIZIZ() {
        if (!Intrinsics.areEqual(this.LIZIZ, "init")) {
            return;
        }
        this.LIZLLL.invoke();
        ThreadExtensionKt.postOnUIThread(100L, this.LIZJ);
    }

    @Override // X.InterfaceC927000a7b
    public final void LIZJ() {
        if (this.LIZ != null) {
            String str = this.LIZIZ;
            if (Intrinsics.areEqual(str, "init")) {
                this.LIZLLL.invoke();
                this.LIZJ.invoke();
            } else {
                if (!Intrinsics.areEqual(str, "part")) {
                    return;
                }
                final Function0<Unit> function0 = this.LIZJ;
                ThreadExtensionKt.LIZ(new Runnable(function0) { // from class: X.0a9G
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(function0, "function");
                        this.a = function0;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                this.LIZJ.invoke();
            }
        }
    }

    public PreviewSplitStopRoomTask(InterfaceC282640Avj interfaceC282640Avj) {
        this.LIZ = interfaceC282640Avj;
    }
}
