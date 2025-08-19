package com.ss.android.ugc.aweme.mate.common;

import X.C035V;
import X.C039G;
import X.C0O4K;
import X.C1275550jBm;
import X.InterfaceC2209471BSs;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class MPFMateHotSwitchComponent extends BaseComponent<ViewModel> implements InterfaceC2209471BSs {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(4);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFMateHotSwitchComponent";
    }

    @Subscribe
    public final void onABResponse(C1275550jBm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RelationLog.i("MateHotSwitchManager", "on ABRequestReturnEvent");
        if (ActivityStack.getValidTopActivity() instanceof IMainActivity) {
            MateHotSwitchManager.LIZ("ABRequestReturnEvent");
        }
    }

    public final void LLFZ(String str, String str2, boolean z, boolean z2) {
        MateHotSwitchManager.LIZ("switchTab");
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        LLFZ(str, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (C035V.LIZ()) {
                RelationLog.i("MateHotSwitchManager", "on MainPageFragment onViewCreated");
                TabChangeServiceImpl.LIZJ().LIZ(getActivity()).x7(this);
                EventBusWrapper.register(this);
                return;
            }
            return;
        }
        if (i == 102) {
            if (C035V.LIZ()) {
                RelationLog.i("MateHotSwitchManager", "on MainPageFragment onPause");
                this.a = true;
                return;
            }
            return;
        }
        if (i == 103) {
            if (C035V.LIZ()) {
                RelationLog.i("MateHotSwitchManager", "on MainPageFragment onResume");
                if (this.a) {
                    this.a = false;
                    MateHotSwitchManager.LIZ("MainPageFragment_onResume");
                    return;
                }
                return;
            }
            return;
        }
        if (i == 104 && C035V.LIZ()) {
            RelationLog.i("MateHotSwitchManager", "on MainPageFragment onDestroyView");
            TabChangeServiceImpl.LIZJ().LIZ(getActivity()).Wh(this);
            EventBusWrapper.unregister(this);
        }
    }
}
