package com.ss.android.ugc.aweme.homepage.profile.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1277010jE8;
import X.C19512111Fk;
import X.C2065907wM;
import X.C2397761Imx;
import X.C800620VMb;
import X.C818850VxY;
import X.C847103Co;
import X.C853780XUn;
import android.os.Bundle;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class MPFProfileDotComponent extends BaseComponent<C847103Co> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFProfileDotComponent";
    }

    public final void LLFZ() {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        c19512111Fk.getIProfileDotManager().LJJJJZI();
        if (C2397761Imx.LIZIZ.getDouLabService().LIZ(false)) {
            c19512111Fk.getIProfileDotManager().LIZLLL(new C853780XUn("point", 0, null, null, null, 60), "slide_setting_more_func_dou_lab", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (NunkiOptAB.LIZ()) {
                ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 449);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aLambdaS851S0100000_20.invoke();
                        return;
                    } else {
                        C1277010jE8.LIZLLL(aLambdaS851S0100000_20, new ALambdaS203S1100000_27("enable_tab_redpoint_degrade", (String) aLambdaS851S0100000_20, 12));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS851S0100000_20.invoke();
                return;
            }
            ALambdaS851S0100000_20 aLambdaS851S0100000_202 = new ALambdaS851S0100000_20(this, 450);
            long jLIZ = C2065907wM.LIZ("enable_tab_redpoint_degrade");
            if (jLIZ > 0) {
                BizDegradeStrategy.LIZIZ(jLIZ, "enable_tab_redpoint_degrade", aLambdaS851S0100000_202);
            } else {
                BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", aLambdaS851S0100000_202);
            }
        }
    }
}
