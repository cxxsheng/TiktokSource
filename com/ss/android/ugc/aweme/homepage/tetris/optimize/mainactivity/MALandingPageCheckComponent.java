package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageMicroGameExperiment;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MALandingPageCheckComponent extends BaseComponent<Object> {
    public static volatile boolean a;
    public static final /* synthetic */ Collection b;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_RESUME, false, "beforeSuperOnResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MALandingPageCheckComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (!LandingPageMicroGameExperiment.INSTANCE.getFlushInBeforeSuperOnResume() || LandingPageChecker.getInstance().getLandingPage() != 15) {
                LandingPageChecker.getInstance().flush();
                return;
            }
            return;
        }
        if (i == 102) {
            if (a) {
                if (LandingPageMicroGameExperiment.INSTANCE.getFlushInBeforeSuperOnResume()) {
                    LandingPageChecker.getInstance().flush();
                    return;
                }
                return;
            }
            a = true;
        }
    }
}
