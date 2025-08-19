package com.ss.android.ugc.aweme.tools.external.mr;

import X.C039G;
import X.C0O4K;
import X.C1259950imc;
import X.C997103oM;
import Y.AContinuationS657S0100000_1;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MRSuperEntranceComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRSuperEntranceComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("show_super_entrace", false);
            ToolsLogUtil.LIZ("tryShowSuperEntranceTabDirect");
            Task.delay(200L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0JdR
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    boolean zIsNeedShowSpecialPlusDirect;
                    ISpecialPlusService iSpecialPlusServiceSpecialPlusService;
                    try {
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iSpecialPlusServiceSpecialPlusService = orNull.specialPlusService()) != null) {
                            zIsNeedShowSpecialPlusDirect = iSpecialPlusServiceSpecialPlusService.isNeedShowSpecialPlusDirect();
                        } else {
                            zIsNeedShowSpecialPlusDirect = false;
                        }
                        return Boolean.valueOf(zIsNeedShowSpecialPlusDirect);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mr.MRSuperEntranceComponent$onViewCreated$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                        return Boolean.FALSE;
                    }
                }
            }, Task.BACKGROUND_EXECUTOR).continueWithTask(new AContinuationS657S0100000_1(this, 6), Task.UI_THREAD_EXECUTOR);
            c1259950imc.LJI("show_super_entrace", false);
        }
    }
}
