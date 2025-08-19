package com.ss.android.ugc.aweme.update.request;

import X.C039G;
import X.C0O4K;
import X.C807550VfK;
import X.InterfaceC454260Hkr;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* loaded from: classes13.dex */
public final class HomePageSideBarSettingDotComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 589));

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
        return "HomePageSideBarSettingDotComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        InterfaceC454260Hkr sideBarSettingManager;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (sideBarSettingManager = HomeSideBarServiceProxy.INSTANCE.getSideBarSettingManager()) != null) {
            sideBarSettingManager.LIZ("update_check_red_dot", (C807550VfK) this.a.getValue());
        }
    }
}
