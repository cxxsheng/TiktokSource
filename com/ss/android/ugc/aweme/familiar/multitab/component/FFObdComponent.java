package com.ss.android.ugc.aweme.familiar.multitab.component;

import X.C039G;
import X.C0O4K;
import X.C118W;
import X.C971603kF;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class FFObdComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_HANDLE_PAGE_RESUME, false, "handlePageResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "FFObdComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateHotSwitchEvent(C971603kF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = event.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
            return;
        }
        if (i == 103 && this.a) {
            this.a = false;
            Fragment fragment = getFragment();
            if (fragment != null) {
                C118W.LIZIZ.LJIIIIZZ(fragment, new ALambdaS832S0100000_1(fragment, 177));
            }
        }
    }
}
