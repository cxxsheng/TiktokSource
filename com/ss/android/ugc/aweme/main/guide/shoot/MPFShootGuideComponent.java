package com.ss.android.ugc.aweme.main.guide.shoot;

import X.C039G;
import X.C0O4K;
import X.C112J;
import X.C112K;
import X.C1700730uFY;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class MPFShootGuideComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFShootGuideComponent";
    }

    @Subscribe
    public final void onSuperEntranceEvent(ShootGuideEvent shootGuideEvent) {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "swipe_guide_style", 31744, false) && C1700730uFY.LIZJ()) {
            return;
        }
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, getActivity(), fragment), ShootTrigger.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
        } else if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
