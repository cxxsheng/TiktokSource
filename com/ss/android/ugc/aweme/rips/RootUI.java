package com.ss.android.ugc.aweme.rips;

import X.C1708080uRP;
import X.C19527011Ld;
import X.InterfaceC1728110uxi;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.RootLogic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class RootUI<rootLogic extends RootLogic> extends NestedRipsUI<rootLogic, C1708080uRP> {
    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void activeLogic$rips_release() {
        final C19527011Ld c19527011LdLJ = getRipsContext().LJ();
        String simpleName = getLogic().getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "logic::class.java.simpleName");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        setActiveLifecycle(true);
        afterLogicCreate();
        if (getStickyResume()) {
            final boolean viewInstalled = getViewInstalled();
            getHandler().post(new Runnable() { // from class: X.0uqI
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
                @Override // java.lang.Runnable
                public final void run() {
                    C19527011Ld c19527011Ld = c19527011LdLJ;
                    String simpleName2 = this.getLogic().getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "logic::class.java.simpleName");
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.getLogic().onResume();
                    c19527011Ld.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime2, "rips_logic_resume_duration_detail", simpleName2);
                    if (viewInstalled) {
                        C19527011Ld c19527011Ld2 = c19527011LdLJ;
                        String simpleName3 = this.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName3, "this::class.java.simpleName");
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        this.onResume();
                        c19527011Ld2.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime3, "rips_ui_resume_duration_detail", simpleName3);
                    }
                }
            });
        }
        c19527011LdLJ.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_active_logic_duration_detail", simpleName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
