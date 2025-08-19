package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C19353610gt;
import X.C565630M0g;
import X.InterfaceC2209471BSs;
import Y.AObserverS235S0100000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFPageReportComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFPageReportComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public String a;
    public final HashMap<String, Boolean> b = new HashMap<>();

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_PAUSE, false, "onPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPageReportComponent";
    }

    public static String LLFZ(String str) {
        if (Intrinsics.areEqual(str, "FAMILIAR")) {
            return "homepage_familiar";
        }
        if (Intrinsics.areEqual(str, "USER")) {
            return "personal_homepage";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String str;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            C565630M0g.LIZ(activity).ql1(getActivity(), new AObserverS235S0100000_1(this, 24));
            C0M1D.LIZ(getActivity()).x7(new InterfaceC2209471BSs() { // from class: X.03oW
                public final void LIZ(String str2, String str3, boolean z2, boolean z3) {
                    MPFPageReportComponent mPFPageReportComponent = this.a;
                    Intrinsics.checkNotNull(str2);
                    mPFPageReportComponent.getClass();
                    String strLLFZ = MPFPageReportComponent.LLFZ(str2);
                    if (strLLFZ != null) {
                        this.a.b.put(str2, Boolean.FALSE);
                        if (Intrinsics.areEqual("USER", str2)) {
                            String strLIZJ = C1289590jYQ.LIZJ(strLLFZ);
                            FpsMonitorFactory.LIZ(strLIZJ).start();
                            FpsMonitorFactory.Companion.getClass();
                            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strLIZJ);
                            if (fpsMonitorLIZ != null) {
                                fpsMonitorLIZ.LIZ(1, "is_bottom_tab");
                            }
                        }
                    }
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str2, String str3, boolean z2, boolean z3, Bundle bundle2) {
                    LIZ(str2, str3, z2, z3);
                }
            });
            return;
        }
        if (i == 102 && (str = this.a) != null) {
            C19353610gt.LIZIZ(str);
        }
    }
}
