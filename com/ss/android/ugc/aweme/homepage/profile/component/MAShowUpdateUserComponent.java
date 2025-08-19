package com.ss.android.ugc.aweme.homepage.profile.component;

import X.C039G;
import X.C0O4K;
import X.C1345620l0n;
import X.C202392141b;
import X.InterfaceC2201201Ayh;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MAShowUpdateUserComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public InterfaceC2201201Ayh a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_ACTIVITY_RESULT, false, "onActivityResult"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAShowUpdateUserComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ((C202392141b) ViewModelProviders.of(getActivity()).get(C202392141b.class)).c.observe(getActivity(), new AObjectS165S0100000_28(this, 244));
            return;
        }
        if (i == 102) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            int i2 = bundle.getInt("onActivityResult_requestCode");
            int i3 = bundle.getInt("onActivityResult_resultCode");
            Intrinsics.checkNotNull(c039g, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tetris.model.ActivityResultModel");
            C1345620l0n c1345620l0n = (C1345620l0n) c039g;
            InterfaceC2201201Ayh interfaceC2201201Ayh = this.a;
            if (interfaceC2201201Ayh != null) {
                interfaceC2201201Ayh.onActivityResult(i2, i3, c1345620l0n.LIZ);
            }
        }
    }
}
