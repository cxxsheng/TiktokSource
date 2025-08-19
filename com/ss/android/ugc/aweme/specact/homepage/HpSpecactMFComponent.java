package com.ss.android.ugc.aweme.specact.homepage;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class HpSpecactMFComponent extends BaseComponent<ViewModel> {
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
        return "HpSpecactMFComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        AbsFragment absFragment;
        KeyEvent.Callback view;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            FrameLayout frameLayout = null;
            if (fragment instanceof AbsFragment) {
                absFragment = (AbsFragment) fragment;
            } else {
                absFragment = null;
            }
            HpSpecactDecoupleHelper hpSpecactDecoupleHelper = HpSpecactDecoupleHelper.LIZ;
            if (absFragment != null) {
                view = absFragment.getView();
            } else {
                view = null;
            }
            if (view instanceof FrameLayout) {
                frameLayout = (FrameLayout) view;
            }
            hpSpecactDecoupleHelper.LIZJ(absFragment, frameLayout);
        }
    }
}
