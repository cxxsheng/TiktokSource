package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C039G;
import X.C0O4K;
import X.C1091080eOF;
import X.InterfaceC2263171DbM;
import X.InterfaceC2263581Dc1;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import java.util.ArrayList;
import java.util.Collection;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class PostEffectManagementComponent extends AbsPostTabComponent implements InterfaceC2263581Dc1 {
    public static final /* synthetic */ Collection f;
    public C1091080eOF e;

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostEffectManagementComponent";
    }

    @Override // X.InterfaceC2263581Dc1
    public final void Be0() {
        if (this.e != null) {
            InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
            if (interfaceC2263171DbMLJIIIZ != null) {
                interfaceC2263171DbMLJIIIZ.tryRefreshList();
            }
            this.e = null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEffectManagementEvent(C1091080eOF c1091080eOF) {
        PandaLog.LIZLLL("PostTabFragment2TAG", "onEffectManagementEvent()");
        if (c1091080eOF == null) {
            return;
        }
        if (c1091080eOF.LIZIZ) {
            this.e = c1091080eOF;
            return;
        }
        InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
        if (interfaceC2263171DbMLJIIIZ == null) {
            return;
        }
        interfaceC2263171DbMLJIIIZ.tryRefreshList();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        if (i == 201) {
            EventBus.getDefault().register(this);
        } else if (i == 202 && EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
