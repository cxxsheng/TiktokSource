package com.minigame.merge.miniapphost.ubasicbase.ucbase.service;

import X.C486830IwI;
import X.InterfaceC486840IwJ;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.report.timeline.MpTimeLineReporterImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UCMpTimeLineReporter extends MpTimeLineReporterImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCMpTimeLineReporter(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        InterfaceC486840IwJ interfaceC486840IwJ = new InterfaceC486840IwJ() { // from class: X.0IwL
            @Override // X.InterfaceC486840IwJ
            public final void LIZ(Activity activity, BdpAppContext appContext2) {
                Intrinsics.checkNotNullParameter(appContext2, "appContext");
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LIZ.onAppShow();
            }

            @Override // X.InterfaceC486840IwJ
            public final void LIZIZ(Activity activity, BdpAppContext appContext2) {
                Intrinsics.checkNotNullParameter(appContext2, "appContext");
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LIZ.onAppHide();
            }
        };
        synchronized (C486830IwI.LIZ) {
            C486830IwI.LIZIZ.add(interfaceC486840IwJ);
        }
    }
}
