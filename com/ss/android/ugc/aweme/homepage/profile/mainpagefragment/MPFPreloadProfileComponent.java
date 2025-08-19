package com.ss.android.ugc.aweme.homepage.profile.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C19512111Fk;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFPreloadProfileComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.PAGE_SELECTED, false, "onPageSelected"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPreloadProfileComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String string;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (bundle != null) {
                string = bundle.getString("pageName");
            } else {
                string = null;
            }
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(string);
            c19512111Fk.preloadProfile(activity, string);
        }
    }
}
