package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1BSU;
import X.C1BSV;
import X.C1BSW;
import X.C1BSX;
import X.C1BXO;
import X.C2207811BMi;
import X.C2397141Ilx;
import X.C2401111IsM;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1008650cFI;
import X.InterfaceC2207751BMc;
import X.InterfaceC2209291BSa;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFPageStateComponent extends BaseComponent<ViewModel> implements InterfaceC2207751BMc {
    public static final /* synthetic */ Collection b;
    public final String a = "MPFPageStateComponent";

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPageStateComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2207751BMc
    public final void handleMainPageResume(String str, boolean z) {
        C1B2O c1b2o;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMainPageResume preTab: ");
        sb.append(str);
        sb.append("fromProfile: ");
        sb.append(z);
        c2207811BMi.LIZLLL(str2, StringBuilderCache.release(sb));
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        Fragment fragmentYk1 = C565630M0g.LIZ(activity).Yk1();
        int i = 4;
        boolean z2 = false;
        if (fragmentYk1 instanceof InterfaceC2209291BSa) {
            if (Intrinsics.areEqual(str, "FAMILIAR") || (Intrinsics.areEqual(str, "NEARBY") && C2401111IsM.LIZIZ.LJJIL())) {
                z2 = true;
            }
            ((InterfaceC2209291BSa) fragmentYk1).handlePageResume(!z2);
            C1BSW iMainFragmentPageStateAbility = EzHomePage.INSTANCE.getIMainFragmentPageStateAbility();
            if (iMainFragmentPageStateAbility != null) {
                if (z) {
                    iMainFragmentPageStateAbility.T7(2);
                    return;
                } else {
                    iMainFragmentPageStateAbility.T7(4);
                    return;
                }
            }
            return;
        }
        if (fragmentYk1 instanceof C1BSX) {
            ((C1BSX) fragmentYk1).handlePageResume();
            return;
        }
        if (fragmentYk1 instanceof C1BXO) {
            ((C1BXO) fragmentYk1).handlePageResume(z);
            return;
        }
        if (fragmentYk1 instanceof InterfaceC1008650cFI) {
            if (!(fragmentYk1 instanceof C1B2O) || (c1b2o = (C1B2O) fragmentYk1) == null) {
                return;
            }
            c1b2o.handlePageResume(z);
            return;
        }
        if (fragmentYk1 instanceof C1BSV) {
            C1BSV c1bsv = (C1BSV) fragmentYk1;
            c1bsv.Dk(true);
            c1bsv.W5(z);
            if (z) {
                i = 2;
            }
            c1bsv.qO(new C1690660tzJ(i, 2, 0));
            return;
        }
        if (fragmentYk1 instanceof C1BSU) {
            C1BSU c1bsu = (C1BSU) fragmentYk1;
            if (c1bsu == null) {
                return;
            }
            c1bsu.handlePageResume();
            return;
        }
        if (fragmentYk1 == 0 || !C2397141Ilx.LIZIZ.LJJJJ(fragmentYk1)) {
            return;
        }
        C1B2O c1b2o2 = (C1B2O) fragmentYk1;
        c1b2o2.handlePageResume(z);
        if (z) {
            i = 2;
        }
        C1690660tzJ c1690660tzJ = new C1690660tzJ(i, 2, 0);
        boolean zPush = SceneContextTracker.push(c1b2o2, "handleResumeP", "fragment");
        c1b2o2.handleResumeP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2207751BMc.class, this, activity);
            return;
        }
        if (i != 102 && i == 103) {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJIIIZ(InterfaceC2207751BMc.class, this, activity2);
        }
    }
}
