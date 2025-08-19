package com.ss.android.ugc.aweme.tools.external.mpf;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C21626919dg;
import X.C565630M0g;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFPlusLongPressComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public AbstractC21647719h2 a;
    public C21626919dg b;

    static {
        ArrayList arrayList = new ArrayList(1);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPlusLongPressComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            this.a = C565630M0g.LIZ(activity);
            this.b = C0M4G.LIZ(getActivity());
            AbstractC21647719h2 abstractC21647719h2 = this.a;
            if (abstractC21647719h2 != null) {
                Fragment owner = getFragment();
                Intrinsics.checkNotNull(owner);
                AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(this, 236);
                Intrinsics.checkNotNullParameter(owner, "owner");
                abstractC21647719h2.f.observe(owner, aObjectS165S0100000_28);
            }
        }
    }
}
