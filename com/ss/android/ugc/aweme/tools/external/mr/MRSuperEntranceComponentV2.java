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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MRSuperEntranceComponentV2 extends BaseComponent<ViewModel> {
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
        return "MRSuperEntranceComponentV2";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("show_super_entrace_V2", false);
            long jLongValue = ((Number) SpecialPlusV2ColdStartDelay.LIZ.getValue()).longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowSpecialPlusV2 delay=");
            sb.append(jLongValue);
            CrashlyticsWrapper.log("MRSuperEntranceComponentV2", StringBuilderCache.release(sb));
            Task.delay(jLongValue).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0JdS
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    boolean zIsNeedShowSpecialPlusDirectV2;
                    ISpecialPlusServiceV2 iSpecialPlusServiceV2SpecialPlusServiceV2;
                    try {
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iSpecialPlusServiceV2SpecialPlusServiceV2 = orNull.specialPlusServiceV2()) != null) {
                            zIsNeedShowSpecialPlusDirectV2 = iSpecialPlusServiceV2SpecialPlusServiceV2.isNeedShowSpecialPlusDirectV2();
                        } else {
                            zIsNeedShowSpecialPlusDirectV2 = false;
                        }
                        CrashlyticsWrapper.log("MRSuperEntranceComponentV2", "tryShowSpecialPlusV2 needShow=" + zIsNeedShowSpecialPlusDirectV2);
                        return Boolean.valueOf(zIsNeedShowSpecialPlusDirectV2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mr.MRSuperEntranceComponentV2$onViewCreated$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                        return Boolean.FALSE;
                    }
                }
            }, Task.BACKGROUND_EXECUTOR).continueWithTask(new AContinuationS657S0100000_1(this, 7), Task.UI_THREAD_EXECUTOR);
            c1259950imc.LJI("show_super_entrace_V2", false);
        }
    }
}
