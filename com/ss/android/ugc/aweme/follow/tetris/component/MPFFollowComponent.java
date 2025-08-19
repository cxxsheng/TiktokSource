package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C998003oV;
import X.InterfaceC2209471BSs;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFFollowComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final C998003oV a = new InterfaceC2209471BSs() { // from class: X.03oV
        public final void LIZ(String str, String str2, boolean z, boolean z2) {
            if (Intrinsics.areEqual("FOLLOW", str)) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = this.a.getActivity();
                c788130Up6.getClass();
                InterfaceC1021860cab interfaceC1021860cab = (InterfaceC1021860cab) C788130Up6.LJFF(InterfaceC1021860cab.class, activity);
                if (interfaceC1021860cab != null) {
                    interfaceC1021860cab.Ck();
                }
            }
        }

        @Override // X.InterfaceC2209471BSs
        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
            LIZ(str, str2, z, z2);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFollowComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C0M1D.LIZ(getActivity()).x7(this.a);
        }
    }
}
