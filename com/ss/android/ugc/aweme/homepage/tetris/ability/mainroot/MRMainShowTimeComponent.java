package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C1000403ot;
import X.C1252480iaZ;
import X.C565630M0g;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.main.experiment.StableDirectionShiftSetting;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MRMainShowTimeComponent extends BaseComponent<ViewModel> {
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
        return "MRMainShowTimeComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1252480iaZ c1252480iaZ = C1252480iaZ.a;
            FragmentActivity value = getActivity();
            c1252480iaZ.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            if (value instanceof FragmentActivity) {
                C0M1D.LIZ(value).x7(c1252480iaZ);
                C1000403ot c1000403ot = (C1000403ot) StableDirectionShiftSetting.LIZIZ.getValue();
                if (c1000403ot != null && c1000403ot.LIZ()) {
                    AbstractC21647719h2.w.getClass();
                    AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(value);
                    C1252480iaZ.n = abstractC21647719h2LIZ;
                    if (abstractC21647719h2LIZ != null) {
                        abstractC21647719h2LIZ.ul1(value, C1252480iaZ.o);
                    }
                }
            }
            getActivity().getLifecycle().addObserver(c1252480iaZ);
        }
    }
}
