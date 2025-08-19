package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C441600HDf;
import X.C441610HDg;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class MAPrintViewScreenshotComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPrintViewScreenshotComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            try {
                if (C441600HDf.e) {
                    AppStateReporter appStateReporterLJI = AppStateReporter.LJI();
                    C441600HDf c441600HDf = C441610HDg.LIZ;
                    appStateReporterLJI.LIZ(c441600HDf);
                    synchronized (c441600HDf) {
                        if (!c441600HDf.c) {
                            return;
                        }
                        C441600HDf.LIZJ(c441600HDf.a.getContentResolver(), c441600HDf);
                        c441600HDf.c = false;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tet.bas8.mai5.map8", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
    }
}
