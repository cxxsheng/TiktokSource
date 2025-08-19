package com.ss.android.ugc.aweme.tetris;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes21.dex */
public final class MFPerfComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE_VIEW_BEFORE, false, "onCreateViewBefore"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPerfComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BootMessageScheduler.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()));
        } else if (i == 102) {
            LegoPreloadManager.handlePreload("mainfragment_onresume");
        }
    }
}
