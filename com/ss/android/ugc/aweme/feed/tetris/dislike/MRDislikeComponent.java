package com.ss.android.ugc.aweme.feed.tetris.dislike;

import X.C039G;
import X.C0O4K;
import X.C1318760kJT;
import X.C788130Up6;
import X.InterfaceC1681300tkD;
import X.InterfaceC2166308Ty;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes13.dex */
public final class MRDislikeComponent extends BaseComponent<ViewModel> implements InterfaceC1681300tkD {
    public static final /* synthetic */ Collection b;
    public DisLikeAwemeLayout a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // X.InterfaceC1681300tkD
    public final void T11() {
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRDislikeComponent";
    }

    @Override // X.InterfaceC1681300tkD
    public final DisLikeAwemeLayout dj0() {
        return this.a;
    }

    @Override // X.InterfaceC1681300tkD
    public final boolean bf0() {
        DisLikeAwemeLayout disLikeAwemeLayout = this.a;
        if (disLikeAwemeLayout == null || !disLikeAwemeLayout.p) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        DisLikeAwemeLayout disLikeAwemeLayout;
        View view;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1681300tkD.class, this, activity);
            C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getActivity());
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                disLikeAwemeLayout = (DisLikeAwemeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f8x);
            } else {
                disLikeAwemeLayout = null;
            }
            this.a = disLikeAwemeLayout;
            if (disLikeAwemeLayout != null) {
                disLikeAwemeLayout.setListener(new InterfaceC2166308Ty() { // from class: X.0UFk
                    @Override // X.InterfaceC2166308Ty
                    public final void LIZ() {
                        this.LIZ.getClass();
                    }
                });
                return;
            }
            return;
        }
        if (i == 102) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1681300tkD.class, this);
        }
    }
}
